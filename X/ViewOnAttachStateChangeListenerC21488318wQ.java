package X;

import Y.ARunnableS380S0100000_44;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.view.View;
import android.webkit.WebView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.ad.rewarded.web.BaseWebViewClient;
import com.bytedance.android.ad.rewarded.web.IWebView;
import com.bytedance.android.ad.rewarded.web.IWebViewClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.18wQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class ViewOnAttachStateChangeListenerC21488318wQ extends C21488418wR implements View.OnAttachStateChangeListener, ByteXGenericLifecycleObserver {
    public final Activity b;
    public final BaseAd c;
    public boolean d;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        View view;
        if (Intrinsics.areEqual(getWebViewType(), "playable") && !this.d && (view = getView()) != null) {
            TimonTransmit.android_view_View_postDelayed(view, new ARunnableS380S0100000_44(this, 83), 100L);
        }
    }

    @Override // X.C21488418wR, com.bytedance.android.ad.rewarded.web.IWebView
    public final void setWebViewClient(final IWebViewClient iWebViewClient) {
        final Activity activity = this.b;
        final BaseAd baseAd = this.c;
        super.setWebViewClient(new BaseWebViewClient(iWebViewClient) { // from class: X.0qhX
            @Override // com.bytedance.android.ad.rewarded.web.BaseWebViewClient
            public final void onLoadStart(WebView webView, String str) {
                RewardLogUtils.debug("[playable] onPageStarted");
                C1570530qrY.LIZ(activity, "preload_start", baseAd);
            }

            @Override // com.bytedance.android.ad.rewarded.web.BaseWebViewClient
            public final void onLoadSuccess(WebView webView, String str) {
                RewardLogUtils.debug("[playable] onPageFinished");
                C1570530qrY.LIZ(activity, "preload_finish", baseAd);
            }

            @Override // com.bytedance.android.ad.rewarded.web.BaseWebViewClient
            public final void onLoadError(WebView webView, String str, int i, String str2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[playable] onPageReceivedError, code: ");
                sb.append(i);
                sb.append(", msg: ");
                sb.append(str2);
                sb.append(", url: ");
                sb.append(str);
                RewardLogUtils.debug(StringBuilderCache.release(sb));
                C1570530qrY.LIZ(activity, "preload_fail", baseAd);
            }
        });
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        ComponentCallbacks2 componentCallbacks2 = this.b;
        if ((componentCallbacks2 instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) componentCallbacks2) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        ComponentCallbacks2 componentCallbacks2 = this.b;
        if ((componentCallbacks2 instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) componentCallbacks2) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
    }

    @Override // X.C21488418wR, com.bytedance.android.ad.rewarded.web.IWebView
    public final void setUserVisible(boolean z, JSONObject jSONObject) throws JSONException {
        super.setUserVisible(z, jSONObject);
        this.d = z;
        if (Intrinsics.areEqual(getWebViewType(), "playable")) {
            if (z) {
                resumeWebView();
                JSONObject jSONObject2 = new JSONObject();
                boolean z2 = false;
                if (jSONObject != null && jSONObject.optInt("auto_open") == 1) {
                    z2 = true;
                }
                jSONObject2.put("send_click", z2);
                sendJsEvent("change_playable_click", jSONObject2);
                return;
            }
            pauseWebView();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnAttachStateChangeListenerC21488318wQ(IWebView impl, Activity activity, VideoAd baseAd) {
        super(impl);
        Intrinsics.checkNotNullParameter(impl, "impl");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(baseAd, "baseAd");
        this.b = activity;
        this.c = baseAd;
        View view = getView();
        if (view != null) {
            view.addOnAttachStateChangeListener(this);
        }
        setUserVisible(false, null);
        setMute(true);
    }
}
