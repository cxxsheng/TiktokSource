package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.utils.MsgExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.SingleChatAIMember;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v0H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1729700v0H {
    public static boolean LIZ = true;

    @JvmStatic
    public static final String LJIILJJIL(long j, String scene, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return LJIIZILJ(scene, j, str, str2, str3, 32);
    }

    public static String LIZ(IMUser iMUser) {
        Intrinsics.checkNotNullParameter(iMUser, "<this>");
        return C579200Mgt.LJII("app_push.name", iMUser, null);
    }

    public static String LJIJI(IMUser iMUser) {
        String strLJII;
        if (iMUser == null || (strLJII = C579200Mgt.LJII("contact.name", iMUser, null)) == null) {
            return "";
        }
        return strLJII;
    }

    public static String LJJ(IMUser iMUser) {
        Intrinsics.checkNotNullParameter(iMUser, "<this>");
        return C579200Mgt.LJII("title.content.chat", iMUser, null);
    }

    public static String LJIIL(IMContact iMContact) {
        Intrinsics.checkNotNullParameter(iMContact, "<this>");
        String strLIZLLL = LIZLLL(iMContact, "contact.name", iMContact.getDisplayName(), null);
        if (strLIZLLL == null) {
            return "";
        }
        return strLIZLLL;
    }

    public static String LJIILIIL(IMUser iMUser) {
        Intrinsics.checkNotNullParameter(iMUser, "<this>");
        String strLJII = C579200Mgt.LJII("contact.name", iMUser, null);
        if (strLJII == null) {
            return "";
        }
        return strLJII;
    }

    public static String LJ(RefMsgHint refMsgHint) {
        String refMsgUid;
        String nickname;
        C0FF8 c0ff8 = new C0FF8();
        String refMsgSecUid = null;
        if (refMsgHint != null) {
            refMsgUid = refMsgHint.getRefMsgUid();
        } else {
            refMsgUid = null;
        }
        c0ff8.LIZ.LIZ = refMsgUid;
        if (refMsgHint != null) {
            refMsgSecUid = refMsgHint.getRefMsgSecUid();
        }
        c0ff8.LIZ.LIZIZ = refMsgSecUid;
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "ShareMergeRef";
        IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(userRequestParam);
        if ((iMUserLJJIFFI != null && (nickname = iMUserLJJIFFI.getNickname()) != null) || (refMsgHint != null && (nickname = refMsgHint.getNickname()) != null)) {
            return nickname;
        }
        return "";
    }

    @Deprecated(message = "use IMUser.normalTypeNameForScene instead")
    public static Pair LJIJJ(IMUser iMUser) {
        if (iMUser == null) {
            return TuplesKt.to("", 0);
        }
        Pair pairLIZLLL = C579200Mgt.LIZLLL("contact.name", iMUser.getUid(), iMUser.getNickName(), null);
        if (pairLIZLLL == null) {
            return TuplesKt.to("", 0);
        }
        return pairLIZLLL;
    }

    @JvmStatic
    public static final String LIZIZ(IMUser iMUser, String str) {
        Intrinsics.checkNotNullParameter(iMUser, "<this>");
        String strLJII = C579200Mgt.LJII("message.notice", iMUser, str);
        if (strLJII == null) {
            return "";
        }
        return strLJII;
    }

    public static String LJFF(IMUser iMUser, String str) {
        String strLJII;
        if (iMUser == null || (strLJII = C579200Mgt.LJII("input.content_hint", iMUser, str)) == null) {
            return "";
        }
        return strLJII;
    }

    public static String LJIIIIZZ(IMMember iMMember, String str) {
        Intrinsics.checkNotNullParameter(iMMember, "<this>");
        return C579200Mgt.LJI(iMMember, "member.name", str);
    }

    public static String LJIIJJI(IMMember iMMember, String str) {
        String strLJI;
        if (iMMember == null || (strLJI = C579200Mgt.LJI(iMMember, "message.name", str)) == null) {
            return "";
        }
        return strLJI;
    }

    @JvmStatic
    public static final String LJIL(IMMember iMMember, String str) {
        Intrinsics.checkNotNullParameter(iMMember, "<this>");
        String strLJI = C579200Mgt.LJI(iMMember, "session.content", str);
        if (strLJI == null) {
            return "";
        }
        return strLJI;
    }

    public static String LJI(IMMember iMMember, String str) {
        Intrinsics.checkNotNullParameter(iMMember, "<this>");
        if (iMMember instanceof SingleChatAIMember) {
            String displayName = iMMember.getDisplayName();
            if (displayName == null) {
                return "";
            }
            return displayName;
        }
        String strLJI = C579200Mgt.LJI(iMMember, "input.content", str);
        if (strLJI == null) {
            return "";
        }
        return strLJI;
    }

    public static Pair LJIJJLI(IMMember iMMember, String str) {
        String str2 = "";
        if (iMMember == null) {
            return TuplesKt.to("", 0);
        }
        long uid = iMMember.getUid();
        if (!C579200Mgt.LIZ(uid)) {
            String nickName = iMMember.getNickName();
            if (nickName != null) {
                str2 = nickName;
            }
            return TuplesKt.to(str2, 0);
        }
        Member member = iMMember.getMember();
        if (member != null) {
            member.getConversationId();
        } else {
            member = null;
        }
        String strValueOf = String.valueOf(uid);
        String nickName2 = iMMember.getNickName();
        if (str == null) {
            if (member != null) {
                str = member.getConversationId();
            } else {
                str = null;
            }
        }
        Pair pairLIZLLL = C579200Mgt.LIZLLL("member.name", strValueOf, nickName2, str);
        if (pairLIZLLL == null) {
            return TuplesKt.to("", 0);
        }
        return pairLIZLLL;
    }

    public static String LIZJ(String str, String str2, String str3) {
        return C579200Mgt.LIZJ("detail.content_hint", str2, str3, null, str, null, 32);
    }

    public static String LJIIJ(Message message, IMUser iMUser, String str) {
        if (iMUser == null) {
            return "";
        }
        if (message != null && MsgExtKt.LIZIZ(message)) {
            String nickName = iMUser.getNickName();
            if (nickName == null) {
                return "";
            }
            return nickName;
        }
        String strLJII = C579200Mgt.LJII("message.name", iMUser, str);
        if (strLJII == null) {
            return "";
        }
        return strLJII;
    }

    public static String LJIIIZ(String str, String str2, String str3, boolean z) {
        if (z) {
            return C579200Mgt.LIZJ("message.ref_name.forceoriginal", str2, str3, null, str, null, 32);
        }
        return C579200Mgt.LIZJ("message.ref_name", str2, str3, null, str, null, 32);
    }

    @JvmStatic
    public static final String LJIILL(IMContact iMContact, boolean z, String scene, String str) {
        Intrinsics.checkNotNullParameter(iMContact, "<this>");
        Intrinsics.checkNotNullParameter(scene, "scene");
        String strLIZLLL = LIZLLL(iMContact, scene, iMContact.getDisplayName(), str);
        if (strLIZLLL == null) {
            return "";
        }
        return strLIZLLL;
    }

    public static String LIZLLL(IMContact iMContact, String scene, String str, String str2) {
        IMUser iMUserLIZLLL;
        String strLJII;
        Intrinsics.checkNotNullParameter(iMContact, "<this>");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (iMContact instanceof IMUser) {
            return C579200Mgt.LJII(scene, (IMUser) iMContact, str2);
        }
        if (iMContact instanceof IMMember) {
            return C579200Mgt.LJI((IMMember) iMContact, scene, str2);
        }
        if (!(iMContact instanceof IMConversation) || (iMUserLIZLLL = C397360FbH.LIZLLL((IMConversation) iMContact, scene)) == null || (strLJII = C579200Mgt.LJII(scene, iMUserLIZLLL, str2)) == null) {
            return str;
        }
        return strLJII;
    }

    public static String LJII(String str, long j, String str2, Message message) {
        if (!C579200Mgt.LIZIZ(j, str2)) {
            return "";
        }
        if (C1709040uSx.LJIILL(message)) {
            return LJIJ(j, str2, str, null);
        }
        String strLIZJ = C579200Mgt.LIZJ("input.content", String.valueOf(j), str2, "", str, null, 32);
        if (strLIZJ == null) {
            return "";
        }
        return strLIZJ;
    }

    @JvmStatic
    public static final String LJIJ(long j, String str, String str2, String str3) {
        String displayName;
        String strLJJZZI;
        if (str3 == null) {
            str3 = "小火人";
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str2);
        if (conversationLJII != null && (strLJJZZI = ConversationExtKt.LJJZZI(conversationLJII)) != null) {
            return strLJJZZI;
        }
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
        c0ff8.LIZ.LIZIZ = str;
        c0ff8.LIZ.LIZ = String.valueOf(j);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "getPetAIName2";
        IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam, null);
        if (iMUserLJIILJJIL != null && (displayName = iMUserLJIILJJIL.getDisplayName()) != null) {
            return displayName;
        }
        return str3;
    }

    public static String LJIIZILJ(String scene, long j, String str, String str2, String str3, int i) {
        String str4 = str3;
        String str5 = str2;
        String str6 = str;
        if ((i & 4) != 0) {
            str6 = null;
        }
        if ((i & 8) != 0) {
            str5 = null;
        }
        if ((i & 16) != 0) {
            str4 = null;
        }
        if ((i & 32) != 0) {
        }
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!C579200Mgt.LIZIZ(j, str6)) {
            if (str4 != null) {
                return str4;
            }
        } else {
            String strLIZJ = C579200Mgt.LIZJ(scene, String.valueOf(j), str6, str4, str5, null, 32);
            if (strLIZJ != null) {
                return strLIZJ;
            }
        }
        return "";
    }
}
