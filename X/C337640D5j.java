package X;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0D5j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337640D5j extends FrameLayout implements ByteXGenericLifecycleObserver {
    public static final Map<String, C337640D5j> i = new LinkedHashMap();
    public final Map<String, Object> a;
    public final FrameLayout b;
    public final String c;
    public IECLiveHybridComponent d;
    public String e;
    public String f;
    public final CompositeDisposable g;
    public boolean h;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final String getContainerID() {
        return this.c;
    }

    public final Map<String, Object> getInitData() {
        return this.a;
    }

    public final FrameLayout getViewGroup() {
        return this.b;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        release();
    }

    public final void release() {
        ViewGroup viewGroup;
        Window window;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        if (this.h) {
            return;
        }
        IECLiveHybridComponent iECLiveHybridComponent = this.d;
        if (iECLiveHybridComponent != null) {
            iECLiveHybridComponent.release();
        }
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        this.d = null;
        this.g.dispose();
        FrameLayout frameLayout = this.b;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, this);
        } else {
            Activity activity = PluginHelper.getActivity(getContext());
            if (activity != null && (window = activity.getWindow()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            }
            if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        Object context = getContext();
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        this.h = true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.hy.wid.lyn99", "com_bytedance_android_ec_core_hybrid_widgets_LynxTaskBanner_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C337640D5j(Context context, Map<String, ? extends Object> initData, FrameLayout frameLayout) {
        JSONObject jSONObject;
        ViewGroup viewGroup;
        FrameLayout.LayoutParams layoutParams;
        int dp;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(initData, "initData");
        this.a = initData;
        this.b = frameLayout;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.c = string;
        this.g = new CompositeDisposable();
        Object obj = initData.get("frame");
        if (obj instanceof JSONObject) {
            jSONObject = (JSONObject) obj;
        } else {
            jSONObject = null;
        }
        if (context instanceof FragmentActivity) {
            ComponentActivity componentActivity = (ComponentActivity) context;
            componentActivity.getLifecycle().addObserver(this);
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(componentActivity.getWindow());
            if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof FrameLayout) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
                if (jSONObject != null) {
                    double dOptDouble = jSONObject.optDouble("width", 0.0d);
                    if (dOptDouble >= 0.0d) {
                        dp = DimensUtilKt.getDp(Double.valueOf(dOptDouble));
                    } else {
                        dp = -2;
                    }
                    double dOptDouble2 = jSONObject.optDouble("height", 0.0d);
                    layoutParams = new FrameLayout.LayoutParams(dp, dOptDouble2 >= 0.0d ? DimensUtilKt.getDp(Double.valueOf(dOptDouble2)) : -2);
                    layoutParams.gravity = 51;
                    layoutParams.setMargins(DimensUtilKt.getDp(Double.valueOf(jSONObject.optDouble("x", 0.0d))), DimensUtilKt.getDp(Double.valueOf(jSONObject.optDouble("y", 0.0d))), 0, 0);
                } else {
                    layoutParams = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 83;
                    layoutParams.setMargins(DimensUtilKt.dp2Px(context, 0.0f), 0, 0, DimensUtilKt.dp2Px(context, 106.0f));
                }
                if (frameLayout != null) {
                    frameLayout.addView(this, layoutParams);
                } else {
                    viewGroup.addView(this, layoutParams);
                }
                i.put(string, this);
            }
        }
    }
}
