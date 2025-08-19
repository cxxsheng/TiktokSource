package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ad6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C946530ad6 {
    public boolean LIZ;
    public String LIZIZ;
    public long LIZJ;
    public List<String> LIZLLL;
    public final List<Long> LJ;
    public long LJFF;

    public C946530ad6() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Long.valueOf(this.LIZJ), this.LIZLLL, this.LJ, Long.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C946530ad6) {
            return CheckNpe.checkEqual(((C946530ad6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DatePickerDialogData:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final void LIZIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    public C946530ad6(Object obj) {
        List<String> coverUrl = CollectionsKt__CollectionsKt.mutableListOf("", "", "");
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
        this.LIZ = false;
        this.LIZIZ = "";
        this.LIZJ = 0L;
        this.LIZLLL = coverUrl;
        this.LJ = arrayList;
        this.LJFF = 0L;
    }
}
