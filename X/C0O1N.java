package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O1N, reason: invalid class name */
/* loaded from: classes7.dex */
public class C0O1N {

    @SerializedName("view_type")
    public final String LIZ;

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LIZIZ;

    @SerializedName("unique_id")
    public final String LIZJ;

    @SerializedName("ui_params")
    public final C617000O1v LIZLLL;

    @SerializedName("layout_params")
    public final JsonObject LJ;

    public final JsonObject LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final C617000O1v LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public AbstractC616920O1n<? extends View, ? extends ViewGroup.LayoutParams> LJFF(C0O1N c0o1n, List<? extends C0O1N> siblings) {
        String str;
        C617000O1v c617000O1v;
        C0O1U c0o1uLIZJ;
        AbstractC616910O1m abstractC616910O1mLIZ;
        Intrinsics.checkNotNullParameter(siblings, "siblings");
        int i = C0O1M.LIZ;
        Intrinsics.checkNotNullParameter(this, "dto");
        String str2 = this.LIZ;
        if (str2 != null && (str = this.LIZJ) != null && (c617000O1v = this.LIZLLL) != null) {
            C0O1Z uiParam = c617000O1v.LIZIZ();
            if (c0o1n != null && (c0o1uLIZJ = C0O1L.LIZIZ.LIZJ(c0o1n.LJ())) != null && (abstractC616910O1mLIZ = c0o1uLIZJ.LIZ(this, siblings)) != null) {
                C0O1L c0o1l = C0O1L.LIZIZ;
                String str3 = this.LIZIZ;
                if (str3 == null) {
                    str3 = "";
                }
                c0o1l.getClass();
                Intrinsics.checkNotNullParameter(uiParam, "uiParam");
                Function4 function4 = (Function4) ((Map) c0o1l.LIZ.getValue()).get(str2);
                if (function4 == null) {
                    if (!C0O03.LIZ) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("view creator not found for viewType ");
                        sb.append(str2);
                        StringBuilderCache.release(sb);
                    }
                } else {
                    return (AbstractC616920O1n) function4.invoke(str, str3, uiParam, abstractC616910O1mLIZ);
                }
            }
        }
        return null;
    }

    public C0O1N(String str, String str2, String str3, C617000O1v c617000O1v, JsonObject jsonObject) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = c617000O1v;
        this.LJ = jsonObject;
    }
}
