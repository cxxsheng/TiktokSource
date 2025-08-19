package X;

import com.ss.android.ugc.aweme.familiar.sticker.RecommendFeedStickerCardFrequencyDay;

/* renamed from: X.0ksC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1340290ksC {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(boolean z) {
        int iIntValue;
        if (z) {
            int i = C430001f5.LIZ().getInt("negative_action_times", 0) + 1;
            Integer numLJ = C1340250ks8.LIZIZ.LJ();
            if (numLJ != null) {
                iIntValue = numLJ.intValue();
            } else {
                iIntValue = 2;
            }
            if (i >= iIntValue) {
                C430001f5.LIZ().storeInt("negative_action_times", 0);
                LIZIZ(true, false, 2);
                return;
            } else {
                C430001f5.LIZ().storeInt("negative_action_times", i);
                return;
            }
        }
        C430001f5.LIZ().storeInt("negative_action_times", 0);
    }

    public static void LIZIZ(boolean z, boolean z2, int i) {
        int iIntValue;
        int iIntValue2;
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        if (z) {
            Integer numLIZJ = C1340250ks8.LIZIZ.LIZJ();
            if (numLIZJ != null) {
                iIntValue2 = numLIZJ.intValue();
            } else {
                iIntValue2 = 10;
            }
            C430001f5.LIZIZ(Integer.valueOf(iIntValue2));
            return;
        }
        if (z2) {
            Integer numLIZLLL = C1340250ks8.LIZIZ.LIZLLL();
            if (numLIZLLL != null) {
                iIntValue = numLIZLLL.intValue();
            } else {
                iIntValue = 1;
            }
            C430001f5.LIZIZ(Integer.valueOf(iIntValue));
            return;
        }
        C430001f5.LIZIZ(Integer.valueOf(((Number) RecommendFeedStickerCardFrequencyDay.LIZ.getValue()).intValue()));
    }
}
