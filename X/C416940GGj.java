package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GGj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C416940GGj {
    public final List<? extends UrlModel> LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C416940GGj)) {
            return false;
        }
        C416940GGj c416940GGj = (C416940GGj) obj;
        return Intrinsics.areEqual(this.LIZ, c416940GGj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c416940GGj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c416940GGj.LIZJ);
    }

    public final int hashCode() {
        List<? extends UrlModel> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RetryInputInfoVO(imageRetryResourceList=");
        sb.append(this.LIZ);
        sb.append(", reqJson=");
        sb.append(this.LIZIZ);
        sb.append(", retryTaskId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C416940GGj() {
        this(null, null, null);
    }

    public C416940GGj(List<? extends UrlModel> list, String str, String str2) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
