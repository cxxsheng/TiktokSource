package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10dX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19332810dX {
    public final String LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;

    public C19332810dX() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19332810dX) {
            return CheckNpe.checkEqual(((C19332810dX) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RawSearchUserListState:%s,%s,%s", LIZIZ());
    }

    public /* synthetic */ C19332810dX(int i) {
        this("", false, "search_result");
    }

    public C19332810dX(String searchKeyWord, boolean z, String enterFrom) {
        Intrinsics.checkNotNullParameter(searchKeyWord, "searchKeyWord");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = searchKeyWord;
        this.LIZIZ = z;
        this.LIZJ = enterFrom;
    }

    public static C19332810dX LIZ(C19332810dX c19332810dX, String searchKeyWord, boolean z, int i) {
        String enterFrom;
        if ((i & 1) != 0) {
            searchKeyWord = c19332810dX.LIZ;
        }
        if ((i & 2) != 0) {
            z = c19332810dX.LIZIZ;
        }
        if ((i & 4) != 0) {
            enterFrom = c19332810dX.LIZJ;
        } else {
            enterFrom = null;
        }
        c19332810dX.getClass();
        Intrinsics.checkNotNullParameter(searchKeyWord, "searchKeyWord");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return new C19332810dX(searchKeyWord, z, enterFrom);
    }
}
