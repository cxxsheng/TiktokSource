package X;

import Y.ACListenerS40S0100000_2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SimpleAdInfo;
import com.ss.android.ugc.aweme.discover.model.TaskDownloadInfo;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0ka4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1329050ka4 extends FrameLayout {
    public static final /* synthetic */ int i = 0;
    public final View a;
    public final View b;
    public Runnable c;
    public TaskDownloadInfo d;
    public String e;
    public SimpleAdInfo f;
    public IRifleContainerViewHandler g;
    public SSWebView h;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setVisibility(8);
        EventBusWrapper.register(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new ACListenerS40S0100000_2(this, 1656));
    }

    public final void LIZ() {
        setBackground(null);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.a, "translationY", getContext().getResources().getDisplayMetrics().heightPixels).setDuration(300L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0ka5
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Runnable runnable = this.a.c;
                if (runnable != null) {
                    runnable.run();
                }
                this.a.setVisibility(8);
            }
        });
        duration.start();
    }

    @Subscribe
    public final void onCloseTaskDownloadPopEvent(C1329070ka6 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        SSWebView sSWebView = this.h;
        if (sSWebView != null && event.LIZ == sSWebView.hashCode()) {
            LIZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1329050ka4(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d071b, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.a = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.gep);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com15.v.ela.dow43", "com_ss_android_ugc_aweme_commerce_challenge_impl_view_elasticlayer_DownloadInfoPopUpView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Subscribe
    public final void onGetTaskDownloadInfoEvent(C1219120hil event) throws JSONException {
        InterfaceC537170KvI interfaceC537170KvI;
        JSONObject jSONObject;
        Gson gson;
        Intrinsics.checkNotNullParameter(event, "event");
        SSWebView sSWebView = this.h;
        if (sSWebView != null && event.LIZ == sSWebView.hashCode()) {
            try {
                if (this.d != null && (interfaceC537170KvI = event.LIZIZ) != null) {
                    InterfaceC1572150quA interfaceC1572150quALIZ = C19779812Kj.LIZ.LIZ();
                    String str = "";
                    if (interfaceC1572150quALIZ == null || (gson = interfaceC1572150quALIZ.getGson()) == null || (jSONObject = FastJSONObject.anyToJSONObject(gson, interfaceC537170KvI)) == null) {
                        jSONObject = new JSONObject("");
                    }
                    String str2 = this.e;
                    if (str2 != null) {
                        str = str2;
                    }
                    jSONObject.put("task_id", str);
                    jSONObject.put("enter_from", "task_challenge_detail");
                    SimpleAdInfo simpleAdInfo = this.f;
                    if (simpleAdInfo != null) {
                        jSONObject.put("log_extra", simpleAdInfo.getLogExtra());
                        jSONObject.put("creative_id", simpleAdInfo.getCreativeId());
                    }
                    interfaceC537170KvI.onRawSuccess(jSONObject);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com15.v.ela.dow43", "ogtadowie", "java/lang/Exception", ProfileManager.VERSION);
                InterfaceC537170KvI interfaceC537170KvI2 = event.LIZIZ;
                if (interfaceC537170KvI2 != null) {
                    interfaceC537170KvI2.onFailed(-1, "download info is null");
                }
            }
        }
    }
}
