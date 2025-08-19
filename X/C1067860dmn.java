package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.global.config.settings.pojo.ResourceMaterialKt;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dmn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1067860dmn {

    @SerializedName("start_time")
    public long LIZ;

    @SerializedName("end_time")
    public long LIZIZ;

    @SerializedName("multi_btn")
    public C1034490cuy[] LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1067860dmn)) {
            return false;
        }
        C1067860dmn c1067860dmn = (C1067860dmn) obj;
        return this.LIZ == c1067860dmn.LIZ && this.LIZIZ == c1067860dmn.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1067860dmn.LIZJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int i2 = (i + ((int) ((j2 >>> 32) ^ j2))) * 31;
        C1034490cuy[] c1034490cuyArr = this.LIZJ;
        return i2 + (c1034490cuyArr == null ? 0 : Arrays.hashCode(c1034490cuyArr));
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final C1034490cuy[] LIZIZ() {
        return this.LIZJ;
    }

    public final long LIZJ() {
        return this.LIZ;
    }

    public C1067860dmn() {
        this(0L, 0L, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ResourceMaterialKt.getFormatTime(this.LIZ));
        sb.append('~');
        sb.append(ResourceMaterialKt.getFormatTime(this.LIZIZ));
        return StringBuilderCache.release(sb);
    }

    public C1067860dmn(long j, long j2, C1034490cuy[] c1034490cuyArr) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = c1034490cuyArr;
    }
}
