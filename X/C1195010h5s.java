package X;

import com.ss.android.ugc.aweme.services.external.ScanResultCrop;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h5s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1195010h5s {
    public static final C1195020h5t LIZ(ScanResultCrop crop) {
        Intrinsics.checkNotNullParameter(crop, "crop");
        C1195020h5t c1195020h5t = new C1195020h5t();
        c1195020h5t.LIZLLL(crop.getLabel());
        c1195020h5t.LJ(crop.getSpecies());
        c1195020h5t.LIZJ(crop.getLabelId());
        c1195020h5t.LJFF(crop.getWikiId());
        c1195020h5t.LIZIZ(Double.valueOf(crop.getProb()));
        return c1195020h5t;
    }
}
