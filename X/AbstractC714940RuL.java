package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RuL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC714940RuL {
    public final Function0<C0S1H> LIZ;

    public abstract void LIZIZ(C714970RuO c714970RuO);

    public abstract void LIZJ(C714970RuO c714970RuO);

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC714940RuL(Function0<? extends C0S1H> veEditorProvider) {
        Intrinsics.checkNotNullParameter(veEditorProvider, "veEditorProvider");
        this.LIZ = veEditorProvider;
    }

    public final int LIZ(C714970RuO c714970RuO, int i) {
        C0S1H c0s1hInvoke = this.LIZ.invoke();
        if (!C714970RuO.LJII(c714970RuO)) {
            if (!C714970RuO.LIZJ(c714970RuO) && !C714970RuO.LJFF(c714970RuO)) {
                if (!C714970RuO.LIZIZ(c714970RuO)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("apply time effect: ");
                    sb.append(c714970RuO);
                    sb.append(" is not supported yet.");
                    throw new UnsupportedOperationException(StringBuilderCache.release(sb));
                }
                return i;
            }
            return c0s1hInvoke.LJJIJL(i);
        }
        return i;
    }

    public final int LIZLLL(C714970RuO c714970RuO, int i) {
        C0S1H c0s1hInvoke = this.LIZ.invoke();
        if (!C714970RuO.LJII(c714970RuO)) {
            if (!C714970RuO.LIZJ(c714970RuO) && !C714970RuO.LJFF(c714970RuO)) {
                if (!C714970RuO.LIZIZ(c714970RuO)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("apply time effect: ");
                    sb.append(c714970RuO);
                    sb.append(" is not supported yet.");
                    throw new UnsupportedOperationException(StringBuilderCache.release(sb));
                }
                return i;
            }
            return c0s1hInvoke.LJJJJLI(i);
        }
        return i;
    }
}
