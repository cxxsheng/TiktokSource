package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01ON, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01ON {
    public static final /* synthetic */ int LIZLLL = 0;

    @SerializedName("data")
    public final C01OP LIZ;

    @SerializedName("status_code")
    public final Integer LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, Object> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01ON)) {
            return false;
        }
        C01ON c01on = (C01ON) obj;
        c01on.getClass();
        return Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.LIZIZ, c01on.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01on.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Map<String, Object> map = this.LIZJ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlatformDataModelResponse(data=");
        sb.append((Object) null);
        sb.append(", statusCode=");
        sb.append(this.LIZIZ);
        sb.append(", extra=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public C01ON() {
        this(null, null, null);
    }

    public C01ON(C01OP c01op, Integer num, Map<String, ? extends Object> map) {
        this.LIZIZ = num;
        this.LIZJ = map;
    }
}
