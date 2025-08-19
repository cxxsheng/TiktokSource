package X;

import com.ss.android.ugc.aweme.search.abtest.experiment.SearchPadAndFoldWidthAB;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchPadAndFoldWidthSettings;

/* renamed from: X.0YzB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C896300YzB {
    public static final int LIZ;

    static {
        int iLIZIZ;
        if (((Boolean) SearchPadAndFoldWidthAB.LIZ.getValue()).booleanValue()) {
            iLIZIZ = (int) C085A.LIZIZ(((Number) SearchPadAndFoldWidthSettings.LIZ.getValue()).intValue());
        } else {
            iLIZIZ = 1080;
        }
        LIZ = iLIZIZ;
    }
}
