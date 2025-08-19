package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "replaceWith CloseFriendsDataService.observeRelationChange")
/* renamed from: X.0mUT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1402460mUT {
    public final List<String> LIZ;
    public final List<String> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1402460mUT) {
            return CheckNpe.checkEqual(((C1402460mUT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CloseFriendChangeEvent:%s,%s", LIZ());
    }

    public C1402460mUT(List<String> addUserList, List<String> deleteUserList) {
        Intrinsics.checkNotNullParameter(addUserList, "addUserList");
        Intrinsics.checkNotNullParameter(deleteUserList, "deleteUserList");
        this.LIZ = addUserList;
        this.LIZIZ = deleteUserList;
    }
}
