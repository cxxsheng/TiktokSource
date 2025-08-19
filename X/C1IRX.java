package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IRX, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IRX {

    @SerializedName("deeplink_white_list")
    public final List<String> LIZ;

    @SerializedName("is_deeplink_enable")
    public final boolean LIZIZ;

    @SerializedName("is_full_import")
    public final boolean LIZJ;

    @SerializedName("seclink_white_list")
    public final List<String> LIZLLL;

    @SerializedName("smart_router_white_list")
    public final List<String> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1IRX)) {
            return false;
        }
        C1IRX c1irx = (C1IRX) obj;
        return Intrinsics.areEqual(this.LIZ, c1irx.LIZ) && this.LIZIZ == c1irx.LIZIZ && this.LIZJ == c1irx.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1irx.LIZLLL) && Intrinsics.areEqual(this.LJ, c1irx.LJ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (((((list == null ? 0 : list.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        List<String> list2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LJ;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMDeepLinkData(deeplinkWhiteList=");
        sb.append(this.LIZ);
        sb.append(", mIsDeepLinkEnable=");
        sb.append(this.LIZIZ);
        sb.append(", mIsFullImport=");
        sb.append(this.LIZJ);
        sb.append(", mSecLinkWhiteList=");
        sb.append(this.LIZLLL);
        sb.append(", smartRouterWhiteList=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final List<String> LIZLLL() {
        return this.LIZLLL;
    }

    public final List<String> LJ() {
        return this.LJ;
    }

    public C1IRX() {
        this(CollectionsKt__CollectionsKt.emptyList(), true, true, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"enter_person_detail", "sky_eye", "vs_live", "top_recommend", "song_group_float_bar", "fans_group_dynamic_area", "create_new_group", "add_group_command", "game_station", "game_in_station", "creator_batch_management_invite", "red_packet_detail", "push_enter_chat", "share_web"}));
    }

    public C1IRX(List<String> list, boolean z, boolean z2, List<String> list2, List<String> list3) {
        this.LIZ = list;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = list2;
        this.LJ = list3;
    }
}
