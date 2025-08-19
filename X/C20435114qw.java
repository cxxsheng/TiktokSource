package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.14qw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20435114qw {
    public final boolean LIZ;
    public final List<Message> LIZIZ;
    public final boolean LIZJ;
    public final JSONObject LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20435114qw)) {
            return false;
        }
        C20435114qw c20435114qw = (C20435114qw) obj;
        return this.LIZ == c20435114qw.LIZ && Intrinsics.areEqual(this.LIZIZ, c20435114qw.LIZIZ) && this.LIZJ == c20435114qw.LIZJ && Intrinsics.areEqual(this.LIZLLL, c20435114qw.LIZLLL);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<Message> list = this.LIZIZ;
        int iHashCode = (((i + (list == null ? 0 : list.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        JSONObject jSONObject = this.LIZLLL;
        return iHashCode + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreLoadResult(isSuccess=");
        sb.append(this.LIZ);
        sb.append(", msgList=");
        sb.append(this.LIZIZ);
        sb.append(", isFromTimeOut=");
        sb.append(this.LIZJ);
        sb.append(", metrics=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20435114qw(boolean z, List<Message> list, boolean z2, JSONObject jSONObject) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = z2;
        this.LIZLLL = jSONObject;
    }
}
