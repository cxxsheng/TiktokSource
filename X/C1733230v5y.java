package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.MentionData;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0v5y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1733230v5y {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(Message message, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (CommonExtKt.LJJJJIZL(message) && message.isSelf()) {
            EventBusWrapper.post(new C1079530e5c(message.getConversationId(), sessionInfo.getSingleChatFromUserId(), String.valueOf(message.getSender())));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:172:0x03d3, code lost:
    
        r8 = r10.getLoadingByHalfScreen();
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0445  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(androidx.fragment.app.FragmentActivity r90, com.bd.im.model.IIMContact r91, X.C1848030y58 r92) {
        /*
            Method dump skipped, instructions count: 1318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1733230v5y.LJ(androidx.fragment.app.FragmentActivity, com.bd.im.model.IIMContact, X.0y58):void");
    }

    public static final String LIZJ(C1733260v61 c1733260v61, String str, String str2, String str3) {
        if (str != null && str.length() != 0) {
            String str4 = c1733260v61.LJI;
            if (str4 != null && str4.length() != 0) {
                str2 = c1733260v61.LJI;
            }
            String str5 = c1733260v61.LJFF;
            if (str5 != null && str5.length() != 0) {
                str3 = c1733260v61.LJFF;
            }
            if (str2 != null && str2.length() != 0) {
                if (str3 == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(" 的");
                    sb.append(str2);
                    return StringBuilderCache.release(sb);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append(' ');
                sb2.append(str3);
                sb2.append((char) 30340);
                sb2.append(str2);
                return StringBuilderCache.release(sb2);
            }
            return str;
        }
        return null;
    }

    public static String LIZ(C1733260v61 params, MentionData mentionData, ExternalRefInfo externalRefInfo, IMContact iMContact) {
        String string;
        Intrinsics.checkNotNullParameter(params, "params");
        if (externalRefInfo.isAwemeType()) {
            int sceneType = externalRefInfo.getSceneType();
            String str = "作品";
            if (sceneType != 1 && sceneType != 2) {
                if (sceneType != 3 && sceneType != 4) {
                    if (sceneType != 5) {
                        if (sceneType != 66) {
                            switch (sceneType) {
                                case 7:
                                case 14:
                                    return LIZJ(params, LIZIZ(params, iMContact, externalRefInfo, mentionData, false), "点赞", null);
                                case 8:
                                    return LIZJ(params, LIZIZ(params, iMContact, externalRefInfo, mentionData, false), "评论", null);
                                case 9:
                                case 11:
                                case 12:
                                    break;
                                case 10:
                                    String strLIZIZ = LIZIZ(params, iMContact, externalRefInfo, mentionData, true);
                                    if (externalRefInfo.isNotes()) {
                                        PlatformAbility.LIZIZ.getMoment().LJJLIIJ();
                                        string = "喊话";
                                    } else {
                                        string = PlatformAbility.LIZIZ.getBrand().getString("{social_brand}", (Map<String, String>) null);
                                    }
                                    return LIZJ(params, strLIZIZ, string, null);
                                case 13:
                                case 15:
                                    break;
                                default:
                                    IMModuleTag iMModuleTag = IMModuleTag.FAST_REPLY;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("decideInputHintContent unsupported scene type ");
                                    sb.append(externalRefInfo.getSceneType());
                                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                                    return LIZIZ(params, iMContact, externalRefInfo, mentionData, false);
                            }
                        } else {
                            String strLIZIZ2 = LIZIZ(params, iMContact, externalRefInfo, mentionData, false);
                            if (PlatformAbility.LIZIZ.getFamiliarFeed().LJI()) {
                                return LIZJ(params, strLIZIZ2, "作品", "推荐");
                            }
                            return LIZJ(params, strLIZIZ2, "推荐", null);
                        }
                    }
                    return LIZJ(params, LIZIZ(params, iMContact, externalRefInfo, mentionData, false), "作品", "分享");
                }
                return LIZJ(params, LIZIZ(params, iMContact, externalRefInfo, mentionData, false), "提及", null);
            }
            String strLIZIZ3 = LIZIZ(params, iMContact, externalRefInfo, mentionData, true);
            if (strLIZIZ3 != null && strLIZIZ3.length() != 0) {
                String str2 = params.LJI;
                if (str2 != null && (!StringsKt__StringsKt.isBlank(str2))) {
                    str = str2;
                }
                return LIZJ(params, strLIZIZ3, str, null);
            }
            return LIZJ(params, LIZIZ(params, iMContact, externalRefInfo, mentionData, false), null, null);
        }
        return "";
    }

    public static final String LIZIZ(C1733260v61 c1733260v61, IMContact iMContact, ExternalRefInfo externalRefInfo, MentionData mentionData, boolean z) {
        String str = c1733260v61.LJ;
        if (str != null && str.length() != 0) {
            return c1733260v61.LJ;
        }
        if (iMContact instanceof IMUser) {
            if (z && !Intrinsics.areEqual(((IMUser) iMContact).getUid(), externalRefInfo.getItemAuthorUid())) {
                return null;
            }
            return C579200Mgt.LJII("message.ref_name", (IMUser) iMContact, null);
        }
        if (!(iMContact instanceof IMConversation)) {
            return null;
        }
        IMConversation iMConversation = (IMConversation) iMContact;
        if (iMConversation.isGroupChat()) {
            if (mentionData == null) {
                return null;
            }
            return C579200Mgt.LIZJ("message.ref_name", mentionData.getId(), null, null, iMConversation.getConversationId(), null, 32);
        }
        return C1729700v0H.LJIILL(iMContact, true, "message.ref_name", null);
    }
}
