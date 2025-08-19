package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nLx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1435620nLx {
    public final String LIZ;
    public final String LIZIZ;
    public final C1484910odS LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1435620nLx) {
            return CheckNpe.checkEqual(((C1435620nLx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BeautyTemplateModel:%s,%s,%s,%s", LIZ());
    }

    public C1435620nLx(String key, String name, C1484910odS url, String id) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = key;
        this.LIZIZ = name;
        this.LIZJ = url;
        this.LIZLLL = id;
    }
}
