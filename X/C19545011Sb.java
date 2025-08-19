package X;

import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Sb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19545011Sb {
    public String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final JSONObject LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final int LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19545011Sb)) {
            return false;
        }
        C19545011Sb c19545011Sb = (C19545011Sb) obj;
        return Intrinsics.areEqual(this.LIZ, c19545011Sb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19545011Sb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19545011Sb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19545011Sb.LIZLLL) && Intrinsics.areEqual(this.LJ, c19545011Sb.LJ) && Intrinsics.areEqual(this.LJFF, c19545011Sb.LJFF) && Intrinsics.areEqual(this.LJI, c19545011Sb.LJI) && Intrinsics.areEqual(this.LJII, c19545011Sb.LJII) && this.LJIIIIZZ == c19545011Sb.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c19545011Sb.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c19545011Sb.LJIIJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        String str = this.LJI;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ) * 31;
        String str2 = this.LJIIIZ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIJ;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return "OrderInfo(orderId=" + this.LIZ + ", gameId=" + this.LIZIZ + ", gameName=" + this.LIZJ + ", extra=" + this.LIZLLL + ", scene=" + this.LJ + ", videoId=" + this.LJFF + ", anchorId=" + this.LJI + ", orderUrl=" + this.LJII + ", reserveType=" + this.LJIIIIZZ + ", reserveVersionNum=" + this.LJIIIZ + ", gamePackageName=" + this.LJIIJ + ')';
    }

    public final JSONObject LIZ() throws JSONException {
        Object roomId;
        JSONObject jSONObject = new JSONObject();
        Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
        if (roomLIZJ != null) {
            roomId = roomLIZJ.getRoomId();
        } else {
            roomId = null;
        }
        jSONObject.put("order_id", this.LIZ);
        jSONObject.put("order_url", this.LJII);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("id", this.LIZIZ);
        jSONObject2.put("name", this.LIZJ);
        JSONObject jSONObject3 = this.LIZLLL;
        jSONObject3.put("product_type", "live_union");
        jSONObject3.put("app_type", "2");
        String str = this.LJI;
        if (str == null) {
            str = "";
        }
        jSONObject3.put("from_author_id", str);
        if (roomId == null) {
            roomId = this.LJFF;
        }
        jSONObject3.put("from_group_id", roomId);
        jSONObject3.put("promote_scene", this.LJ);
        jSONObject3.put("reserve_type", this.LJIIIIZZ);
        jSONObject3.put("reserve_version_num", this.LJIIIZ);
        jSONObject3.put("game_package_name", this.LJIIJ);
        jSONObject2.put(MiPushMessage.KEY_EXTRA, jSONObject3);
        jSONObject2.put("event_tag", "book_download");
        jSONObject.put("download_model", jSONObject2);
        return jSONObject;
    }

    public C19545011Sb(String orderId, String gameId, String gameName, JSONObject extra, String scene, String videoId, String str, int i, String str2, String str3, int i2) {
        Room roomLIZJ;
        orderId = (i2 & 1) != 0 ? "" : orderId;
        scene = (i2 & 16) != 0 ? "0" : scene;
        videoId = (i2 & 32) != 0 ? "" : videoId;
        if ((i2 & 64) != 0 && ((roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ()) == null || (str = roomLIZJ.getOwnerUserId()) == null)) {
            str = null;
        }
        String orderUrl = (i2 & 128) != 0 ? "https://webcast.amemv.com/webcast/gamecp/user/auto_download/check/" : null;
        i = (i2 & 256) != 0 ? 1 : i;
        str2 = (i2 & 512) != 0 ? "" : str2;
        str3 = (i2 & 1024) != 0 ? "" : str3;
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        Intrinsics.checkNotNullParameter(orderUrl, "orderUrl");
        this.LIZ = orderId;
        this.LIZIZ = gameId;
        this.LIZJ = gameName;
        this.LIZLLL = extra;
        this.LJ = scene;
        this.LJFF = videoId;
        this.LJI = str;
        this.LJII = orderUrl;
        this.LJIIIIZZ = i;
        this.LJIIIZ = str2;
        this.LJIIJ = str3;
    }
}
