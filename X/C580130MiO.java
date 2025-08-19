package X;

import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MiO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C580130MiO {
    public final String LIZ;
    public final Map<String, Boolean> LIZIZ;
    public final SharePackage LIZJ;
    public final List<IMContact> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C580130MiO) {
            return CheckNpe.checkEqual(((C580130MiO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShareState:%s,%s,%s,%s", LIZ());
    }

    public C580130MiO(SharePackage sharePackage, String type, List list, Map conversationMap) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(conversationMap, "conversationMap");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = type;
        this.LIZIZ = conversationMap;
        this.LIZJ = sharePackage;
        this.LIZLLL = list;
    }
}
