package X;

import com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplatePreloadInfo;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* renamed from: X.0DjH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C351360DjH {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("area")
    public Map<String, ? extends List<SlcTemplatePreloadInfo>> LIZIZ;

    @SerializedName(Scene.SCENE_SERVICE)
    public final Map<String, List<C351380DjJ>> LIZJ;

    public final Map<String, List<SlcTemplatePreloadInfo>> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final Map<String, List<C351380DjJ>> LIZJ() {
        return this.LIZJ;
    }
}
