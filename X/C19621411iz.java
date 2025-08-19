package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11iz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19621411iz implements InterfaceC19675511ri {
    public final Context LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19621411iz)) {
            return false;
        }
        C19621411iz c19621411iz = (C19621411iz) obj;
        return Intrinsics.areEqual(this.LIZ, c19621411iz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19621411iz.LIZIZ) && this.LIZJ == c19621411iz.LIZJ && this.LIZLLL == c19621411iz.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    @Override // X.InterfaceC19675511ri
    public final boolean isGlobal() {
        return true;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BetaApplyDownloadClickIntent(ctx=");
        sb.append(this.LIZ);
        sb.append(", openScheme=");
        sb.append(this.LIZIZ);
        sb.append(", isAutoDownload=");
        sb.append(this.LIZJ);
        sb.append(", supportPlatform=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19621411iz(Context ctx, String str, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.LIZ = ctx;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
