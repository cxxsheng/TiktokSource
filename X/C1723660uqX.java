package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* renamed from: X.0uqX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1723660uqX {

    @SerializedName("component_id")
    public String LIZ;

    @SerializedName("component_group")
    public String LIZIZ;

    @SerializedName(Scene.SCENE_SERVICE)
    public String LIZJ;

    @SerializedName("conversation_type")
    public Integer LIZLLL;

    @SerializedName("conversation_id")
    public String LJ;

    @SerializedName("conversation_short_id")
    public Long LJFF;

    @SerializedName("to_sec_user_id")
    public String LJI;

    @SerializedName("component_extra")
    public Map<String, String> LJII;

    @SerializedName("menu_click_info")
    public C1723600uqR LJIIIIZZ;

    @SerializedName("plus_panel_click_info")
    public C1723690uqa LJIIIZ;

    public C1723660uqX() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public C1723660uqX(String str, String str2, String str3, Integer num, String str4, Long l, String str5, Map<String, String> map, C1723600uqR c1723600uqR, C1723690uqa c1723690uqa) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = num;
        this.LJ = str4;
        this.LJFF = l;
        this.LJI = str5;
        this.LJII = map;
        this.LJIIIIZZ = c1723600uqR;
        this.LJIIIZ = c1723690uqa;
    }
}
