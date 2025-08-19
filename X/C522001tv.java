package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01tv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C522001tv {

    @SerializedName("body")
    public final List<C366201Np> LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C522001tv)) {
            return false;
        }
        C522001tv c522001tv = (C522001tv) obj;
        return Intrinsics.areEqual(this.LIZ, c522001tv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c522001tv.LIZIZ);
    }

    public final int hashCode() {
        List<C366201Np> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EducationBackgroundInfo(infoEntities=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C366201Np> LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C522001tv() {
        this(null, null);
    }

    public C522001tv(List<C366201Np> list, String str) {
        this.LIZ = list;
        this.LIZIZ = str;
    }
}
