package X;

import android.view.MotionEvent;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeRecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c5m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1002750c5m implements InterfaceC991760bo3 {
    public final GuessLikeRecyclerView a;
    public InterfaceC985200bdT b;
    public boolean c;

    @Override // X.InterfaceC991760bo3
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.InterfaceC991760bo3
    public final boolean LIZJ(int i, int i2) {
        return false;
    }

    @Override // X.InterfaceC991760bo3
    public final void LIZ(C991630bnq listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b = listener;
    }

    public C1002750c5m(GuessLikeRecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.a = recyclerView;
    }

    @Override // X.InterfaceC991760bo3
    public final boolean dispatchTouchEvent(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return this.a.LJJI(e);
    }
}
