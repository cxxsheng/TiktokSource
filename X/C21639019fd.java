package X;

import com.ss.android.ugc.aweme.feed.core.event.DetailPageState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19fd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21639019fd {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final DetailPageState LIZLLL;
    public final String LJ;

    public final int hashCode() {
        return (((this.LIZIZ.hashCode() * 31) + this.LIZ.hashCode()) * 31) + this.LIZJ.hashCode();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C21639019fd)) {
            return false;
        }
        C21639019fd c21639019fd = (C21639019fd) obj;
        if (!Intrinsics.areEqual(this.LIZIZ, c21639019fd.LIZIZ) || !Intrinsics.areEqual(this.LIZ, c21639019fd.LIZ) || !Intrinsics.areEqual(this.LIZJ, c21639019fd.LIZJ) || !Intrinsics.areEqual(this.LJ, c21639019fd.LJ)) {
            return false;
        }
        return true;
    }

    public C21639019fd(String entryName, String groupId, String id, DetailPageState detailPageState, String str) {
        Intrinsics.checkNotNullParameter(entryName, "entryName");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(detailPageState, "detailPageState");
        this.LIZ = entryName;
        this.LIZIZ = groupId;
        this.LIZJ = id;
        this.LIZLLL = detailPageState;
        this.LJ = str;
    }
}
