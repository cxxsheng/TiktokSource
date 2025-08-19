package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Ex, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21294418Ex implements InterfaceC2326081Fud {
    public final long LIZ;

    @SerializedName("session_id")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21294418Ex)) {
            return false;
        }
        C21294418Ex c21294418Ex = (C21294418Ex) obj;
        return this.LIZ == c21294418Ex.LIZ && Intrinsics.areEqual(this.LIZIZ, c21294418Ex.LIZIZ);
    }

    @Override // X.InterfaceC2326081Fud
    public final String getMessageType() {
        return "new_session";
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HistorySystemNewSessionDataItem(id=");
        sb.append(this.LIZ);
        sb.append(", sessionId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2326081Fud
    public final long getId() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2326081Fud
    public final String toJson(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        String json = GsonProtectorUtils.toJson(gson, this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public C21294418Ex(long j, String str) {
        this.LIZ = j;
        this.LIZIZ = str;
    }
}
