package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.File;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.1BqH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221461BqH {
    public final File LIZ;
    public final C2221501BqL LIZIZ;
    public final List<C2221511BqM> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2221461BqH) {
            return CheckNpe.checkEqual(((C2221461BqH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GkFSFileMeta:%s,%s,%s", LIZ());
    }

    static {
        new File("");
        CollectionsKt__CollectionsKt.emptyList();
    }

    public C2221461BqH(File file, C2221501BqL c2221501BqL, List<C2221511BqM> list) {
        this.LIZ = file;
        this.LIZIZ = c2221501BqL;
        this.LIZJ = list;
    }
}
