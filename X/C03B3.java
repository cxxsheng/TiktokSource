package X;

import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.monitor.SequenceStatisticAB;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS178S1100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.json.JSONException;

/* renamed from: X.03B3, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03B3 implements C03BB {
    public static final C03B3 LIZ = new C03B3();
    public static final C03B2 LIZIZ = new C03B2();
    public static final boolean LIZJ = ((Boolean) SequenceStatisticAB.LIZ.getValue()).booleanValue();
    public static final HashMap<String, List<String>> LIZLLL = C03B4.LIZ().getReportFilter();

    @Override // X.C03BB
    public final void setUrl(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (LIZJ) {
            C03B2 c03b2 = LIZIZ;
            c03b2.getClass();
            c03b2.LIZJ(path);
        }
    }

    public final void LIZJ(String path) {
        C8150030f c8150030fRemove;
        float fFloatValue;
        Intrinsics.checkNotNullParameter(path, "path");
        if (LIZJ) {
            C03B2 c03b2 = LIZIZ;
            c03b2.getClass();
            if (c03b2.LIZ.containsKey(path) && (c8150030fRemove = c03b2.LIZ.remove(path)) != null) {
                HashMap<String, Float> pathSampleRatio = C03B4.LIZ().getPathSampleRatio();
                if (pathSampleRatio != null) {
                    Float f = pathSampleRatio.get("all");
                    if (f != null) {
                        fFloatValue = f.floatValue();
                    } else {
                        Float f2 = pathSampleRatio.get(path);
                        if (f2 != null) {
                            fFloatValue = f2.floatValue();
                        }
                    }
                    if (fFloatValue >= Random.Default.nextFloat()) {
                        return;
                    }
                }
                AwemeAdRankUtilsKt.LIZJ(new ALambdaS178S1100000_1(path, c8150030fRemove, 28));
            }
        }
    }

    @Override // X.C03BB
    public final void LIZ(String path, boolean z) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (LIZJ) {
            LIZIZ.LIZ(path, z);
        }
    }

    @Override // X.C03BB
    public final void LIZIZ(String path, Map<String, ? extends Object> sequences) throws JSONException {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(sequences, "sequences");
        if (LIZJ) {
            LIZIZ.LIZIZ(path, sequences);
        }
    }
}
