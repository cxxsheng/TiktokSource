package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Awf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2199941Awf {
    public final InterfaceC2199961Awh LIZ;
    public final InterfaceC2200041Awp LIZIZ;
    public final C2201321Ayt LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2199941Awf)) {
            return false;
        }
        C2199941Awf c2199941Awf = (C2199941Awf) obj;
        return Intrinsics.areEqual(this.LIZ, c2199941Awf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2199941Awf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2199941Awf.LIZJ);
    }

    public final int hashCode() {
        InterfaceC2199961Awh interfaceC2199961Awh = this.LIZ;
        int iHashCode = (interfaceC2199961Awh == null ? 0 : interfaceC2199961Awh.hashCode()) * 31;
        InterfaceC2200041Awp interfaceC2200041Awp = this.LIZIZ;
        return ((iHashCode + (interfaceC2200041Awp != null ? interfaceC2200041Awp.hashCode() : 0)) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaSessionConfig(coverLoader=");
        sb.append(this.LIZ);
        sb.append(", backgroundHelper=");
        sb.append(this.LIZIZ);
        sb.append(", notification=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2199941Awf(C541370L4y c541370L4y, C19813612Xj c19813612Xj, C2201321Ayt notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        this.LIZ = c541370L4y;
        this.LIZIZ = c19813612Xj;
        this.LIZJ = notification;
    }
}
