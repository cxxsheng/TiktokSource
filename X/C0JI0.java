package X;

import Y.ACListenerS24S0200000_11;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JI0, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JI0 extends FrameLayout {
    public static final TransmitHandler b;
    public final C0JI3 a;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        QmiHandler.removeCallbacks2(b, this.a);
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ActivityEnterView_<clinit>_delayHandler");
        b = transmitHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0JI3] */
    public C0JI0(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new Runnable() { // from class: X.0JI3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.setVisibility(8);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.a);
            }
        };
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
                CatcherTrace.reportThrowable(e, "c.mi.me.m.v.act40", "com_minigame_merge_miniapp_view_ActivityEnterView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(C0JI2 screenConfig, ACListenerS24S0200000_11 clickListener, ACListenerS42S0100000_4 closeListener) {
        FrameLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(screenConfig, "screenConfig");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Intrinsics.checkNotNullParameter(closeListener, "closeListener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        int i = 0;
        setVisibility(0);
        for (String str : screenConfig.LJ) {
            getContext();
            int iLIZIZ = (int) C496360JRv.LIZIZ(120.0f);
            getContext();
            int iLIZIZ2 = (int) C496360JRv.LIZIZ(102.0f);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            SimpleDraweeView simpleDraweeView = new SimpleDraweeView(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, new ViewGroup.LayoutParams(iLIZIZ, iLIZIZ2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, new FrameLayout.LayoutParams(iLIZIZ, iLIZIZ2));
            ViewGroup.LayoutParams layoutParams2 = simpleDraweeView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams2).setMarginStart(iLIZIZ * i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleDraweeView, clickListener);
            addView(simpleDraweeView);
            try {
                C18350070n.LIZ(simpleDraweeView, str);
            } catch (RuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.v.act40", "loim", "java/lang/RuntimeException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            i++;
        }
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setImageResource(R.drawable.__res_0x7f0847ef);
        imageView.getContext();
        int iLIZIZ3 = (int) C496360JRv.LIZIZ(25.0f);
        imageView.getContext();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new FrameLayout.LayoutParams(iLIZIZ3, (int) C496360JRv.LIZIZ(25.0f)));
        ViewGroup.LayoutParams layoutParams3 = imageView.getLayoutParams();
        if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams3) != null) {
            layoutParams.gravity = 8388661;
        }
        imageView.getContext();
        int iLIZIZ4 = (int) C496360JRv.LIZIZ(5.0f);
        imageView.setPadding(iLIZIZ4, iLIZIZ4, iLIZIZ4, iLIZIZ4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, closeListener);
        addView(imageView);
        int i2 = screenConfig.LJFF;
        if (i2 <= 0) {
            i2 = 5;
        }
        b.postDelayed(this.a, i2 * 1000);
    }
}
