package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11k5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19628211k5 implements InterfaceC19675511ri {
    public final Context LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19628211k5)) {
            return false;
        }
        C19628211k5 c19628211k5 = (C19628211k5) obj;
        return Intrinsics.areEqual(this.LIZ, c19628211k5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19628211k5.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @Override // X.InterfaceC19675511ri
    public final boolean isGlobal() {
        return true;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BetaDownloadClickForPcOpenIntent(ctx=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19628211k5(Context ctx, String str) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.LIZ = ctx;
        this.LIZIZ = str;
    }
}
