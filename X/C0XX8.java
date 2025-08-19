package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XX8, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0XX8 {

    @SerializedName("style")
    public int LIZ;

    @SerializedName("host_image_url")
    public final C0XXA LJ;

    @SerializedName("icon_position")
    public final int LJFF;

    @SerializedName("guide_icon_url")
    public final C0XX9 LJI;

    @SerializedName("selected_guide_icon_url")
    public final C0XXB LJII;

    @SerializedName("host_image_res")
    public int LJIIIIZZ;

    @SerializedName("guide_icon_res")
    public int LJIIIZ;

    @SerializedName("items")
    public List<? extends C0XX8> LJIIL;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZIZ = "";

    @SerializedName("selected_title")
    public String LIZJ = "";

    @SerializedName("sub_title")
    public String LIZLLL = "";

    @SerializedName("schema")
    public final String LJIIJ = "";

    @SerializedName("tab_id")
    public String LJIIJJI = "";

    public final C0XXA LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LJFF;
    }

    public final C0XX9 LIZJ() {
        return this.LJI;
    }

    public final List<C0XX8> LIZLLL() {
        return this.LJIIL;
    }

    public final String LJ() {
        return this.LJIIJ;
    }

    public final C0XXB LJFF() {
        return this.LJII;
    }

    public final String LJI() {
        return this.LIZJ;
    }

    public final int LJII() {
        return this.LIZ;
    }

    public final String LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final String LJIIIZ() {
        return this.LJIIJJI;
    }

    public final String LJIIJ() {
        return this.LIZIZ;
    }

    public Map<String, Object> LJIIJJI() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("style", Integer.valueOf(this.LIZ));
        if (this.LIZIZ.length() > 0) {
            linkedHashMap.put(MiPushMessage.KEY_TITLE, this.LIZIZ);
        }
        if (this.LIZJ.length() > 0) {
            linkedHashMap.put("selected_title", this.LIZJ);
        }
        if (this.LIZLLL.length() > 0) {
            linkedHashMap.put("sub_title", this.LIZLLL);
        }
        C0XXA c0xxa = this.LJ;
        if (c0xxa != null) {
            linkedHashMap.put("host_image_url", c0xxa);
        }
        linkedHashMap.put("icon_position", Integer.valueOf(this.LJFF));
        C0XX9 c0xx9 = this.LJI;
        if (c0xx9 != null) {
            linkedHashMap.put("guide_icon_url", c0xx9);
        }
        C0XXB c0xxb = this.LJII;
        if (c0xxb != null) {
            linkedHashMap.put("selected_guide_icon_url", c0xxb);
        }
        linkedHashMap.put("host_image_res", Integer.valueOf(this.LJIIIIZZ));
        linkedHashMap.put("iconRes", Integer.valueOf(this.LJIIIZ));
        if (this.LJIIJ.length() > 0) {
            linkedHashMap.put("schema", this.LJIIJ);
        }
        if (this.LJIIJJI.length() > 0) {
            linkedHashMap.put("tabId", this.LJIIJJI);
        }
        List<? extends C0XX8> list = this.LJIIL;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            linkedHashMap.put("items", list);
        }
        return linkedHashMap;
    }
}
