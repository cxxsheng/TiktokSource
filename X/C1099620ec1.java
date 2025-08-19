package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ec1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1099620ec1 {
    public static final /* synthetic */ int LJFF = 0;

    @SerializedName("pigeon_service_entity_id")
    public String LIZ = "";

    @SerializedName("service_entity_logo")
    public String LIZIZ = "";

    @SerializedName("service_entity_name")
    public String LIZJ = "";

    @SerializedName("biz_service_entity_id")
    public String LIZLLL = "";

    @SerializedName("ext")
    public JSONObject LJ;

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final JSONObject LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ServiceEntityInfo(pigeonServiceEntityID='");
        sb.append(this.LIZ);
        sb.append("', serviceEntityLogo='");
        sb.append(this.LIZIZ);
        sb.append("', serviceEntityName='");
        sb.append(this.LIZJ);
        sb.append("', bizServiceEntityID='");
        sb.append(this.LIZLLL);
        sb.append("', ext=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJI(JSONObject jSONObject) {
        this.LJ = jSONObject;
    }

    public final void LJFF(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZLLL = str;
    }

    public final void LJII(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ = str;
    }

    public final void LJIIIIZZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    public final void LJIIIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZJ = str;
    }
}
