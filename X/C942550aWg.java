package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aWg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C942550aWg {
    public final String LIZ;
    public final String LIZIZ;
    public final List<C19UR> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C942550aWg) {
            return CheckNpe.checkEqual(((C942550aWg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChapterListBean:%s,%s,%s", LIZ());
    }

    public C942550aWg(String tabName, String eventName, List<C19UR> chapterList) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(chapterList, "chapterList");
        this.LIZ = tabName;
        this.LIZIZ = eventName;
        this.LIZJ = chapterList;
    }
}
