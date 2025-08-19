package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.im.service.experiment.AbGlobalPlaneSessionFilter;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.topwindow.data.GlobalPlaneTopWindowManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yRU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1861890yRU {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ() {
        FragmentActivity fragmentActivity;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null && !LJII(fragmentActivity) && PlatformAbility.LIZIZ.getFamiliarTab().LLIIL(fragmentActivity)) {
            return "from_top_window_familiar";
        }
        return "from_top_window_feed";
    }

    public static long LIZJ() {
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        ArrayList arrayList = new ArrayList();
        arrayList.add("1-互关");
        c20433414qfLIZ.getClass();
        Conversation lastUnreadConversationByTargetLabel = C20433614qh.LJ().getLastUnreadConversationByTargetLabel(arrayList);
        if (lastUnreadConversationByTargetLabel != null) {
            return lastUnreadConversationByTargetLabel.getLastMessageCreateTime();
        }
        return 0L;
    }

    public static int LJFF(C1860790yPi sessionData) {
        UnreadState.UnreadStyle unreadStyleLIZJ;
        UnreadState unreadState;
        Intrinsics.checkNotNullParameter(sessionData, "sessionData");
        UnreadState unreadState2 = sessionData.LJIIIIZZ;
        if (unreadState2 != null) {
            unreadStyleLIZJ = unreadState2.LIZJ();
        } else {
            unreadStyleLIZJ = null;
        }
        if (unreadStyleLIZJ != UnreadState.UnreadStyle.Dot && (unreadState = sessionData.LJIIIIZZ) != null) {
            return unreadState.LIZLLL();
        }
        return 0;
    }

    public static long LJ(String enterFrom) {
        String str;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (C1863310yTm.LIZIZ(enterFrom)) {
            str = "from_familiar_tab";
        } else if (C1863310yTm.LIZJ(enterFrom)) {
            str = "from_feed_tab";
        } else {
            str = "none";
        }
        Long l = GlobalPlaneTopWindowManager.i.get(str);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public static boolean LJI(String enterFrom) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) currentActivity;
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity == null) {
            return false;
        }
        if (Intrinsics.areEqual(enterFrom, "from_top_window_feed")) {
            return LJII(fragmentActivity);
        }
        if (!Intrinsics.areEqual(enterFrom, "from_top_window_familiar")) {
            return false;
        }
        return PlatformAbility.LIZIZ.getFamiliarTab().LLIIL(fragmentActivity);
    }

    public static List LIZ(int i) {
        boolean z;
        if ((((Number) AbGlobalPlaneSessionFilter.LIZ.getValue()).intValue() & 1) != 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            List<String> labelInfos = CollectionsKt__CollectionsKt.mutableListOf("3-普通群聊");
            int[] iArr = {IMEnum.ConversationType.SINGLE_CHAT};
            c20433414qfLIZ.getClass();
            Intrinsics.checkNotNullParameter(labelInfos, "labelInfos");
            List<Conversation> listBatchGetUnreadConversationListSync = C20433614qh.LJ().batchGetUnreadConversationListSync(labelInfos, iArr, 1, i);
            Intrinsics.checkNotNullExpressionValue(listBatchGetUnreadConversationListSync, "batchGetUnreadConversationListSync(...)");
            return listBatchGetUnreadConversationListSync;
        }
        C20433414qf c20433414qfLIZ2 = C1723450uqC.LIZ();
        ArrayList arrayList = new ArrayList();
        int[] iArr2 = {IMEnum.ConversationType.SINGLE_CHAT, IMEnum.ConversationType.GROUP_CHAT};
        c20433414qfLIZ2.getClass();
        List<Conversation> listBatchGetUnreadConversationListSync2 = C20433614qh.LJ().batchGetUnreadConversationListSync(arrayList, iArr2, 1, i);
        Intrinsics.checkNotNullExpressionValue(listBatchGetUnreadConversationListSync2, "batchGetUnreadConversationListSync(...)");
        return listBatchGetUnreadConversationListSync2;
    }

    public static String LIZLLL(List list) {
        Integer numValueOf;
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                UnreadState unreadState = ((C1860790yPi) it.next()).LJIIIIZZ;
                if (unreadState != null) {
                    numValueOf = Integer.valueOf(unreadState.LIZLLL());
                } else {
                    numValueOf = null;
                }
                arrayList.add(numValueOf);
            }
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, ", ", "[", "]", 0, null, null, 56, null);
            if (strJoinToString$default != null) {
                return strJoinToString$default;
            }
        }
        return "";
    }

    public static boolean LJII(FragmentActivity activity) {
        String strCurrentShowTab;
        Intrinsics.checkNotNullParameter(activity, "activity");
        AbstractC21647719h2.w.getClass();
        if (Intrinsics.areEqual(C565630M0g.LIZ(activity).getCurrentPagerName(), "page_feed")) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            String strCurrentShowTab2 = null;
            if (bottomTabAbility != null) {
                strCurrentShowTab = bottomTabAbility.currentShowTab();
            } else {
                strCurrentShowTab = null;
            }
            if (Intrinsics.areEqual(strCurrentShowTab, "homepage_home")) {
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null) {
                    strCurrentShowTab2 = topTabAbility.currentShowTab(true);
                }
                if (Intrinsics.areEqual(strCurrentShowTab2, "homepage_hot")) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static void LJIIIIZZ(long j, String enterFrom) {
        String str;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (C1863310yTm.LIZIZ(enterFrom)) {
            str = "from_familiar_tab";
        } else if (C1863310yTm.LIZJ(enterFrom)) {
            str = "from_feed_tab";
        } else {
            str = "none";
        }
        GlobalPlaneTopWindowManager.i.put(str, Long.valueOf(j));
    }
}
