package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.core.AIRobotReplyScene;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uTx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1709660uTx {
    public static final String LIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (C1709040uSx.LIZIZ(message) == AIRobotReplyScene.FORMAT_SINGLE) {
            return C1717390ugQ.LIZ;
        }
        boolean z = C01N5.LIZ;
        if (C01N5.LIZ && C1709040uSx.LJIILL(message)) {
            return C1709640uTv.LIZ;
        }
        return C1709680uTz.LIZ;
    }

    public static final C1709670uTy LIZIZ(IMUser iMUser) {
        if (iMUser == null) {
            return null;
        }
        int i = 0;
        if (IMUserExtKt.LJFF(iMUser, true)) {
            Long lValueOf = Long.valueOf(C522410KUa.LIZLLL(0L, iMUser.getUid()));
            if (IMExtensionsKt.isNonNullOrEmpty(C1717390ugQ.LIZ) && IMExtensionsKt.isNonNullOrEmpty(C1717390ugQ.LIZIZ)) {
                i = 1;
            }
            return new C1709670uTy(lValueOf, Integer.valueOf(1 ^ i));
        }
        if (ConversationExtKt.LLJJJIL(iMUser)) {
            Long lValueOf2 = Long.valueOf(C522410KUa.LIZLLL(0L, iMUser.getUid()));
            if (IMExtensionsKt.isNonNullOrEmpty(C1709680uTz.LIZ) && IMExtensionsKt.isNonNullOrEmpty(C1709680uTz.LIZIZ)) {
                i = 1;
            }
            return new C1709670uTy(lValueOf2, Integer.valueOf(1 ^ i));
        }
        if (!IMUserExtKt.LJ(iMUser)) {
            return null;
        }
        return new C1709670uTy(Long.valueOf(C522410KUa.LIZLLL(0L, iMUser.getUid())), 0);
    }
}
