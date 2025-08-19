package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.root.ICommentGroupData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0de3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1062440de3 implements ICommentGroupData {
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1062440de3) && Intrinsics.areEqual(this.LIZ, ((C1062440de3) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DanmakuGroupData(sceneId=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.comment.root.ICommentGroupData
    public final String getGroupId() {
        String str = this.LIZ;
        if (str == null) {
            return "";
        }
        return str;
    }

    public C1062440de3(String str) {
        this.LIZ = str;
    }
}
