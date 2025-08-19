package X;

import Y.ACallableS17S1300000_48;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.JankMethodOptAB;
import com.ss.android.ugc.aweme.familiar.friends_story.exp.StoryExpManager;
import com.ss.android.ugc.aweme.familiar.notice.utils.FakeFamiliarDotHelper;
import com.ss.android.ugc.aweme.familiar.notice.utils.FamiliarUnreadAvatarRequestHelper;
import com.ss.android.ugc.aweme.familiar.pitaya.FamiliarPitayaSnackBar;
import com.ss.android.ugc.aweme.familiar.portrait.config.FTPortraitExp;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.familiar.utils.FTPortraitBuildManager;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashType;
import com.ss.android.ugc.aweme.feed.ui.FeedFamiliarFragment;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1D4m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2254131D4m {
    public static final C2254131D4m LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static String LIZJ;
    public static C2254161D4p LIZLLL;
    public static C1D5A LJ;
    public static C1D5B LJFF;
    public static C2254171D4q LJI;
    public static C1D4G LJII;
    public static boolean LJIIIIZZ;
    public static int LJIIIZ;
    public static int LJIIJ;
    public static int LJIIJJI;
    public static final CopyOnWriteArraySet<String> LJIIL;
    public static final CopyOnWriteArraySet<String> LJIILIIL;
    public static String LJIILJJIL;
    public static int LJIILL;
    public static long LJIILLIIL;
    public static final C1024200ceN LJIIZILJ;
    public static final C1024200ceN LJIJ;
    public static int LJIJI;
    public static long LJIJJ;
    public static String LJIJJLI;

    public static int LIZLLL() {
        return LJIILIIL.size();
    }

    public static String LIZIZ() {
        String str;
        C2254161D4p c2254161D4p = LIZLLL;
        if (c2254161D4p != null) {
            str = c2254161D4p.LJII;
        } else {
            str = null;
        }
        if (FamiliarTabService.INSTANCE.baseService().LLJ()) {
            if (str == null || str.length() == 0) {
                return "top_default";
            }
            return str;
        }
        return str;
    }

    public static String LIZJ() {
        int tabPosition;
        if (FamiliarTabService.INSTANCE.baseService().LLJ()) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            int tabPosition2 = 0;
            if (topTabAbility != null) {
                tabPosition = topTabAbility.getTabPosition("homepage_hot_container");
            } else {
                tabPosition = 0;
            }
            ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
            if (topTabAbility2 != null) {
                tabPosition2 = topTabAbility2.getTabPosition("homepage_familiar");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(tabPosition - tabPosition2);
            sb.append("_top_tab");
            return StringBuilderCache.release(sb);
        }
        return "2_bottom_tab";
    }

    static {
        boolean z = false;
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C2254131D4m.class, "lastFamiliarEnterMills", "getLastFamiliarEnterMills()J", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C2254131D4m.class, "familiarEnterTimesToday", "getFamiliarEnterTimesToday()J", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
        LIZ = new C2254131D4m();
        LJIIL = new CopyOnWriteArraySet<>();
        LJIILIIL = new CopyOnWriteArraySet<>();
        LJIILJJIL = GeckoXAdapter.INVALID_BUCKET_ID;
        LJIILL = -1;
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.0cfH
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "FamiliarTabStatistics";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z2, int i2, User user) {
                C2254131D4m c2254131D4m = C2254131D4m.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAccountResult, success=");
                sb.append(z2);
                sb.append(", type=");
                sb.append(i);
                String strRelease = StringBuilderCache.release(sb);
                c2254131D4m.getClass();
                C2254131D4m.LJ(strRelease);
                if (z2) {
                    if (i == 2 || i == 3) {
                        C2254131D4m.LJIIJJI(true);
                        C2254131D4m.LJIIIIZZ = false;
                    }
                }
            }
        });
        int i = 14;
        String str = null;
        LJIIZILJ = new C1024200ceN(i, "last_timestamp_enter_familiar_tab", str, z);
        LJIJ = new C1024200ceN(i, "familiar_tab_enter_today_times", str, z);
        LJIJJ = -1L;
    }

    public static void LJ(String str) {
        C986103ma.LIZ("FamiliarTabStatistics", str);
    }

    public static void LJIIJJI(boolean z) {
        LJIILIIL.clear();
        if (z) {
            LJIILJJIL = GeckoXAdapter.INVALID_BUCKET_ID;
            LJIILLIIL = 0L;
            LJIILL = -1;
        }
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [T, java.lang.String] */
    public static void LJI(C1D4G mobParam) {
        String strValueOf;
        Set setLJFF;
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobFamiliarNotice: ");
        sb.append(mobParam);
        LJ(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = -1;
        if (Intrinsics.areEqual(mobParam.LIZ, "click") && LJIJJ != -1) {
            strValueOf = String.valueOf(System.currentTimeMillis() - LJIJJ);
        } else {
            strValueOf = "";
        }
        if (Intrinsics.areEqual(mobParam.LIZ, "show")) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        LJIJJ = jCurrentTimeMillis;
        if (Intrinsics.areEqual(mobParam.LIZ, "show")) {
            String str = mobParam.LJI;
            LJIJJLI = str;
            if (Intrinsics.areEqual(str, "enter_tab") && (Intrinsics.areEqual(mobParam.LJIIIIZZ, "yellow_dot") || Intrinsics.areEqual(mobParam.LJIIIIZZ, "number_dot"))) {
                return;
            }
        }
        if ((Intrinsics.areEqual(mobParam.LJIIIIZZ, "yellow_dot") || Intrinsics.areEqual(mobParam.LJIIIIZZ, "number_dot")) && Intrinsics.areEqual("click", mobParam.LIZ) && mobParam.LIZJ > 0) {
            setLJFF = NoticeManager.LJFF();
        } else {
            setLJFF = null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = mobParam.LIZ;
        if (Intrinsics.areEqual("inner_dup_disappear", mobParam.LJI)) {
            objectRef.element = "familiar_video_play";
        }
        ACallableS17S1300000_48 aCallableS17S1300000_48 = new ACallableS17S1300000_48(mobParam, objectRef, strValueOf, setLJFF, 1);
        if (((Boolean) JankMethodOptAB.LIZLLL.getValue()).booleanValue()) {
            Task.call(aCallableS17S1300000_48, MobClickHelper.getExecutorService());
        } else {
            aCallableS17S1300000_48.call();
        }
        LJFF = new C1D5B(mobParam.LJ, mobParam.LJI);
    }

    public static void LJII(C1D4G c1d4g) {
        String str;
        String strReplace$default;
        long j;
        if (c1d4g == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", c1d4g.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("action_type", c1d4g.LIZ);
        eventMapBuilderNewBuilder.appendParam("dot_type", c1d4g.LJIIIIZZ);
        StringBuilder sb = new StringBuilder("");
        if (c1d4g.LJ > 0) {
            sb.append("video,");
        }
        if (c1d4g.LIZ()) {
            sb.append("new_mate,");
        }
        eventMapBuilderNewBuilder.appendParam("content_type", StringsKt__StringsKt.removeSuffix(sb, Constants.ACCEPT_TIME_SEPARATOR_SP).toString());
        int i = 0;
        eventMapBuilderNewBuilder.appendParam("is_friend_recommend", 0);
        Set setLJFF = null;
        if (c1d4g.LIZLLL > 0) {
            C1D4M.LIZ.getClass();
            if (C1D4M.LIZ() == 0) {
                str = "incremental";
            } else {
                str = "full";
            }
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("content_source", str);
        eventMapBuilderNewBuilder.appendParam("page_position", LIZJ());
        String str2 = c1d4g.LJI;
        if (str2 != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(str2, "resume_", "", false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        eventMapBuilderNewBuilder.appendParam("change_reason", strReplace$default);
        eventMapBuilderNewBuilder.appendParam("tab_show_num_cnt", c1d4g.LJFF);
        eventMapBuilderNewBuilder.appendParam("origin_video_cnt", c1d4g.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("actual_video_cnt", c1d4g.LJ);
        eventMapBuilderNewBuilder.appendParam("recommend_video_cnt", 0);
        eventMapBuilderNewBuilder.appendParam("log_id", FamiliarTabService.INSTANCE.dotService().LJIILJJIL());
        eventMapBuilderNewBuilder.appendParam("component_id", c1d4g.LJIIIZ);
        C1D4G c1d4g2 = LJII;
        if (c1d4g2 != null) {
            i = c1d4g2.LJFF;
        }
        eventMapBuilderNewBuilder.appendParam("last_tab_show_num_cnt", i);
        if (c1d4g.LIZJ > 0) {
            setLJFF = NoticeManager.LJFF();
        }
        eventMapBuilderNewBuilder.appendParam("item_id_list", String.valueOf(setLJFF));
        eventMapBuilderNewBuilder.appendParam("is_waterfall_flow", StoryExpManager.LIZ() ? 1 : 0);
        if (c1d4g.LIZ()) {
            eventMapBuilderNewBuilder.appendParam("new_mate_cnt", c1d4g.LJFF);
        }
        if (Intrinsics.areEqual("enter", c1d4g.LIZ)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C1D4G c1d4g3 = LJII;
            if (c1d4g3 != null) {
                j = c1d4g3.LJIIJ;
            } else {
                j = 0;
            }
            eventMapBuilderNewBuilder.appendParam("show_click_interval_ms", jCurrentTimeMillis - j);
        }
        LIZ(eventMapBuilderNewBuilder, c1d4g);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_familiar_notice_new", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.statistics.FamiliarTabStatistics", "com.ss.android.ugc.aweme.feed.statistics.FamiliarTabStatistics", "mobFamiliarNoticeNew", "(Lcom/ss/android/ugc/aweme/familiar/notice/refactor/param/FamiliarNoticeMobParam;)V", "0");
        if (Intrinsics.areEqual(c1d4g.LIZ, "show")) {
            LJII = c1d4g;
            c1d4g.LJIIJ = System.currentTimeMillis();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(X.C2253801D3f r16) {
        /*
            Method dump skipped, instructions count: 632
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2254131D4m.LJIIIZ(X.1D3f):void");
    }

    public static void LIZ(EventMapBuilder eventMapBuilder, C1D4G c1d4g) {
        if (FTPortraitExp.LIZ() && Intrinsics.areEqual(c1d4g.LJIIIIZZ, "number_dot") && TextUtils.equals(c1d4g.LIZ, "show")) {
            eventMapBuilder.appendParam("unread_dot_not_click_times", FTPortraitBuildManager.b.LJIILL());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJFF(FamiliarFeedStashType stashType, String source) {
        Fragment fragment;
        C1025020cfh c1025020cfh;
        QArchLiveData<C1024850cfQ> qArchLiveData;
        C1024850cfQ value;
        Intrinsics.checkNotNullParameter(stashType, "stashType");
        Intrinsics.checkNotNullParameter(source, "source");
        InterfaceC1025030cfi interfaceC1025030cfiLIZIZ = C1025110cfq.LIZIZ();
        String str = null;
        if ((interfaceC1025030cfiLIZIZ instanceof FeedFamiliarFragment) && (fragment = (Fragment) interfaceC1025030cfiLIZIZ) != null && fragment.getActivity() != null && C0G0D.LIZLLL(Boolean.valueOf(fragment.isAdded())) && (c1025020cfh = (C1025020cfh) ViewModelProviders.of(fragment).get(C1025020cfh.class)) != null && (qArchLiveData = c1025020cfh.f) != null && (value = qArchLiveData.getValue()) != null) {
            str = value.LIZ;
        }
        boolean zIsNotNullOrEmpty = StringExtKt.isNotNullOrEmpty(str);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_first_enter", Intrinsics.areEqual(source, "first_enter") ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("cache_type", stashType.getValue());
        eventMapBuilderNewBuilder.appendParam("has_avatar", zIsNotNullOrEmpty ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_waterfall_flow", StoryExpManager.LIZ() ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_familiar_request_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.statistics.FamiliarTabStatistics", "com.ss.android.ugc.aweme.feed.statistics.FamiliarTabStatistics", "mobEnterFamiliarRequest", "(Lcom/ss/android/ugc/aweme/feed/preload/refactor/FamiliarFeedStashType;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIIZZ(java.lang.String r12, java.lang.String r13) {
        /*
            java.lang.String r0 = "toUserId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r3 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r3)
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r5 = r0.getCurUserId()
            int r0 = r13.hashCode()
            java.lang.String r2 = "click"
            java.lang.String r1 = "show"
            switch(r0) {
                case -889473228: goto L9e;
                case 3529469: goto La8;
                case 94750088: goto Lb3;
                case 95460830: goto Lbb;
                case 1110440896: goto Lc5;
                default: goto L1d;
            }
        L1d:
            java.lang.String r8 = "disappear"
        L1f:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r1)
            if (r0 == 0) goto L28
            java.lang.System.currentTimeMillis()
        L28:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r2)
            r9 = 0
            if (r0 == 0) goto L99
            long r10 = X.C2254131D4m.LJIJJ
            r6 = -1
            int r0 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r0 == 0) goto L99
            long r10 = java.lang.System.currentTimeMillis()
            long r6 = X.C2254131D4m.LJIJJ
            long r10 = r10 - r6
            java.lang.String r4 = java.lang.String.valueOf(r10)
        L42:
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "uid"
            r2.appendParam(r0, r5)
            java.lang.String r0 = "to_user_id"
            r2.appendParam(r0, r12)
            java.lang.String r0 = "action_type"
            r2.appendParam(r0, r8)
            java.lang.String r0 = "avatar_type"
            r2.appendParam(r0, r9)
            java.lang.String r0 = "show_click_interval_ms"
            r2.appendParam(r0, r4)
            r2.appendParam(r3, r13)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            boolean r0 = com.ss.android.ugc.aweme.familiar.portrait.config.FTPortraitExp.LIZ()
            if (r0 == 0) goto L85
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r1)
            if (r0 == 0) goto L85
            X.1D51 r0 = com.ss.android.ugc.aweme.familiar.utils.FTPortraitBuildManager.c
            X.1D4o r0 = r0.LIZ
            com.bytedance.keva.Keva r1 = r0.LIZ
            java.lang.String r0 = r0.LJIJ()
            java.lang.String[] r0 = X.C1024920cfX.LIZIZ(r1, r0)
            int r1 = r0.length
            java.lang.String r0 = "unread_avatar_not_click_times"
            r2.appendParam(r0, r1)
        L85:
            java.lang.String r0 = "familiar_profile_pic_status"
            java.util.Map r1 = r2.builder()
            java.lang.String r2 = "com.ss.android.ugc.aweme.feed.statistics.FamiliarTabStatistics"
            java.lang.String r3 = "com.ss.android.ugc.aweme.feed.statistics.FamiliarTabStatistics"
            java.lang.String r4 = "mobFamiliarProfilePicStatus"
            java.lang.String r5 = "(Ljava/lang/String;Ljava/lang/String;)V"
            java.lang.String r6 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r0, r1, r2, r3, r4, r5, r6)
            return
        L99:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)
            goto L42
        L9e:
            java.lang.String r0 = "switch"
            boolean r0 = r13.equals(r0)
            if (r0 != 0) goto Lb0
            goto L1d
        La8:
            boolean r0 = r13.equals(r1)
            if (r0 != 0) goto Lb0
            goto L1d
        Lb0:
            r8 = r1
            goto L1f
        Lb3:
            boolean r0 = r13.equals(r2)
            if (r0 != 0) goto Lcf
            goto L1d
        Lbb:
            java.lang.String r0 = "dedup"
            boolean r0 = r13.equals(r0)
            if (r0 != 0) goto Lcf
            goto L1d
        Lc5:
            java.lang.String r0 = "show_cache"
            boolean r0 = r13.equals(r0)
            if (r0 != 0) goto Lcf
            goto L1d
        Lcf:
            r8 = r13
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2254131D4m.LJIIIIZZ(java.lang.String, java.lang.String):void");
    }

    public static void LJIIJ(String exitMethod, String exitPage) {
        boolean z;
        int i;
        int iKm;
        String str;
        Integer numValueOf;
        Integer numValueOf2;
        Long lValueOf;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        Boolean boolValueOf5;
        Boolean boolValueOf6;
        boolean z2;
        Intrinsics.checkNotNullParameter(exitMethod, "exitMethod");
        Intrinsics.checkNotNullParameter(exitPage, "exitPage");
        if (LIZLLL != null) {
            if (!TextUtils.equals("session_terminate", exitMethod) && !TextUtils.equals("back_pressed", exitMethod)) {
                z2 = false;
                FamiliarUnreadAvatarRequestHelper.LIZ.LJI();
                C1D4O c1d4o = C1D4O.LIZ;
                c1d4o.getClass();
                C1D4O.LIZLLL.LIZIZ(c1d4o, C1D4O.LIZIZ[1], System.currentTimeMillis());
            } else {
                z2 = true;
            }
            if (FTPortraitExp.LIZ()) {
                Iterator it = FTPortraitBuildManager.LJFF().iterator();
                while (it.hasNext()) {
                    ((InterfaceC1024860cfR) it.next()).LJI(z2);
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobExitFamiliarPage, ");
        sb.append(exitPage);
        LJ(StringBuilderCache.release(sb));
        C2254161D4p c2254161D4p = LIZLLL;
        if (c2254161D4p != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - c2254161D4p.LJIIIIZZ;
            boolean zLIZIZ = MuteModeService.LIZIZ.LIZIZ();
            if (!TextUtils.equals("session_terminate", exitMethod) && !TextUtils.equals("back_pressed", exitMethod)) {
                z = false;
            } else {
                z = true;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_with_notice", c2254161D4p.LIZ ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("notice_type", c2254161D4p.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("number_cnt", c2254161D4p.LJ);
            if (!z) {
                CopyOnWriteArraySet<String> copyOnWriteArraySet = LJIILIIL;
                if (!copyOnWriteArraySet.isEmpty()) {
                    eventMapBuilderNewBuilder.appendParam("item_id", LJIILJJIL);
                    eventMapBuilderNewBuilder.appendParam("familiar_video_index", copyOnWriteArraySet.size());
                    eventMapBuilderNewBuilder.appendParam("video_source_type", LJIILL);
                }
                if (exitPage.length() > 0) {
                    eventMapBuilderNewBuilder.appendParam("exit_page", exitPage);
                }
            }
            CopyOnWriteArraySet<String> copyOnWriteArraySet2 = LJIIL;
            int size = copyOnWriteArraySet2.size();
            if (size > 0) {
                eventMapBuilderNewBuilder.appendParam("duplicate_vv", size);
                copyOnWriteArraySet2.clear();
            }
            if (!z && FTPortraitExp.LIZ()) {
                eventMapBuilderNewBuilder.appendParam("familiar_tab_valid_vv", FTPortraitBuildManager.a.LJIIZILJ());
                eventMapBuilderNewBuilder.appendParam("familiar_tab_finish_vv", FTPortraitBuildManager.LIZIZ());
                eventMapBuilderNewBuilder.appendParam("familiar_tab_unread_complete", FTPortraitBuildManager.LIZJ());
                eventMapBuilderNewBuilder.appendParam("familiar_tab_low_consumption_depth_times", FTPortraitBuildManager.e.LJIILL());
                eventMapBuilderNewBuilder.appendParam("hide_dot_time_without_consume_times", FTPortraitBuildManager.LIZ());
                eventMapBuilderNewBuilder.appendParam("only_publish_landing_without_consume_times", FTPortraitBuildManager.LIZLLL());
                C2254171D4q c2254171D4q = LJI;
                if (c2254171D4q != null) {
                    numValueOf = Integer.valueOf(c2254171D4q.LIZ);
                } else {
                    numValueOf = null;
                }
                eventMapBuilderNewBuilder.appendParam("unread_dot_not_click_times", numValueOf);
                C2254171D4q c2254171D4q2 = LJI;
                if (c2254171D4q2 != null) {
                    numValueOf2 = Integer.valueOf(c2254171D4q2.LIZIZ);
                } else {
                    numValueOf2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("unread_avatar_not_click_times", numValueOf2);
                C2254171D4q c2254171D4q3 = LJI;
                if (c2254171D4q3 != null) {
                    lValueOf = Long.valueOf(c2254171D4q3.LIZJ);
                } else {
                    lValueOf = null;
                }
                eventMapBuilderNewBuilder.appendParam("days_duration_from_last_enter", lValueOf);
                C2254171D4q c2254171D4q4 = LJI;
                if (c2254171D4q4 != null) {
                    boolValueOf = Boolean.valueOf(c2254171D4q4.LIZLLL);
                } else {
                    boolValueOf = null;
                }
                eventMapBuilderNewBuilder.appendParam("familiar_tab_low_consumption_depth_user", boolValueOf);
                C2254171D4q c2254171D4q5 = LJI;
                if (c2254171D4q5 != null) {
                    boolValueOf2 = Boolean.valueOf(c2254171D4q5.LJ);
                } else {
                    boolValueOf2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("hide_dot_time_without_consume_user", boolValueOf2);
                C2254171D4q c2254171D4q6 = LJI;
                if (c2254171D4q6 != null) {
                    boolValueOf3 = Boolean.valueOf(c2254171D4q6.LJFF);
                } else {
                    boolValueOf3 = null;
                }
                eventMapBuilderNewBuilder.appendParam("only_publish_landing_without_consume_user", boolValueOf3);
                C2254171D4q c2254171D4q7 = LJI;
                if (c2254171D4q7 != null) {
                    boolValueOf4 = Boolean.valueOf(c2254171D4q7.LJI);
                } else {
                    boolValueOf4 = null;
                }
                eventMapBuilderNewBuilder.appendParam("unread_dot_not_click_user", boolValueOf4);
                C2254171D4q c2254171D4q8 = LJI;
                if (c2254171D4q8 != null) {
                    boolValueOf5 = Boolean.valueOf(c2254171D4q8.LJII);
                } else {
                    boolValueOf5 = null;
                }
                eventMapBuilderNewBuilder.appendParam("unread_avatar_not_click_user", boolValueOf5);
                C2254171D4q c2254171D4q9 = LJI;
                if (c2254171D4q9 != null) {
                    boolValueOf6 = Boolean.valueOf(c2254171D4q9.LJIIIIZZ);
                } else {
                    boolValueOf6 = null;
                }
                eventMapBuilderNewBuilder.appendParam("days_duration_from_last_user", boolValueOf6);
                LJI = null;
            }
            C2254161D4p c2254161D4p2 = LIZLLL;
            if (c2254161D4p2 != null && c2254161D4p2.LJFF > 0) {
                i = 1;
            } else {
                i = 0;
            }
            eventMapBuilderNewBuilder.appendParam("enter_with_new_message", i);
            eventMapBuilderNewBuilder.appendParam("enter_method", c2254161D4p.LJII);
            C13EV c13evLJI = C2209831BUc.LJI();
            if (c13evLJI != null) {
                iKm = c13evLJI.km();
            } else {
                iKm = 0;
            }
            eventMapBuilderNewBuilder.appendParam("leave_number_cnt", iKm);
            eventMapBuilderNewBuilder.appendParam("is_cold_launch", c2254161D4p.LJI ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("stay_duration_ms", jElapsedRealtime);
            eventMapBuilderNewBuilder.appendParam("exit_method", exitMethod);
            eventMapBuilderNewBuilder.appendParam("is_silence_mode", String.valueOf(zLIZIZ ? 1 : 0));
            eventMapBuilderNewBuilder.appendParam("vv", String.valueOf(LJIJI));
            eventMapBuilderNewBuilder.appendParam("is_waterfall_flow", StoryExpManager.LIZ() ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("tab_name", C1CYZ.LIZIZ.LJ());
            C2254161D4p c2254161D4p3 = LIZLLL;
            if (c2254161D4p3 == null || (str = c2254161D4p3.LJIIIZ) == null) {
                str = "";
            }
            eventMapBuilderNewBuilder.appendParam("source", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_homepage_familiar", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.statistics.FamiliarTabStatistics", "com.ss.android.ugc.aweme.feed.statistics.FamiliarTabStatistics", "mobExitFamiliarPage", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
            if (!z) {
                LJIILLIIL = System.currentTimeMillis();
                FakeFamiliarDotHelper.LIZIZ();
            }
            LIZLLL = null;
            LIZJ = null;
            LJ = new C1D5A();
            if (!Intrinsics.areEqual("hot_launch", exitMethod)) {
                FamiliarPitayaSnackBar.LIZ.getClass();
                FamiliarPitayaSnackBar.LIZLLL = 0;
                FamiliarPitayaSnackBar.LJIIIIZZ = 0;
            }
            C1D4M c1d4m = C1D4M.LIZ;
            c1d4m.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            C1024200ceN c1024200ceN = C1D4M.LIZLLL;
            KProperty<?>[] kPropertyArr = C1D4M.LIZIZ;
            c1024200ceN.LIZIZ(c1d4m, kPropertyArr[1], jCurrentTimeMillis);
            C1D4M.LJ.LIZIZ(c1d4m, kPropertyArr[2], System.currentTimeMillis());
            C20637415iT.LIZ.getClass();
            C20637415iT.LJFF = false;
            C20637415iT.LJI = false;
        }
    }
}
