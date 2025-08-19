package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AyL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C284260AyL extends RelativeLayout {
    public Map<Integer, View> a;
    public final TransmitHandler b;
    public final C0BD0 c;
    public final RunnableC288650BCy d;
    public final RunnableC284270AyM e;

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv9.com.v.AdPlayableInitMaskView", "com_ss_android_ugc_aweme_live_ad_common_view_AdPlayableInitMaskView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0BD0] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0BCy] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0AyM] */
    public C284260AyL(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d21ed, this);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AdPlayableInitMaskView_<init>_mHandler");
        this.b = transmitHandler;
        this.c = new Runnable() { // from class: X.0BD0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.animate().rotation(-90.0f).setDuration(300L).start();
            }
        };
        this.d = new Runnable() { // from class: X.0BCy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ(R.id._15_res_0x7f0a04b8).animate().alpha(0.0f).setDuration(300L).start();
                this.a.LIZ(R.id._16_res_0x7f0a04b9).animate().alpha(0.0f).setDuration(300L).start();
                View viewLIZ = this.a.LIZ(R.id._15_res_0x7f0a04b8);
                if (viewLIZ != null) {
                    viewLIZ.setVisibility(8);
                }
                ImageView imageView = (ImageView) this.a.LIZ(R.id._16_res_0x7f0a04b9);
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            }
        };
        this.e = new Runnable() { // from class: X.0AyM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.setVisibility(8);
            }
        };
    }
}
