package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.proto.plugin.PackageInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IX7, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IX7 {
    public final PackageInfo LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public boolean LJ;
    public long LJFF;
    public long LJI;
    public String LJII;
    public boolean LJIIIIZZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0IX7) {
            return CheckNpe.checkEqual(((C0IX7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XPluginFileLoadInfo:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C0IX7(PackageInfo packageInfo, String str) {
        this(packageInfo, str, "client");
    }

    public C0IX7(PackageInfo xPluginPkgInfo, String fileName, String from) {
        Intrinsics.checkNotNullParameter(xPluginPkgInfo, "xPluginPkgInfo");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = xPluginPkgInfo;
        this.LIZIZ = fileName;
        this.LIZJ = from;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(xPluginPkgInfo.id);
        sb.append('_');
        sb.append(xPluginPkgInfo.version);
        sb.append('_');
        sb.append(fileName);
        this.LIZLLL = StringBuilderCache.release(sb);
        this.LJIIIIZZ = true;
    }
}
