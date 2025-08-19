package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.List;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h3V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1193540h3V {
    public final Triple<Integer, Integer, Integer> LIZ;
    public final List<FeedStructModel> LIZIZ;
    public final JsonObject LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1193540h3V)) {
            return false;
        }
        C1193540h3V c1193540h3V = (C1193540h3V) obj;
        return Intrinsics.areEqual(this.LIZ, c1193540h3V.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1193540h3V.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1193540h3V.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<FeedStructModel> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        JsonObject jsonObject = this.LIZJ;
        return iHashCode2 + (jsonObject != null ? jsonObject.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChannelCache(positionInfo=");
        sb.append(this.LIZ);
        sb.append(", feedStructModels=");
        sb.append(this.LIZIZ);
        sb.append(", businessConfigJson=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1193540h3V(Triple<Integer, Integer, Integer> positionInfo, List<FeedStructModel> list, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(positionInfo, "positionInfo");
        this.LIZ = positionInfo;
        this.LIZIZ = list;
        this.LIZJ = jsonObject;
    }
}
