package X;

import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.dot.FollowNoticeType;
import com.ss.android.ugc.aweme.experiment.FollowTabRedPointPersistenceAB;
import com.ss.android.ugc.aweme.experiment.FollowTabRedPointStableOpt;
import com.ss.android.ugc.aweme.experiment.InsertInvalidTimeSettings;
import com.ss.android.ugc.aweme.experiment.NewUserFirstLaunchOptAB;
import com.ss.android.ugc.aweme.feed.play.FollowFeedGlobalUnwatchStateMachine;
import com.ss.android.ugc.aweme.follow.redpoint.FollowOftenWatchLabelFrequencyManager;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFrameConfigAB;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachTabType;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.142P, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C142P implements InterfaceC205148159b {
    public static int LJFF;
    public static boolean LJII;
    public static int LJIIIZ;
    public static int LJIIJ;
    public static List<C2200651Axo> LJIIJJI;
    public static boolean LJIILIIL;
    public static List<Long> LJIILL;
    public static C1022340cbN LJIJ;
    public static Integer LJIJI;
    public static C20267814Cb LJIJJ;
    public static final NextLiveData<Integer> LJIJJLI;
    public static C20267814Cb LJIL;
    public static long LJJ;
    public static final C142P LIZ = new C142P();
    public static final Keva LIZIZ = Keva.getRepo("follow_dot_status_repo");
    public static final String LIZJ = "follow_dot_status";
    public static final Keva LIZLLL = Keva.getRepo("follow_dot_repo");
    public static final Keva LJ = Keva.getRepo("follow_tab_bubble_repo");
    public static long LJI = -1;
    public static final Map<Integer, Boolean> LJIIIIZZ = new LinkedHashMap();
    public static long LJIIL = -1;
    public static final Set<String> LJIILJJIL = new LinkedHashSet();
    public static long LJIILLIIL = -1;
    public static String LJIIZILJ = "";

    @Override // X.InterfaceC205148159b
    public final long LJ() {
        return LJJ;
    }

    @Override // X.InterfaceC205148159b
    public final C1022340cbN LJIILIIL() {
        return LJIJ;
    }

    @Override // X.InterfaceC205148159b
    public final int LJIJI() {
        return LJIIJ;
    }

    @Override // X.InterfaceC205148159b
    public final int LJIJJ() {
        return LJIIIZ;
    }

    @Override // X.InterfaceC205148159b
    public final int LJJII() {
        return LJFF;
    }

    @Override // X.InterfaceC205148159b
    public final String LJJIJ() {
        return LJIIZILJ;
    }

    @Override // X.InterfaceC205148159b
    public final Integer LJJIJIIJI() {
        return LJIJI;
    }

    @Override // X.InterfaceC205148159b
    public final void LJIILJJIL() {
        LJJ = System.currentTimeMillis();
    }

    @Override // X.InterfaceC205148159b
    public final long LIZJ() {
        return LIZIZ.getLong("key_follow_dot_last_show_time_v2", 0L);
    }

    @Override // X.InterfaceC205148159b
    public final String LJIIL() {
        String string = LIZIZ.getString("key_follow_dot_last_show_time_source", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.InterfaceC205148159b
    public final void LJJIIJZLJL() {
        LJIIJJI = null;
        LJIIL = -1L;
        LJIILIIL = false;
        LJIILJJIL.clear();
    }

    @Override // X.InterfaceC205148159b
    public final String LJFF() {
        return String.valueOf(LJ.getLong(C2124408Dv.LIZ("key_last_enter_follow_tab_time"), 0L));
    }

    @Override // X.InterfaceC205148159b
    public final int LJIIJJI() {
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZJ);
        sb.append(AccountProxyService.userService().getCurUserId());
        return keva.getInt(StringBuilderCache.release(sb), 1);
    }

    public static boolean LJIIIIZZ() {
        List<C2200651Axo> list = LJIIJJI;
        if (list == null || list.isEmpty()) {
            return false;
        }
        if (InsertInvalidTimeSettings.LIZ() <= 0 || System.currentTimeMillis() - LJIIL <= InsertInvalidTimeSettings.LIZ() * 1000) {
            return true;
        }
        return false;
    }

    public final boolean LIZ() {
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Keva keva = LIZLLL;
        if (jCurrentTimeMillis - keva.getLong("key_follow_dot_last_show_time", 0L) < 86400000) {
            z = true;
        } else {
            z = false;
        }
        if (((Boolean) FollowTabRedPointPersistenceAB.LIZ.getValue()).booleanValue() && LJIIJJI() == 1 && keva.getBoolean("key_follow_dot_last_show", false) && z) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC205148159b
    public final boolean LJIILLIIL() {
        Map<Integer, Boolean> map = LJIIIIZZ;
        if (map.isEmpty()) {
            return false;
        }
        Iterator it = ((LinkedHashMap) map).entrySet().iterator();
        while (it.hasNext()) {
            if (((Boolean) ((Map.Entry) it.next()).getValue()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC205148159b
    public final boolean LJIIZILJ() {
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && topTabAbility.getBadgeStyle("homepage_follow") == 0) {
            C376701Rq c376701Rq = MsgReachFrameConfigAB.LIZ;
            if (!MsgReachFrameConfigAB.LIZIZ("homepage_follow", MsgReachTabType.TOP_TAB) || !LJIILLIIL()) {
                return false;
            }
        }
        return true;
    }

    @Override // X.InterfaceC205148159b
    public final C142R LJIJ() {
        String strCurrentShowTab;
        int badgeStyle;
        C142R c142r = new C142R();
        c142r.LIZ = LJIIJJI();
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            strCurrentShowTab = topTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        c142r.LIZIZ = Intrinsics.areEqual("homepage_follow", strCurrentShowTab);
        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
        if (topTabAbility2 != null) {
            badgeStyle = topTabAbility2.getBadgeStyle("homepage_follow");
        } else {
            badgeStyle = 0;
        }
        c142r.LIZJ = badgeStyle;
        return c142r;
    }

    static {
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.142Q
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "FollowDotNoticeManager";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                ((LinkedHashMap) C142P.LJIIIIZZ).clear();
                C142P.LIZLLL.clear();
            }
        });
        LJIJJLI = new NextLiveData<>();
    }

    public final C20267814Cb LIZIZ() {
        boolean z;
        if (NewUserFirstLaunchOptAB.LIZIZ()) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Keva keva = LIZLLL;
        if (jCurrentTimeMillis - keva.getLong("key_follow_dot_last_show_time", 0L) < 86400000) {
            z = true;
        } else {
            z = false;
        }
        if (FollowTabRedPointStableOpt.LIZ() && LJIIJJI() == 1 && z) {
            try {
                return (C20267814Cb) Json.INSTANCE.fromJson(keva.getString("key_follow_dot_state", ""), C20267814Cb.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fo.se.fol25", "gfoltabredpoi1lassne", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    @Override // X.InterfaceC205148159b
    public final List<Long> LJIILL() {
        List listSplit$default;
        if (LJIILLIIL >= 0 && System.currentTimeMillis() - LJIILLIIL <= 30000) {
            List<Long> list = LJIILL;
            if (list == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return list;
        }
        String strLIZLLL = LIZLLL(true);
        if (strLIZLLL != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLIZLLL, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(Long.parseLong((String) it.next())));
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC205148159b
    public final void LJJI() {
        LJ.storeLong(C2124408Dv.LIZ("key_last_enter_follow_tab_time"), System.currentTimeMillis());
        if (LJIILLIIL()) {
            Iterator it = ((LinkedHashMap) LJIIIIZZ).entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (((Boolean) entry.getValue()).booleanValue()) {
                    LJIJI = (Integer) entry.getKey();
                    break;
                }
            }
        } else {
            LJIJI = null;
        }
        if (C1022310cbK.LIZIZ(LJIJI)) {
            Lazy lazy = FollowOftenWatchLabelFrequencyManager.LIZIZ;
            ((List) lazy.getValue()).clear();
            ((Keva) FollowOftenWatchLabelFrequencyManager.LIZ.getValue()).storeStringArray("often_watch_degrade_time", (String[]) ((List) lazy.getValue()).toArray(new String[0]));
        }
        LJIILL = null;
        LJIILLIIL = -1L;
        LJIIZILJ = "";
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008c  */
    @Override // X.InterfaceC205148159b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ() {
        /*
            r9 = this;
            X.12rW r0 = com.ss.android.portrait.api.PortraitCenterService.LJIIJ
            r0.getClass()
            com.ss.android.portrait.api.PortraitCenterService r0 = X.C19929112rW.LIZ()
            java.lang.String r7 = "enter_homepage_follow_label"
            java.lang.String r6 = r0.LIZJ(r7)
            com.bytedance.ies.ugc.aha.util.AhaUtil$Companion r0 = com.bytedance.ies.ugc.aha.util.AhaUtil.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.feed.behavior.FollowFeedBehaviorRecorderImpl r0 = com.ss.android.ugc.aweme.feed.behavior.FollowFeedBehaviorRecorderImpl.a
            r0.getClass()
            X.0XHY r1 = com.ss.android.ugc.aweme.feed.behavior.FollowFeedBehaviorRecorderImpl.d
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = com.ss.android.ugc.aweme.feed.behavior.FollowFeedBehaviorRecorderImpl.b
            r8 = 1
            r0 = r0[r8]
            com.bytedance.keva.Keva r3 = r1.LIZ(r0)
            java.lang.String r2 = "enter_follow_feed_time"
            r0 = 0
            long r0 = r3.getLong(r2, r0)
            boolean r5 = com.ss.android.ugc.aweme.utils.DateUtils.isSameDay(r0)
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            java.lang.String r4 = "homepage_follow"
            r3 = 0
            if (r0 == 0) goto L8c
            int r0 = r0.getBadgeStyle(r4)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            if (r2 == 0) goto L8c
            int r0 = r2.intValue()
            if (r0 != r8) goto L70
            java.lang.String r3 = "dot"
        L4b:
            java.lang.String r2 = "user_state_when_query_social_count"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r1 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "follow_tab_badge"
            r1.appendParam(r0, r3)
            r1.appendParam(r7, r6)
            java.lang.String r0 = "enter_homepage_follow_in_same_day"
            r1.appendParam(r0, r5)
            java.util.Map r3 = r1.builder()
            java.lang.String r4 = "com.ss.android.ugc.aweme.follow.service.FollowDotNoticeManager"
            java.lang.String r5 = "com.ss.android.ugc.aweme.follow.service.FollowDotNoticeManager"
            java.lang.String r6 = "mobUserStateWhenQuerySocialCount"
            java.lang.String r7 = "()V"
            java.lang.String r8 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r2, r3, r4, r5, r6, r7, r8)
            return
        L70:
            int r1 = r2.intValue()
            r0 = 2
            if (r1 != r0) goto L7a
            java.lang.String r3 = "count"
            goto L4b
        L7a:
            int r1 = r2.intValue()
            r0 = 3
            if (r1 != r0) goto L8c
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            if (r0 == 0) goto L4b
            java.lang.String r3 = r0.getBadgeText(r4)
            goto L4b
        L8c:
            java.lang.String r3 = ""
            goto L4b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C142P.LJIIIZ():void");
    }

    @Override // X.InterfaceC205148159b
    public final void LJJIFFI(int i) {
        LJIIIZ = i;
    }

    @Override // X.InterfaceC205148159b
    public final void LJIL(boolean z) {
        LIZLLL.storeBoolean("key_follow_dot_last_have", z);
    }

    @Override // X.InterfaceC205148159b
    public final void LJJ(boolean z) {
        LJII = z;
        LJI = System.currentTimeMillis();
    }

    @Override // X.InterfaceC205148159b
    public final void LJJIIJ(C20267814Cb c20267814Cb) {
        Integer numValueOf;
        if (c20267814Cb != null) {
            numValueOf = Integer.valueOf(c20267814Cb.LIZJ);
        } else {
            numValueOf = null;
        }
        if (C1022310cbK.LIZIZ(numValueOf)) {
            LJIJJ = c20267814Cb;
        }
    }

    @Override // X.InterfaceC205148159b
    public final boolean LJJIIZI(int i) {
        return Intrinsics.areEqual(((LinkedHashMap) LJIIIIZZ).get(Integer.valueOf(i)), Boolean.TRUE);
    }

    public static boolean LJIIJ(List noticeCountList) {
        Intrinsics.checkNotNullParameter(noticeCountList, "noticeCountList");
        for (Object obj : CollectionsKt___CollectionsKt.filterNotNull(noticeCountList)) {
            NoticeCount noticeCount = (NoticeCount) obj;
            if (noticeCount.getGroup() == 39 || noticeCount.getGroup() == 40 || noticeCount.getGroup() == 41) {
                if (obj == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC205148159b
    public final void LJI(int i) {
        Map linkedHashMap;
        try {
            linkedHashMap = (Map) Json.INSTANCE.getGson().fromJson(LIZIZ.getString("key_follow_dot_last_show_time_source", ""), new TypeToken<Map<Integer, Long>>() { // from class: X.01nL
            }.getType());
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fo.se.fol25", "selasfolredpoi1stibso", "java/lang/Exception", ProfileManager.VERSION);
            linkedHashMap = new LinkedHashMap();
        }
        linkedHashMap.put(Integer.valueOf(i), Long.valueOf(System.currentTimeMillis()));
        Keva keva = LIZIZ;
        keva.storeLong("key_follow_dot_last_show_time_v2", System.currentTimeMillis());
        keva.storeString("key_follow_dot_last_show_time_source", GsonProtectorUtils.toJson(Json.INSTANCE.getGson(), linkedHashMap));
    }

    @Override // X.InterfaceC205148159b
    public final void LJII(int i) {
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZJ);
        sb.append(AccountProxyService.userService().getCurUserId());
        keva.storeInt(StringBuilderCache.release(sb), i);
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            LJIJJLI.postValue(Integer.valueOf(i));
        } else {
            LJIJJLI.setValue(Integer.valueOf(i));
        }
        if (i == 0) {
            LIZLLL.clear();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0043, code lost:
    
        if (r18 != null) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIL(com.ss.android.ugc.aweme.notice.api.bean.NoticeCount r18) {
        /*
            r17 = this;
            r3 = 1
            r13 = 0
            if (r18 == 0) goto L4d
            int r1 = r18.getGroup()
            com.ss.android.ugc.aweme.dot.FollowNoticeType r0 = com.ss.android.ugc.aweme.dot.FollowNoticeType.LIVE
            int r0 = r0.getGroup()
            if (r1 != r0) goto L40
            r2 = 1
        L11:
            java.util.List r12 = r18.getInsertRoomsIds()
        L15:
            if (r12 == 0) goto L4d
            boolean r0 = r12.isEmpty()
            if (r0 != 0) goto L4d
            X.1Axo[] r0 = new X.C2200651Axo[r3]
            X.1Axo r3 = new X.1Axo
            r4 = 0
            r8 = 0
            r6 = r4
            r9 = r8
            r10 = r8
            r11 = r8
            r14 = r8
            r15 = r8
            r16 = r8
            r3.<init>(r4, r6, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r0[r13] = r3
            java.util.ArrayList r0 = kotlin.collections.CollectionsKt.arrayListOf(r0)
            X.C142P.LJIIJJI = r0
            long r0 = java.lang.System.currentTimeMillis()
            X.C142P.LJIIL = r0
            X.C142P.LJIILIIL = r2
            return
        L40:
            r2 = 0
            if (r2 == 0) goto L46
            if (r18 == 0) goto L4d
            goto L11
        L46:
            if (r18 == 0) goto L4d
            java.util.List r12 = r18.getInsertAwemeIds()
            goto L15
        L4d:
            r17.LJJIIJZLJL()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C142P.LJJIJIL(com.ss.android.ugc.aweme.notice.api.bean.NoticeCount):void");
    }

    public static String LIZLLL(boolean z) {
        List<C2200651Axo> list;
        if (z != LJIILIIL) {
            return null;
        }
        if ((InsertInvalidTimeSettings.LIZ() > 0 && System.currentTimeMillis() - LJIIL > InsertInvalidTimeSettings.LIZ() * 1000) || (list = LJIIJJI) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<C2200651Axo> it = list.iterator();
        while (it.hasNext()) {
            List<String> listLJI = it.next().LJI();
            if (listLJI != null && !listLJI.isEmpty()) {
                Iterator<String> it2 = listLJI.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        String next = it2.next();
                        if (!LJIILJJIL.contains(next)) {
                            FollowFeedGlobalUnwatchStateMachine.b.getClass();
                            if (!FollowFeedGlobalUnwatchStateMachine.LIZLLL().contains(next)) {
                                if (next != null) {
                                    arrayList.add(0, next);
                                }
                            }
                        }
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    @Override // X.InterfaceC205148159b
    public final void LJJIIZ(C20267914Cc modelWrapper) {
        NoticeCount noticeCount;
        NoticeCount noticeCount2;
        Integer numValueOf;
        ArrayList arrayList;
        Long lValueOf;
        Integer numValueOf2;
        String str;
        C1919780zwr c1919780zwr;
        C1919780zwr c1919780zwr2;
        List<String> listLIZIZ;
        Intrinsics.checkNotNullParameter(modelWrapper, "modelWrapper");
        C20267814Cb c20267814Cb = modelWrapper.LIZ;
        if (c20267814Cb != null && (noticeCount2 = c20267814Cb.LJIIJ) != null && (numValueOf = Integer.valueOf(noticeCount2.getGroup())) != null && numValueOf.intValue() == 491) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            LJ.storeLong(C2124408Dv.LIZ("key_follow_live_bubble_last_show_time"), jCurrentTimeMillis);
            C20267814Cb c20267814Cb2 = modelWrapper.LIZ;
            if (c20267814Cb2 != null && (c1919780zwr2 = c20267814Cb2.LJ) != null && (listLIZIZ = c1919780zwr2.LIZIZ()) != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
                Iterator<T> it = listLIZIZ.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(Long.parseLong((String) it.next())));
                }
            } else {
                arrayList = null;
            }
            LJIILL = arrayList;
            LJIILLIIL = jCurrentTimeMillis;
            C20267814Cb c20267814Cb3 = modelWrapper.LIZ;
            if (c20267814Cb3 != null && (c1919780zwr = c20267814Cb3.LJ) != null) {
                lValueOf = Long.valueOf(c1919780zwr.LIZ());
            } else {
                lValueOf = null;
            }
            LJIIZILJ = String.valueOf(lValueOf);
            C20267814Cb c20267814Cb4 = modelWrapper.LIZ;
            if (c20267814Cb4 != null) {
                numValueOf2 = Integer.valueOf(c20267814Cb4.LIZJ);
            } else {
                numValueOf2 = null;
            }
            LJJIII(C0G0D.LJI(numValueOf2), true, true, null);
            LJJIIJ(modelWrapper.LIZ);
            C142S.LJFF(modelWrapper.LIZJ);
            C20267814Cb c20267814Cb5 = modelWrapper.LIZ;
            if (c20267814Cb5 == null || (str = c20267814Cb5.LJIIIZ) == null) {
                str = "";
            }
            C142S.LJ("bubble_type", "popover_atavar_live", "bubble_component_id", str, new Pair("bubble_anchor_id", LJIIZILJ));
            return;
        }
        C20267814Cb c20267814Cb6 = modelWrapper.LIZ;
        if (c20267814Cb6 != null && (noticeCount = c20267814Cb6.LJIIJ) != null) {
            noticeCount.getExtra();
        }
        LJ.storeLong(C2124408Dv.LIZ("key_follow_bubble_last_show_time"), System.currentTimeMillis());
    }

    @Override // X.InterfaceC205148159b
    public final void LJIJJLI(FragmentActivity lifecycleOwner, Observer observable) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observable, "observable");
        LJIJJLI.observe(lifecycleOwner, observable);
    }

    @Override // X.InterfaceC205148159b
    public final void LJJIII(int i, boolean z, boolean z2, C20267814Cb c20267814Cb) {
        if (z) {
            ((LinkedHashMap) LJIIIIZZ).clear();
        }
        LJIIIIZZ.put(Integer.valueOf(i), Boolean.valueOf(z));
        boolean z3 = true;
        if (FollowTabRedPointStableOpt.LIZ()) {
            if (!z2 || i == FollowNoticeType.LIVE.getGroup()) {
                z3 = false;
            }
            if (FollowTabRedPointStableOpt.LIZ()) {
                if (z3) {
                    LJIL = c20267814Cb;
                    Keva keva = LIZLLL;
                    keva.storeString("key_follow_dot_state", GsonProtectorUtils.toJson(Json.INSTANCE.getGson(), c20267814Cb));
                    keva.storeLong("key_follow_dot_last_show_time", System.currentTimeMillis());
                    return;
                }
                if (LJIL == null) {
                    return;
                }
                LJIL = null;
                LIZLLL.erase("key_follow_dot_state");
                return;
            }
            return;
        }
        if (!z2 || i == FollowNoticeType.LIVE.getGroup()) {
            z3 = false;
        }
        if (!((Boolean) FollowTabRedPointPersistenceAB.LIZ.getValue()).booleanValue()) {
            return;
        }
        Keva keva2 = LIZLLL;
        keva2.storeBoolean("key_follow_dot_last_show", z3);
        keva2.storeLong("key_follow_dot_last_show_time", System.currentTimeMillis());
    }

    public final void LJJIJIIJIL(int i, String noticeName, String str, String bubbleAnchorId, List list) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(noticeName, "noticeName");
        Intrinsics.checkNotNullParameter(bubbleAnchorId, "bubbleAnchorId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        LJ.storeLong(C2124408Dv.LIZ("key_follow_live_bubble_last_show_time"), jCurrentTimeMillis);
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(Long.parseLong((String) it.next())));
            }
        } else {
            arrayList = null;
        }
        LJIILL = arrayList;
        LJIILLIIL = jCurrentTimeMillis;
        LJIIZILJ = bubbleAnchorId;
        LJJIII(C0G0D.LJI(Integer.valueOf(i)), true, true, null);
        C142S.LJFF(noticeName);
        if (str == null) {
            str = "";
        }
        C142S.LJ("bubble_type", "popover_atavar_live", "bubble_component_id", str, new Pair("bubble_anchor_id", LJIIZILJ));
    }
}
