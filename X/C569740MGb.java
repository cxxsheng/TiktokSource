package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.MsgCardContentConfigModel;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.PhotoDetailContentConfigModel;
import java.util.List;
import java.util.Map;

/* renamed from: X.0MGb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C569740MGb {

    @SerializedName("msg_card_content_config_v2")
    public MsgCardContentConfigModel LIZ;

    @SerializedName("photo_detail_content_config_v2")
    public PhotoDetailContentConfigModel LIZIZ;

    @SerializedName("photo_launch_config_v2")
    public PhotoDetailContentConfigModel LIZJ;

    @SerializedName("style_list_with_count")
    public Map<String, ? extends List<Object>> LIZLLL;

    @SerializedName("image_overwrite")
    public C569730MGa LJ;

    @SerializedName("text_overwrite")
    public C0MI9 LJFF;

    @SerializedName("config_overwrite")
    public C0MGZ LJI = new C0MGZ(Boolean.FALSE, "暂不支持", Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, "暂不支持", Boolean.FALSE, Boolean.FALSE, "暂不支持", 800L, 30, 1500L, "#57161823", "#E6FFFFFF", "#FFFFFFFF", "去合照");

    public final C569730MGa LIZ() {
        return this.LJ;
    }

    public final MsgCardContentConfigModel LIZIZ() {
        return this.LIZ;
    }

    public final C0MGZ LIZJ() {
        return this.LJI;
    }

    public final PhotoDetailContentConfigModel LIZLLL() {
        return this.LIZIZ;
    }

    public final PhotoDetailContentConfigModel LJ() {
        return this.LIZJ;
    }

    public final C0MI9 LJFF() {
        return this.LJFF;
    }

    public final void LJI(MsgCardContentConfigModel msgCardContentConfigModel) {
        this.LIZ = msgCardContentConfigModel;
    }

    public final void LJII(C0MI9 c0mi9) {
        this.LJFF = c0mi9;
    }
}
