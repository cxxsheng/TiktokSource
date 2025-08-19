package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bBv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968120bBv {
    public final List<Long> LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;

    public C968120bBv() {
        this((List) null, false, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C968120bBv) {
            return CheckNpe.checkEqual(((C968120bBv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UpdateGiftData:%s,%s,%s", LIZ());
    }

    public C968120bBv(List<Long> giftIds, boolean z, String source) {
        Intrinsics.checkNotNullParameter(giftIds, "giftIds");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = giftIds;
        this.LIZIZ = z;
        this.LIZJ = source;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C968120bBv(List list, boolean z, int i) {
        String str;
        list = (i & 1) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list;
        z = (i & 2) != 0 ? false : z;
        if ((i & 4) != 0) {
            str = "";
        } else {
            str = null;
        }
        this((List<Long>) list, z, str);
    }
}
