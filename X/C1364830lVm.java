package X;

import android.content.Context;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.setting.SkinResourceManager;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lVm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1364830lVm extends FrameLayout {
    public final View a;
    public final View b;
    public final DmtTextView c;
    public DuxBadgeView d;
    public DmtTextView e;
    public final DuxImageView f;
    public int g;
    public boolean h;
    public final ConstraintLayout i;
    public int j;
    public boolean k;

    public final int getBubbleType() {
        return this.j;
    }

    public final int getUnreadCount() {
        return this.g;
    }

    public final void LIZIZ() {
        DmtTextView dmtTextView = this.c;
        if (dmtTextView != null) {
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary));
        }
        DmtTextView dmtTextView2 = this.c;
        if (dmtTextView2 != null) {
            dmtTextView2.setTypeface(Typeface.defaultFromStyle(1));
        }
    }

    public final void LIZJ() {
        DmtTextView dmtTextView = this.c;
        if (dmtTextView != null) {
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060198));
        }
        DmtTextView dmtTextView2 = this.c;
        if (dmtTextView2 != null) {
            dmtTextView2.setTypeface(Typeface.defaultFromStyle(0));
        }
    }

    public final void LIZ() {
        DuxImageView duxImageView;
        DuxImageView duxImageView2;
        int i = this.j;
        int i2 = 99;
        if (i != 1) {
            if (i != 2 && i != 3) {
                return;
            }
            DmtTextView dmtTextView = this.e;
            if (dmtTextView != null) {
                if (this.g <= 0 || ((duxImageView2 = this.f) != null && duxImageView2.getVisibility() == 0)) {
                    dmtTextView.setVisibility(8);
                } else {
                    dmtTextView.setVisibility(0);
                    int i3 = this.g;
                    if (i3 <= 99) {
                        i2 = i3;
                    }
                    dmtTextView.setText(String.valueOf(i2));
                }
            }
            DuxBadgeView duxBadgeView = this.d;
            if (duxBadgeView == null) {
                return;
            }
            duxBadgeView.setVisibility(8);
            return;
        }
        DuxBadgeView duxBadgeView2 = this.d;
        if (duxBadgeView2 != null) {
            if (this.g <= 0 || ((duxImageView = this.f) != null && duxImageView.getVisibility() == 0)) {
                duxBadgeView2.setVisibility(8);
            } else {
                duxBadgeView2.setVisibility(0);
                int i4 = this.g;
                if (i4 <= 99) {
                    i2 = i4;
                }
                duxBadgeView2.setCount(i2);
            }
        }
        DmtTextView dmtTextView2 = this.e;
        if (dmtTextView2 == null) {
            return;
        }
        dmtTextView2.setVisibility(8);
    }

    public final void setBubbleType(int i) {
        this.j = i;
    }

    public final void setSelectTab(boolean z) {
        this.h = z;
    }

    public final void setUnreadCount(int i) {
        this.g = i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.v.diy.InteractiveCompositePageTab", "com_ss_android_ugc_aweme_socialnotice_view_diyview_InteractiveCompositePageTab_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setUnreadCountBubbleType(int i) {
        this.j = i;
        DuxBadgeView duxBadgeView = null;
        DmtTextView dmtTextView = null;
        DmtTextView dmtTextView2 = null;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    View view = this.a;
                    if (view != null) {
                        dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zv5);
                    }
                    this.e = dmtTextView;
                    if (dmtTextView != null) {
                        AhaUtil.Companion.getClass();
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        dmtTextView.setTextColor(C829940WaL.LIZ(context, R.color.__res_0x7f060198));
                        return;
                    }
                    return;
                }
                return;
            }
            View view2 = this.a;
            if (view2 != null) {
                dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.zv5);
            }
            this.e = dmtTextView2;
            if (dmtTextView2 == null) {
                return;
            }
            AhaUtil.Companion.getClass();
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            dmtTextView2.setTextColor(C829940WaL.LIZ(context2, R.color.__res_0x7f060156));
            return;
        }
        View view3 = this.a;
        if (view3 != null) {
            duxBadgeView = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.zt2);
        }
        this.d = duxBadgeView;
        if (duxBadgeView == null) {
            return;
        }
        AhaUtil.Companion.getClass();
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        duxBadgeView.setTextColor(C829940WaL.LIZ(context3, R.color.ConstTextInverse));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1364830lVm(Context context, boolean z, String text) {
        DmtTextView dmtTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DuxImageView duxImageView;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        this.j = 1;
        View viewInflate = FrameLayout.inflate(context, R.layout.__res_0x7f0d054e, this);
        this.a = viewInflate;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-2, -1));
        setClipChildren(false);
        if (viewInflate != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zv3);
        } else {
            dmtTextView = null;
        }
        this.c = dmtTextView;
        if (viewInflate != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.sc__res_0x7f0a7975)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(SkinResourceManager.INSTANCE.getDotBackground(context, R.drawable.__res_0x7f080913));
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewInflate != null) {
            duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zta);
        } else {
            duxImageView = null;
        }
        this.f = duxImageView;
        ConstraintLayout constraintLayout = viewInflate != null ? (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ld7) : null;
        this.i = constraintLayout;
        setUnreadCountBubbleType(1);
        DuxBadgeView duxBadgeView = this.d;
        if (duxBadgeView != null) {
            duxBadgeView.LJJ(12.0f, 16);
        }
        if (constraintLayout != null) {
            IndicatorExternalsKt.LIZ(constraintLayout, UnitUtils.dp2px((text.length() * 17) + 40));
        }
        this.g = 0;
        this.h = z;
        if (dmtTextView != null) {
            dmtTextView.setText(text);
        }
        if (this.h) {
            LIZIZ();
        } else {
            LIZJ();
        }
    }
}
