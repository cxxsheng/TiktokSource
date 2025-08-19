package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.popviewmanager.debug.UnitUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.float_pendant.FloatViewLayout;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fEU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1123470fEU extends FloatViewLayout {
    public C1123560fEd q;
    public View r;
    public DuxTextView s;

    /* renamed from: t, reason: collision with root package name */
    public DuxImageView f2939t;
    public View u;

    @Override // com.ss.android.ugc.campaign.float_pendant.FloatViewLayout
    public void setFloatViewConfig(C1130450fPk value) {
        Intrinsics.checkNotNullParameter(value, "value");
    }

    public final DuxImageView getCloseBtn() {
        return this.f2939t;
    }

    public final C1123560fEd getCrossDiversionParams() {
        return this.q;
    }

    public final View getSeparator() {
        return this.u;
    }

    public final DuxTextView getTitle() {
        return this.s;
    }

    @Override // com.ss.android.ugc.campaign.float_pendant.FloatViewLayout, X.InterfaceC1107510eok
    public C1130450fPk getFloatViewConfig() {
        C1130450fPk c1130450fPk = new C1130450fPk(0.0f, 0.0f, 0.0f, 0.0f, false, false, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0L, false, false, 0, -1);
        c1130450fPk.LJIIJ = true;
        c1130450fPk.LJJIIJZLJL = true;
        c1130450fPk.LJIILJJIL = UnitUtils.INSTANCE.dp2px(99.0f);
        c1130450fPk.LJIILL = Float.MAX_VALUE;
        return c1130450fPk;
    }

    public final void setCloseBtn(DuxImageView duxImageView) {
        this.f2939t = duxImageView;
    }

    public final void setCrossDiversionParams(C1123560fEd c1123560fEd) {
        this.q = c1123560fEd;
    }

    public final void setSeparator(View view) {
        this.u = view;
    }

    public final void setTitle(DuxTextView duxTextView) {
        this.s = duxTextView;
    }

    @Override // com.ss.android.ugc.campaign.float_pendant.FloatViewLayout, com.bytedance.highperformanceview.fps.FpsControlFrameLayout, com.bytedance.highperformanceview.hpview.HPFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cam2.cro4.CrossDiversionBuoyView", "com_ss_android_ugc_aweme_campaign_impl_cross_diversion_CrossDiversionBuoyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1123470fEU(Context context, C1123560fEd params) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        this.q = params;
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0fEV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DuxTextView duxTextView;
                DuxImageView duxImageView;
                C1123470fEU c1123470fEU = this.a;
                c1123470fEU.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c1123470fEU.getContext()), R.layout.__res_0x7f0d061b, this.a, true);
                C1123470fEU c1123470fEU2 = this.a;
                View view = c1123470fEU2.r;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                if (view != null) {
                    duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title);
                } else {
                    duxTextView = null;
                }
                c1123470fEU2.setTitle(duxTextView);
                C1123470fEU c1123470fEU3 = this.a;
                View view2 = c1123470fEU3.r;
                if (view2 != null) {
                    duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ffw);
                } else {
                    duxImageView = null;
                }
                c1123470fEU3.setCloseBtn(duxImageView);
                C1123470fEU c1123470fEU4 = this.a;
                View view3 = c1123470fEU4.r;
                if (view3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.xtz);
                }
                c1123470fEU4.setSeparator(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                C1123560fEd crossDiversionParams = this.a.getCrossDiversionParams();
                if (crossDiversionParams != null) {
                    C1123470fEU c1123470fEU5 = this.a;
                    DuxTextView title = c1123470fEU5.getTitle();
                    if (title != null) {
                        title.setText(crossDiversionParams.LIZ);
                    }
                    Integer num = crossDiversionParams.LIZIZ;
                    if (num != null && num.intValue() == 0) {
                        DuxImageView closeBtn = c1123470fEU5.getCloseBtn();
                        if (closeBtn != null) {
                            closeBtn.setVisibility(8);
                        }
                        View separator = c1123470fEU5.getSeparator();
                        if (separator != null) {
                            separator.setVisibility(8);
                        }
                    }
                }
            }
        });
        CampaignLogger.INSTANCE.d("CrossDiversionBuoyView", String.valueOf(this.q));
    }
}
