package com.bytedance.android.livesdk.interactivity.medialink.ui.layout;

import X.C0XNL;
import X.C1621630sBy;
import X.C17J6;
import X.C17JD;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.interactivity.medialink.ui.window.UILayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class MediaMultiAnchorGuestInfoLayout extends FrameLayout {
    public final HSImageView a;
    public final HSImageView b;
    public final TextView c;
    public final ImageView d;
    public final LinearLayout e;
    public final C17J6 f;
    public boolean g;
    public int h;
    public UILayout i;
    public boolean j;
    public final FrameLayout k;

    public final C17J6 getComponent() {
        return this.f;
    }

    public final void LIZIZ() {
        setNickNameMaxEms(5);
    }

    public final String getNickName() {
        CharSequence text = this.c.getText();
        if (text == null) {
            text = "";
        }
        return text.toString();
    }

    private final int getOtherElementWidth() {
        int i = 0;
        if (this.d.getVisibility() == 0) {
            i = 14;
        }
        return C1621630sBy.LIZJ(i + 13.0f);
    }

    public final void LIZJ() {
        this.c.setTextSize(1, 14.0f);
        UIUtils.updateLayout(this.a, UtilityKotlinExtentionsKt.LJIIJ(28), UtilityKotlinExtentionsKt.LJIIJ(28));
        UIUtils.updateLayout(this.b, UtilityKotlinExtentionsKt.LJIIJ(28), UtilityKotlinExtentionsKt.LJIIJ(28));
        UIUtils.updateLayout(this.d, UtilityKotlinExtentionsKt.LJIIJ(28), UtilityKotlinExtentionsKt.LJIIJ(28));
    }

    public final void LIZ() {
        int i;
        boolean z;
        boolean z2;
        int i2;
        if (this.g) {
            LIZJ();
        } else if (this.h <= 2) {
            this.c.setTextSize(1, 12.0f);
            UIUtils.updateLayout(this.a, UtilityKotlinExtentionsKt.LJIIJ(18), UtilityKotlinExtentionsKt.LJIIJ(18));
            UIUtils.updateLayout(this.b, UtilityKotlinExtentionsKt.LJIIJ(18), UtilityKotlinExtentionsKt.LJIIJ(18));
            UIUtils.updateLayout(this.d, UtilityKotlinExtentionsKt.LJIIJ(18), UtilityKotlinExtentionsKt.LJIIJ(18));
        } else {
            this.c.setTextSize(1, 12.0f);
            if (this.i == UILayout.Enlarge) {
                i = 20;
            } else {
                i = 14;
            }
            UIUtils.updateLayout(this.a, UtilityKotlinExtentionsKt.LJIIJ(i), UtilityKotlinExtentionsKt.LJIIJ(i));
            UIUtils.updateLayout(this.b, UtilityKotlinExtentionsKt.LJIIJ(i), UtilityKotlinExtentionsKt.LJIIJ(i));
            UIUtils.updateLayout(this.d, UtilityKotlinExtentionsKt.LJIIJ(14), UtilityKotlinExtentionsKt.LJIIJ(14));
        }
        if (!this.g && this.h > 2) {
            z = false;
        } else {
            z = true;
        }
        UtilityKotlinExtentionsKt.LJJIFFI(this.a, z);
        if (this.j && (this.g || this.i == UILayout.Enlarge)) {
            z2 = true;
        } else {
            z2 = false;
        }
        UtilityKotlinExtentionsKt.LJJIFFI(this.b, z2);
        if (z2) {
            HSImageView hSImageView = this.b;
            int i3 = C17JD.LIZ[this.i.ordinal()];
            if (i3 != 1) {
                if (i3 == 2) {
                    i2 = R.drawable.__res_0x7f086f5f;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                i2 = R.drawable.__res_0x7f086ff3;
            }
            hSImageView.setActualImageResource(i2);
        }
        if (this.g) {
            UIUtils.updateLayoutMargin(this.k, -3, -3, UtilityKotlinExtentionsKt.LJIIJ(4), -3);
            int iLIZJ = C1621630sBy.LIZJ(2.0f);
            this.e.setPadding(iLIZJ, iLIZJ, iLIZJ, iLIZJ);
            this.e.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08636c));
            return;
        }
        int i4 = C17JD.LIZ[this.i.ordinal()];
        if (i4 != 1) {
            if (i4 == 2) {
                if (this.j) {
                    UIUtils.updateLayoutMargin(this.k, 0, 0, 0, 0);
                    UIUtils.updateLayoutMargin(this.c, 0, 0, UtilityKotlinExtentionsKt.LJIIJ(4), 0);
                } else {
                    UIUtils.updateLayoutMargin(this.k, 0, 0, 0, 0);
                    UIUtils.updateLayoutMargin(this.c, UtilityKotlinExtentionsKt.LJIIJ(4), 0, UtilityKotlinExtentionsKt.LJIIJ(4), 0);
                }
                this.e.setPadding(0, 0, 0, 0);
                this.e.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08636a));
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        UIUtils.updateLayoutMargin(this.k, 0, 0, UtilityKotlinExtentionsKt.LJIIJ(4), 0);
        UIUtils.updateLayoutMargin(this.c, 0, 0, UtilityKotlinExtentionsKt.LJIIJ(3), 0);
        int iLIZJ2 = C1621630sBy.LIZJ(2.0f);
        this.e.setPadding(iLIZJ2, iLIZJ2, iLIZJ2, iLIZJ2);
        this.e.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08636b));
    }

    private final void setNickNameMaxEms(int i) {
        if (this.c.getMaxEms() != i) {
            this.c.setMaxEms(i);
        }
    }

    public final void setIsPad(boolean z) {
        if (this.g == z) {
            return;
        }
        this.g = z;
        LIZJ();
        LIZ();
    }

    public final void setUILayout(UILayout uiLayout) {
        Intrinsics.checkNotNullParameter(uiLayout, "uiLayout");
        if (this.i == uiLayout) {
            return;
        }
        this.i = uiLayout;
        LIZ();
    }

    public final void setWindowCount(int i) {
        if (this.h == i) {
            return;
        }
        this.h = i;
        LIZ();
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.med2.ui.lay.MediaMultiAnchorGuestInfoLayout", "com_bytedance_android_livesdk_interactivity_medialink_ui_layout_MediaMultiAnchorGuestInfoLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaMultiAnchorGuestInfoLayout(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C17J6 c17j6 = new C17J6(this, false, false, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR);
        c17j6.LJIIIZ(true);
        this.f = c17j6;
        this.i = UILayout.Normal;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3f51, null, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kjk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.sxu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kbc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.k = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ob2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.m24);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pi8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.e = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
    }
}
