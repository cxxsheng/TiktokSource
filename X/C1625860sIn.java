package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sIn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1625860sIn<Session> implements InterfaceC1625850sIm<Session> {
    public final Session LIZ;
    public final List<InterfaceC1625880sIp<Session>> LIZIZ;
    public final int LIZJ;

    @Override // X.InterfaceC1625850sIm
    public final Session LJJLIIIJILLIZJL() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1625850sIm
    public final void LIZ(Session session) {
        if (this.LIZJ < this.LIZIZ.size()) {
            this.LIZIZ.get(this.LIZJ).LIZ(new C1625860sIn(this.LIZJ + 1, session, this.LIZIZ));
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("index out of size, AbsProcessChain is ");
            sb.append(this);
            throw new AssertionError(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1625860sIn(int i, Object obj, List processors) {
        Intrinsics.checkNotNullParameter(processors, "processors");
        this.LIZ = obj;
        this.LIZIZ = processors;
        this.LIZJ = i;
    }
}
