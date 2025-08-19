package X;

import com.bytedance.locallife.dito.common.experiment.PoiLynxOptExperiment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zpW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1915230zpW extends PoiLynxOptExperiment<C1915600zq7> {
    public static final C1915230zpW LIZLLL = new C1915230zpW();

    @Override // com.bytedance.locallife.dito.common.experiment.PoiLynxOptExperiment
    public final String LIZJ() {
        return "poi_dito_image_prefetch_to_mem";
    }

    public C1915230zpW() {
        super(C1915600zq7.class);
    }

    @JvmStatic
    public static final C1915600zq7 LIZLLL(String page) {
        Intrinsics.checkNotNullParameter(page, "page");
        return LIZLLL.LIZIZ(page, null);
    }
}
