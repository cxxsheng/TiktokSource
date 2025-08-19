package X;

import com.bytedance.android.horizon.adapter.BaseHorizonHolderDsl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0tHs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1663730tHs extends BaseHorizonHolderDsl<C1663630tHi> {
    public Function1<? super C1663630tHi, Unit> LJIIJJI;
    public final int LJIIL;

    @Override // com.bytedance.android.horizon.adapter.BaseHorizonHolderDsl
    public final void LIZ() {
        if (this.LJIIJJI != null) {
        } else {
            throw new IllegalStateException("onViewCreated dsl must be called.");
        }
    }

    public C1663730tHs(int i) {
        this.LJIIL = i;
    }
}
