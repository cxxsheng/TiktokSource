package com.bytedance.android.livesdk.castscreen.utils;

import X.C07GC;
import X.C07GL;
import X.C1621630sBy;
import X.C1866107Cm;
import X.C1873007Fd;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LivePadAndPcPlayUtil {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LJFF() {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.06a2
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    @JvmStatic
    public static final boolean LJII() {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.06a3
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    @JvmStatic
    public static final boolean LJI(DataCenter dataCenter) {
        Boolean boolValueOf;
        if (dataCenter != null) {
            C07GC.B2.getClass();
            C1873007Fd c1873007FdRh0 = C07GL.LIZ(dataCenter).Rh0("room_auth_pad_play");
            if (c1873007FdRh0 != null) {
                boolValueOf = Boolean.valueOf(c1873007FdRh0.LIZ());
            } else {
                boolValueOf = null;
            }
            return Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJIIIIZZ(DataCenter dataCenter) {
        Boolean boolValueOf;
        if (dataCenter != null) {
            C07GC.B2.getClass();
            C1873007Fd c1873007FdRh0 = C07GL.LIZ(dataCenter).Rh0("room_auth_pc_play");
            if (c1873007FdRh0 != null) {
                boolValueOf = Boolean.valueOf(c1873007FdRh0.LIZ());
            } else {
                boolValueOf = null;
            }
            return Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
        }
        return false;
    }

    @JvmStatic
    public static final void LIZJ(TextView textView, final boolean z) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("电脑打开");
        C1866107Cm.LIZ(spannableStringBuilder, "douyin.com", new UnderlineSpan() { // from class: com.bytedance.android.livesdk.castscreen.utils.LivePadAndPcPlayUtil$adaptPcSubtitle$1$1
            @Override // android.text.style.UnderlineSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                int i;
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                if (z) {
                    i = R.color.__res_0x7f061d63;
                } else {
                    i = R.color.__res_0x7f061d61;
                }
                ds.setColor(C1621630sBy.LJ(i));
                ds.setUnderlineText(true);
            }
        });
        textView.setText(spannableStringBuilder.append((CharSequence) "或抖音桌面端，登录相同账号"));
    }

    @JvmStatic
    public static final void LJ(TextView textView, boolean z) {
        int i;
        if (z) {
            i = R.color.__res_0x7f061d51;
        } else {
            i = R.color.white;
        }
        int iLJ = C1621630sBy.LJ(i);
        if (textView != null) {
            textView.setTextColor(iLJ);
        }
    }

    @JvmStatic
    public static final void LIZLLL(boolean z, ImageView imageView) {
        int i;
        Drawable drawableMutate;
        if (imageView != null) {
            if (z) {
                i = R.color.__res_0x7f061d51;
            } else {
                i = R.color.white;
            }
            int iLJ = C1621630sBy.LJ(i);
            Drawable background = imageView.getBackground();
            if (background != null && (drawableMutate = background.mutate()) != null) {
                drawableMutate.setColorFilter(iLJ, PorterDuff.Mode.SRC_ATOP);
            }
        }
    }

    @JvmStatic
    public static final void LIZ(View view, boolean z) {
        int i;
        int i2;
        int i3;
        if (view != null) {
            if (z) {
                i = R.color.white;
            } else {
                i = R.color.__res_0x7f061d57;
            }
            view.setBackgroundColor(C1621630sBy.LJ(i));
            LIZLLL(z, (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mhn));
            LJ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1j__res_0x7f0ab35b), z);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1ku_res_0x7f0ab373);
            if (z) {
                i2 = R.color.__res_0x7f061d63;
            } else {
                i2 = R.color.__res_0x7f061d61;
            }
            int iLJ = C1621630sBy.LJ(i2);
            if (textView != null) {
                textView.setTextColor(iLJ);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mhj);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                if (z) {
                    i3 = R.drawable.__res_0x7f086ab5;
                } else {
                    i3 = R.drawable.__res_0x7f086ab4;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(C1621630sBy.LJIIJJI(i3));
            }
        }
    }

    @JvmStatic
    public static final void LIZIZ(View view, boolean z) {
        int i;
        int i2;
        int i3;
        if (view != null) {
            if (z) {
                i = R.color.white;
            } else {
                i = R.color.__res_0x7f061d57;
            }
            view.setBackgroundColor(C1621630sBy.LJ(i));
            LIZLLL(z, (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mhr));
            LJ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1j__res_0x7f0ab35d), z);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1kv_res_0x7f0ab374);
            if (z) {
                i2 = R.color.__res_0x7f061d63;
            } else {
                i2 = R.color.__res_0x7f061d61;
            }
            int iLJ = C1621630sBy.LJ(i2);
            if (textView != null) {
                textView.setTextColor(iLJ);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mho);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                if (z) {
                    i3 = R.drawable.__res_0x7f086ab5;
                } else {
                    i3 = R.drawable.__res_0x7f086ab4;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(C1621630sBy.LJIIJJI(i3));
            }
        }
    }
}
