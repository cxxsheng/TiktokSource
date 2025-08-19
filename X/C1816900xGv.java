package X;

import com.bytedance.android.xr.chatroom.data.server.RoomDataConvertUtils;
import com.bytedance.android.xr.xrsdk_api.model.BizInfo;
import com.bytedance.android.xr.xrsdk_api.model.ChatRoomStatus;
import com.bytedance.android.xr.xrsdk_api.model.EBizInfo;
import com.bytedance.android.xr.xrsdk_api.model.Individual;
import com.bytedance.android.xr.xrsdk_api.model.ItemSharingParam;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xGv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1816900xGv {

    @SerializedName("room_id")
    public Long LIZ;

    @SerializedName("room_type")
    public int LIZIZ;

    @SerializedName("status")
    public int LIZJ = ChatRoomStatus.ROOM_CLOSED.getVALUE();

    @SerializedName("owner")
    public Long LIZLLL;

    @SerializedName("version")
    public Long LJ;

    @SerializedName("capacity_type")
    public Integer LJFF;

    @SerializedName("capacity")
    public Integer LJI;

    @SerializedName("host_uid")
    public Long LJII;

    @SerializedName("ext")
    public Map<String, String> LJIIIIZZ;

    public final Integer LIZLLL() {
        return this.LJI;
    }

    public final Integer LJ() {
        return this.LJFF;
    }

    public final Map<String, String> LJI() {
        return this.LJIIIIZZ;
    }

    public final Long LJIIIIZZ() {
        return this.LJII;
    }

    public final Long LJIIL() {
        return this.LIZ;
    }

    public final int LJIILIIL() {
        return this.LIZIZ;
    }

    public final Long LJIILL() {
        return this.LJ;
    }

    public final ItemSharingParam LJII() {
        BizInfo bizInfoLIZJ = LIZJ();
        if (bizInfoLIZJ != null) {
            return bizInfoLIZJ.getItem_sharing();
        }
        return null;
    }

    public final String LJIILJJIL() {
        Map<String, String> map = this.LJIIIIZZ;
        if (map != null) {
            return map.get("voip:action_type");
        }
        return null;
    }

    public final Individual LJIIIZ() {
        String str;
        Map<String, String> map = this.LJIIIIZZ;
        if (map != null) {
            str = map.get("voip:individual");
        } else {
            str = null;
        }
        return (Individual) GsonProtectorUtils.fromJson(RoomDataConvertUtils.LIZ(), str, Individual.class);
    }

    public final String LJIIJJI() {
        String str;
        Map<String, String> map = this.LJIIIIZZ;
        if (map == null || (str = map.get("voip:ext")) == null || str.length() == 0) {
            return null;
        }
        return C1815770xF6.LIZ(str).LIZLLL();
    }

    public final String LJIILLIIL() {
        String str;
        Map<String, String> map = this.LJIIIIZZ;
        if (map == null || (str = map.get("voip:ext")) == null || str.length() == 0) {
            return null;
        }
        return C1815770xF6.LIZ(str).LJI();
    }

    public final boolean LIZ() {
        String str;
        Integer numValueOf;
        Map<String, String> map = this.LJIIIIZZ;
        if (map != null && (str = map.get("chat_room:authority")) != null && (numValueOf = Integer.valueOf(Integer.parseInt(str))) != null && numValueOf.intValue() == 2) {
            return true;
        }
        return false;
    }

    public final String LIZIZ() {
        String str;
        String strLIZ;
        Map<String, String> map = this.LJIIIIZZ;
        if (map == null || (str = map.get("voip:ext")) == null || str.length() == 0 || (strLIZ = C1815770xF6.LIZ(str).LIZ()) == null) {
            return "";
        }
        return strLIZ;
    }

    public final BizInfo LIZJ() {
        String str;
        Map<String, String> map = this.LJIIIIZZ;
        if (map == null || (str = map.get("voip:biz_info")) == null || str.length() == 0) {
            return null;
        }
        return (BizInfo) GsonProtectorUtils.fromJson(new Gson(), str, BizInfo.class);
    }

    public final EBizInfo LJFF() {
        String str;
        Map<String, String> map = this.LJIIIIZZ;
        if (map == null || (str = map.get("voip:ebiz_info")) == null || str.length() == 0) {
            return null;
        }
        return (EBizInfo) GsonProtectorUtils.fromJson(new Gson(), str, EBizInfo.class);
    }

    public final String LJIIJ() {
        String str;
        String strLIZIZ;
        Map<String, String> map = this.LJIIIIZZ;
        if (map == null || (str = map.get("voip:ext")) == null || str.length() == 0 || (strLIZIZ = C1815770xF6.LIZ(str).LIZIZ()) == null) {
            return "";
        }
        return strLIZIZ;
    }

    public final boolean LJIIZILJ() {
        String str;
        Map<String, String> map = this.LJIIIIZZ;
        if (map != null) {
            str = map.get("voip:ext");
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            return false;
        }
        return Intrinsics.areEqual(C1815770xF6.LIZ(str).LJI(), ProfileManager.VERSION);
    }

    public final boolean LJIJ() {
        String str;
        Map<String, String> map = this.LJIIIIZZ;
        if (map != null) {
            str = map.get("voip:ext");
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            return false;
        }
        return Intrinsics.areEqual(C1815770xF6.LIZ(str).LJ(), ProfileManager.VERSION);
    }

    public final boolean LJIJI() {
        String str;
        Map<String, String> map = this.LJIIIIZZ;
        if (map != null) {
            str = map.get("voip:ext");
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            return false;
        }
        return Intrinsics.areEqual(C1815770xF6.LIZ(str).LIZJ(), ProfileManager.VERSION);
    }

    public final boolean LJIJJ() {
        String str;
        Map<String, String> map = this.LJIIIIZZ;
        if (map != null) {
            str = map.get("voip:ext");
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            return false;
        }
        return Intrinsics.areEqual(C1815770xF6.LIZ(str).LJII(), ProfileManager.VERSION);
    }

    public final boolean LJJIIJ() {
        String str;
        Map<String, String> map = this.LJIIIIZZ;
        if (map != null) {
            str = map.get("voip:ext");
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            return false;
        }
        String strLJFF = C1815770xF6.LIZ(str).LJFF();
        if (strLJFF == null) {
            strLJFF = "";
        }
        return Intrinsics.areEqual(strLJFF, ProfileManager.VERSION);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ServerRoomMeta {roomId=");
        sb.append(this.LIZ);
        sb.append(", status=");
        sb.append(this.LIZJ);
        sb.append(", version=");
        sb.append(this.LJ);
        sb.append("},extras = ");
        sb.append(this.LJIIIIZZ);
        return StringBuilderCache.release(sb);
    }

    public final void LJIJJLI(Integer num) {
        this.LJI = num;
    }

    public final void LJIL(Integer num) {
        this.LJFF = num;
    }

    public final void LJJ(Map<String, String> map) {
        this.LJIIIIZZ = map;
    }

    public final void LJJI(Long l) {
        this.LJII = l;
    }

    public final void LJJIFFI(Long l) {
        this.LIZ = l;
    }

    public final void LJJII(int i) {
        this.LIZIZ = i;
    }

    public final void LJJIII(Long l) {
        this.LJ = l;
    }
}
