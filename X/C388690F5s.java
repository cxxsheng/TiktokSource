package X;

import androidx.compose.ui.unit.LayoutDirection;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F5s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C388690F5s implements InterfaceC387050Ezk {
    public final C0F6Z LIZ;
    public final InterfaceC371120Ea3 LIZIZ;

    @Override // X.InterfaceC387050Ezk
    public final float LIZJ() {
        InterfaceC371120Ea3 interfaceC371120Ea3 = this.LIZIZ;
        return interfaceC371120Ea3.LJLJL(this.LIZ.LIZ(interfaceC371120Ea3));
    }

    @Override // X.InterfaceC387050Ezk
    public final float LIZLLL() {
        InterfaceC371120Ea3 interfaceC371120Ea3 = this.LIZIZ;
        return interfaceC371120Ea3.LJLJL(this.LIZ.LIZIZ(interfaceC371120Ea3));
    }

    public final int hashCode() {
        return (this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InsetsPaddingValues(insets=");
        sb.append(this.LIZ);
        sb.append(", density=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC387050Ezk
    public final float LIZ(LayoutDirection layoutDirection) {
        InterfaceC371120Ea3 interfaceC371120Ea3 = this.LIZIZ;
        return interfaceC371120Ea3.LJLJL(this.LIZ.LIZLLL(interfaceC371120Ea3, layoutDirection));
    }

    @Override // X.InterfaceC387050Ezk
    public final float LIZIZ(LayoutDirection layoutDirection) {
        InterfaceC371120Ea3 interfaceC371120Ea3 = this.LIZIZ;
        return interfaceC371120Ea3.LJLJL(this.LIZ.LIZJ(interfaceC371120Ea3, layoutDirection));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C388690F5s)) {
            return false;
        }
        C388690F5s c388690F5s = (C388690F5s) obj;
        if (Intrinsics.areEqual(this.LIZ, c388690F5s.LIZ) && Intrinsics.areEqual(this.LIZIZ, c388690F5s.LIZIZ)) {
            return true;
        }
        return false;
    }

    public C388690F5s(C0FTP c0ftp, InterfaceC371120Ea3 interfaceC371120Ea3) {
        this.LIZ = c0ftp;
        this.LIZIZ = interfaceC371120Ea3;
    }
}
