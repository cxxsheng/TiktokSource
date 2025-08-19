package X;

import com.ss.android.ugc.aweme.commercialize.ab.AdComponentDirectShowExperiment;
import com.ss.android.ugc.aweme.commercialize.ab.MannorSlideBackExperiment;
import com.ss.android.ugc.aweme.commercialize.ab.SlideBackExperiment;
import kotlin.jvm.JvmStatic;

/* renamed from: X.1916, reason: invalid class name */
/* loaded from: classes40.dex */
public final class AnonymousClass1916 {
    @JvmStatic
    public static final int LIZ(C146D c146d, boolean z, boolean z2) {
        C20034613Kj c20034613Kj;
        if (SlideBackExperiment.LIZ(c146d, z) || (z2 && MannorSlideBackExperiment.LIZ(c146d))) {
            return 1;
        }
        if (!AdComponentDirectShowExperiment.LIZ(c146d, z) || (c20034613Kj = (C20034613Kj) AdComponentDirectShowExperiment.LIZIZ.getValue()) == null) {
            return -1;
        }
        return c20034613Kj.LIZLLL();
    }
}
