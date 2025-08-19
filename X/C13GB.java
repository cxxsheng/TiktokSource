package X;

import com.bytedance.dolphin_api.rerank.model.BaseRankModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13GB, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13GB<ORIGIN_MODEL> {
    public final List<C13G7<ORIGIN_MODEL>> LIZ;
    public C13F2<BaseRankModel<ORIGIN_MODEL>> LIZIZ;
    public String LIZJ;
    public final C13G5<ORIGIN_MODEL> LIZLLL;

    public final C13GA<ORIGIN_MODEL> LIZ() {
        C13G5<ORIGIN_MODEL> c13g5 = this.LIZLLL;
        C13GA<ORIGIN_MODEL> c13ga = new C13GA<>(c13g5, c13g5.LJIIL, String.valueOf(System.currentTimeMillis()));
        c13ga.LIZJ = this.LIZ;
        c13ga.LIZ = this.LIZIZ;
        c13ga.LIZIZ = this.LIZJ;
        return c13ga;
    }

    public C13GB(C13G5<ORIGIN_MODEL> taskParams) {
        Intrinsics.checkNotNullParameter(taskParams, "taskParams");
        this.LIZLLL = taskParams;
        this.LIZ = new ArrayList();
        this.LIZJ = "";
    }
}
