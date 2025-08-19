package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0VoY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813270VoY {
    public final String LIZ;
    public final List<C0VVH> LIZIZ;
    public final Map<String, String> LIZJ;

    public C813270VoY() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C813270VoY) {
            return CheckNpe.checkEqual(((C813270VoY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RequestParams:%s,%s,%s", LIZ());
    }

    public C813270VoY(Map map) {
        List<C0VVH> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        this.LIZ = "honor";
        this.LIZIZ = listEmptyList;
        this.LIZJ = map;
    }
}
