package X;

import X.C1711890uXY;
import X.C1748700vUv;
import X.C1754270vdu;
import X.C1854550yFe;
import X.C397360FbH;
import android.content.Context;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV2Experiment;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV3Experiment;
import com.ss.android.ugc.aweme.im.sdk.utils.report.biz.EnterPersonalDetailEvent;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vUd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1748520vUd {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZLLL(IMContact iMContact) {
        if (iMContact instanceof IMConversation) {
            return ((IMConversation) iMContact).getConversationId();
        }
        if (iMContact instanceof IMUser) {
            return C1754620veT.LIZJ(((IMUser) iMContact).getUid());
        }
        return null;
    }

    @JvmStatic
    public static final List<String> LJ(List<IMContact> contactList) {
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        return LJFF((IMContact[]) contactList.toArray(new IMContact[0]));
    }

    @JvmStatic
    public static final int LJI(List<IMContact> contactList) {
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        Iterator<T> it = contactList.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (LIZ((IMContact) it.next())) {
                i++;
            }
        }
        return i;
    }

    @JvmStatic
    public static final boolean LIZ(IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        if (contact instanceof IMConversation) {
            return contact.isStickTop();
        }
        if (contact instanceof IMUser) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(C1754620veT.LIZJ(((IMUser) contact).getUid()));
            if (conversationLJII != null) {
                return conversationLJII.isStickTop();
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final List<String> LJFF(IMContact[] contactArray) {
        Intrinsics.checkNotNullParameter(contactArray, "contactArray");
        ArrayList arrayList = new ArrayList();
        for (IMContact iMContact : contactArray) {
            if (iMContact instanceof IMConversation) {
                arrayList.add(((IMConversation) iMContact).getConversationId());
            } else if (iMContact instanceof IMUser) {
                arrayList.add(C1754620veT.LIZJ(((IMUser) iMContact).getUid()));
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final String LJII(IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        if (contact instanceof IMUser) {
            return ((IMUser) contact).getUid();
        }
        if (contact instanceof IMConversation) {
            IMConversation iMConversation = (IMConversation) contact;
            if (iMConversation.getConversationType() == IMEnum.ConversationType.SINGLE_CHAT) {
                return String.valueOf(C1754620veT.LJ(iMConversation.getConversationId()));
            }
            return null;
        }
        return null;
    }

    @JvmStatic
    public static final List<String> LJIIIIZZ(List<IMContact> contactList) {
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        ArrayList arrayList = new ArrayList();
        for (IMContact iMContact : contactList) {
            if (iMContact instanceof IMUser) {
                String uid = ((IMUser) iMContact).getUid();
                if (uid == null) {
                    uid = "";
                }
                arrayList.add(uid);
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final IMContact LIZIZ(Conversation conversation, String source) {
        IMUser iMUserLJJ;
        String str;
        String str2;
        Map<String, String> ext;
        Map<String, String> ext2;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(source, "source");
        if (conversation.getConversationType() == IMEnum.ConversationType.SINGLE_CHAT) {
            long jLJ = C1754620veT.LJ(conversation.getConversationId());
            String strLJIJ = ConversationExtKt.LJIJ(conversation);
            C0FF8 c0ff8 = new C0FF8();
            String strValueOf = String.valueOf(jLJ);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZ = strValueOf;
            userRequestParam.LIZIZ = strLJIJ;
            c0ff8.LIZ.LJ = source;
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            return IMUserRepository.LJJIFFI(c0ff8.LIZ);
        }
        if (conversation.getConversationType() == IMEnum.ConversationType.CONSULT_CHAT) {
            IMConversation iMConversation = new IMConversation();
            iMConversation.setConversationType(conversation.getConversationType());
            iMConversation.setConversationId(conversation.getConversationId());
            iMConversation.setConversationShortId(conversation.getConversationShortId());
            int role = conversation.getRole();
            IMUser iMUser = null;
            UrlModel consultAvatar = null;
            UrlModel displayAvatar = null;
            iMUser = null;
            if (role == C1858710yMM.LIZ) {
                ConversationCoreInfo coreInfo = conversation.getCoreInfo();
                if (coreInfo != null && (ext2 = coreInfo.getExt()) != null) {
                    str = ext2.get("a:s_service_provider_uid");
                } else {
                    str = null;
                }
                ConversationCoreInfo coreInfo2 = conversation.getCoreInfo();
                if (coreInfo2 != null && (ext = coreInfo2.getExt()) != null) {
                    str2 = ext.get("a:s_service_provider_sec_uid");
                } else {
                    str2 = null;
                }
                C0FF8 c0ff82 = new C0FF8();
                UserRequestParam userRequestParam2 = c0ff82.LIZ;
                userRequestParam2.LIZ = str;
                userRequestParam2.LIZIZ = str2;
                c0ff82.LIZIZ(UserRequestParam.Scene.CACHE);
                UserRequestParam userRequestParam3 = c0ff82.LIZ;
                userRequestParam3.LJ = "chat-SPUser";
                iMUserLJJ = IMUserRepository.LJJ(userRequestParam3);
                if (iMUserLJJ != null) {
                    consultAvatar = iMUserLJJ.getConsultAvatar();
                }
                iMConversation.setConversationAvatar(consultAvatar);
            } else {
                if (role == C1858710yMM.LIZIZ) {
                    ConversationCoreInfo coreInfo3 = conversation.getCoreInfo();
                    if (coreInfo3 != null) {
                        C0FF8 c0ff83 = new C0FF8();
                        c0ff83.LIZ.LIZ = String.valueOf(coreInfo3.getOwner());
                        c0ff83.LIZ.LIZIZ = coreInfo3.getSecOwner();
                        c0ff83.LIZIZ(UserRequestParam.Scene.CACHE);
                        UserRequestParam userRequestParam4 = c0ff83.LIZ;
                        userRequestParam4.LJ = "chat-ConsumerUser";
                        iMUserLJJ = IMUserRepository.LJJ(userRequestParam4);
                        if (iMUserLJJ != null) {
                            displayAvatar = iMUserLJJ.getDisplayAvatar();
                        }
                        iMConversation.setConversationAvatar(displayAvatar);
                    }
                } else {
                    IMLog.LIZJ("role invalid");
                }
                iMConversation.setConversationName(C1754270vdu.LJI().LIZJ(Integer.valueOf(conversation.getRole()), iMUser));
                return iMConversation;
            }
            iMUser = iMUserLJJ;
            iMConversation.setConversationName(C1754270vdu.LJI().LIZJ(Integer.valueOf(conversation.getRole()), iMUser));
            return iMConversation;
        }
        IMConversation iMConversation2 = new IMConversation();
        iMConversation2.setConversationType(conversation.getConversationType());
        iMConversation2.setConversationId(conversation.getConversationId());
        iMConversation2.setConversationShortId(conversation.getConversationShortId());
        iMConversation2.setConversationMemberCount(conversation.getMemberCount());
        UrlModel urlModelLJJII = C1754270vdu.LIZLLL().LJJII(conversation);
        if (urlModelLJJII != null) {
            iMConversation2.setConversationAvatar(urlModelLJJII);
        }
        ConversationCoreInfo coreInfo4 = conversation.getCoreInfo();
        if (coreInfo4 != null) {
            iMConversation2.setConversationName(coreInfo4.getName());
        }
        iMConversation2.setGroupStatusValid(ConversationExtKt.LLIIII(conversation));
        iMConversation2.setNormalGroup(ConversationExtKt.LLIL(conversation));
        return iMConversation2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void LIZJ(Context context, final IMUser contact, final String str, final String source, final IMMember iMMember) {
        final String str2 = "group_setting";
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(source, "source");
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.core.IMContactManager$enterPersonalDetail$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                boolean z;
                IMUser iMUserLIZJ = C397360FbH.LIZJ(contact, source);
                if (iMUserLIZJ != null) {
                    String str3 = str;
                    IMMember iMMember2 = iMMember;
                    String str4 = str2;
                    SecUidOfIMUserManager.LJFF(iMUserLIZJ.getUid());
                    if (ImAbNewReportV3Experiment.LIZ()) {
                        z = false;
                        C1748700vUv.LIZ.LJII(iMUserLIZJ.getUid(), str3, null, false, null, null, "chat_group_member");
                    } else {
                        z = false;
                        C1748700vUv.LIZ.LJII(iMUserLIZJ.getUid(), str3, null, false, null, null, "chat");
                    }
                    if (ImAbNewReportV2Experiment.LIZ()) {
                        String uid = iMUserLIZJ.getUid();
                        if (uid == null) {
                            uid = "";
                        }
                        EnterPersonalDetailEvent enterPersonalDetailEvent = new EnterPersonalDetailEvent(uid);
                        if (str3 == null) {
                            str3 = "";
                        }
                        enterPersonalDetailEvent.LIZJ("fans_tag", C1854550yFe.LJJI(iMMember2));
                        C1711890uXY c1711890uXYLJFF = C1754270vdu.LIZIZ().LJFF(str3);
                        c1711890uXYLJFF.LIZLLL = z;
                        enterPersonalDetailEvent.LJ(c1711890uXYLJFF);
                        enterPersonalDetailEvent.LIZIZ = "chat_group_member";
                        enterPersonalDetailEvent.LIZJ = "click_member_page_head";
                        enterPersonalDetailEvent.report();
                    } else {
                        new C1854550yFe().LJIILJJIL(iMUserLIZJ.getUid(), str4, "click_contact_head", C1854550yFe.LJJI(iMMember2));
                    }
                }
                return Unit.INSTANCE;
            }
        };
        if ((contact instanceof IMConversation) && ((IMConversation) contact).getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
            C1745020vOz.LJII(context, R.string.__res_0x7f114d4d, 0, 12);
        } else {
            function0.invoke();
        }
    }
}
