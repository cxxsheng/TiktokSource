package X;

import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendEntrySettingDetailSwitchExp;
import kotlin.Lazy;

/* renamed from: X.05pw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1516505pw {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        int i;
        Lazy lazy = C2RecommendEntrySettingDetailSwitchExp.LIZIZ;
        if (((C1436105cy) lazy.getValue()).LIZ() > 0 && ((C1436105cy) lazy.getValue()).LIZJ() > 0) {
            i = 1;
        } else {
            i = 0;
        }
        if (C855730Xaq.LIZJ.LIZ(i ^ 1, "show_c2_recommend_entry") == 1) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(boolean z) {
        C855730Xaq.LIZJ.LIZLLL(z ? 1 : 0, "show_c2_recommend_entry");
    }
}
