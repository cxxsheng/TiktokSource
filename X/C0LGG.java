package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LGG, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LGG {
    public static final /* synthetic */ int LJIIIZ = 0;

    @SerializedName("share_context_version")
    public int LIZ;

    @SerializedName("video_id")
    public String LIZIZ;

    @SerializedName("jump_url")
    public String LIZJ;

    @SerializedName("aweme_media_type")
    public int LIZLLL;

    @SerializedName("extra_msg")
    public String LJ;

    @SerializedName("open_platform_share_data")
    public String LJFF;

    @SerializedName("can_callback_item_id")
    public boolean LJI;

    @SerializedName("publish_item_id")
    public String LJII;

    @SerializedName("open_extra_data")
    public C0LI7 LJIIIIZZ;

    public final void LJIIJ() {
        this.LJI = true;
    }

    public final void LJIILLIIL() {
        this.LIZ = 1;
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final C0LI7 LJ() {
        return this.LJIIIIZZ;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public final String LJI() {
        return this.LJII;
    }

    public final int LJII() {
        return this.LIZ;
    }

    public final String LJIIIIZZ() {
        return this.LIZIZ;
    }

    public final String LJIJ() {
        String json = GsonUtil.toJson(this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public final void LJIIIZ(int i) {
        this.LIZLLL = i;
    }

    public final void LJIIJJI(String str) {
        this.LJ = str;
    }

    public final void LJIIL(String str) {
        this.LIZJ = str;
    }

    public final void LJIILIIL(C0LI7 c0li7) {
        this.LJIIIIZZ = c0li7;
    }

    public final void LJIILJJIL(String str) {
        this.LJFF = str;
    }

    public final void LJIILL(String str) {
        this.LJII = str;
    }

    public final void LJIIZILJ(String str) {
        this.LIZIZ = str;
    }
}
