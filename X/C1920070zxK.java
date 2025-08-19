package X;

import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zxK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1920070zxK {
    public final List<CardEntry> LIZ;
    public final List<CardEntry> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1920070zxK) {
            return CheckNpe.checkEqual(((C1920070zxK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CardEntriesMob$ChangedCard:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1920070zxK(List<? extends CardEntry> addedCardList, List<? extends CardEntry> deletedCardList) {
        Intrinsics.checkNotNullParameter(addedCardList, "addedCardList");
        Intrinsics.checkNotNullParameter(deletedCardList, "deletedCardList");
        this.LIZ = addedCardList;
        this.LIZIZ = deletedCardList;
    }
}
