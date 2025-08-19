package X;

import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchListConfigExperiment;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchListExperiment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hEE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1200190hEE {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String entrance) {
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        if (((Number) PhotoSearchListExperiment.LIZ.getValue()).intValue() != 1) {
            return false;
        }
        PhotoSearchListConfigExperiment.LIZ.getClass();
        String[] strArr = (String[]) PhotoSearchListConfigExperiment.LIZJ.getValue();
        if (strArr != null) {
            for (String str : strArr) {
                if (Intrinsics.areEqual(str, entrance)) {
                    return false;
                }
            }
        }
        return true;
    }
}
