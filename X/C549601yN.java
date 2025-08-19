package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01yN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C549601yN {

    @SerializedName("page")
    public final String LIZ;

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LIZIZ;

    @SerializedName("action_type")
    public final Integer LIZJ;

    @SerializedName("key_set")
    public final List<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C549601yN)) {
            return false;
        }
        C549601yN c549601yN = (C549601yN) obj;
        return Intrinsics.areEqual(this.LIZ, c549601yN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c549601yN.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c549601yN.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c549601yN.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        List<String> list = this.LIZLLL;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TraceItemInfo(page=");
        sb.append(this.LIZ);
        sb.append(", scene=");
        sb.append(this.LIZIZ);
        sb.append(", actionType=");
        sb.append(this.LIZJ);
        sb.append(", keySet=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C549601yN() {
        this(null, null, null, null);
    }

    public C549601yN(String str, String str2, Integer num, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = list;
    }
}
