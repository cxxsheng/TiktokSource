package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.SearchUiQualityGsExperiment;

/* renamed from: X.0geD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1177860geD {
    public static int LIZ(boolean z) {
        return z ? R.drawable.__res_0x7f0853f1 : R.drawable.__res_0x7f0853ed;
    }

    public static int LIZLLL() {
        if (C860140Xhx.LIZ()) {
            return R.color.TextPrimary;
        }
        return R.color.TextSecondary;
    }

    public static int LIZIZ() {
        SearchUiQualityGsExperiment.Config value = SearchUiQualityGsExperiment.INSTANCE.getValue();
        if (value != null && value.getItemGlobalStyle() == 1) {
            return R.drawable.__res_0x7f0853f6;
        }
        return R.drawable.__res_0x7f0853ec;
    }

    public static int LIZJ() {
        SearchUiQualityGsExperiment searchUiQualityGsExperiment = SearchUiQualityGsExperiment.INSTANCE;
        SearchUiQualityGsExperiment.Config value = searchUiQualityGsExperiment.getValue();
        if (value != null && value.getItemScrolledStyle() == 1) {
            return R.drawable.__res_0x7f0853f6;
        }
        SearchUiQualityGsExperiment.Config value2 = searchUiQualityGsExperiment.getValue();
        if (value2 != null && value2.getItemGlobalStyle() == 1) {
            return R.drawable.__res_0x7f0853f6;
        }
        return R.drawable.__res_0x7f0853f5;
    }
}
