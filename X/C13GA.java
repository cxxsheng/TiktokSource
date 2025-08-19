package X;

import com.bytedance.dolphin_api.rerank.model.BaseRankModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13GA, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13GA<ORIGIN_MODEL> {
    public C13F2<BaseRankModel<ORIGIN_MODEL>> LIZ;
    public String LIZIZ;
    public List<? extends C13G7<ORIGIN_MODEL>> LIZJ;
    public int LIZLLL;
    public final C13G5<ORIGIN_MODEL> LJ;
    public final C20022813Fv<ORIGIN_MODEL> LJFF;
    public final String LJI;

    public C13GA() {
        throw null;
    }

    public final void LIZ(C13GI<ORIGIN_MODEL> c13gi) {
        this.LIZLLL++;
        int size = this.LIZJ.size();
        int i = this.LIZLLL;
        if (size > i) {
            this.LIZJ.get(i).LIZ(this, c13gi);
        }
    }

    public final void LIZIZ(C13GI<ORIGIN_MODEL> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!this.LIZJ.isEmpty()) {
            this.LIZJ.get(0).LIZ(this, callback);
        }
    }

    public C13GA(C13G5 c13g5, C20022813Fv c20022813Fv, String str) {
        this.LJ = c13g5;
        this.LJFF = c20022813Fv;
        this.LJI = str;
        this.LIZIZ = "";
        this.LIZJ = CollectionsKt__CollectionsKt.emptyList();
    }
}
