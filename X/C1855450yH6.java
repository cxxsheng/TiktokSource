package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yH6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855450yH6 {

    @SerializedName("need_high_confidence")
    public final boolean LIZ;

    @SerializedName("uid_frequency")
    public final int LIZIZ;

    @SerializedName("content_text")
    public final String LIZJ;

    @SerializedName("action_text")
    public final String LIZLLL;

    @SerializedName("schema_key")
    public final String LJ;

    @SerializedName("fallback_schema_key")
    public final String LJFF;

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LJI;

    @SerializedName("params")
    public final Map<String, String> LJII;

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final Map<String, String> LJ() {
        return this.LJII;
    }

    public final String LJFF() {
        return this.LJI;
    }

    public final String LJI() {
        return this.LJ;
    }

    public final int LJII() {
        return this.LIZIZ;
    }

    public C1855450yH6() {
        this(true, 10, "和朋友春节聊天开红包，", "邀请对方", "education_panel_schema", "education_panel_schema", "", null);
    }

    public C1855450yH6(boolean z, int i, String contentText, String actionText, String schemaKey, String fallBackSchemaKey, String scene, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(contentText, "contentText");
        Intrinsics.checkNotNullParameter(actionText, "actionText");
        Intrinsics.checkNotNullParameter(schemaKey, "schemaKey");
        Intrinsics.checkNotNullParameter(fallBackSchemaKey, "fallBackSchemaKey");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = contentText;
        this.LIZLLL = actionText;
        this.LJ = schemaKey;
        this.LJFF = fallBackSchemaKey;
        this.LJI = scene;
        this.LJII = map;
    }
}
