package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.data.ActivityPKConf")
/* renamed from: X.0AXB, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AXB {

    @SerializedName("activity_name")
    public String LIZ;

    @SerializedName("start_time")
    public long LIZIZ;

    @SerializedName("end_time")
    public long LIZJ;

    @SerializedName("display_tab_text")
    public Text LIZLLL;

    @SerializedName("display_tab_images")
    public List<ImageModel> LJ;

    @SerializedName("search_tab_text")
    public String LJFF;

    @SerializedName("rule_page_url")
    public String LJI;

    @SerializedName("random_battle_button_image")
    public ImageModel LJII;

    @SerializedName("random_battle_button_text")
    public String LJIIIIZZ;

    @SerializedName("invite_battle_button_image")
    public ImageModel LJIIIZ;

    @SerializedName("invite_battle_button_text")
    public String LJIIJ;

    @SerializedName("back_ground_images")
    public List<ImageModel> LJIIJJI;

    @SerializedName("top_right_image")
    public ImageModel LJIIL;

    @SerializedName("top_right_image_tab_url")
    public String LJIILIIL;

    @SerializedName("history_page_url")
    public String LJIILJJIL;

    @SerializedName("step")
    public String LJIILL;
}
