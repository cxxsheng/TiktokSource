package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.group.api.exp.IMGroupEnableAssistantAI;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGroupSupportAiSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.SecUidOfIMUserManager;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vUv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1748700vUv {
    public static final C1748700vUv LIZ = new C1748700vUv();

    public static boolean LIZ(IMUser iMUser) {
        String roleTag;
        if (iMUser != null) {
            roleTag = iMUser.getRoleTag();
        } else {
            roleTag = null;
        }
        if (StringUtilKt.isNotNullOrEmpty(roleTag) && !LJIIL(iMUser) && !LJIILIIL(iMUser)) {
            return true;
        }
        return false;
    }

    public static boolean LJIIL(IMUser iMUser) {
        List<Long> roleIds;
        if (iMUser != null && (roleIds = iMUser.getRoleIds()) != null && roleIds.contains(32L)) {
            return true;
        }
        return false;
    }

    public static boolean LJIILIIL(IMUser iMUser) {
        List<Long> roleIds;
        if (iMUser != null && (roleIds = iMUser.getRoleIds()) != null && roleIds.contains(34L)) {
            return true;
        }
        return false;
    }

    public static boolean LJIILL(List list) {
        if (list != null && list.contains(42L)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJIILLIIL(User user) {
        if (user == null || user.getCommerceUserLevel() <= 0 || TextUtils.isEmpty(user.getEnterpriseVerifyReason())) {
            return false;
        }
        return true;
    }

    public static boolean LJIJ(List list) {
        if (list != null) {
            if (list.contains(1200L) || list.contains(1201L)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIJI(IMUser iMUser) {
        List<Long> roleIds;
        if (iMUser != null && (roleIds = iMUser.getRoleIds()) != null && roleIds.contains(49L)) {
            return true;
        }
        return false;
    }

    public static boolean LJIJJ(List list) {
        if (list != null && list.contains(1008L)) {
            return true;
        }
        return false;
    }

    public static boolean LJIJJLI(List list) {
        if (list != null && list.contains(51L)) {
            return true;
        }
        return false;
    }

    public static List LJIIIZ(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            IMContact iMContact = (IMContact) obj;
            if (iMContact instanceof IMUser) {
                IMUser iMUser = (IMUser) iMContact;
                if (iMUser.getFollowStatus() != 2 || C568800MCl.LJII(iMUser.getUid())) {
                }
            }
            arrayList.add(obj);
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }

    public static List LJIIJ(List list) {
        Conversation conversationLJII;
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            IMContact iMContact = (IMContact) obj;
            if (!(iMContact instanceof IMConversation) || (conversationLJII = C1723450uqC.LIZ().LJII(((IMConversation) iMContact).getConversationId())) == null || !conversationLJII.isGroupChat()) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }

    public static List LJIIJJI(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            IMContact iMContact = (IMContact) obj;
            if (!(iMContact instanceof IMUser) || !C568800MCl.LJI((IMUser) iMContact)) {
                if (!(iMContact instanceof IMConversation) || ((IMConversation) iMContact).getConversationMemberCount() != 1) {
                    arrayList.add(obj);
                }
            }
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }

    public static boolean LJIILJJIL(IMUser iMUser) {
        if (iMUser == null || !iMUser.isEnterprise()) {
            return false;
        }
        List<Long> roleIds = iMUser.getRoleIds();
        if (roleIds != null && roleIds.contains(1002L)) {
            return true;
        }
        List<Long> roleIds2 = iMUser.getRoleIds();
        if (roleIds2 != null && roleIds2.contains(1003L)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJIIZILJ(SessionInfo sessionInfo) {
        if (sessionInfo != null && sessionInfo.isSingleChat()) {
            if (sessionInfo.isEnterpriseChat() || PlatformAbility.LIZIZ.getEnterprise().isEnterpriseVerified(C0FQE.LIZIZ())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LJ(C1748700vUv c1748700vUv, String str) {
        c1748700vUv.getClass();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getRelation().LJIL();
        if (str != null && str.length() != 0) {
            Bundle bundle = new Bundle();
            FragmentBundleDataDelegateKt.put(bundle, "sec_user_id", SecUidOfIMUserManager.LJ(str, "UserUtil-enterPersonDetail-1"));
            FragmentBundleDataDelegateKt.put(bundle, "previous_page_position", "other_places");
            FragmentBundleDataDelegateKt.put(bundle, "previous_page", "message");
            FragmentBundleDataDelegateKt.put(bundle, "enter_from", "chat");
            platformAbility.getProfile().LJII();
            FragmentBundleDataDelegateKt.put(bundle, "follow_from_type_pre", -1);
            LJI(c1748700vUv, str, null, null, false, null, null, null, bundle, null, 372);
        }
    }

    public final void LIZIZ(Bundle bundle, String str, String str2) {
        LIZLLL(str, str2, "message", null, bundle, "chat");
    }

    public final void LIZJ(String str, String str2, String previousPage, String enterMethod) {
        String strLJ = str2;
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (str != null && str.length() != 0) {
            if (strLJ == null) {
                strLJ = SecUidOfIMUserManager.LJ(str, "UserUtil-enterPersonDetail-2");
            }
            Bundle bundle = new Bundle();
            FragmentBundleDataDelegateKt.put(bundle, "previous_page_position", "other_places");
            FragmentBundleDataDelegateKt.put(bundle, "previous_page", previousPage);
            FragmentBundleDataDelegateKt.put(bundle, "extra_previous_page", previousPage);
            FragmentBundleDataDelegateKt.put(bundle, "enter_from", previousPage);
            FragmentBundleDataDelegateKt.put(bundle, "enter_method", enterMethod);
            LJI(this, str, null, strLJ, false, null, null, previousPage, bundle, null, 312);
        }
    }

    public final void LIZLLL(String str, String str2, String str3, String str4, Bundle bundle, String str5) {
        String str6 = str4;
        if (str2 != null && str2.length() != 0) {
            Bundle bundle2 = new Bundle();
            if (str6 == null) {
                str6 = "other_places";
            }
            FragmentBundleDataDelegateKt.put(bundle2, "previous_page_position", str6);
            String str7 = "message";
            FragmentBundleDataDelegateKt.put(bundle2, "previous_page", "message");
            if (str3 != null) {
                str7 = str3;
            }
            FragmentBundleDataDelegateKt.put(bundle2, "extra_previous_page", str7);
            FragmentBundleDataDelegateKt.put(bundle2, "enter_from", str5);
            if (bundle != null) {
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                platformAbility.getShopping().LJJ();
                String string = bundle.getString("ecom_share_track_params");
                if (StringUtilKt.isNotNullOrEmpty(string) && string != null) {
                    platformAbility.getShopping().LJJ();
                    FragmentBundleDataDelegateKt.put(bundle2, "ecom_share_track_params", string);
                }
                platformAbility.getShopping().LJIIZILJ();
                String string2 = bundle.getString("ecom_live_params");
                if (StringUtilKt.isNotNullOrEmpty(string2) && string2 != null) {
                    platformAbility.getShopping().LJJ();
                    FragmentBundleDataDelegateKt.put(bundle2, "ecom_share_track_params", string2);
                }
                String string3 = bundle.getString("life_share_ext");
                if (string3 != null) {
                    FragmentBundleDataDelegateKt.put(bundle2, "life_share_ext", string3);
                }
                platformAbility.getRelation().LJJJ();
                platformAbility.getRelation().LJJJ();
                FragmentBundleDataDelegateKt.put(bundle2, "im_share_user_source", bundle.getString("im_share_user_source"));
                platformAbility.getRelation().LJJIJIL();
                platformAbility.getRelation().LJJIJIL();
                FragmentBundleDataDelegateKt.put(bundle2, "is_from_share_card", bundle.getString("is_from_share_card"));
            }
            LJI(this, str, null, str2, false, null, null, str3, bundle2, null, 312);
            return;
        }
        LJ(this, str);
    }

    public final void LJII(String str, String str2, String str3, boolean z, String str4, Bundle bundle, String str5) {
        if (str != null && str.length() != 0) {
            LJI(this, str, C1723450uqC.LIZ().LJII(str2), str3, z, null, str5, null, bundle, str4, 80);
        }
    }

    public static void LJI(C1748700vUv c1748700vUv, final String str, final Conversation conversation, String str2, boolean z, String str3, String str4, String str5, Bundle bundle, String str6, int i) {
        final boolean z2;
        final String str7 = str6;
        final String str8 = str5;
        final String str9 = str3;
        final Bundle bundle2 = bundle;
        final String str10 = str4;
        final boolean z3 = z;
        final String str11 = str2;
        String conversationId = null;
        if ((i & 4) != 0) {
            str11 = null;
        }
        if ((i & 8) != 0) {
            z3 = false;
        }
        if ((i & 16) != 0) {
            str9 = null;
        }
        if ((i & 32) != 0) {
            str10 = "chat";
        }
        if ((i & 64) != 0) {
            str8 = "message";
        }
        if ((i & 128) != 0) {
            bundle2 = null;
        }
        if ((i & 256) != 0) {
            str7 = null;
        }
        c1748700vUv.getClass();
        if ((str == null || str.length() == 0) && (str11 == null || str11.length() == 0)) {
            IMModuleTag iMModuleTag = IMModuleTag.ERROR;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("uid is null, secUid is null, enterFrom: ");
            sb.append(str10);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            return;
        }
        if (conversation != null && conversation.isSingleChat()) {
            z2 = true;
        } else {
            z2 = false;
        }
        final StringBuilder sb2 = new StringBuilder("aweme://user/profile/");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("?conversation_id=");
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        }
        sb3.append(conversationId);
        sb2.append(StringBuilderCache.release(sb3));
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.utils.UserUtil$enterPersonDetailWithCon$enterProfileRunnable$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:33:0x00cf  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x0126  */
            /* JADX WARN: Removed duplicated region for block: B:59:0x0142  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                /*
                    Method dump skipped, instructions count: 408
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.utils.UserUtil$enterPersonDetailWithCon$enterProfileRunnable$1.invoke():java.lang.Object");
            }
        };
        ImGroupSupportAiSetting imGroupSupportAiSetting = ImGroupSupportAiSetting.INSTANCE;
        if (!imGroupSupportAiSetting.isEnable() && !IMGroupEnableAssistantAI.LIZ()) {
            function0.invoke();
            return;
        }
        final ALambdaS913S0100000_29 aLambdaS913S0100000_29 = new ALambdaS913S0100000_29(function0, (Function0<Unit>) 377);
        if ((imGroupSupportAiSetting.isEnable() || IMGroupEnableAssistantAI.LIZ()) && str != null) {
            C0FF8 c0ff8 = new C0FF8();
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZ = str;
            userRequestParam.LIZIZ = str11;
            UserRequestParam userRequestParam2 = c0ff8.LIZ;
            userRequestParam2.LJ = "UserUtil-enterGroupAiDetail";
            final Bundle bundle3 = bundle2;
            IMUserRepository.LJIILJJIL(userRequestParam2, new Function1<IMUser, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.utils.UserUtil$enterAIDetailDialog$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:18:0x0053  */
                /* JADX WARN: Removed duplicated region for block: B:28:0x0085  */
                /* JADX WARN: Removed duplicated region for block: B:30:0x008f  */
                /* JADX WARN: Removed duplicated region for block: B:64:0x012d  */
                /* JADX WARN: Removed duplicated region for block: B:96:0x01cb  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.im.service.model.IMUser r26) {
                    /*
                        Method dump skipped, instructions count: 466
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.utils.UserUtil$enterAIDetailDialog$1.invoke(java.lang.Object):java.lang.Object");
                }
            });
            return;
        }
        aLambdaS913S0100000_29.invoke(Boolean.FALSE);
    }
}
