package X;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0fnq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1145390fnq {

    @SerializedName("popup_type")
    public final int LIZ;

    @SerializedName("inviter_avatar")
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ;

    @SerializedName("text")
    public final String LIZLLL;

    @SerializedName("amount")
    public final String LJ;

    @SerializedName("unit")
    public final String LJFF;

    @SerializedName("button_text")
    public final String LJI;

    @SerializedName("jump_link")
    public final String LJII;

    @SerializedName("foot_text")
    public final String LJIIIIZZ;

    @SerializedName("foot_jump_link")
    public final String LJIIIZ;

    @SerializedName("log_extra")
    public final JsonElement LJIIJ;

    @SerializedName("log_event_info")
    public final C1143180fkH LJIIJJI;

    @SerializedName("inviter")
    public final C1145410fns LJIIL;

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LJIIIZ;
    }

    public final String LJ() {
        return this.LJIIIIZZ;
    }

    public final C1145410fns LJFF() {
        return this.LJIIL;
    }

    public final String LJI() {
        return this.LJII;
    }

    public final C1143180fkH LJII() {
        return this.LJIIJJI;
    }

    public final JsonElement LJIIIIZZ() {
        return this.LJIIJ;
    }

    public final int LJIIIZ() {
        return this.LIZ;
    }

    public final String LJIIJ() {
        return this.LIZLLL;
    }

    public final String LJIIJJI() {
        return this.LIZJ;
    }

    public final String LJIIL() {
        return this.LJFF;
    }

    public C1145390fnq() {
        this(0, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public C1145390fnq(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, JsonElement jsonElement, C1143180fkH c1143180fkH, C1145410fns c1145410fns) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = str7;
        this.LJIIIIZZ = str8;
        this.LJIIIZ = str9;
        this.LJIIJ = jsonElement;
        this.LJIIJJI = c1143180fkH;
        this.LJIIL = c1145410fns;
    }
}
