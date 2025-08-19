package X;

import com.ss.android.ugc.aweme.usercenter.model.CloseFriendModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ErD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381760ErD {
    public static final C382480EsN LIZ(CloseFriendModel closeFriendModel) {
        boolean z;
        Intrinsics.checkNotNullParameter(closeFriendModel, "<this>");
        String uid = closeFriendModel.getUid();
        if (uid == null) {
            uid = "";
        }
        if (closeFriendModel.getCloseFriendType() != 1 && closeFriendModel.getCloseFriendType() != 3) {
            z = false;
        } else {
            z = true;
        }
        return new C382480EsN(closeFriendModel.getCloseFriendType(), Math.max(closeFriendModel.getCloseTime(), closeFriendModel.getReverseCloseTime()), uid, z);
    }
}
