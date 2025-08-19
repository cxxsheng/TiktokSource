package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.user.trusted.TrustUserResponseModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VE4, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VE4 {

    @SerializedName("trust_users")
    public final List<TrustUserResponseModel> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0VE4) && Intrinsics.areEqual(this.LIZ, ((C0VE4) obj).LIZ);
    }

    public final int hashCode() {
        List<TrustUserResponseModel> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Data(records=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<TrustUserResponseModel> LIZ() {
        return this.LIZ;
    }

    public C0VE4() {
        this(null);
    }

    public C0VE4(List<TrustUserResponseModel> list) {
        this.LIZ = list;
    }
}
