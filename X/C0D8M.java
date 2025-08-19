package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D8M, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D8M {

    @SerializedName("block")
    public final C319020CVt LIZ;

    @SerializedName(Scene.SCENE_SERVICE)
    public final C0D8N LIZIZ;

    @SerializedName("feed")
    public final List<C0DNM> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0D8M)) {
            return false;
        }
        C0D8M c0d8m = (C0D8M) obj;
        return Intrinsics.areEqual(this.LIZ, c0d8m.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0d8m.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0d8m.LIZJ);
    }

    public final int hashCode() {
        C319020CVt c319020CVt = this.LIZ;
        int iHashCode = (c319020CVt == null ? 0 : c319020CVt.hashCode()) * 31;
        C0D8N c0d8n = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c0d8n == null ? 0 : c0d8n.hashCode())) * 31;
        List<C0DNM> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImpressionRequestData(block=");
        sb.append(this.LIZ);
        sb.append(", scene=");
        sb.append(this.LIZIZ);
        sb.append(", feedList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0D8M() {
        this(new C319020CVt(null), new C0D8N(null), new ArrayList());
    }

    public C0D8M(C319020CVt c319020CVt, C0D8N c0d8n, List<C0DNM> list) {
        this.LIZ = c319020CVt;
        this.LIZIZ = c0d8n;
        this.LIZJ = list;
    }
}
