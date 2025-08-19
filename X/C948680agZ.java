package X;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0agZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C948680agZ implements Cloneable {

    @SerializedName("ticket_id")
    public final Long a;

    @SerializedName("cover_image")
    public final IImageModel b;

    @SerializedName("vertical_cover_image")
    public final IImageModel c;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String d;

    @SerializedName("show_start_time")
    public final Long e;

    @SerializedName("early_bird_price")
    public final C948770agi f;

    @SerializedName("full_price")
    public final C948770agi g;

    @SerializedName("activity_price")
    public final C948770agi h;

    @SerializedName("relation_type")
    public Long i;

    @SerializedName("ticket_id_str")
    public final String j;

    @SerializedName("room_id_str")
    public final String k;

    @SerializedName("ticket_panel_six_jump_url")
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("ticket_panel_jump_url")
    public final String f2751m;

    @SerializedName("prepay_cashier_jump_url")
    public final String n;

    public final C948770agi LIZ() {
        return this.h;
    }

    public final IImageModel LIZIZ() {
        return this.b;
    }

    public final C948770agi LIZJ() {
        return this.f;
    }

    public final C948770agi LJFF() {
        return this.g;
    }

    public final String LJII() {
        return this.n;
    }

    public final Long LJIIIIZZ() {
        return this.i;
    }

    public final String LJIIIZ() {
        return this.k;
    }

    public final Long LJIIJJI() {
        return this.e;
    }

    public final String LJIILIIL() {
        return this.j;
    }

    public final String LJIILL() {
        return this.f2751m;
    }

    public final String LJIIZILJ() {
        return this.d;
    }

    public final IImageModel LJIJJ() {
        return this.c;
    }

    public final Object clone() {
        return super.clone();
    }

    public C948680agZ() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void LJIJJLI(Long l) {
        this.i = l;
    }

    public C948680agZ(Long l, IImageModel iImageModel, IImageModel iImageModel2, String str, Long l2, C948770agi c948770agi, C948770agi c948770agi2, C948770agi c948770agi3, Long l3, String str2, String str3, String str4, String str5, String str6) {
        this.a = l;
        this.b = iImageModel;
        this.c = iImageModel2;
        this.d = str;
        this.e = l2;
        this.f = c948770agi;
        this.g = c948770agi2;
        this.h = c948770agi3;
        this.i = l3;
        this.j = str2;
        this.k = str3;
        this.l = str4;
        this.f2751m = str5;
        this.n = str6;
    }
}
