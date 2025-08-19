package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.17PC, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17PC {

    @SerializedName("enable")
    public final boolean LIZ = true;

    @SerializedName("introduce_title")
    public final String LIZIZ = "礼物声音/震动说明";

    @SerializedName("introduce_desc")
    public final String LIZJ = "部分礼物特效会有声音/震动效果，关闭后，所有礼物均会静音并关闭震动";

    @SerializedName("alert_title")
    public final String LIZLLL = "关闭礼物声音/震动";

    @SerializedName("alert_desc")
    public final String LJ = "关闭后所有人（包括自己）送出的礼物均会静音并关闭震动。是否确认关闭？";

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }
}
