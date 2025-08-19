package X;

import Y.ACallableS123S0200000_28;
import com.ss.android.ugc.aweme.material.model.MaterialStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kUI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1325470kUI<K> extends AbstractC1023460cdB<MaterialStruct, K> {
    public final int a;
    public final int b;

    public abstract K LJIILL(C1325110kTi c1325110kTi);

    public boolean LJIIJJI(Object obj) {
        return obj instanceof C1325110kTi;
    }

    public void LJIILIIL(C1325110kTi params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS123S0200000_28(this, params, 8), 0);
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 2 && LJIIJJI(params[1])) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 2 && LJIIJJI(params[1])) {
            Object obj = params[1];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.material.BaseMaterialReqParam");
            LJIILIIL((C1325110kTi) obj);
        }
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 2 && LJIIJJI(params[1])) {
            Object obj = params[1];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.material.BaseMaterialReqParam");
            LJIILIIL((C1325110kTi) obj);
        }
    }

    public AbstractC1325470kUI(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
