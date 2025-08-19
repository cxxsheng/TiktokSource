package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.0oEf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1469540oEf {

    @SerializedName("cu")
    public long LJII;

    @SerializedName("uv")
    public long LJIIIIZZ;

    @SerializedName("user_avatars")
    public List<String> LJIIIZ;

    @SerializedName("tags")
    public List<String> LJIIJ;

    @SerializedName("disable_entrance")
    public boolean LJIIJJI;

    @SerializedName("timestamp")
    public long LJIIL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LJIILLIIL;

    @SerializedName("click_nature")
    public String LJIIZILJ;

    @SerializedName("mp_id")
    public String LIZ = "";

    @SerializedName("name")
    public String LIZIZ = "";

    @SerializedName("icon_url")
    public String LIZJ = "";

    @SerializedName("schema_url")
    public String LIZLLL = "";

    @SerializedName("image_url")
    public String LJ = "";

    @SerializedName("summary")
    public String LJFF = "";

    @SerializedName("game_type")
    public int LJI = 1;

    @SerializedName("room_id")
    public String LJIILIIL = "";

    @SerializedName("start_id")
    public String LJIILJJIL = "";

    @SerializedName("task_id")
    public String LJIILL = "";

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LJIIZILJ;
    }

    public final long LIZJ() {
        return this.LJII;
    }

    public final boolean LIZLLL() {
        return this.LJIIJJI;
    }

    public final String LJ() {
        return this.LJIILLIIL;
    }

    public final int LJFF() {
        return this.LJI;
    }

    public final String LJI() {
        return this.LIZJ;
    }

    public final String LJII() {
        return this.LIZIZ;
    }

    public final String LJIIIIZZ() {
        return this.LJFF;
    }

    public final List<String> LJIIIZ() {
        return this.LJIIJ;
    }

    public final String LJIIJ() {
        return this.LJIILL;
    }

    public final long LJIIJJI() {
        return this.LJIIIIZZ;
    }

    public final List<String> LJIIL() {
        return this.LJIIIZ;
    }

    public final String toString() {
        return "MgEntranceInfo(appId='" + this.LIZ + "', name='" + this.LIZIZ + "', iconUrl='" + this.LIZJ + "', schemaUrl='" + this.LIZLLL + "', imageUrl='" + this.LJ + "', summary='" + this.LJFF + "', currentUsers=" + this.LJII + ", uniqueVisitor=" + this.LJIIIIZZ + ", userAvatars=" + this.LJIIIZ + ", tags=" + this.LJIIJ + ", disableEntrance=" + this.LJIIJJI + ", timestamp=" + this.LJIIL + ", roomId='" + this.LJIILIIL + "', startId='" + this.LJIILJJIL + "', extra=" + this.LJIILLIIL + ')';
    }
}
