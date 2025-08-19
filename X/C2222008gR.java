package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08gR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2222008gR {

    @SerializedName("id")
    public long LIZ;

    @SerializedName("item_id")
    public long LIZIZ;

    @SerializedName("avatar")
    public UrlModel LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2222008gR)) {
            return false;
        }
        C2222008gR c2222008gR = (C2222008gR) obj;
        return this.LIZ == c2222008gR.LIZ && this.LIZIZ == c2222008gR.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2222008gR.LIZJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int i2 = (i + ((int) ((j2 >>> 32) ^ j2))) * 31;
        UrlModel urlModel = this.LIZJ;
        return i2 + (urlModel == null ? 0 : urlModel.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AuthorInfo(id=");
        sb.append(this.LIZ);
        sb.append(", itemId=");
        sb.append(this.LIZIZ);
        sb.append(", avatar=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2222008gR() {
        this(0L, 0L, null);
    }

    public C2222008gR(long j, long j2, UrlModel urlModel) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = urlModel;
    }
}
