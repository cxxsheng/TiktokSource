package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.aidouble.SingleAIDoubleHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FacialGuessContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupSplitBillContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LiveMatrixInvitationContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.PetFansRedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLongVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TransferContent;
import com.ss.android.ugc.aweme.im.setting.SpringFacialSettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vPq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1745550vPq {
    public static String LIZJ(Message message) {
        int conversationType = message.getConversationType();
        if (conversationType == IMEnum.ConversationType.SINGLE_CHAT) {
            return "private";
        }
        if (conversationType == IMEnum.ConversationType.GROUP_CHAT) {
            return "group";
        }
        if (conversationType == IMEnum.ConversationType.CONSULT_CHAT) {
            return "consult";
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0171  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent LIZ(X.C1745560vPr r57) {
        /*
            Method dump skipped, instructions count: 654
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1745550vPq.LIZ(X.0vPr):com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static String LIZLLL(Message message, BaseContent baseContent) {
        String shareHintText = null;
        if (baseContent instanceof FacialGuessContent) {
            switch (baseContent.getType()) {
                case 16600:
                    shareHintText = SpringFacialSettings.LIZ().getShareHintText();
                    if (shareHintText == null) {
                        return "分享「一眼认出我」挑战";
                    }
                    break;
                case 16601:
                    shareHintText = SpringFacialSettings.LIZ().getGameHintText();
                    if (shareHintText == null) {
                        return "参与「一眼认出我」挑战";
                    }
                    break;
                case 16602:
                    shareHintText = SpringFacialSettings.LIZ().getResultHintText();
                    if (shareHintText == null) {
                        return "查看「一眼认出我」挑战结果";
                    }
                    break;
            }
        } else {
            if (baseContent instanceof TransferContent) {
                return ((TransferContent) baseContent).getPushHint();
            }
            Intrinsics.checkNotNullParameter(message, "<this>");
            if (message.getMsgType() == 104) {
                return AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1146fe);
            }
            if (CommonExtKt.LJJJ(message)) {
                int i = C572140MPh.LIZ;
                return C0FEA.LIZ(R.string.__res_0x7f1148dc);
            }
            if (message.getMsgType() == 117) {
                Object contentObj = message.getContentObj();
                if (contentObj == null) {
                    contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
                }
                if (!(contentObj instanceof ShareLongVideoContent)) {
                    contentObj = null;
                }
                ShareLongVideoContent shareLongVideoContent = (ShareLongVideoContent) contentObj;
                if (shareLongVideoContent != null) {
                    return shareLongVideoContent.getInnerPushDescription();
                }
            } else {
                if (baseContent instanceof LiveMatrixInvitationContent) {
                    return ((LiveMatrixInvitationContent) baseContent).getPushDetail();
                }
                if (baseContent instanceof SystemContent) {
                    SystemContent systemContent = (SystemContent) baseContent;
                    if (systemContent.getType() == 145) {
                        return systemContent.getPushDetail();
                    }
                    SystemContent systemContent2 = (SystemContent) baseContent;
                    if (systemContent2.getType() == 196) {
                        return systemContent2.getPushDetail();
                    }
                    SystemContent systemContent3 = (SystemContent) baseContent;
                    if (systemContent3.getType() == 249) {
                        return systemContent3.getPushDetail();
                    }
                }
                if (CommonExtKt.LJJJJLL(message)) {
                    return AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f114704);
                }
                if (baseContent instanceof PetFansRedPacketContent) {
                    return ((PetFansRedPacketContent) baseContent).getPushDetail();
                }
                if (baseContent instanceof GroupSplitBillContent) {
                    return ((GroupSplitBillContent) baseContent).getPushHint();
                }
                if (CommonExtKt.LJJII(message)) {
                    StringBuilder sb = StringBuilderCache.get();
                    Intrinsics.checkNotNull(baseContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent");
                    sb.append(SingleAIDoubleHelper.LIZLLL((TextContent) baseContent));
                    sb.append(C1754270vdu.LJI().LJFF(message, baseContent));
                    return StringBuilderCache.release(sb);
                }
                return C1754270vdu.LJI().LJFF(message, baseContent);
            }
        }
        return shareHintText;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x024e  */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.CharSequence] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent LIZIZ(com.bytedance.im.core.model.Message r51, boolean r52, boolean r53, java.lang.Boolean r54, int r55) {
        /*
            Method dump skipped, instructions count: 1259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1745550vPq.LIZIZ(com.bytedance.im.core.model.Message, boolean, boolean, java.lang.Boolean, int):com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent");
    }
}
