package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.OneShotPreDrawListener;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ProfileLargeFontRefineExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.profile.PostLayoutType;
import com.ss.android.ugc.aweme.profile.util.PostTabHolderHelper;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.1DXJ, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DXJ extends AbstractC19264310Ic {
    public View LJII;
    public TextView LJIIIIZZ;
    public Drawable LJIIIZ;
    public Drawable LJIIJ;
    public Drawable LJIIJJI;
    public Drawable LJIIL;
    public Drawable LJIILIIL;
    public int LJIILJJIL;
    public String LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;

    @Override // X.AbstractC1040350d4Q
    public final void LJIJJLI() {
        C19264210Ib c19264210Ib = (C19264210Ib) this.LIZLLL;
        if (c19264210Ib != null) {
            LJIILL(c19264210Ib);
        }
    }

    public final boolean LJJII() {
        C1DXT c1dxtLIZ = C1DXD.LIZ(this);
        if (c1dxtLIZ != null && c1dxtLIZ.LJIIIZ) {
            C1DXT c1dxtLIZ2 = C1DXD.LIZ(this);
            if ((c1dxtLIZ2 != null && c1dxtLIZ2.LJIIIIZZ == 0) || this.LJIIZILJ) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJJ() {
        Boolean boolValueOf;
        C1DXT c1dxtLIZ = C1DXD.LIZ(this);
        if (c1dxtLIZ != null) {
            boolValueOf = Boolean.valueOf(c1dxtLIZ.LJJIFFI());
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            TextView textView = this.LJIIIIZZ;
            if (textView != null) {
                textView.setTextSize(1, 12.0f);
            }
            ProfileLargeFontModeUtil profileLargeFontModeUtil = ProfileLargeFontModeUtil.LIZ;
            TextView textView2 = this.LJIIIIZZ;
            profileLargeFontModeUtil.getClass();
            if (textView2 != null && ProfileLargeFontModeUtil.LJIJI() > 1.0f) {
                textView2.setTextSize(1, 14.0f);
                ViewGroup.LayoutParams layoutParams = textView2.getLayoutParams();
                layoutParams.width = -2;
                layoutParams.height = -2;
            }
            TextView textView3 = this.LJIIIIZZ;
            if (textView3 != null) {
                textView3.setCompoundDrawablePadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
    }

    public final CharSequence LJJI(long j) {
        final String strLIZ = C1HGI.LIZ(j);
        if (LargeFontModeService.LIZ().inFeatureListExperimentGroups() || C10HS.LIZ()) {
            Intrinsics.checkNotNull(strLIZ);
            if (StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) "w", false, 2, (Object) null)) {
                Intrinsics.checkNotNull(strLIZ);
                strLIZ = StringsKt__StringsJVMKt.replace$default(strLIZ, "w", "万", false, 4, (Object) null);
            }
        }
        Intrinsics.checkNotNull(strLIZ);
        final TextView textView = this.LJIIIIZZ;
        if (textView != null) {
            OneShotPreDrawListener.add(textView, new Runnable() { // from class: X.0WtR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int iLJIIZILJ;
                    View view = textView;
                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
                    TextView textView2 = (TextView) view;
                    if (ProfileLargeFontRefineExp.LIZ()) {
                        iLJIIZILJ = ProfileLargeFontModeUtil.LIZ.LIZIZ(12, 2, 2);
                    } else {
                        ProfileLargeFontModeUtil.LIZ.getClass();
                        iLJIIZILJ = ProfileLargeFontModeUtil.LJIIZILJ(12);
                    }
                    textView2.setTextSize(0, iLJIIZILJ);
                    if (this.LJIILJJIL + textView2.getPaint().measureText(strLIZ) > textView2.getWidth()) {
                        if (StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) ".", false, 2, (Object) null)) {
                            C1DXJ c1dxj = this;
                            String strLJJIIJ = c1dxj.LJJIIJ(c1dxj.LJJIIJ(StringsKt__StringsKt.trim((CharSequence) strLIZ).toString(), (char) 19975), (char) 20159);
                            if (this.LJIILJJIL + textView2.getPaint().measureText(strLJJIIJ) > textView2.getWidth()) {
                                textView2.setTextSize(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                return;
                            } else {
                                textView2.setText(strLJJIIJ);
                                return;
                            }
                        }
                        textView2.setTextSize(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                }
            });
        }
        return strLIZ;
    }

    public final void LJJIIZ(boolean z) {
        Drawable drawableLJIIJ;
        long diggCount;
        long j;
        Aweme aweme;
        AwemeStatistics statistics;
        PostLayoutType postLayoutType = null;
        if (z) {
            drawableLJIIJ = PostTabHolderHelper.LIZJ();
        } else {
            drawableLJIIJ = PostTabHolderHelper.LJIIJ(this.LJIILLIIL);
            C1DXT c1dxtLIZ = C1DXD.LIZ(this);
            if (c1dxtLIZ != null) {
                postLayoutType = c1dxtLIZ.LJIIJ;
            }
            if (postLayoutType == PostLayoutType.single && drawableLJIIJ != null) {
                drawableLJIIJ.setTint(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIIIZ(), R.color.__res_0x7f060198));
            }
        }
        this.LJIIL = drawableLJIIJ;
        LJJIIJZLJL(drawableLJIIJ, this.LJIIIIZZ);
        C19264210Ib c19264210Ib = (C19264210Ib) this.LIZLLL;
        if (c19264210Ib != null && (aweme = c19264210Ib.LIZ) != null && (statistics = aweme.getStatistics()) != null) {
            diggCount = statistics.getDiggCount();
        } else {
            diggCount = 0;
        }
        if (z) {
            j = 1;
        } else {
            j = -1;
        }
        CharSequence charSequenceLJJI = LJJI(diggCount + j);
        TextView textView = this.LJIIIIZZ;
        if (textView != null) {
            textView.setText(charSequenceLJJI);
        }
        TextView textView2 = this.LJIIIIZZ;
        if (textView2 != null) {
            textView2.setContentDescription(LJIIIZ().getString(R.string.__res_0x7f116e5c, charSequenceLJJI));
        }
        this.LJIILL = LJIIIZ().getString(R.string.__res_0x7f116e5c, charSequenceLJJI);
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x024d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0338  */
    @Override // X.AbstractC1040350d4Q
    /* renamed from: LJJIII, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(X.C19264210Ib r16) {
        /*
            Method dump skipped, instructions count: 1490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1DXJ.LJIILL(X.10Ib):void");
    }

    public final String LJJIFFI(Context context, Aweme aweme) {
        int i;
        C1DXT c1dxtLIZ = C1DXD.LIZ(this);
        if (c1dxtLIZ != null) {
            i = c1dxtLIZ.LJIIIIZZ;
        } else {
            i = 0;
        }
        return C1DXD.LIZJ(i, context, aweme, this.LJIIZILJ);
    }

    public final String LJJIIJ(String str, char c) {
        if (StringsKt___StringsKt.last(str) != c) {
            return str;
        }
        try {
            StringBuilder sb = new StringBuilder();
            String strSubstring = str.substring(0, StringsKt__StringsKt.getLastIndex(str));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(MathKt__MathJVMKt.roundToInt(Float.parseFloat(strSubstring)));
            sb.append(c);
            str = sb.toString();
            return str;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.tab2.vh.com7.pla131", "rou5int3chi2", "java/lang/Throwable", ProfileManager.VERSION);
            return str;
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        TextView textView;
        TextView textView2;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        this.LJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._36r_res_0x7f0ac385);
        this.LJIIIIZZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2wp_res_0x7f0abb9e);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dmm);
        if (this.LJIJI && (textView2 = this.LJIIIIZZ) != null) {
            textView2.setTextSize(1, 10.0f);
        }
        if (ProfileLargeFontRefineExp.LIZ() && (textView = this.LJIIIIZZ) != null) {
            ViewExtensionFunctionsKt.setMargin(textView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0, 0);
        }
    }

    public final void LJJIIJZLJL(Drawable drawable, TextView textView) {
        Boolean boolValueOf;
        int iLJIIZILJ;
        C1DXT c1dxtLIZ = C1DXD.LIZ(this);
        if (c1dxtLIZ != null) {
            boolValueOf = Boolean.valueOf(c1dxtLIZ.LJJIFFI());
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            if (ProfileLargeFontModeUtil.LJIJI() > 1.0f) {
                float f = 18;
                this.LJIILJJIL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                if (drawable != null) {
                    drawable.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                if (textView != null) {
                    textView.setCompoundDrawables(drawable, null, null, null);
                    return;
                }
                return;
            }
        }
        if (ProfileLargeFontRefineExp.LIZ()) {
            iLJIIZILJ = ProfileLargeFontModeUtil.LIZ.LIZIZ(16, 2, 2);
        } else {
            ProfileLargeFontModeUtil.LIZ.getClass();
            iLJIIZILJ = ProfileLargeFontModeUtil.LJIIZILJ(16);
        }
        this.LJIILJJIL = iLJIIZILJ;
        if (drawable != null) {
            drawable.setBounds(0, 0, iLJIIZILJ, iLJIIZILJ);
        }
        if (textView != null) {
            textView.setCompoundDrawables(drawable, null, null, null);
        }
    }
}
