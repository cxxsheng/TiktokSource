package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.opengame.utils.KtExtensionKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.widget.roundcorner.RoundCornerFrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0WTj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C828000WTj extends RoundCornerFrameLayout implements AnonymousClass0201<C828130WTw> {
    public Map<Integer, View> b;
    public Function0<Unit> c;
    public Function0<Unit> d;

    public int getType() {
        return 99;
    }

    public Function0<Unit> getOnClickBlock() {
        return this.c;
    }

    public Function0<Unit> getOnCloseBlock() {
        return this.d;
    }

    @Override // X.AnonymousClass0201
    public void setOnClickBlock(Function0<Unit> function0) {
        this.c = function0;
    }

    @Override // X.AnonymousClass0201
    public void setOnCloseBlock(Function0<Unit> function0) {
        this.d = function0;
    }

    public /* synthetic */ C828000WTj(Context context) {
        this(context, null, 0);
    }

    @Override // X.AnonymousClass0201
    public void setData(final C828130WTw info) {
        Intrinsics.checkNotNullParameter(info, "info");
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0WTv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                boolean z2;
                boolean z3 = false;
                if (C1464530o6a.LIZ.getValue().LIZJ() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                String str = info.LIZJ;
                if (str != null && str.length() != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!z2 && !z) {
                    LayoutInflater.from(this.getContext()).inflate(R.layout.__res_0x7f0d3fcf, this);
                    float f = 4;
                    KtExtensionKt.LIZ((SimpleDraweeView) this.LIZ(R.id._092_res_0x7f0ab122), info.LIZJ, new PointF(0.0f, 0.0f), UtilityKotlinExtentionsKt.LJIIIZ(f), UtilityKotlinExtentionsKt.LJIIIZ(f), 0.0f, 0.0f, 98);
                } else {
                    LayoutInflater.from(this.getContext()).inflate(R.layout.__res_0x7f0d3fd0, this);
                    float f2 = 8;
                    KtExtensionKt.LIZ((SimpleDraweeView) this.LIZ(R.id._092_res_0x7f0ab122), info.LIZIZ, new PointF(0.0f, 0.0f), UtilityKotlinExtentionsKt.LJIIIZ(f2), UtilityKotlinExtentionsKt.LJIIIZ(f2), UtilityKotlinExtentionsKt.LJIIIZ(f2), UtilityKotlinExtentionsKt.LJIIIZ(f2), 2);
                    String str2 = info.LJ;
                    if (str2 == null || str2.length() == 0) {
                        z3 = true;
                    }
                    if (z3) {
                        ((TextView) this.LIZ(R.id._080_res_0x7f0ab0f8)).setText(info.LIZLLL);
                    } else {
                        ((TextView) this.LIZ(R.id._080_res_0x7f0ab0f8)).setText(info.LJ);
                    }
                    this.setGradientBackground(info.LJII);
                }
                ((TextView) this.LIZ(R.id._0_o_res_0x7f0ab13c)).setText(info.LJFF);
                ((TextView) this.LIZ(R.id._091_res_0x7f0ab121)).setText(info.LJI);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ(R.id.iv_close), new ACListenerS40S0100000_2(this, 275));
                C828000WTj c828000WTj = this;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c828000WTj, new ACListenerS40S0100000_2(c828000WTj, 276));
            }
        });
    }

    public final View LIZ(int i) {
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.b.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.b.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.livesdk.widget.roundcorner.RoundCornerFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.gam92", "com_bytedance_android_live_broadcastgame_opengame_GameIntroCard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setGradientBackground(String str) {
        int[] iArr = new int[2];
        iArr[1] = 0;
        try {
            iArr[0] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.gam92", "segraba", "java/lang/Exception", ProfileManager.VERSION);
            iArr[0] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#3D05A8F4");
        }
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, iArr);
        gradientDrawable.setCornerRadius(C1621630sBy.LIZJ(5.0f));
        gradientDrawable.setGradientType(0);
        LIZ(R.id.jqw).setBackground(gradientDrawable);
        LIZ(R.id.jqw).setVisibility(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C828000WTj(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new LinkedHashMap();
        updateRadius(UtilityKotlinExtentionsKt.LJIIJ(5), UtilityKotlinExtentionsKt.LJIIJ(5), UtilityKotlinExtentionsKt.LJIIJ(5), UtilityKotlinExtentionsKt.LJIIJ(5));
    }
}
