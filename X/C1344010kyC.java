package X;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.model.WelfareActivity;
import java.text.DecimalFormat;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kyC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1344010kyC {
    public C10XR LIZ;

    public final void LIZ(FragmentActivity fragmentActivity, View anchor, WelfareActivity welfareActivity) {
        boolean z;
        C10XR c10xr;
        int iIntValue;
        int iIntValue2;
        String strRelease;
        Integer orNull;
        Integer orNull2;
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        if (fragmentActivity != null) {
            if (fragmentActivity.isFinishing()) {
                C10XR c10xr2 = this.LIZ;
                if (c10xr2 != null) {
                    c10xr2.LIZLLL();
                    return;
                }
                return;
            }
            if (welfareActivity != null && welfareActivity.isMatchDonateEnable() && !welfareActivity.isWelfareActivityExpired() && Intrinsics.areEqual(welfareActivity.getNewMatchDonateUser(), Boolean.TRUE)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (welfareActivity.isWelfareActivityFinish()) {
                    spannableStringBuilder.append((CharSequence) fragmentActivity.getString(R.string.__res_0x7f11224f));
                } else {
                    DecimalFormat decimalFormat = new DecimalFormat("0.0");
                    int[] donateRange = welfareActivity.getDonateRange();
                    if (donateRange != null && (orNull2 = ArraysKt___ArraysKt.getOrNull(donateRange, 0)) != null) {
                        iIntValue = orNull2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    int[] donateRange2 = welfareActivity.getDonateRange();
                    if (donateRange2 != null && (orNull = ArraysKt___ArraysKt.getOrNull(donateRange2, 1)) != null) {
                        iIntValue2 = orNull.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    if (iIntValue2 <= iIntValue) {
                        strRelease = decimalFormat.format(Float.valueOf(iIntValue / 100.0f));
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(decimalFormat.format(Float.valueOf(iIntValue / 100.0f)));
                        sb.append('-');
                        sb.append(decimalFormat.format(Float.valueOf(iIntValue2 / 100.0f)));
                        strRelease = StringBuilderCache.release(sb);
                    }
                    String string = fragmentActivity.getString(R.string.__res_0x7f112250, strRelease);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    spannableStringBuilder.append((CharSequence) string);
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(C1340540ksb.LIZJ(R.color.__res_0x7f060156, fragmentActivity)), 11, string.length() - 1, 34);
                }
                C1668590tPi c1668590tPi = new C1668590tPi(fragmentActivity);
                c1668590tPi.LJIIIIZZ = false;
                DmtTextView dmtTextView = new DmtTextView(fragmentActivity);
                dmtTextView.setTextColor(-1);
                dmtTextView.setTextSize(1, 13.0f);
                dmtTextView.setText(spannableStringBuilder);
                c1668590tPi.LJIIIZ = dmtTextView;
                c1668590tPi.LJIJI = false;
                c1668590tPi.LJ = false;
                c1668590tPi.LIZIZ = C08SH.LIZ(8);
                c1668590tPi.LIZJ = C1340540ksb.LIZJ(R.color.__res_0x7f0601d2, fragmentActivity);
                c10xr = new C10XR(c1668590tPi);
                c10xr.LJIILJJIL = false;
            } else {
                c10xr = null;
            }
            this.LIZ = c10xr;
            if (c10xr != null) {
                int i = -C08SH.LIZ(8);
                c10xr.LJIIIIZZ = 0;
                c10xr.LJIIIZ = i;
                c10xr.LIZIZ = 0.0f;
                c10xr.LJIILIIL(anchor, 48, true);
            }
        }
    }
}
