package X;

import X.InterfaceC289520BGh;
import android.view.View;
import com.bytedance.android.anya.BaseMVIView;
import com.bytedance.android.anya.MVIState;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17cj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC21111417cj<STATE extends MVIState<?>, ACTION extends InterfaceC289520BGh> extends BaseMVIView<STATE, ACTION> {
    public STATE LJII;
    public int LJIIIIZZ = -1;
    public boolean LJIIIZ;
    public final View LJIIJ;

    public boolean LJIIZILJ() {
        return false;
    }

    public final void LJIILL() {
        if (this.LJIIIIZZ != 0 && !this.LJIIIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ensureContentLoaded pos=");
            sb.append(this.LJIIIIZZ);
            String strRelease = StringBuilderCache.release(sb);
            InterfaceC21115717dQ interfaceC21115717dQ = C21112317cs.LIZ;
            if (interfaceC21115717dQ != null) {
                interfaceC21115717dQ.logD("ttlive_anya_vp", strRelease);
            }
            this.LJIIIZ = true;
            STATE state = this.LJII;
            if (state == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stateInstance");
            }
            LIZJ(new C21111217ch<>((MVIState) state, LJIIL().LIZLLL(), true));
        }
    }

    public AbstractC21111417cj(View view) {
        this.LJIIJ = view;
    }

    public final void LJIILLIIL(boolean z) {
        if (LJIIZILJ() && this.LJIIIIZZ != 0 && !this.LJIIIZ) {
            return;
        }
        STATE state = this.LJII;
        if (state == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateInstance");
        }
        LIZJ(new C21111217ch<>(state, LJIIL().LIZLLL(), z));
    }
}
