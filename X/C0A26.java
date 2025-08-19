package X;

import com.bytedance.android.live.api.IImageModel;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.0A26, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A26 {

    @SerializedName("id")
    public final Long LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("image")
    public final IImageModel LIZJ;

    @SerializedName("height")
    public final Long LIZLLL;

    @SerializedName("width")
    public final Long LJ;

    @SerializedName("schema_url")
    public final String LJFF;

    @SerializedName("action_type")
    public final Long LJI;

    @SerializedName("banner_type")
    public final Long LJII;

    @SerializedName("priority")
    public final Long LJIIIIZZ;

    @SerializedName("text")
    public final String LJIIIZ;

    @SerializedName("frame_type")
    public final Long LJIIJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJIIJJI;

    @SerializedName("status")
    public final Long LJIIL;

    @SerializedName("uid")
    public final Long LJIILIIL;

    @SerializedName("room_id")
    public final Long LJIILJJIL;

    @SerializedName("appointment_start_timestamp")
    public final Long LJIILL;

    @SerializedName("appointment_end_timestamp")
    public final Long LJIILLIIL;

    @SerializedName("appointment_id")
    public final Long LJIIZILJ;

    @SerializedName("tracking_type")
    public final List<String> LJIJ;

    @SerializedName("tracking_type_array")
    public final List<String> LJIJI;

    @SerializedName("open_id")
    public final String LJIJJ;

    public final IImageModel LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public C0A26() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public C0A26(Long l, String str, IImageModel iImageModel, Long l2, Long l3, String str2, Long l4, Long l5, Long l6, String str3, Long l7, String str4, Long l8, Long l9, Long l10, Long l11, Long l12, Long l13, List<String> list, List<String> list2, String str5) {
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = iImageModel;
        this.LIZLLL = l2;
        this.LJ = l3;
        this.LJFF = str2;
        this.LJI = l4;
        this.LJII = l5;
        this.LJIIIIZZ = l6;
        this.LJIIIZ = str3;
        this.LJIIJ = l7;
        this.LJIIJJI = str4;
        this.LJIIL = l8;
        this.LJIILIIL = l9;
        this.LJIILJJIL = l10;
        this.LJIILL = l11;
        this.LJIILLIIL = l12;
        this.LJIIZILJ = l13;
        this.LJIJ = list;
        this.LJIJI = list2;
        this.LJIJJ = str5;
    }
}
