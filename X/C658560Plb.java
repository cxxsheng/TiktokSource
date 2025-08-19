package X;

import Y.ACListenerS28S0200000_15;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.adjust.view.ToneProcessView;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Plb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C658560Plb extends LinearLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;

    public final TextView getAdjustToneTitle() {
        return (TextView) this.a.getValue();
    }

    public final View getIcDecrease() {
        return (View) this.b.getValue();
    }

    public final View getIcIncrease() {
        return (View) this.d.getValue();
    }

    public final ToneProcessView getToneProcess() {
        return (ToneProcessView) this.c.getValue();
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.tun.tuningvolume.v.TuningToneItemView", "com_bytedance_android_live_ktv_common_tuningpanel_tuningvolume_view_TuningToneItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C658560Plb(InterfaceC658570Plc tuningToneItemViewCallback, Context context, boolean z, int i) throws Throwable {
        TextView adjustToneTitle;
        super(context, null, 0);
        z = (i & 16) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(tuningToneItemViewCallback, "tuningToneItemViewCallback");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 129));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 130));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 132));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 131));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3dc0, this, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-1, -2));
        setOrientation(0);
        setGravity(17);
        setPadding(C1621630sBy.LIZJ(16.0f), C1621630sBy.LIZJ(18.0f), C1621630sBy.LIZJ(16.0f), C1621630sBy.LIZJ(0.0f));
        TextView adjustToneTitle2 = getAdjustToneTitle();
        if (adjustToneTitle2 != null) {
            adjustToneTitle2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119d69));
        }
        if (z && (adjustToneTitle = getAdjustToneTitle()) != null) {
            adjustToneTitle.setTextSize(13.0f);
        }
        ToneProcessView toneProcess = getToneProcess();
        if (toneProcess != null) {
            toneProcess.setHighLightColor(KtvOrderSongThemeManager.LIZ(KtvOrderSongThemeManager.LJIL));
        }
        ToneProcessView toneProcess2 = getToneProcess();
        if (toneProcess2 != null) {
            int iLIZ = tuningToneItemViewCallback.LIZ();
            int i2 = toneProcess2.f;
            int i3 = (i2 / 2) + 1 + iLIZ;
            if (1 <= i3 && i3 <= i2) {
                toneProcess2.j = i3;
                toneProcess2.invalidate();
            }
        }
        View icDecrease = getIcDecrease();
        if (icDecrease != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(icDecrease, new ACListenerS28S0200000_15(tuningToneItemViewCallback, this, 1));
        }
        View icIncrease = getIcIncrease();
        if (icIncrease != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(icIncrease, new ACListenerS28S0200000_15(tuningToneItemViewCallback, this, 2));
        }
    }
}
