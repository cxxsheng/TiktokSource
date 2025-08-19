package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ASt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267280ASt {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public C267280ASt(long j, String commenterNickName, String commenterUserId, String commentContent) {
        Intrinsics.checkNotNullParameter(commenterNickName, "commenterNickName");
        Intrinsics.checkNotNullParameter(commenterUserId, "commenterUserId");
        Intrinsics.checkNotNullParameter(commentContent, "commentContent");
        this.LIZ = j;
        this.LIZIZ = commenterNickName;
        this.LIZJ = commenterUserId;
        this.LIZLLL = commentContent;
    }
}
