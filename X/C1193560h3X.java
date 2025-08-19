package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h3X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1193560h3X {
    public final List<FeedStructModel> LIZ;
    public final C1193570h3Y LIZIZ;
    public final JsonObject LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1193560h3X)) {
            return false;
        }
        C1193560h3X c1193560h3X = (C1193560h3X) obj;
        return Intrinsics.areEqual(this.LIZ, c1193560h3X.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1193560h3X.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1193560h3X.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        JsonObject jsonObject = this.LIZJ;
        return iHashCode + (jsonObject == null ? 0 : jsonObject.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HotSpotChannelCacheData(feedStructs=");
        sb.append(this.LIZ);
        sb.append(", positionInfo=");
        sb.append(this.LIZIZ);
        sb.append(", businessConfig=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1193560h3X(List<FeedStructModel> feedStructs, C1193570h3Y positionInfo, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(feedStructs, "feedStructs");
        Intrinsics.checkNotNullParameter(positionInfo, "positionInfo");
        this.LIZ = feedStructs;
        this.LIZIZ = positionInfo;
        this.LIZJ = jsonObject;
    }
}
