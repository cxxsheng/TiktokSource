package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lqK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1377570lqK {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1377570lqK) {
            return CheckNpe.checkEqual(((C1377570lqK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InteractiveData:%s,%s,%s,%s", LIZ());
    }

    public C1377570lqK(String imgUrl, String imgUrlDark, String title, String schema) {
        Intrinsics.checkNotNullParameter(imgUrl, "imgUrl");
        Intrinsics.checkNotNullParameter(imgUrlDark, "imgUrlDark");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ = imgUrl;
        this.LIZIZ = imgUrlDark;
        this.LIZJ = title;
        this.LIZLLL = schema;
    }
}
