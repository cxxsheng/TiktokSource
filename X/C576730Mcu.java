package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mcu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C576730Mcu {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Message message, Function3 shouldDowngrade, Function0 function0) {
        int type;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(shouldDowngrade, "shouldDowngrade");
        RefMsgHint refMsgHintLIZ = C576630Mck.LIZ.LIZ(message);
        if (refMsgHintLIZ == null) {
            return;
        }
        int refMsgType = refMsgHintLIZ.getRefMsgType();
        BaseContent refMsgContent = refMsgHintLIZ.getRefMsgContent();
        if (refMsgContent != null) {
            type = refMsgContent.getType();
        } else {
            type = 0;
        }
        Pair pair = (Pair) shouldDowngrade.invoke(refMsgHintLIZ, Integer.valueOf(refMsgType), Integer.valueOf(type));
        boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
        Object second = pair.getSecond();
        if (zBooleanValue) {
            String strLIZIZ = (String) second;
            if (strLIZIZ == null) {
                strLIZIZ = LIZIZ(refMsgType, type, function0);
            }
            TextContent textContentObtain = TextContent.obtain(strLIZIZ);
            RefMsgHint refMsgHint = new RefMsgHint(2);
            refMsgHint.optionRefMsgContent(textContentObtain, true);
            refMsgHint.setContent(strLIZIZ);
            refMsgHint.setRefMsgUid(refMsgHintLIZ.getRefMsgUid());
            refMsgHint.setRefMsgSecUid(refMsgHintLIZ.getRefMsgSecUid());
            refMsgHint.setRefMsgStatus(refMsgHintLIZ.getRefMsgStatus());
            refMsgHint.setRefMsgType(7);
            String jSONString = FormatExtensionKtKt.toJSONString(refMsgHint);
            ReferenceInfo.Builder builder = new ReferenceInfo.Builder();
            builder.hint(jSONString);
            builder.ref_message_type(7L);
            builder.referenced_message_id(Long.valueOf(refMsgHintLIZ.getRefMsgId()));
            builder.referenced_message_status(refMsgHintLIZ.getRefMsgStatus());
            builder.ref_msg_index_in_conv_v1(Long.valueOf(refMsgHintLIZ.getRefMsgIndex()));
            builder.ref_msg_invisible_in_mr_content_share(Integer.valueOf(!refMsgHintLIZ.isRefMsgVisible() ? 1 : 0));
            message.setRefMsg(builder.build());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01c0 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(int r8, int r9, kotlin.jvm.functions.Function0 r10) {
        /*
            Method dump skipped, instructions count: 824
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C576730Mcu.LIZIZ(int, int, kotlin.jvm.functions.Function0):java.lang.String");
    }
}
