package X;

import com.bytedance.ies.ugc.aweme.evil.debug.devtool.module.method.Type;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.text.SimpleDateFormat;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pKf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1511700pKf {
    public final Type LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1511700pKf) {
            return CheckNpe.checkEqual(((C1511700pKf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MethodInfo:%s,%s,%s,%s,%s,%s", LIZ());
    }

    static {
        new SimpleDateFormat("HH:mm:ss");
    }

    public C1511700pKf(Type type, String name, long j, String costTime, String methodParams, String methodReturn) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(costTime, "costTime");
        Intrinsics.checkNotNullParameter(methodParams, "methodParams");
        Intrinsics.checkNotNullParameter(methodReturn, "methodReturn");
        this.LIZ = type;
        this.LIZIZ = name;
        this.LIZJ = j;
        this.LIZLLL = costTime;
        this.LJ = methodParams;
        this.LJFF = methodReturn;
    }
}
