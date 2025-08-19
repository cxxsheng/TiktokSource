package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mcv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C576740Mcv {
    /* JADX WARN: Removed duplicated region for block: B:240:0x0479  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint LIZIZ(com.bytedance.im.core.model.Message r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 2084
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C576740Mcv.LIZIZ(com.bytedance.im.core.model.Message, boolean):com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint");
    }

    public static final boolean LJ(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getReferenceInfo() == null || ((int) message.getReferenceInfo().ref_message_type.longValue()) != 117) {
            return false;
        }
        return true;
    }

    public static final boolean LIZJ(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getReferenceInfo() == null) {
            return false;
        }
        int iLongValue = (int) message.getReferenceInfo().ref_message_type.longValue();
        if (iLongValue != 8 && iLongValue != 105 && iLongValue != 77 && iLongValue != 168) {
            if (iLongValue == 12) {
                if (C1707020uPh.LIZ()) {
                    return true;
                }
            } else if (iLongValue == 108 || iLongValue == 111 || iLongValue == 116) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static final boolean LIZLLL(Message message) {
        String itemId;
        Intrinsics.checkNotNullParameter(message, "<this>");
        if (message.getReferenceInfo() == null || ((int) message.getReferenceInfo().ref_message_type.longValue()) != 110) {
            return false;
        }
        C576700Mcr.LIZ.getClass();
        RefMsgHint refMsgHintLJI = C576700Mcr.LJI(message);
        if (refMsgHintLJI == null) {
            return false;
        }
        BaseContent refMsgContent = refMsgHintLJI.getRefMsgContent();
        if (!(refMsgContent instanceof ImBulletViewContent)) {
            refMsgContent = null;
        }
        ImBulletViewContent imBulletViewContent = (ImBulletViewContent) refMsgContent;
        if (imBulletViewContent == null || (itemId = imBulletViewContent.getItemId()) == null || itemId.length() == 0 || !ArraysKt___ArraysKt.contains(C010T.LIZ(), imBulletViewContent.getType())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:282:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x058d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.im.core.proto.ReferenceInfo LIZ(com.bytedance.im.core.model.Message r6, boolean r7) {
        /*
            Method dump skipped, instructions count: 1594
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C576740Mcv.LIZ(com.bytedance.im.core.model.Message, boolean):com.bytedance.im.core.proto.ReferenceInfo");
    }
}
