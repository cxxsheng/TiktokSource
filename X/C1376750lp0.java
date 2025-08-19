package X;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.face2face.config.ABHlgF2fConfigExperiment;
import com.ss.android.ugc.aweme.face2face.group.model.EnterF2fParams;
import java.security.SecureRandom;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0lp0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376750lp0 {
    public static final C1376750lp0 LIZ = new C1376750lp0();

    public final boolean LIZIZ() {
        return ((C1376760lp1) ABHlgF2fConfigExperiment.LIZIZ.getValue()).LIZIZ();
    }

    public final boolean LIZJ() {
        return ((C1376760lp1) ABHlgF2fConfigExperiment.LIZIZ.getValue()).LIZJ();
    }

    public final boolean LIZLLL(String apiName) {
        double dDoubleValue;
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        C1376760lp1 c1376760lp1 = ABHlgF2fConfigExperiment.LIZ;
        Double d = ((C1376760lp1) ABHlgF2fConfigExperiment.LIZIZ.getValue()).LIZLLL().get(apiName);
        if (d != null) {
            dDoubleValue = d.doubleValue();
        } else {
            dDoubleValue = 1.0d;
        }
        if (new SecureRandom().nextInt(100) < dDoubleValue * 100) {
            return true;
        }
        return false;
    }

    public final void LJ(TextView tv, String word, int i) {
        Intrinsics.checkNotNullParameter(tv, "tv");
        Intrinsics.checkNotNullParameter(word, "word");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append(". ");
        sb.append(word);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringBuilderCache.release(sb));
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(UGFileUtilsKt.getContext(), R.color.__res_0x7f060156));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(i);
        sb2.append('.');
        spannableStringBuilder.setSpan(foregroundColorSpan, 0, StringBuilderCache.release(sb2).length(), 17);
        tv.setText(spannableStringBuilder);
    }

    public final void LIZ(View view, RemoteImageView remoteImageView, DuxTextView duxTextView, EnterF2fParams params) {
        String bgUrl;
        int i;
        int i2;
        int i3;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(params, "params");
        int screenWidth = UIUtils.getScreenWidth(UGFileUtilsKt.getContext());
        int screenHeight = UIUtils.getScreenHeight(UGFileUtilsKt.getContext());
        if (remoteImageView != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = null;
            if (screenWidth * 16 >= screenHeight * 9) {
                EnterF2fParams.HlgParamsFor2023 hlgParamsFor2023 = params.getHlgParamsFor2023();
                if (hlgParamsFor2023 != null) {
                    bgUrl = hlgParamsFor2023.getSmallBgUrl();
                } else {
                    bgUrl = null;
                }
                i = 144;
                i2 = 10;
                i3 = R.drawable.__res_0x7f082103;
            } else {
                EnterF2fParams.HlgParamsFor2023 hlgParamsFor20232 = params.getHlgParamsFor2023();
                if (hlgParamsFor20232 != null) {
                    bgUrl = hlgParamsFor20232.getBgUrl();
                } else {
                    bgUrl = null;
                }
                i = 246;
                i2 = 26;
                i3 = R.drawable.__res_0x7f082102;
            }
            if (view != null) {
                layoutParams = view.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams != null) {
                layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
            if (duxTextView != null) {
                layoutParams2 = duxTextView.getLayoutParams();
            } else {
                layoutParams2 = null;
            }
            if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            if (duxTextView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, marginLayoutParams);
            }
            if (bgUrl != null && bgUrl.length() > 0) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(bgUrl);
                ScaleType scaleType = ScaleType.FIT_XY;
                lightenImageRequestBuilderLoad.LJIJI = i3;
                lightenImageRequestBuilderLoad.LJIJJLI = scaleType;
                lightenImageRequestBuilderLoad.actualImageScaleType(scaleType);
                lightenImageRequestBuilderLoad.intoImageView(remoteImageView);
                lightenImageRequestBuilderLoad.display();
                return;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(i3);
            lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.FIT_XY);
            lightenImageRequestBuilderLoad2.intoImageView(remoteImageView);
            lightenImageRequestBuilderLoad2.display();
        }
    }
}
