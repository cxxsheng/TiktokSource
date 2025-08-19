package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fzx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412660Fzx {

    @SerializedName("enable_mix_on_page")
    public final List<String> LIZ;

    @SerializedName("guide_ui_type")
    public final String LIZIZ;

    @SerializedName("mix_agent_info")
    public final JsonObject LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C412660Fzx)) {
            return false;
        }
        C412660Fzx c412660Fzx = (C412660Fzx) obj;
        return Intrinsics.areEqual(this.LIZ, c412660Fzx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c412660Fzx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c412660Fzx.LIZJ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        JsonObject jsonObject = this.LIZJ;
        return iHashCode2 + (jsonObject != null ? jsonObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MixConfig(enableMixOnPage=");
        sb.append(this.LIZ);
        sb.append(", guideUiType=");
        sb.append(this.LIZIZ);
        sb.append(", mixAgentInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final JsonObject LIZJ() {
        return this.LIZJ;
    }

    public C412660Fzx() {
        this(null, null, null);
    }

    public C412660Fzx(List<String> list, String str, JsonObject jsonObject) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = jsonObject;
    }
}
