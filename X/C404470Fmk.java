package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fmk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404470Fmk {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public C404480Fml LIZ;

    @SerializedName("real_queries")
    public List<String> LIZIZ;

    @SerializedName("request_hit_security")
    public Boolean LIZJ;

    @SerializedName("status")
    public Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404470Fmk)) {
            return false;
        }
        C404470Fmk c404470Fmk = (C404470Fmk) obj;
        return Intrinsics.areEqual(this.LIZ, c404470Fmk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c404470Fmk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c404470Fmk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c404470Fmk.LIZLLL);
    }

    public final int hashCode() {
        C404480Fml c404480Fml = this.LIZ;
        int iHashCode = (c404480Fml == null ? 0 : c404480Fml.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.LIZLLL;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MetaStatus(extra=");
        sb.append(this.LIZ);
        sb.append(", realQueries=");
        sb.append(this.LIZIZ);
        sb.append(", requestHitSecurity=");
        sb.append(this.LIZJ);
        sb.append(", status=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C404480Fml LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZJ() {
        return this.LIZJ;
    }

    public C404470Fmk() {
        this(null, null, null, null);
    }

    public C404470Fmk(C404480Fml c404480Fml, List<String> list, Boolean bool, Integer num) {
        this.LIZ = c404480Fml;
        this.LIZIZ = list;
        this.LIZJ = bool;
        this.LIZLLL = num;
    }
}
