package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0khC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1333470khC {
    public final String LIZ;
    public final LogPbBean LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1333470khC)) {
            return false;
        }
        C1333470khC c1333470khC = (C1333470khC) obj;
        return Intrinsics.areEqual(this.LIZ, c1333470khC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1333470khC.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1333470khC.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        LogPbBean logPbBean = this.LIZIZ;
        int iHashCode2 = (iHashCode + (logPbBean == null ? 0 : logPbBean.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicSearchMobParams(searchId=");
        sb.append(this.LIZ);
        sb.append(", logPbBean=");
        sb.append(this.LIZIZ);
        sb.append(", imprId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1333470khC(LogPbBean logPbBean, String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = logPbBean;
        this.LIZJ = str2;
    }
}
