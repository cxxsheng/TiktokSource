package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mBe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1390790mBe {
    public final String LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1390790mBe() {
        String str = null;
        this(str, str, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1390790mBe) {
            return CheckNpe.checkEqual(((C1390790mBe) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CXCategoryInfo:%s,%s,%s", LIZ());
    }

    public C1390790mBe(String name, String categoryId, List<String> urlPrefix) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(urlPrefix, "urlPrefix");
        this.LIZ = name;
        this.LIZIZ = categoryId;
        this.LIZJ = urlPrefix;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1390790mBe(String str, String str2, int i) {
        List listEmptyList;
        str = (i & 1) != 0 ? "" : str;
        str2 = (i & 2) != 0 ? "" : str2;
        if ((i & 4) != 0) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            listEmptyList = null;
        }
        this(str, str2, (List<String>) listEmptyList);
    }
}
