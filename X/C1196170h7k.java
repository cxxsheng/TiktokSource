package X;

import Y.AUListenerS211S0100000_26;
import android.animation.ValueAnimator;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0h7k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1196170h7k extends C0OBJ {
    public static String f = "idle";
    public LinearLayout a;
    public View b;
    public C1196090h7c c;
    public View d;
    public final C1196160h7j e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        EventCenter.unregisterJsEventSubscriber("ecom.search.onListScrollStateChange", this.e);
    }

    public final void LLJL() {
        JSONObject jSONObject = new JSONObject();
        try {
            Result.m1866constructorimpl(jSONObject.put("FileName", "ECSearchResultRibbonPresenter"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.res.rib.ECSearchResultRibbonPresenter", "reportAnimationNotInMainThread", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C1285320jRX c1285320jRXLIZ = C1285280jRT.LIZ();
        c1285320jRXLIZ.LIZ = "ec_search_animation_not_in_main_thread";
        c1285320jRXLIZ.LIZJ = jSONObject;
        ApmAgent.monitorEvent(new C1285280jRT(c1285320jRXLIZ));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0h7j] */
    public C1196170h7k(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.e = new JsEventSubscriber() { // from class: X.0h7j
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String string;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.5f);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS211S0100000_26(this.a, 27));
                valueAnimatorOfFloat.setStartDelay(200L);
                valueAnimatorOfFloat.setDuration(300L);
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 1.0f);
                valueAnimatorOfFloat2.addUpdateListener(new AUListenerS211S0100000_26(this.a, 28));
                valueAnimatorOfFloat2.setStartDelay(200L);
                XReadableMap params = jsEvent.getParams();
                Float fValueOf = null;
                if (params != null) {
                    string = params.getString("state");
                } else {
                    string = null;
                }
                String strValueOf = String.valueOf(string);
                if (Intrinsics.areEqual(strValueOf, "dragging")) {
                    C1196170h7k.f = "dragging";
                    LinearLayout linearLayout = this.a.a;
                    if (linearLayout != null) {
                        fValueOf = Float.valueOf(linearLayout.getAlpha());
                    }
                    if (Intrinsics.areEqual(fValueOf, 1.0f)) {
                        this.a.getClass();
                        if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread()) && Looper.myLooper() != null) {
                            valueAnimatorOfFloat.start();
                            return;
                        } else {
                            this.a.LLJL();
                            return;
                        }
                    }
                    return;
                }
                if (!Intrinsics.areEqual(strValueOf, "idle")) {
                    return;
                }
                C1196170h7k.f = "idle";
                this.a.getClass();
                if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread()) && Looper.myLooper() != null) {
                    valueAnimatorOfFloat2.start();
                } else {
                    this.a.LLJL();
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        this.a = (LinearLayout) getQuery().find(R.id.xfo).view();
        EventCenter.registerJsEventSubscriber("ecom.search.onListScrollStateChange", this.e);
    }

    public final C1196090h7c LLJJL(ViewGroup viewGroup) {
        C1196090h7c c1196090h7c = this.c;
        if (c1196090h7c != null) {
            return c1196090h7c;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C1196090h7c) {
                C1196090h7c c1196090h7c2 = (C1196090h7c) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                this.c = c1196090h7c2;
                return c1196090h7c2;
            }
        }
        return null;
    }
}
