package X;

import com.ss.android.ugc.aweme.im.abtest.IMMsgPunishFoldSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mcm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C576650Mcm {
    public static final boolean LIZ(RefMsgHint refMsgHint) {
        Intrinsics.checkNotNullParameter(refMsgHint, "<this>");
        if (!IMMsgPunishFoldSetting.LIZ()) {
            return false;
        }
        if (!Intrinsics.areEqual(refMsgHint.getRefMsgPunish(), "fold") && !Intrinsics.areEqual(refMsgHint.getRefMsgPunish(), "fold_new")) {
            return false;
        }
        return true;
    }
}
