package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.FeedMedia;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dNB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1051980dNB {
    public final String LIZ;
    public final List<Comment> LIZIZ;
    public final List<FeedMedia> LIZJ;
    public final String LIZLLL;

    public C1051980dNB() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1051980dNB)) {
            return false;
        }
        C1051980dNB c1051980dNB = (C1051980dNB) obj;
        return Intrinsics.areEqual(this.LIZ, c1051980dNB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1051980dNB.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1051980dNB.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1051980dNB.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Comment> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<FeedMedia> list2 = this.LIZJ;
        return ((iHashCode2 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AccessConfig(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", mediaData=");
        sb.append(this.LIZJ);
        sb.append(", sceneType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1051980dNB(String str, List list, List list2, String sceneType, int i) {
        list2 = (i & 4) != 0 ? null : list2;
        sceneType = (i & 8) != 0 ? "flow_image_comment" : sceneType;
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = sceneType;
    }
}
