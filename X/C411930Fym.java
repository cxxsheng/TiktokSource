package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411930Fym {
    public final List<String> LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C411930Fym) {
            return CheckNpe.checkEqual(((C411930Fym) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FollowingListUnreadRequestParams:%s,%s", LIZ());
    }

    public final Map<String, String> LIZIZ() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("target_user_id", this.LIZIZ), TuplesKt.to("item_id_list", CollectionsKt___CollectionsKt.joinToString$default(this.LIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)));
    }

    public C411930Fym(List<String> itemIdList, String targetUserId) {
        Intrinsics.checkNotNullParameter(itemIdList, "itemIdList");
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        this.LIZ = itemIdList;
        this.LIZIZ = targetUserId;
    }
}
