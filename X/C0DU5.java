package X;

import com.bytedance.android.ec.model.response.LynxCellData;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DU5, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DU5 implements C0DU7 {
    public final LynxCellData a;
    public final Map<String, String> b;

    public /* synthetic */ C0DU5() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DU5)) {
            return false;
        }
        C0DU5 c0du5 = (C0DU5) obj;
        return Intrinsics.areEqual(this.a, c0du5.a) && Intrinsics.areEqual(this.b, c0du5.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Map<String, String> map = this.b;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentLynxCellVO(data=");
        sb.append(this.a);
        sb.append(", trackParams=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0DU5(LynxCellData data, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = data;
        this.b = map;
    }
}
