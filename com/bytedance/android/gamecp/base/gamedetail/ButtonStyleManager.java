package com.bytedance.android.gamecp.base.gamedetail;

import X.C19639211lr;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class ButtonStyleManager {
    public static final ButtonStyleManager INSTANCE = new ButtonStyleManager();

    public final CommonButtonUIStyle getButtonUIStyle(ConvertButtonViewStyle viewStyle) {
        Intrinsics.checkNotNullParameter(viewStyle, "viewStyle");
        final float f = 4.0f;
        final float f2 = 8.0f;
        switch (C19639211lr.LIZ[viewStyle.ordinal()]) {
            case 1:
                return new CommonButtonUIStyle(f2) { // from class: X.120o
                    public final float LIZ;

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getStrokeColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return null;
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Float getStrokeWidthDp(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return null;
                    }

                    {
                        this.LIZ = f2;
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getBackgroundColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#fffe2c55"));
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Drawable getBackgroundDrawable(Context context) {
                        int i;
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (4.0f == this.LIZ) {
                            i = R.drawable.__res_0x7f0858d5;
                        } else {
                            i = R.drawable.__res_0x7f0858d6;
                        }
                        return C197275120g.LIZIZ(i);
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getButtonTextColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(C197275120g.LIZ(R.color.__res_0x7f060d1d));
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getProcessViewColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(C197275120g.LIZ(R.color.__res_0x7f060d1d));
                    }
                };
            case 2:
                return new CommonButtonUIStyle(f) { // from class: X.120o
                    public final float LIZ;

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getStrokeColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return null;
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Float getStrokeWidthDp(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return null;
                    }

                    {
                        this.LIZ = f;
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getBackgroundColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#fffe2c55"));
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Drawable getBackgroundDrawable(Context context) {
                        int i;
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (4.0f == this.LIZ) {
                            i = R.drawable.__res_0x7f0858d5;
                        } else {
                            i = R.drawable.__res_0x7f0858d6;
                        }
                        return C197275120g.LIZIZ(i);
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getButtonTextColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(C197275120g.LIZ(R.color.__res_0x7f060d1d));
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getProcessViewColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(C197275120g.LIZ(R.color.__res_0x7f060d1d));
                    }
                };
            case 3:
                return new CommonButtonUIStyle() { // from class: X.120s
                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getStrokeColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return null;
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Float getStrokeWidthDp(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return null;
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getBackgroundColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffffff"));
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Drawable getBackgroundDrawable(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return C197275120g.LIZIZ(R.drawable.__res_0x7f0858dc);
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getButtonTextColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(C197275120g.LIZ(R.color.__res_0x7f060d0c));
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getProcessViewColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(C197275120g.LIZ(R.color.__res_0x7f060d0c));
                    }
                };
            case 4:
                return new CommonButtonUIStyle() { // from class: X.120j
                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getStrokeColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return null;
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Float getStrokeWidthDp(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return null;
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getBackgroundColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFEEF1"));
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Drawable getBackgroundDrawable(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return C197275120g.LIZIZ(R.drawable.__res_0x7f0858c3);
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getButtonTextColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(C197275120g.LIZ(R.color.__res_0x7f060ce7));
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getProcessViewColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(C197275120g.LIZ(R.color.__res_0x7f060ce7));
                    }
                };
            case 5:
                return new CommonButtonUIStyle(f2) { // from class: X.120n
                    public final float LIZ;

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getStrokeColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return null;
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Float getStrokeWidthDp(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return null;
                    }

                    {
                        this.LIZ = f2;
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getBackgroundColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26ffffff"));
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Drawable getBackgroundDrawable(Context context) {
                        int i;
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (this.LIZ == 4.0f) {
                            i = R.drawable.__res_0x7f0858c7;
                        } else {
                            i = R.drawable.__res_0x7f0858c8;
                        }
                        return C197275120g.LIZIZ(i);
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getButtonTextColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(C197275120g.LIZ(R.color.__res_0x7f060d1d));
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getProcessViewColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(C197275120g.LIZ(R.color.__res_0x7f060c6f));
                    }
                };
            case 6:
                return new CommonButtonUIStyle(f) { // from class: X.120n
                    public final float LIZ;

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getStrokeColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return null;
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Float getStrokeWidthDp(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return null;
                    }

                    {
                        this.LIZ = f;
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getBackgroundColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26ffffff"));
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Drawable getBackgroundDrawable(Context context) {
                        int i;
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (this.LIZ == 4.0f) {
                            i = R.drawable.__res_0x7f0858c7;
                        } else {
                            i = R.drawable.__res_0x7f0858c8;
                        }
                        return C197275120g.LIZIZ(i);
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getButtonTextColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(C197275120g.LIZ(R.color.__res_0x7f060d1d));
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getProcessViewColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(C197275120g.LIZ(R.color.__res_0x7f060c6f));
                    }
                };
            case 7:
                return new CommonButtonUIStyle(f2) { // from class: X.120m
                    public final float LIZ;

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getBackgroundColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return null;
                    }

                    {
                        this.LIZ = f2;
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getStrokeColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33ffffff"));
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Float getStrokeWidthDp(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Float.valueOf(0.5f);
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Drawable getBackgroundDrawable(Context context) {
                        int i;
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (this.LIZ == 4.0f) {
                            i = R.drawable.__res_0x7f0858ee;
                        } else {
                            i = R.drawable.__res_0x7f0858ef;
                        }
                        return C197275120g.LIZIZ(i);
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getButtonTextColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(C197275120g.LIZ(R.color.__res_0x7f060c6f));
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getProcessViewColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(C197275120g.LIZ(R.color.__res_0x7f060c6f));
                    }
                };
            case 8:
                return new CommonButtonUIStyle(f) { // from class: X.120m
                    public final float LIZ;

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getBackgroundColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return null;
                    }

                    {
                        this.LIZ = f;
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getStrokeColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33ffffff"));
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Float getStrokeWidthDp(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Float.valueOf(0.5f);
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Drawable getBackgroundDrawable(Context context) {
                        int i;
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (this.LIZ == 4.0f) {
                            i = R.drawable.__res_0x7f0858ee;
                        } else {
                            i = R.drawable.__res_0x7f0858ef;
                        }
                        return C197275120g.LIZIZ(i);
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getButtonTextColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(C197275120g.LIZ(R.color.__res_0x7f060c6f));
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getProcessViewColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(C197275120g.LIZ(R.color.__res_0x7f060c6f));
                    }
                };
            case 9:
                return new CommonButtonUIStyle() { // from class: X.120r
                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getStrokeColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return null;
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Float getStrokeWidthDp(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return null;
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getBackgroundColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0D161823"));
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Drawable getBackgroundDrawable(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return C197275120g.LIZIZ(R.drawable.__res_0x7f0858bf);
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getButtonTextColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(C197275120g.LIZ(R.color.__res_0x7f060d0c));
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getProcessViewColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(C197275120g.LIZ(R.color.__res_0x7f060d0c));
                    }
                };
            case 10:
                return new CommonButtonUIStyle() { // from class: X.120q
                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getStrokeColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return null;
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Float getStrokeWidthDp(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return null;
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getBackgroundColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0D161823"));
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Drawable getBackgroundDrawable(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return C197275120g.LIZIZ(R.drawable.__res_0x7f0858be);
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getButtonTextColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(C197275120g.LIZ(R.color.__res_0x7f060cd1));
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getProcessViewColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(C197275120g.LIZ(R.color.__res_0x7f060d0c));
                    }
                };
            case 11:
                return new CommonButtonUIStyle() { // from class: X.120l
                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getBackgroundColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return null;
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Drawable getBackgroundDrawable(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return C197275120g.LIZIZ(R.drawable.__res_0x7f0858ed);
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getStrokeColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33161823"));
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Float getStrokeWidthDp(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Float.valueOf(0.5f);
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getButtonTextColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(C197275120g.LIZ(R.color.__res_0x7f060cd1));
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getProcessViewColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(C197275120g.LIZ(R.color.__res_0x7f060cd1));
                    }
                };
            case 12:
                return new CommonButtonUIStyle() { // from class: X.120p
                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getStrokeColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return null;
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Float getStrokeWidthDp(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return null;
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getBackgroundColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26ffffff"));
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Drawable getBackgroundDrawable(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return C197275120g.LIZIZ(R.drawable.__res_0x7f0858c7);
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getButtonTextColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(C197275120g.LIZ(R.color.__res_0x7f060c6f));
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getProcessViewColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(C197275120g.LIZ(R.color.__res_0x7f060c6f));
                    }
                };
            case 13:
                return new CommonButtonUIStyle() { // from class: X.120k
                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getBackgroundColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return null;
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Drawable getBackgroundDrawable(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return C197275120g.LIZIZ(R.drawable.__res_0x7f0858ec);
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getStrokeColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33161823"));
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Float getStrokeWidthDp(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Float.valueOf(0.5f);
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getButtonTextColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(C197275120g.LIZ(R.color.__res_0x7f060cd1));
                    }

                    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonUIStyle
                    public final Integer getProcessViewColor(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return Integer.valueOf(C197275120g.LIZ(R.color.__res_0x7f060cd1));
                    }
                };
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
