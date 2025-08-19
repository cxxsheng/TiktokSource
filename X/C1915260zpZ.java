package X;

import com.ss.android.ugc.aweme.poi.experiment.PoiLynxOptExperiment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zpZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1915260zpZ extends PoiLynxOptExperiment<C1915610zq8> {
    public static final C1915260zpZ LIZLLL = new C1915260zpZ();

    @Override // com.ss.android.ugc.aweme.poi.experiment.PoiLynxOptExperiment
    public final String LIZJ() {
        return "poi_dito_image_prefetch_to_mem";
    }

    public C1915260zpZ() {
        super(C1915610zq8.class);
    }

    @JvmStatic
    public static final C1915610zq8 LIZLLL(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        return LIZLLL.LIZIZ(page, null);
    }
}
