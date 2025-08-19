package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0vlQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758930vlQ implements InterfaceC19626311jm {
    public static final /* synthetic */ int LIZIZ = 0;
    public final JSONObject LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1758930vlQ) && Intrinsics.areEqual(this.LIZ, ((C1758930vlQ) obj).LIZ);
    }

    public final int hashCode() {
        JSONObject jSONObject = this.LIZ;
        if (jSONObject == null) {
            return 0;
        }
        return jSONObject.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewCommentButtonState(nodeData=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1758930vlQ() {
        this(null);
    }

    public C1758930vlQ(JSONObject jSONObject) {
        this.LIZ = jSONObject;
    }
}
