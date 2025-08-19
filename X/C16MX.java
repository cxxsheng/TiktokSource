package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16MX, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16MX {

    @SerializedName("video_id")
    public final String LIZ;

    @SerializedName("video_url")
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ;

    @SerializedName("type")
    public final String LIZLLL;

    @SerializedName("room_id")
    public final String LJ;

    @SerializedName("room_time")
    public final String LJFF;

    @SerializedName("create_time")
    public final long LJI;

    @SerializedName("start_time")
    public final long LJII;

    @SerializedName("end_time")
    public final long LJIIIIZZ;

    @SerializedName("shoot_way")
    public final String LJIIIZ;

    @SerializedName("fragment_id")
    public final String LJIIJ;

    @SerializedName("shopping_extras")
    public final C16MY LJIIJJI;

    @SerializedName("promotion_id")
    public final String LJIIL;

    @SerializedName("track_extras")
    public final C161H LJIILIIL;

    @SerializedName("cover")
    public final String LJIILJJIL;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, Long.valueOf(this.LJI), Long.valueOf(this.LJII), Long.valueOf(this.LJIIIIZZ), this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C16MX) {
            return CheckNpe.checkEqual(((C16MX) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveCommerceSaveDraftMethod$Params:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final long LIZ() {
        return this.LJI;
    }

    public final long LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final String LIZJ() {
        return this.LJIIJ;
    }

    public final String LJ() {
        return this.LJIIL;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public final String LJI() {
        return this.LJFF;
    }

    public final String LJII() {
        return this.LJIIIZ;
    }

    public final C16MY LJIIIIZZ() {
        return this.LJIIJJI;
    }

    public final long LJIIIZ() {
        return this.LJII;
    }

    public final String LJIIJ() {
        return this.LIZJ;
    }

    public final C161H LJIIJJI() {
        return this.LJIILIIL;
    }

    public final String LJIIL() {
        return this.LIZLLL;
    }

    public final String LJIILIIL() {
        return this.LIZ;
    }

    public final String LJIILJJIL() {
        return this.LIZIZ;
    }

    public C16MX() {
        this("", "", "", "", "", "", -1L, -1L, -1L, "", "", new C16MY(-1, "", "", -1), "", new C161H("", "", 0, "", "", ""), "");
    }

    public C16MX(String videoId, String videoUrl, String title, String type, String roomId, String roomTime, long j, long j2, long j3, String shootWay, String fragmentId, C16MY shoppingExtras, String promotionId, C161H trackExtras, String cover) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(roomTime, "roomTime");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(fragmentId, "fragmentId");
        Intrinsics.checkNotNullParameter(shoppingExtras, "shoppingExtras");
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        Intrinsics.checkNotNullParameter(trackExtras, "trackExtras");
        Intrinsics.checkNotNullParameter(cover, "cover");
        this.LIZ = videoId;
        this.LIZIZ = videoUrl;
        this.LIZJ = title;
        this.LIZLLL = type;
        this.LJ = roomId;
        this.LJFF = roomTime;
        this.LJI = j;
        this.LJII = j2;
        this.LJIIIIZZ = j3;
        this.LJIIIZ = shootWay;
        this.LJIIJ = fragmentId;
        this.LJIIJJI = shoppingExtras;
        this.LJIIL = promotionId;
        this.LJIILIIL = trackExtras;
        this.LJIILJJIL = cover;
    }
}
