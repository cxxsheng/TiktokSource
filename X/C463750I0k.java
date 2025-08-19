package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0I0k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463750I0k {

    @SerializedName("id")
    public String LIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String LIZIZ;

    @SerializedName("open_url")
    public String LIZJ;

    @SerializedName("show_default")
    public Boolean LIZLLL = Boolean.FALSE;

    @SerializedName("index")
    public int LJ;

    @SerializedName("label_text")
    public String LJFF;

    @SerializedName("cover_image")
    public String LJI;
    public String LJII;

    @SerializedName("publisher_info")
    public C463800I0p LJIIIIZZ;

    @SerializedName("live_info")
    public C463770I0m LJIIIZ;

    @SerializedName(Scene.SCENE_SERVICE)
    public String LJIIJ;

    @SerializedName("scene_priority")
    public Integer LJIIJJI;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LJI;
    }

    public final C463770I0m LIZJ() {
        return this.LJIIIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final C463800I0p LJ() {
        return this.LJIIIIZZ;
    }

    public final String LJFF() {
        return this.LJIIJ;
    }

    public final void LJI(String str) {
        this.LJI = str;
    }

    public final void LJII(String str) {
        this.LIZJ = str;
    }
}
