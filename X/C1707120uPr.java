package X;

import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uPr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1707120uPr {
    public final IMUser LIZ;
    public final long LIZIZ;
    public final C1720340ulB LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final int hashCode() {
        String text;
        int iHashCode;
        String uid;
        C1720340ulB c1720340ulB = this.LIZJ;
        if (c1720340ulB != null) {
            text = c1720340ulB.getText();
        } else {
            text = null;
        }
        int iHashCode2 = 0;
        if (text != null) {
            iHashCode = text.hashCode();
        } else {
            iHashCode = 0;
        }
        IMUser iMUser = this.LIZ;
        if (iMUser != null && (uid = iMUser.getUid()) != null) {
            iHashCode2 = uid.hashCode();
        }
        return iHashCode + iHashCode2;
    }

    public final boolean equals(Object obj) {
        IMUser iMUser;
        String uid;
        IMUser iMUser2;
        String uid2;
        if (!(obj instanceof C1707120uPr) || (iMUser = this.LIZ) == null || (uid = iMUser.getUid()) == null || (iMUser2 = ((C1707120uPr) obj).LIZ) == null || (uid2 = iMUser2.getUid()) == null) {
            return false;
        }
        return Intrinsics.areEqual(uid2, uid);
    }

    public C1707120uPr(IMUser iMUser, long j, C1720340ulB c1720340ulB, String conversationId, String displayUserName) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(displayUserName, "displayUserName");
        this.LIZ = iMUser;
        this.LIZIZ = j;
        this.LIZJ = c1720340ulB;
        this.LIZLLL = conversationId;
        this.LJ = displayUserName;
    }
}
