package X;

import Y.ACallableS421S0100000_34;
import android.graphics.Bitmap;
import bolts.Task;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.dataconfig.BaseActionbarDataConfig;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatThreadPriorityOptExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImFrescoPreloadControlExp;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.preload.chat.AbIMChatRoomActionBarPreload;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.thread.ImThreadPoolExecutor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ukb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1719980ukb {
    public static final C1719980ukb LIZ = new C1719980ukb();
    public static final Map<String, C1720220ukz> LIZIZ = new LinkedHashMap();
    public static C1720220ukz LIZJ;

    public static void LJ(C1721670unK c1721670unK) {
        String str;
        if (c1721670unK != null) {
            str = c1721670unK.LJI;
        } else {
            str = null;
        }
        Intrinsics.areEqual(str, "拉黑");
    }

    public static C1720220ukz LIZLLL(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Map<String, C1720220ukz> map = LIZIZ;
        C1720220ukz c1720220ukz = (C1720220ukz) ((LinkedHashMap) map).get(conversationId);
        if (c1720220ukz == null) {
            C1720220ukz c1720220ukz2 = new C1720220ukz();
            map.put(conversationId, c1720220ukz2);
            return c1720220ukz2;
        }
        return c1720220ukz;
    }

    @JvmStatic
    public static final boolean LJFF(SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        C1720220ukz c1720220ukzLIZLLL = LIZLLL(sessionInfo.getConversationId());
        c1720220ukzLIZLLL.LIZ(sessionInfo);
        BaseActionbarDataConfig baseActionbarDataConfig = c1720220ukzLIZLLL.LIZ;
        if (baseActionbarDataConfig != null) {
            return baseActionbarDataConfig.LIZLLL();
        }
        return false;
    }

    public static void LJI(InputPanelParams params) {
        ImThreadPoolExecutor imThreadPoolExecutorLJFF;
        Intrinsics.checkNotNullParameter(params, "params");
        if (ImEnterChatThreadPriorityOptExp.getIS_OPEN()) {
            ImThreadManager imThreadManager = ImThreadManager.LIZ;
            imThreadPoolExecutorLJFF = ImThreadManager.LIZJ();
        } else {
            imThreadPoolExecutorLJFF = ImThreadManager.LJFF();
        }
        Task.call(new ACallableS421S0100000_34(params, 20), imThreadPoolExecutorLJFF);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r6) {
        /*
            java.lang.String r0 = "sessionInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r6.getConversationId()
            com.bytedance.im.core.model.Conversation r5 = r1.LJII(r0)
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ABIMDisableActionExp.LIZ()
            r4 = 0
            if (r0 == 0) goto L1f
            boolean r0 = com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoManager.LIZIZ()
            if (r0 == 0) goto L1f
            return r4
        L1f:
            kotlin.Lazy r3 = com.ss.android.ugc.aweme.im.abtest.AbOfflineAcb.LIZ
            java.lang.Object r0 = r3.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r2 = 1
            r0 = r0 & 1
            if (r0 != r2) goto L3e
            boolean r0 = r6.isSingleChat()
            if (r0 != r2) goto L3e
            if (r5 == 0) goto L90
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLJJIJI(r5)
            if (r0 != r2) goto L90
        L3e:
            java.lang.Object r0 = r3.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r1 = 2
            r0 = r0 & 2
            if (r0 != r1) goto L6d
            boolean r0 = r6.isGroupChat()
            if (r0 != r2) goto L6d
            if (r5 == 0) goto Lb5
            java.lang.String r1 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJJIJIIJIL(r5)
            java.lang.String r0 = "22"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L6d
            java.lang.String r1 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJJLIIIJLLLLLLLZ(r5)
            java.lang.String r0 = "1015"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lb5
        L6d:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.abtest.IMAbStrangerPrivacyOptimize.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lb4
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLJJI(r6)
            if (r0 == 0) goto Lb4
            if (r5 == 0) goto Lb4
            boolean r0 = r5.isInStrangerBox()
            if (r0 != 0) goto Lb4
            boolean r0 = r5.isStranger()
            if (r0 != 0) goto Lb4
            return r4
        L90:
            com.ss.android.ugc.aweme.im.service.model.IMUser r1 = r6.getSingleChatFromUser()
            com.ss.android.ugc.aweme.profile.model.User r0 = X.C0FQE.LIZIZ()
            com.ss.android.ugc.aweme.profile.model.UserCertInfo r0 = r0.getAccountCertInfoStruct()
            if (r0 == 0) goto Lab
            java.lang.Integer r0 = r0.isBizAccount()
            if (r0 == 0) goto Lab
            int r0 = r0.intValue()
            if (r0 != r2) goto Lab
            goto L3e
        Lab:
            if (r1 == 0) goto Lb5
            boolean r0 = r1.isBusinessAccount()
            if (r0 != r2) goto Lb5
            goto L3e
        Lb4:
            return r2
        Lb5:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1719980ukb.LIZ(com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo):boolean");
    }

    public static void LIZIZ(int i, String str) {
        C1720220ukz c1720220ukz = (C1720220ukz) ((LinkedHashMap) LIZIZ).get(str);
        if (c1720220ukz != null && c1720220ukz.LIZ != null) {
            if (i != 15) {
                if (i == 16) {
                    C781040Udf.LIZIZ("local_video");
                    return;
                }
                return;
            }
            C781040Udf.LIZIZ("local_audio");
        }
    }

    public final synchronized List<C1721670unK> LIZJ(InputPanelParams params, C1720070ukk refreshActionbarConfigParam) {
        List<C1721670unK> listEmptyList;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(refreshActionbarConfigParam, "refreshActionbarConfigParam");
        SessionInfo sessionInfo = params.LIZ;
        C1720220ukz c1720220ukzLIZLLL = LIZLLL(sessionInfo.getConversationId());
        c1720220ukzLIZLLL.LIZ(sessionInfo);
        long jCurrentTimeMillis = System.currentTimeMillis();
        BaseActionbarDataConfig baseActionbarDataConfig = c1720220ukzLIZLLL.LIZ;
        if (baseActionbarDataConfig == null || (listEmptyList = baseActionbarDataConfig.LIZ(params, refreshActionbarConfigParam)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        IMModuleTag iMModuleTag = IMModuleTag.ActionBar;
        StringBuilder sb = new StringBuilder();
        sb.append("actionbarTime: conId:");
        sb.append(params.LIZ.getConversationId());
        sb.append(" getBtnList:");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10));
        Iterator<T> it = listEmptyList.iterator();
        while (it.hasNext()) {
            arrayList.add(((C1721670unK) it.next()).LIZJ);
        }
        sb.append(arrayList);
        sb.append(" take time ");
        sb.append(jCurrentTimeMillis2);
        String conversationId = null;
        IMLog2.LJIIJ(iMModuleTag, sb.toString(), null);
        ConcurrentHashMap<String, List<String>> concurrentHashMap = C1720080ukl.LIZ;
        SessionInfo sessionInfo2 = params.LIZ;
        if (sessionInfo2 != null) {
            conversationId = sessionInfo2.getConversationId();
        }
        C1720080ukl.LJI(jCurrentTimeMillis2, refreshActionbarConfigParam, conversationId, params.LIZJ());
        c1720220ukzLIZLLL.LIZIZ = listEmptyList;
        c1720220ukzLIZLLL.LIZJ = params.hashCode();
        return listEmptyList;
    }

    public final List<C1721670unK> LJII(InputPanelParams params, boolean z) {
        long index;
        List<C1721670unK> listTake;
        GroupSessionInfo groupSessionInfo;
        Message lastMessage;
        Intrinsics.checkNotNullParameter(params, "params");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(params.LIZ.getConversationId());
        C1720220ukz c1720220ukzLIZLLL = LIZLLL(params.LIZ.getConversationId());
        if (conversationLJII != null && (lastMessage = conversationLJII.getLastMessage()) != null) {
            index = lastMessage.getIndex();
        } else {
            index = 0;
        }
        c1720220ukzLIZLLL.LJI = index;
        long jCurrentTimeMillis = System.currentTimeMillis();
        IMLog.i("fastLoadData start");
        if (params.LIZ.isGroupChat()) {
            SessionInfo sessionInfo = params.LIZ;
            if ((sessionInfo instanceof GroupSessionInfo) && (groupSessionInfo = (GroupSessionInfo) sessionInfo) != null && !groupSessionInfo.isUpdate()) {
                Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(groupSessionInfo.getConversationId());
                if (conversationLJII2 != null) {
                    groupSessionInfo.update(conversationLJII2);
                } else {
                    IMLog.LIZJ("conversation is null,cancel fastload");
                }
            }
        }
        if (LJFF(params.LIZ)) {
            C1720070ukk c1720070ukk = new C1720070ukk(false, false, false, 15);
            c1720070ukk.LIZ = true;
            c1720070ukk.LJI = true;
            c1720070ukk.LJIIIIZZ = Boolean.valueOf(z);
            List<C1721670unK> listLIZJ = LIZJ(params, c1720070ukk);
            if (((Number) AbIMChatRoomActionBarPreload.LIZ.getValue()).intValue() == 1) {
                if (!PlatformAbility.LIZIZ.getPad().isPad() && ImFrescoPreloadControlExp.LIZ()) {
                    listTake = CollectionsKt___CollectionsKt.take(listLIZJ, ((C1716570uf6) ImFrescoPreloadControlExp.LIZIZ.getValue()).LIZ());
                } else {
                    listTake = listLIZJ;
                }
                Iterator<T> it = listTake.iterator();
                while (it.hasNext()) {
                    ImFrescoHelper.LJJIJIL(((C1721670unK) it.next()).LJFF, Bitmap.Config.RGB_565, C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache(), C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache(), false, "MsgPicPreload");
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fastLoadData end ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            IMLog.i(StringBuilderCache.release(sb));
            return listLIZJ;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("fastLoadData end ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        IMLog.i(StringBuilderCache.release(sb2));
        return null;
    }
}
