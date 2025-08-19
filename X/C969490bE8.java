package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bE8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969490bE8 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final List<String> LIZLLL;
    public final int LJ;
    public final int LJFF;

    public C969490bE8() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C969490bE8) {
            return CheckNpe.checkEqual(((C969490bE8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HandlerInfo:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C969490bE8(int i) {
        this(0, -1, "", "", "", CollectionsKt__CollectionsKt.emptyList());
    }

    public C969490bE8(int i, int i2, String className, String owner, String desc, List uri) {
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZ = className;
        this.LIZIZ = owner;
        this.LIZJ = desc;
        this.LIZLLL = uri;
        this.LJ = i;
        this.LJFF = i2;
    }
}
