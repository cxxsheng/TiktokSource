package X;

import com.ss.android.ugc.aweme.pad_impl.experiment.LargeScreenCommonExperiment;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Dm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19252310Dm {
    public static int LIZ(String key) {
        Integer num;
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, Integer> mapLJIIJJI = LargeScreenCommonExperiment.LIZ().LJIIJJI();
        if (mapLJIIJJI != null && (num = mapLJIIJJI.get(key)) != null) {
            return num.intValue();
        }
        return 6;
    }
}
