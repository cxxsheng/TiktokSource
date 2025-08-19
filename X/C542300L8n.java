package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L8n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C542300L8n {
    public final String LIZ;
    public final String LIZIZ;
    public final UrlModel LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C542300L8n)) {
            return false;
        }
        C542300L8n c542300L8n = (C542300L8n) obj;
        return Intrinsics.areEqual(this.LIZ, c542300L8n.LIZ) && Intrinsics.areEqual(this.LIZIZ, c542300L8n.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c542300L8n.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel = this.LIZJ;
        return iHashCode2 + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareNoticeData(noticeId=");
        sb.append(this.LIZ);
        sb.append(", externalText=");
        sb.append(this.LIZIZ);
        sb.append(", imgUrl=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C542300L8n() {
        this(null, null, null);
    }

    public C542300L8n(String str, String str2, UrlModel urlModel) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = urlModel;
    }
}
