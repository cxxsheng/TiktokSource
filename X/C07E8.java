package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;

/* renamed from: X.07E8, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07E8 {

    @SerializedName("type")
    public int LIZ;

    @SerializedName(Scene.SCENE_SERVICE)
    public int LIZIZ;

    @SerializedName("icon")
    public ImageModel LIZJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public Text LIZLLL;

    @SerializedName("sub_title")
    public Text LJ;

    @SerializedName("button_text")
    public List<String> LJFF;

    @SerializedName("extra_message")
    public Text LJI;

    @SerializedName("business_info")
    public Map<String, String> LJII;

    @SerializedName("schema")
    public String LJIIIIZZ;

    @SerializedName("buttons")
    public List<C07E9> LJIIIZ;

    public final Map<String, String> LIZ() {
        return this.LJII;
    }

    public final List<String> LIZIZ() {
        return this.LJFF;
    }

    public final List<C07E9> LIZJ() {
        return this.LJIIIZ;
    }

    public final Text LIZLLL() {
        return this.LJI;
    }

    public final ImageModel LJ() {
        return this.LIZJ;
    }

    public final int LJFF() {
        return this.LIZIZ;
    }

    public final String LJI() {
        return this.LJIIIIZZ;
    }

    public final Text LJII() {
        return this.LJ;
    }

    public final Text LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final int LJIIIZ() {
        return this.LIZ;
    }
}
