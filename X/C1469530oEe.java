package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0oEe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1469530oEe {

    @SerializedName("entrances")
    public List<C1469540oEf> LIZ;

    public final List<C1469540oEf> LIZ() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MgEntranceInfoResponse(entranceInfoList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
