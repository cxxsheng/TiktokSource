package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.CommonInfo;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BIz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C290220BIz extends FrameLayout {
    public DmtTextView a;
    public DmtTextView b;
    public View c;
    public int d;
    public int e;
    public Integer f;

    public final DmtTextView getMTextView() {
        return this.a;
    }

    public final void setMTextView(DmtTextView dmtTextView) {
        this.a = dmtTextView;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.rec2.sea107", "com_ss_android_ugc_aweme_discover_commodity_holder_optimize_recommend_SearchDoubleLineView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C290220BIz(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0600f3));
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06028d);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060187);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2f51, this, true);
        this.a = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.text);
        this.b = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zc8);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.divider);
    }

    public final void LIZ(CommonInfo commonInfo, boolean z, boolean z2, Integer num) {
        boolean z3;
        Intrinsics.checkNotNullParameter(commonInfo, "commonInfo");
        if (num != null) {
            int iIntValue = num.intValue();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.d = C1184560gp1.LIZIZ(context, R.color.__res_0x7f06028d, iIntValue, false);
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            this.e = C1184560gp1.LIZIZ(context2, R.color.__res_0x7f060187, iIntValue, false);
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            this.f = Integer.valueOf(C1184560gp1.LIZIZ(context3, R.color.__res_0x7f0600f3, iIntValue, false));
        }
        Integer num2 = this.f;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            View view = this.c;
            if (view != null) {
                view.setBackgroundColor(iIntValue2);
            }
        }
        String textColor = commonInfo.getTextColor();
        if (textColor != null && textColor.length() != 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!z3) {
            try {
                this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColor);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.rec2.sea107", "secomi", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("invalid text color: ");
                sb.append(textColor);
                C1181120gjT.LIZJ("SearchDoubleLineView", StringBuilderCache.release(sb), e);
            }
        }
        String subTextColor = commonInfo.getSubTextColor();
        if (subTextColor != null && subTextColor.length() != 0) {
            try {
                this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(subTextColor);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.com5.hol.opt.rec2.sea107", "secomi", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("invalid text color: ");
                sb2.append(subTextColor);
                C1181120gjT.LIZJ("SearchDoubleLineView", StringBuilderCache.release(sb2), e2);
            }
        }
        DmtTextView dmtTextView = this.a;
        if (dmtTextView != null) {
            dmtTextView.setTextColor(this.d);
        }
        DmtTextView dmtTextView2 = this.b;
        if (dmtTextView2 != null) {
            dmtTextView2.setTextColor(this.e);
        }
        if (z) {
            View view2 = this.c;
            if (view2 != null) {
                view2.setVisibility(0);
            }
        } else {
            View view3 = this.c;
            if (view3 != null) {
                view3.setVisibility(8);
            }
        }
        if (z2) {
            DmtTextView dmtTextView3 = this.a;
            if (dmtTextView3 != null) {
                dmtTextView3.setVisibility(0);
            }
            DmtTextView dmtTextView4 = this.b;
            if (dmtTextView4 != null) {
                dmtTextView4.setVisibility(8);
            }
            DmtTextView dmtTextView5 = this.a;
            if (dmtTextView5 != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(commonInfo.getText());
                sb3.append(':');
                sb3.append(commonInfo.getSubText());
                dmtTextView5.setText(StringBuilderCache.release(sb3));
                return;
            }
            return;
        }
        DmtTextView dmtTextView6 = this.a;
        if (dmtTextView6 != null) {
            dmtTextView6.setVisibility(0);
        }
        DmtTextView dmtTextView7 = this.b;
        if (dmtTextView7 != null) {
            dmtTextView7.setVisibility(0);
        }
        DmtTextView dmtTextView8 = this.a;
        if (dmtTextView8 != null) {
            dmtTextView8.setText(commonInfo.getText());
        }
        DmtTextView dmtTextView9 = this.b;
        if (dmtTextView9 == null) {
            return;
        }
        dmtTextView9.setText(commonInfo.getSubText());
    }
}
