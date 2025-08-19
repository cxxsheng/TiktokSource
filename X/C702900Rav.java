package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rav, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C702900Rav {
    public final C702810Ram LIZ;
    public final boolean LIZIZ;
    public final AbstractC702920Rax LIZJ;
    public final AbstractC702860Rar LIZLLL;
    public final Throwable LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C702900Rav)) {
            return false;
        }
        C702900Rav c702900Rav = (C702900Rav) obj;
        return Intrinsics.areEqual(this.LIZ, c702900Rav.LIZ) && this.LIZIZ == c702900Rav.LIZIZ && Intrinsics.areEqual(this.LIZJ, c702900Rav.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c702900Rav.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        AbstractC702920Rax abstractC702920Rax = this.LIZJ;
        int iHashCode2 = (iHashCode + (abstractC702920Rax == null ? 0 : abstractC702920Rax.hashCode())) * 31;
        AbstractC702860Rar abstractC702860Rar = this.LIZLLL;
        return iHashCode2 + (abstractC702860Rar != null ? abstractC702860Rar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProcessResult(task=");
        sb.append(this.LIZ);
        sb.append(", isTotalComplete=");
        sb.append(this.LIZIZ);
        sb.append(", lightWorkResult=");
        sb.append(this.LIZJ);
        sb.append(", heavyWorkResult=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C702900Rav(C702810Ram c702810Ram, boolean z, AbstractC702920Rax abstractC702920Rax, int i) {
        this(c702810Ram, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : abstractC702920Rax, (AbstractC702860Rar) null);
    }

    public C702900Rav(C702810Ram task, boolean z, AbstractC702920Rax abstractC702920Rax, AbstractC702860Rar abstractC702860Rar) {
        Throwable th;
        Intrinsics.checkNotNullParameter(task, "task");
        this.LIZ = task;
        this.LIZIZ = z;
        this.LIZJ = abstractC702920Rax;
        this.LIZLLL = abstractC702860Rar;
        task.getClass();
        if (abstractC702920Rax instanceof C702910Raw) {
            th = ((C702910Raw) abstractC702920Rax).LIZ;
        } else if (abstractC702860Rar instanceof C702870Ras) {
            th = ((C702870Ras) abstractC702860Rar).LIZ;
        } else {
            th = null;
        }
        this.LJ = th;
    }
}
