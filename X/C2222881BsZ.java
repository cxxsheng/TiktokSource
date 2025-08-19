package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1BsZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2222881BsZ {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final int LJI;
    public final int LJII;
    public final JSONObject LJIIIIZZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), this.LJIIIIZZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2222881BsZ) {
            return CheckNpe.checkEqual(((C2222881BsZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Chapter$Meta:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C2222881BsZ(String chapterId, String type, String formatType, String volumeId, String bookId, String name, int i, int i2, JSONObject raw) {
        Intrinsics.checkNotNullParameter(chapterId, "chapterId");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(formatType, "formatType");
        Intrinsics.checkNotNullParameter(volumeId, "volumeId");
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(raw, "raw");
        this.LIZ = chapterId;
        this.LIZIZ = type;
        this.LIZJ = formatType;
        this.LIZLLL = volumeId;
        this.LJ = bookId;
        this.LJFF = name;
        this.LJI = i;
        this.LJII = i2;
        this.LJIIIIZZ = raw;
    }
}
