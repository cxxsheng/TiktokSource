package X;

import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.exp.PaymentUnPaid2BuyOptExperiment;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.096y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23613096y {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:21:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJFF(com.ss.android.ugc.aweme.feed.model.Aweme r4) {
        /*
            r3 = 0
            if (r4 != 0) goto L4
            return r3
        L4:
            java.lang.String r2 = X.C1695730u7U.LJIIZILJ(r4)
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto L12
            java.lang.String r2 = r4.getSeriesId()
        L12:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L36
            X.0u4p r1 = X.C1694080u4p.LIZIZ
            boolean r0 = r1.LJ(r4)
            if (r0 != 0) goto L3e
            boolean r0 = r1.LIZJ(r2)
            if (r0 != 0) goto L3e
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r4.lvideoBrief
            if (r0 == 0) goto L40
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r0.albumInfo
            if (r0 == 0) goto L40
            java.lang.String r0 = r0.albumId
        L30:
            boolean r0 = r1.LIZJ(r0)
            if (r0 != 0) goto L3e
        L36:
            X.0uAl r0 = X.C1697760uAl.LIZIZ
            boolean r0 = r0.LIZIZ(r4)
            if (r0 != 0) goto L3f
        L3e:
            r3 = 1
        L3f:
            return r3
        L40:
            r0 = 0
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C23613096y.LJFF(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    public static void LIZLLL(DuxTextView duxTextView, EpisodeInfoStructNew episodeInfoStructNew) {
        int i;
        if (episodeInfoStructNew != null) {
            i = episodeInfoStructNew.cornerMarkV2;
        } else {
            i = -1;
        }
        LIZJ(i, duxTextView, false);
    }

    public static void LJ(int i, DuxTextView duxTextView) {
        int i2;
        if (i < 0) {
            if (duxTextView != null) {
                ViewExtensionsKt.makeGone(duxTextView);
                return;
            }
            return;
        }
        int i3 = R.drawable.__res_0x7f084412;
        int i4 = R.color.ConstTextInverse;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        i3 = R.drawable.__res_0x7f084414;
                        if (i != 5) {
                            if (i != 8) {
                                if (i != 9) {
                                    if (duxTextView != null) {
                                        ViewExtensionsKt.makeGone(duxTextView);
                                        return;
                                    }
                                    return;
                                } else {
                                    i2 = R.string.__res_0x7f115617;
                                    i3 = R.drawable.__res_0x7f084416;
                                    i4 = R.color.TextReverse;
                                }
                            } else {
                                i2 = R.string.__res_0x7f115615;
                            }
                        } else {
                            i2 = R.string.__res_0x7f11561b;
                        }
                    } else {
                        i2 = R.string.__res_0x7f11561a;
                        i3 = R.drawable.__res_0x7f084415;
                    }
                } else if (PaymentUnPaid2BuyOptExperiment.LIZ()) {
                    if (duxTextView != null) {
                        ViewExtensionsKt.makeGone(duxTextView);
                        return;
                    }
                    return;
                } else {
                    i2 = R.string.__res_0x7f11561c;
                    i3 = R.drawable.__res_0x7f084413;
                    i4 = R.color.__res_0x7f061251;
                }
            } else {
                i2 = R.string.__res_0x7f115616;
            }
        } else {
            i2 = R.string.__res_0x7f11561d;
        }
        if (duxTextView != null) {
            duxTextView.setBackground(ContextCompat.getDrawable(duxTextView.getContext(), i3));
            duxTextView.setText(duxTextView.getContext().getString(i2));
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), i4));
            ViewExtensionsKt.LJIIIIZZ(duxTextView);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0095  */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(int r5, com.bytedance.dux.text.DuxTextView r6, boolean r7) {
        /*
            if (r5 >= 0) goto L8
            if (r6 == 0) goto L7
            com.bytedance.dux.tools.ViewExtensionsKt.makeGone(r6)
        L7:
            return
        L8:
            r4 = 2131248125(0x7f0843fd, float:1.8112802E38)
            r2 = 2131248122(0x7f0843fa, float:1.8112796E38)
            r3 = 2131099796(0x7f060094, float:1.7811955E38)
            switch(r5) {
                case 1: goto L1a;
                case 2: goto L1e;
                case 3: goto L22;
                case 4: goto L38;
                case 5: goto L57;
                case 6: goto L14;
                case 7: goto L68;
                case 8: goto L64;
                case 9: goto L88;
                default: goto L14;
            }
        L14:
            if (r6 == 0) goto L19
            com.bytedance.dux.tools.ViewExtensionsKt.makeGone(r6)
        L19:
            return
        L1a:
            r1 = 2131842589(0x7f11561d, float:1.9318519E38)
            goto L93
        L1e:
            r1 = 2131842582(0x7f115616, float:1.9318504E38)
            goto L93
        L22:
            boolean r0 = com.ss.android.ugc.aweme.exp.PaymentUnPaid2BuyOptExperiment.LIZ()
            if (r0 == 0) goto L2e
            if (r6 == 0) goto L2d
            com.bytedance.dux.tools.ViewExtensionsKt.makeGone(r6)
        L2d:
            return
        L2e:
            r1 = 2131842588(0x7f11561c, float:1.9318516E38)
            r2 = 2131248123(0x7f0843fb, float:1.8112798E38)
            r3 = 2131104337(0x7f061251, float:1.7821166E38)
            goto L93
        L38:
            com.ss.aweme.paas.CallScope r2 = new com.ss.aweme.paas.CallScope
            r2.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r2.getHasMatched()
            if (r0 != 0) goto L55
            com.ss.aweme.paas.CallResult r1 = r2.getCallResult()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r1.value = r0
        L4e:
            r2.getCallResult()
            r1 = 2131842586(0x7f11561a, float:1.9318512E38)
            goto L84
        L55:
            r4 = 0
            goto L4e
        L57:
            boolean r0 = com.ss.android.ugc.aweme.exp.PaymentUnPaid2BuyOptExperiment.LIZ()
            if (r0 != 0) goto L64
            r1 = 2131842587(0x7f11561b, float:1.9318514E38)
        L60:
            r2 = 2131248124(0x7f0843fc, float:1.81128E38)
            goto L93
        L64:
            r1 = 2131842581(0x7f115615, float:1.9318502E38)
            goto L60
        L68:
            com.ss.aweme.paas.CallScope r2 = new com.ss.aweme.paas.CallScope
            r2.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r2.getHasMatched()
            if (r0 != 0) goto L86
            com.ss.aweme.paas.CallResult r1 = r2.getCallResult()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r1.value = r0
        L7e:
            r2.getCallResult()
            r1 = 2131842585(0x7f115619, float:1.931851E38)
        L84:
            r2 = r4
            goto L93
        L86:
            r4 = 0
            goto L7e
        L88:
            if (r7 == 0) goto Lba
            r1 = 2131842584(0x7f115618, float:1.9318508E38)
        L8d:
            r2 = 2131248127(0x7f0843ff, float:1.8112806E38)
            r3 = 2131100047(0x7f06018f, float:1.7812464E38)
        L93:
            if (r6 == 0) goto L19
            android.content.Context r0 = r6.getContext()
            android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r0, r2)
            r6.setBackground(r0)
            android.content.Context r0 = r6.getContext()
            java.lang.String r0 = r0.getString(r1)
            r6.setText(r0)
            android.content.Context r0 = r6.getContext()
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r0, r3)
            r6.setTextColor(r0)
            com.bytedance.dux.tools.ViewExtensionsKt.LJIIIIZZ(r6)
            return
        Lba:
            r1 = 2131842583(0x7f115617, float:1.9318506E38)
            goto L8d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C23613096y.LIZJ(int, com.bytedance.dux.text.DuxTextView, boolean):void");
    }

    public static void LIZ(TextView textView, Integer num, float f, boolean z) {
        int i;
        if (num == null) {
            if (textView != null) {
                ViewExtensionsKt.makeGone(textView);
                return;
            }
            return;
        }
        if (textView == null) {
            return;
        }
        int iIntValue = num.intValue();
        int i2 = R.color.ConstTextInverse;
        int i3 = R.color.__res_0x7f060156;
        if (iIntValue == 1) {
            i = R.string.__res_0x7f115619;
        } else if (num.intValue() == 3) {
            if (z) {
                i = R.string.__res_0x7f115614;
                i3 = R.color.__res_0x7f06124e;
            } else {
                i = R.string.__res_0x7f11561c;
                i3 = R.color.__res_0x7f061250;
                i2 = R.color.__res_0x7f061251;
            }
        } else if (num.intValue() == 4) {
            i = R.string.__res_0x7f11561a;
        } else if (num.intValue() == 5) {
            i = R.string.__res_0x7f115616;
            i3 = R.color.__res_0x7f06125a;
        } else if (num.intValue() == 6) {
            i = R.string.__res_0x7f11561b;
            i3 = R.color.__res_0x7f06124e;
        } else if (num.intValue() == 7) {
            i = R.string.__res_0x7f115618;
            i3 = R.color.__res_0x7f06124c;
            i2 = R.color.TextReverse;
        } else {
            ViewExtensionsKt.makeGone(textView);
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(f);
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), i3));
        textView.setBackground(gradientDrawable);
        textView.setText(textView.getContext().getString(i));
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), i2));
        ViewExtensionsKt.LJIIIIZZ(textView);
    }

    public static void LIZIZ(TextView textView, AlbumInfoStruct albumInfoStruct, float f, boolean z, int i) {
        Integer numValueOf;
        if ((i & 4) != 0) {
            f = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        if ((i & 8) != 0) {
            z = false;
        }
        if (albumInfoStruct != null) {
            numValueOf = Integer.valueOf(albumInfoStruct.labelV2);
        } else {
            numValueOf = null;
        }
        LIZ(textView, numValueOf, f, z);
    }
}
