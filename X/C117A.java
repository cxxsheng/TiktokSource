package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.model.CloseFriendRelationStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.117A, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C117A {
    public final String LIZ;
    public final CloseFriendRelationStatus LIZIZ;
    public final CloseFriendRelationStatus LIZJ;
    public final C113X LIZLLL;
    public final String LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{uid:");
        sb.append(this.LIZ);
        sb.append(", value:");
        sb.append(this.LIZIZ.getValue());
        sb.append("->");
        sb.append(this.LIZJ.getValue());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C117A(String uid, CloseFriendRelationStatus from, CloseFriendRelationStatus to, C113X sceneInfo, String str) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        this.LIZ = uid;
        this.LIZIZ = from;
        this.LIZJ = to;
        this.LIZLLL = sceneInfo;
        this.LJ = str;
    }
}
