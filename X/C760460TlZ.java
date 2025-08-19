package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.core.project.InfiniProject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TlZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C760460TlZ {
    public final Function1<InfiniProject, Boolean> LIZ;
    public final C760450TlY LIZIZ;
    public final C0SKI LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C760460TlZ)) {
            return false;
        }
        C760460TlZ c760460TlZ = (C760460TlZ) obj;
        return Intrinsics.areEqual(this.LIZ, c760460TlZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c760460TlZ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c760460TlZ.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        C0SKI c0ski = this.LIZJ;
        return iHashCode + (c0ski == null ? 0 : c0ski.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniProjectConfig(shouldUseVESingleInstance=");
        sb.append(this.LIZ);
        sb.append(", packConfig=");
        sb.append(this.LIZIZ);
        sb.append(", lifecycle=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C760460TlZ(Function1<? super InfiniProject, Boolean> shouldUseVESingleInstance, C760450TlY packConfig, C0SKI c0ski) {
        Intrinsics.checkNotNullParameter(shouldUseVESingleInstance, "shouldUseVESingleInstance");
        Intrinsics.checkNotNullParameter(packConfig, "packConfig");
        this.LIZ = shouldUseVESingleInstance;
        this.LIZIZ = packConfig;
        this.LIZJ = c0ski;
    }
}
