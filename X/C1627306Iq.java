package X;

import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Iq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1627306Iq {
    public final List<ElementType> LIZ = new ArrayList();
    public final List<ElementType> LIZIZ = new ArrayList();
    public boolean LIZJ;
    public boolean LIZLLL;

    public final void LIZJ() {
        this.LIZJ = true;
        if (!(true ^ ((ArrayList) this.LIZIZ).isEmpty())) {
        } else {
            throw new IllegalStateException("因为是 first，所以不能有 aboveList");
        }
    }

    public final void LIZLLL() {
        this.LIZLLL = true;
        if (!(true ^ ((ArrayList) this.LIZ).isEmpty())) {
        } else {
            throw new IllegalStateException("因为是 last，所以不能有 belowList");
        }
    }

    public final void LIZ(ElementType anchor) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        ((ArrayList) this.LIZIZ).add(anchor);
        if (!this.LIZJ) {
        } else {
            throw new IllegalStateException("因为是 first，所以不能有 aboveList");
        }
    }

    public final void LIZIZ(ElementType anchor) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        ((ArrayList) this.LIZ).add(anchor);
        if (!this.LIZLLL) {
        } else {
            throw new IllegalStateException("因为是 last，所以不能有 belowList");
        }
    }
}
