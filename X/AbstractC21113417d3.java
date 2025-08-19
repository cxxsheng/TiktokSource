package X;

import X.InterfaceC289520BGh;
import com.bytedance.android.anya.BaseMVIComposableViewModel;
import com.bytedance.android.anya.MVIState;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.17d3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC21113417d3<SUPER_STATE extends MVIState<SUPER_STATE>, STATE extends MVIState<STATE>, ACTION extends InterfaceC289520BGh> extends BaseMVIComposableViewModel<STATE, ACTION> implements InterfaceC21107017c1<SUPER_STATE, STATE, ACTION> {
    public C21118917dw v;
    public C21113917d8 w;
    public Function1<? super C21113817d7, Unit> x;
    public boolean y;

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final C21118917dw LJIIIZ() {
        C21118917dw c21118917dw = this.v;
        if (c21118917dw == null) {
            return super.LJIIIZ();
        }
        return c21118917dw;
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final C21113917d8 LJIILIIL() {
        C21113917d8 c21113917d8 = this.w;
        if (c21113917d8 == null) {
            return super.LJIILIIL();
        }
        return c21113917d8;
    }

    @Override // com.bytedance.android.anya.BaseMVIComposableViewModel, com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJ() {
        if (this.y) {
            super.LJJ();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("child node is not bound to parent: ");
        sb.append(this);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    public AbstractC21113417d3(Collection<? extends InterfaceC21107017c1<STATE, ?, ?>> collection) {
        super(collection);
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJIIZI(C21113817d7 c21113817d7) {
        Function1<? super C21113817d7, Unit> function1 = this.x;
        if (function1 != null) {
            function1.invoke(c21113817d7);
        }
        super.LJJIIZI(c21113817d7);
    }
}
