package Y;

import X.C0K4F;
import X.C1094720eU7;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1831040xdj;
import X.C1839240xqx;
import X.C1841940xvJ;
import X.C1844520xzT;
import X.C1845010y0G;
import X.C1845030y0I;
import X.C1849320y7D;
import X.C1849440y7P;
import X.C1853530yE0;
import X.C1854550yFe;
import X.C1854560yFf;
import X.C1861990yRe;
import X.C1862010yRg;
import X.C1866710yZG;
import X.C20433614qh;
import X.C20861016dR;
import X.C964080b5P;
import X.InterfaceC1817040xH9;
import X.InterfaceC1819490xL6;
import X.InterfaceC559030LpS;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.im.core.db.model.UnreadLoadMetrics;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.IRetrofitService;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupAvatarEditBottomDialog;
import com.ss.android.ugc.aweme.im.sdk.abtest.UnreadCountPostSampleSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.UserExtra;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.IMGroupChatConf;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.IMPlatformGlobalConf;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.detail.ImAvatarPreviewFragment;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.unreadsessions.model.FilteredSessionDataModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.expire.SessionExpiredHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendUserResponse;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.ShareFeedMorePickerLauncher;
import com.ss.android.ugc.aweme.im.sdk.share.helper.IMChatShareHelper;
import com.ss.android.ugc.aweme.im.sdk.single.IMUserLabelManager;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.DmtSameLogicProxy;
import com.ss.android.ugc.aweme.im.service.experiment.ImSizeSingleRecentShared;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.lab.api.DouLabApi;
import com.ss.android.ugc.aweme.lab.model.DouLabType;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class ACallableS423S0100000_36 implements Callable {
    public final int $t;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            case 13:
                return call$13(this);
            case 14:
                return call$14(this);
            case 15:
                return call$15(this);
            case 16:
                return call$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return call$17(this);
            case 18:
                return call$18(this);
            case 19:
                return call$19(this);
            case 20:
                return call$20(this);
            case 21:
                return call$21(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS423S0100000_36 aCallableS423S0100000_36) {
        return C1839240xqx.LIZ(((C1094720eU7) aCallableS423S0100000_36.l0).LJIIL);
    }

    public static final Object call$1(ACallableS423S0100000_36 aCallableS423S0100000_36) {
        return C1839240xqx.LIZ(((C1094720eU7) aCallableS423S0100000_36.l0).LJIIL);
    }

    public static final Object call$10(ACallableS423S0100000_36 aCallableS423S0100000_36) {
        return Integer.valueOf(Integer.parseInt(((C1849440y7P) aCallableS423S0100000_36.l0).LJIIIIZZ));
    }

    public static final Object call$21(ACallableS423S0100000_36 aCallableS423S0100000_36) {
        IRetrofitService iRetrofitService = DouLabApi.LIZ;
        return C1831040xdj.LIZ((DouLabType) aCallableS423S0100000_36.l0);
    }

    public static final Object call$8(ACallableS423S0100000_36 aCallableS423S0100000_36) {
        return GsonUtil.LJIIJJI((IMGroupChatConf) aCallableS423S0100000_36.l0);
    }

    public static final Object call$9(ACallableS423S0100000_36 aCallableS423S0100000_36) {
        return GsonUtil.LJIIJJI((IMPlatformGlobalConf) aCallableS423S0100000_36.l0);
    }

    public static final Object call$16(ACallableS423S0100000_36 aCallableS423S0100000_36) {
        String str;
        new C1854550yFe();
        SharePackage sharePackage = (SharePackage) aCallableS423S0100000_36.l0;
        if (C1841940xvJ.LIZ(sharePackage) == null) {
            str = "";
        } else {
            str = "chat_forward";
        }
        C1854550yFe.LLILZIL(sharePackage, null, true, false, str, "search_share");
        return Unit.INSTANCE;
    }

    public static final Object call$17(ACallableS423S0100000_36 aCallableS423S0100000_36) {
        new C1854550yFe();
        C1854550yFe.LJJLIIIJ("familiar_chat_skylight_click", (C1854560yFf) aCallableS423S0100000_36.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS423S0100000_36 aCallableS423S0100000_36) {
        InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
        List secUidList = (List) aCallableS423S0100000_36.l0;
        Intrinsics.checkNotNullParameter(secUidList, "secUidList");
        XrHostUtils.LJI(4, null, null, true);
        InterfaceC1817040xH9 interfaceC1817040xH9LJ = XrHostUtils.LJ();
        if (interfaceC1817040xH9LJ == null) {
            return null;
        }
        return interfaceC1817040xH9LJ.LJIIIZ(secUidList);
    }

    public static final Object call$3(ACallableS423S0100000_36 aCallableS423S0100000_36) {
        return Boolean.valueOf(UserExtra.isDisableShowFollowBar(((IMUser) aCallableS423S0100000_36.l0).getUid()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$4(ACallableS423S0100000_36 aCallableS423S0100000_36) {
        IMUserRepository.LJJJJIZL("IMConsultListFragment", ((IMUser) aCallableS423S0100000_36.l0).getFromUid(), "profile_scene", null, CollectionsKt__CollectionsKt.mutableListOf(aCallableS423S0100000_36.l0));
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS423S0100000_36 aCallableS423S0100000_36) {
        IMUserRepository.LJJJJIZL("IMConsultListFragment", null, "profile_scene", null, CollectionsKt__CollectionsKt.mutableListOf((IMUser) aCallableS423S0100000_36.l0));
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS423S0100000_36 aCallableS423S0100000_36) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(((GroupAvatarEditBottomDialog) aCallableS423S0100000_36.l0).filePath))) {
            IMLog2.LIZJ(IMModuleTag.GROUP_SETTING, "delete success");
        }
        return Unit.INSTANCE;
    }

    public static final Object call$12(ACallableS423S0100000_36 aCallableS423S0100000_36) {
        C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f114139, 0, 12);
        ((View) ((ImAvatarPreviewFragment) aCallableS423S0100000_36.l0).p.getValue()).setVisibility(8);
        return Unit.INSTANCE;
    }

    public static final Object call$14(ACallableS423S0100000_36 aCallableS423S0100000_36) {
        if (((UpdateConversationInfo) aCallableS423S0100000_36.l0).isBatchConversations()) {
            Conversation[] conversations = ((UpdateConversationInfo) aCallableS423S0100000_36.l0).conversations;
            Intrinsics.checkNotNullExpressionValue(conversations, "conversations");
            for (Conversation conversation : conversations) {
                SessionExpiredHelper sessionExpiredHelper = SessionExpiredHelper.a;
                Intrinsics.checkNotNull(conversation);
                SessionExpiredHelper.LIZIZ(conversation);
            }
        } else {
            SessionExpiredHelper sessionExpiredHelper2 = SessionExpiredHelper.a;
            Conversation conversation2 = ((UpdateConversationInfo) aCallableS423S0100000_36.l0).conversation;
            Intrinsics.checkNotNullExpressionValue(conversation2, "conversation");
            SessionExpiredHelper.LIZIZ(conversation2);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$15(ACallableS423S0100000_36 aCallableS423S0100000_36) {
        String str;
        new C1854550yFe();
        SharePackage sharePackage = ((ShareFeedMorePickerLauncher) aCallableS423S0100000_36.l0).e;
        if (C1841940xvJ.LIZ(sharePackage) == null) {
            str = "";
        } else {
            str = "chat_forward";
        }
        C1854550yFe.LLILZIL(sharePackage, null, true, false, str, "search_share");
        return Unit.INSTANCE;
    }

    public static final Object call$18(ACallableS423S0100000_36 aCallableS423S0100000_36) {
        C1853530yE0.LJI(((RecommendUserResponse) aCallableS423S0100000_36.l0).getFriends());
        C1853530yE0.LJFF((RecommendUserResponse) aCallableS423S0100000_36.l0);
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        c1754050vdYLJ.LIZ.storeLong("key_top_window_friend_list_cache_time", System.currentTimeMillis());
        IMLog iMLog = IMLog.LIZ;
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS423S0100000_36 aCallableS423S0100000_36) {
        IMUser iMUser = (IMUser) aCallableS423S0100000_36.l0;
        if (iMUser != null) {
            IMUserRepository.LJJJJIZL("IMConsultListFragment", ((IMUser) aCallableS423S0100000_36.l0).getFromUid(), "profile_scene", null, CollectionsKt__CollectionsKt.mutableListOf(iMUser));
        }
        return Unit.INSTANCE;
    }

    public static final Object call$13(ACallableS423S0100000_36 aCallableS423S0100000_36) {
        String userLabelInfo;
        ArrayList arrayList = new ArrayList();
        ArrayList<String> arrayList2 = FilteredSessionDataModel.q;
        FilteredSessionDataModel filteredSessionDataModel = (FilteredSessionDataModel) aCallableS423S0100000_36.l0;
        Iterator<String> it = arrayList2.iterator();
        while (it.hasNext()) {
            Conversation conversationLJIILL = C1723450uqC.LIZ().LJIILL(it.next(), false);
            if (conversationLJIILL != null) {
                IMUser iMUserLIZIZ = IMUserLabelManager.LIZIZ(conversationLJIILL);
                if (iMUserLIZIZ != null) {
                    userLabelInfo = iMUserLIZIZ.getUserLabelInfo();
                } else {
                    userLabelInfo = null;
                }
                Object objLIZIZ = C0K4F.LIZIZ(C964080b5P.class, userLabelInfo);
                if (objLIZIZ != null) {
                    ((ConcurrentHashMap) filteredSessionDataModel.h.getValue()).put(conversationLJIILL.getConversationId(), objLIZIZ);
                }
                if (conversationLJIILL.getUnreadCount() > 0 && !conversationLJIILL.isDeleted()) {
                    arrayList.add(conversationLJIILL);
                }
            }
        }
        return ((FilteredSessionDataModel) aCallableS423S0100000_36.l0).Yk1(arrayList);
    }

    public static final Object call$19(ACallableS423S0100000_36 aCallableS423S0100000_36) {
        C1845030y0I c1845030y0ILIZ;
        IMChatShareHelper iMChatShareHelper = IMChatShareHelper.LIZ;
        List list = (List) aCallableS423S0100000_36.l0;
        iMChatShareHelper.getClass();
        if (list != null && !list.isEmpty() && list.size() <= 1 && (c1845030y0ILIZ = C1844520xzT.LIZ((IMContact) CollectionsKt___CollectionsKt.first(list))) != null) {
            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(c1845030y0ILIZ);
            List<C1845030y0I> listLJ = C1845010y0G.LJ();
            if (listLJ == null) {
                listLJ = CollectionsKt__CollectionsKt.emptyList();
            }
            if (!listLJ.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listLJ) {
                    C1845030y0I c1845030y0I = (C1845030y0I) obj;
                    String strLJ = c1845030y0ILIZ.LJ();
                    if (strLJ == null && (strLJ = c1845030y0ILIZ.LIZLLL()) == null) {
                        strLJ = c1845030y0ILIZ.LIZIZ();
                    }
                    String strLJ2 = c1845030y0I.LJ();
                    if (strLJ2 == null && (strLJ2 = c1845030y0I.LIZLLL()) == null) {
                        strLJ2 = c1845030y0I.LIZIZ();
                    }
                    if (strLJ != null && strLJ2 != null && !Intrinsics.areEqual(strLJ, strLJ2)) {
                        arrayList.add(obj);
                    }
                }
                listMutableListOf.addAll(arrayList);
            }
            IMChatShareHelper.LJIIIZ(CollectionsKt___CollectionsKt.take(listMutableListOf, ((Number) ImSizeSingleRecentShared.LIZ.getValue()).intValue()));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v4 */
    public static final Object call$11(ACallableS423S0100000_36 aCallableS423S0100000_36) {
        C1862010yRg c1862010yRg = (C1862010yRg) aCallableS423S0100000_36.l0;
        C1861990yRe c1861990yRe = c1862010yRg.a;
        TraceLog traceLog = new TraceLog();
        c1861990yRe.LJIIJ.LIZ("unread_count_post");
        c1861990yRe.LIZIZ(false, traceLog);
        HashMap map = new HashMap();
        map.put("mUnreadCount", Integer.valueOf(c1861990yRe.LIZ));
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "IMSessionUnreadManager_calculatorUnreadCount", map);
        C1723450uqC.LIZ().getClass();
        c1861990yRe.LIZIZ = C20433614qh.LJ().i0();
        c1861990yRe.LIZIZ = c1861990yRe.LIZIZ;
        boolean z = c1861990yRe.LIZIZ;
        int i = -1;
        ?? r1 = z;
        r1 = z;
        if (C20861016dR.LIZJ() && !z) {
            r1 = -1;
        }
        DmtSameLogicProxy dmtSameLogicProxy = C1754270vdu.LIZ().getDmtSameLogicProxy();
        if (dmtSameLogicProxy != null) {
            if (r1 != 0) {
                i = r1;
            }
            dmtSameLogicProxy.postUnreadDot(i, "IM changeUnreadDot", new TraceLog());
        }
        c1861990yRe.LJIIJ.LIZIZ("unread_count_post");
        C1861990yRe c1861990yRe2 = c1862010yRg.a;
        if (c1861990yRe2.LJIIJ != null) {
            if (Math.random() < ((Number) UnreadCountPostSampleSetting.LIZ.getValue()).doubleValue()) {
                ConcurrentHashMap<String, Long> concurrentHashMap = c1861990yRe2.LJIIJ.LIZIZ;
                InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                if (concurrentHashMap != null && !concurrentHashMap.isEmpty()) {
                    for (Map.Entry<String, Long> entry : concurrentHashMap.entrySet()) {
                        String key = entry.getKey();
                        ((C1849320y7D) interfaceC559030LpSLIZLLL).LJI(entry.getValue(), key);
                    }
                }
                if (concurrentHashMap.containsKey("unread_count_init")) {
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                    c1849320y7D.LJIJJLI(System.currentTimeMillis() - platformAbility.getBootLog().LIZIZ(), "cold_unread_time");
                    c1849320y7D.LJIL(c1861990yRe2.LIZ, "unread_count");
                    c1849320y7D.LJI(Boolean.TRUE, "is_first");
                    platformAbility.getMobEvent().onEventV3("unread_count_init_post", c1849320y7D.builder());
                }
            }
            UnreadLoadMetrics unreadLoadMetrics = c1861990yRe2.LJIIJ;
            if (unreadLoadMetrics.LIZ.size() != 0) {
                unreadLoadMetrics.LIZ.clear();
            }
            if (unreadLoadMetrics.LIZIZ.size() != 0) {
                unreadLoadMetrics.LIZIZ.clear();
            }
        }
        C1861990yRe c1861990yRe3 = c1862010yRg.a;
        if (c1861990yRe3.LJIIIIZZ) {
            c1861990yRe3.LJIIIIZZ = false;
            c1861990yRe3.LJIIIZ.LIZJ.sendEmptyMessage(1);
            return null;
        }
        return null;
    }

    public static final Object call$20(ACallableS423S0100000_36 aCallableS423S0100000_36) {
        List mutableList;
        List list = (List) aCallableS423S0100000_36.l0;
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(C1844520xzT.LIZ((IMContact) it.next()));
            }
            List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList);
            if (listFilterNotNull != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listFilterNotNull)) != null) {
                IMChatShareHelper.LIZ.getClass();
                List<C1845030y0I> listLIZJ = C1845010y0G.LIZJ();
                if (listLIZJ == null) {
                    listLIZJ = CollectionsKt__CollectionsKt.emptyList();
                }
                StringBuilder sb = new StringBuilder("zyh ttt share panel saveMixShareList start mixSharContactInfo ");
                sb.append(mutableList.size());
                sb.append(" uid ");
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
                Iterator it2 = mutableList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((C1845030y0I) it2.next()).LJ());
                }
                sb.append(arrayList2);
                sb.append(" secUId ");
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
                Iterator it3 = mutableList.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((C1845030y0I) it3.next()).LIZLLL());
                }
                sb.append(arrayList3);
                sb.append(" convId ");
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
                Iterator it4 = mutableList.iterator();
                while (it4.hasNext()) {
                    arrayList4.add(((C1845030y0I) it4.next()).LIZIZ());
                }
                sb.append(arrayList4);
                IMLog.i(sb.toString());
                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
                Iterator it5 = mutableList.iterator();
                while (it5.hasNext()) {
                    arrayList5.add(((C1845030y0I) it5.next()).LJ());
                }
                ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
                Iterator it6 = mutableList.iterator();
                while (it6.hasNext()) {
                    arrayList6.add(((C1845030y0I) it6.next()).LIZLLL());
                }
                ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
                Iterator it7 = mutableList.iterator();
                while (it7.hasNext()) {
                    arrayList7.add(((C1845030y0I) it7.next()).LIZIZ());
                }
                ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
                Iterator it8 = mutableList.iterator();
                while (it8.hasNext()) {
                    arrayList8.add(Integer.valueOf(((C1845030y0I) it8.next()).LIZ()));
                }
                if (!listLIZJ.isEmpty()) {
                    ArrayList arrayList9 = new ArrayList();
                    for (Object obj : listLIZJ) {
                        C1845030y0I c1845030y0I = (C1845030y0I) obj;
                        if (c1845030y0I.LJ() != null || c1845030y0I.LIZLLL() != null || c1845030y0I.LIZIZ() != null) {
                            if (c1845030y0I.LJ() == null || !arrayList5.contains(c1845030y0I.LJ())) {
                                if (c1845030y0I.LIZLLL() == null || !arrayList6.contains(c1845030y0I.LIZLLL())) {
                                    if (c1845030y0I.LIZIZ() == null || !arrayList7.contains(c1845030y0I.LIZIZ())) {
                                        if (c1845030y0I.LIZ() == 0 || !arrayList8.contains(Integer.valueOf(c1845030y0I.LIZ()))) {
                                            arrayList9.add(obj);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    mutableList.addAll(arrayList9);
                }
                C1845010y0G.LJII(mutableList);
            }
        }
        return Unit.INSTANCE;
    }

    public ACallableS423S0100000_36(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
