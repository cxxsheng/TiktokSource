package X;

import X.C801500VPl;
import X.C806830VeA;
import X.C806850VeC;
import Y.AConsumerS106S0100000_19;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.VcdService;
import com.ss.android.ugc.aweme.account.settings.AccountSwitchAccountDataSettings;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.api.EasySwitchAccountApi;
import com.ss.android.ugc.aweme.profile.flavor.DefaultAccountFlavorService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.util.EasySwitchAccountHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.musicprovider.util.RunOnThreadKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VeA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C806830VeA implements InterfaceC801690VQe {
    public final Function5<C806850VeC, List<C806850VeC>, Set<C801500VPl>, Map<String, Triple<Long, Boolean, Integer>>, Boolean, Unit> LIZ;
    public Set<C801500VPl> LIZIZ;
    public C806850VeC LIZJ;
    public final List<C806850VeC> LIZLLL;
    public Map<String, Triple<Long, Boolean, Integer>> LJ;
    public final AtomicBoolean LJFF;
    public final CopyOnWriteArrayList<Disposable> LJI;

    @Override // X.InterfaceC801690VQe
    public final Set<C801500VPl> LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC801690VQe
    public final void loadAsync() {
        if (!this.LJFF.get()) {
            ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0VeB
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r1v2, types: [T, kotlin.Unit] */
                @Override // java.lang.Runnable
                public final void run() {
                    String strLJIIIIZZ;
                    Object next;
                    List<String> urlList;
                    boolean zLJIIJJI;
                    String strLIZLLL;
                    String strLJIIJ;
                    String strLJI;
                    if (!this.a.LJFF.get()) {
                        C806830VeA c806830VeA = this.a;
                        c806830VeA.getClass();
                        List<String> listAllUidList = AccountProxyService.userService().allUidList();
                        Intrinsics.checkNotNullExpressionValue(listAllUidList, "allUidList(...)");
                        User curUser = AccountProxyService.userService().getCurUser();
                        ArrayList arrayList = new ArrayList();
                        Iterator<T> it = listAllUidList.iterator();
                        while (it.hasNext()) {
                            C801500VPl c801500VPlFindSignificanUserInfo = AccountProxyService.userService().findSignificanUserInfo((String) it.next());
                            if (c801500VPlFindSignificanUserInfo != null) {
                                arrayList.add(c801500VPlFindSignificanUserInfo);
                            }
                        }
                        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                        Iterator it2 = mutableList.iterator();
                        while (true) {
                            strLJIIIIZZ = null;
                            if (it2.hasNext()) {
                                next = it2.next();
                                if (Intrinsics.areEqual(((C801500VPl) next).LJIIIZ(), curUser.getUid())) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        C801500VPl c801500VPl = (C801500VPl) next;
                        String uid = curUser.getUid();
                        String secUid = curUser.getSecUid();
                        String nickname = curUser.getNickname();
                        String str = curUser.avatarUri;
                        UrlModel avatarThumb = curUser.getAvatarThumb();
                        if (avatarThumb != null) {
                            urlList = avatarThumb.getUrlList();
                        } else {
                            urlList = null;
                        }
                        C408960Ftz c408960Ftz = new C408960Ftz(str, urlList);
                        Long lValueOf = Long.valueOf(curUser.getFansCount());
                        Long lValueOf2 = Long.valueOf(curUser.getNewFriendCount());
                        Integer numValueOf = Integer.valueOf(curUser.isSecret() ? 1 : 0);
                        int iLJ = 0;
                        if (c801500VPl != null) {
                            zLJIIJJI = c801500VPl.LJIIJJI();
                        } else {
                            zLJIIJJI = false;
                        }
                        Boolean boolValueOf = Boolean.valueOf(zLJIIJJI);
                        if (c801500VPl != null) {
                            iLJ = c801500VPl.LJ();
                        }
                        if (c801500VPl == null || (strLIZLLL = c801500VPl.LIZLLL()) == null) {
                            strLIZLLL = "";
                        }
                        if (c801500VPl != null) {
                            strLJIIJ = c801500VPl.LJIIJ();
                            strLJI = c801500VPl.LJI();
                            strLJIIIIZZ = c801500VPl.LJIIIIZZ();
                        } else {
                            strLJIIJ = null;
                            strLJI = null;
                        }
                        c806830VeA.LIZJ = new C806850VeC(uid, secUid, nickname, c408960Ftz, lValueOf, lValueOf2, numValueOf, null, null, null, null, boolValueOf, iLJ, strLIZLLL, strLJIIJ, strLJI, strLJIIIIZZ, null);
                        c806830VeA.LJ = EasySwitchAccountHelper.Cache.LIZ;
                        Intrinsics.checkNotNull(curUser);
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : mutableList) {
                            if (!Intrinsics.areEqual(((C801500VPl) obj).LJIIIZ(), curUser.getUid())) {
                                arrayList2.add(obj);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                        Iterator it3 = arrayList2.iterator();
                        while (it3.hasNext()) {
                            C801500VPl c801500VPl2 = (C801500VPl) it3.next();
                            Map<String, Triple<Long, Boolean, Integer>> map = EasySwitchAccountHelper.Cache.LIZ;
                            C806850VeC c806850VeCLIZ = EasySwitchAccountHelper.Cache.LIZ(c801500VPl2.LJIIIZ());
                            if (c806850VeCLIZ == null) {
                                c806850VeCLIZ = new C806850VeC(c801500VPl2.LJIIIZ(), c801500VPl2.LJII(), c801500VPl2.LJFF(), new C408960Ftz(c801500VPl2.LIZJ(), CollectionsKt__CollectionsJVMKt.listOf(c801500VPl2.LIZJ())), null, null, null, null, null, null, null, Boolean.valueOf(c801500VPl2.LJIIJJI()), c801500VPl2.LJ(), c801500VPl2.LIZLLL(), c801500VPl2.LJIIJ(), c801500VPl2.LJI(), c801500VPl2.LJIIIIZZ(), null);
                            }
                            arrayList3.add(c806850VeCLIZ);
                        }
                        RunOnThreadKt.LIZ(new ALambdaS544S0200000_19(c806830VeA, (C806830VeA) arrayList3, (List<C806850VeC>) 85));
                        C806830VeA.LIZLLL(c806830VeA, mutableList, curUser, "profile", false, 8);
                        CallScope callScope = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        CallResult callResult = callScope.getCallResult();
                        c806830VeA.LIZIZ(curUser, mutableList);
                        ?? r1 = Unit.INSTANCE;
                        callResult.value = r1;
                        callScope.setHasMatched(true);
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        DefaultAccountFlavorService.LIZ().isCurrentAppCallOnAdapted();
                        if (!callScope.getHasMatched()) {
                            callScope.getCallResult().value = r1;
                        }
                        callScope.getCallResult();
                    }
                }
            });
        }
    }

    public final void LIZJ(boolean z) {
        Function5<C806850VeC, List<C806850VeC>, Set<C801500VPl>, Map<String, Triple<Long, Boolean, Integer>>, Boolean, Unit> function5 = this.LIZ;
        C806850VeC c806850VeC = this.LIZJ;
        C806850VeC c806850VeCLIZ = null;
        if (c806850VeC != null) {
            c806850VeCLIZ = C806850VeC.LIZ(c806850VeC, null, 262143);
        }
        function5.invoke(c806850VeCLIZ, CollectionsKt___CollectionsKt.toList(this.LIZLLL), this.LIZIZ, this.LJ, Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C806830VeA(Function5<? super C806850VeC, ? super List<C806850VeC>, ? super Set<C801500VPl>, ? super Map<String, Triple<Long, Boolean, Integer>>, ? super Boolean, Unit> onDataUpdateListener) {
        Intrinsics.checkNotNullParameter(onDataUpdateListener, "onDataUpdateListener");
        this.LIZ = onDataUpdateListener;
        this.LIZLLL = new ArrayList();
        this.LJ = new LinkedHashMap();
        this.LJFF = new AtomicBoolean(false);
        this.LJI = new CopyOnWriteArrayList<>();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.util.Set] */
    public final void LIZIZ(User user, List list) {
        if (((VcdService) AccountProxyService.vcdService()).LIZIZ()) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            CallResult callResult = callScope.getCallResult();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (StringExtKt.isNotNullOrEmpty(((C801500VPl) obj).LJIIJ())) {
                    arrayList.add(obj);
                }
            }
            callResult.value = CollectionsKt___CollectionsKt.toSet(arrayList);
            callScope.setHasMatched(true);
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            DefaultAccountFlavorService.LIZ().isCurrentAppCallOnAdapted();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = null;
            }
            this.LIZIZ = (Set) callScope.getCallResult().value;
            return;
        }
        ((VcdService) AccountProxyService.vcdService()).LIZ(new ALambdaS492S0200000_19(this, user, 96), new ALambdaS903S0100000_19(this, 566));
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x009c, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(java.util.List<X.C806850VeC> r11, java.util.Set<java.lang.String> r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C806830VeA.LJ(java.util.List, java.util.Set, boolean):void");
    }

    public static void LIZLLL(final C806830VeA c806830VeA, final List list, final User user, final String str, final boolean z, int i) {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        if (!c806830VeA.LJFF.get()) {
            c806830VeA.LJI.add(Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.profile.ui.EasySwitchAccountDataProvider$updateAccounts$disposable$1
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<List<C806850VeC>> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    Lazy lazy = EasySwitchAccountApi.LIZ;
                    EasySwitchAccountApi.LIZ(str, list).subscribeOn(Schedulers.io()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS492S0200000_19((ObservableEmitter) emitter, (ObservableEmitter<List<C806850VeC>>) c806830VeA, (C806830VeA) 98), 201), new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(emitter, (ObservableEmitter<List<C806850VeC>>) 568), 201));
                }
            }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new Function1<List<? extends C806850VeC>, Unit>() { // from class: com.ss.android.ugc.aweme.profile.ui.EasySwitchAccountDataProvider$updateAccounts$disposable$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List] */
                /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList] */
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends C806850VeC> list2) {
                    Object next;
                    final ?? list3;
                    Object next2;
                    String strLJII;
                    List<? extends C806850VeC> list4 = list2;
                    Intrinsics.checkNotNull(list4);
                    final List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list4);
                    final LinkedHashSet linkedHashSet = new LinkedHashSet();
                    User user2 = user;
                    Iterator it = mutableList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((C806850VeC) next).LJIILIIL(), user2.getUid())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C806850VeC c806850VeC = (C806850VeC) next;
                    if (c806850VeC != null) {
                        C806850VeC c806850VeC2 = this.this$0.LIZJ;
                        if (c806850VeC2 != null) {
                            c806850VeC2.LJIJJLI(c806850VeC.LJI());
                        }
                        C806850VeC c806850VeC3 = this.this$0.LIZJ;
                        if (c806850VeC3 != null) {
                            c806850VeC3.LJIL(c806850VeC.LJII());
                        }
                        C806850VeC c806850VeC4 = this.this$0.LIZJ;
                        if (c806850VeC4 != null) {
                            c806850VeC4.LJJII(c806850VeC.LJIIL());
                        }
                        C806850VeC c806850VeC5 = this.this$0.LIZJ;
                        if (c806850VeC5 != null) {
                            c806850VeC5.LJJ(c806850VeC.LJIIZILJ());
                        }
                        C806850VeC c806850VeC6 = this.this$0.LIZJ;
                        if (c806850VeC6 != null) {
                            c806850VeC6.LJJIII(c806850VeC.LJIILJJIL());
                        }
                        mutableList.remove(c806850VeC);
                    }
                    final C806830VeA c806830VeA2 = this.this$0;
                    final boolean z2 = z;
                    final List<C801500VPl> list5 = list;
                    RunOnThreadKt.LIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.profile.ui.EasySwitchAccountDataProvider$updateAccounts$disposable$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            String strLJII2;
                            Object next3;
                            List<C806850VeC> list6 = mutableList;
                            List<C801500VPl> list7 = list5;
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list6, 10));
                            for (C806850VeC c806850VeCLIZ : list6) {
                                if (!StringExtKt.isNotNullOrEmpty(c806850VeCLIZ.LJIIJJI())) {
                                    Iterator<T> it2 = list7.iterator();
                                    while (true) {
                                        strLJII2 = null;
                                        if (it2.hasNext()) {
                                            next3 = it2.next();
                                            if (Intrinsics.areEqual(c806850VeCLIZ.LJIILIIL(), ((C801500VPl) next3).LJIIIZ())) {
                                                break;
                                            }
                                        } else {
                                            next3 = null;
                                            break;
                                        }
                                    }
                                    C801500VPl c801500VPl = (C801500VPl) next3;
                                    if (c801500VPl != null) {
                                        strLJII2 = c801500VPl.LJII();
                                    }
                                    c806850VeCLIZ = C806850VeC.LIZ(c806850VeCLIZ, strLJII2, 262141);
                                    c806850VeCLIZ.LJIJ();
                                }
                                arrayList.add(c806850VeCLIZ);
                            }
                            c806830VeA2.LJ(arrayList, linkedHashSet, z2);
                            return Unit.INSTANCE;
                        }
                    });
                    List<C801500VPl> list6 = list;
                    if (((Number) AccountSwitchAccountDataSettings.LIZ.getValue()).intValue() > 0) {
                        list3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                        for (C806850VeC c806850VeCLIZ : list4) {
                            if (!StringExtKt.isNotNullOrEmpty(c806850VeCLIZ.LJIIJJI())) {
                                Iterator it2 = list6.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        next2 = it2.next();
                                        if (Intrinsics.areEqual(c806850VeCLIZ.LJIILIIL(), ((C801500VPl) next2).LJIIIZ())) {
                                            break;
                                        }
                                    } else {
                                        next2 = null;
                                        break;
                                    }
                                }
                                C801500VPl c801500VPl = (C801500VPl) next2;
                                if (c801500VPl != null) {
                                    strLJII = c801500VPl.LJII();
                                } else {
                                    strLJII = null;
                                }
                                c806850VeCLIZ = C806850VeC.LIZ(c806850VeCLIZ, strLJII, 262141);
                            }
                            list3.add(c806850VeCLIZ);
                        }
                    } else {
                        list3 = CollectionsKt___CollectionsKt.toList(list4);
                    }
                    ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0VeD
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String strLJIILIIL;
                            for (C806850VeC c806850VeC7 : list3) {
                                Map<String, Triple<Long, Boolean, Integer>> map = EasySwitchAccountHelper.Cache.LIZ;
                                if (c806850VeC7 != null && (strLJIILIIL = c806850VeC7.LJIILIIL()) != null) {
                                    try {
                                        String json = GsonUtil.toJson(c806850VeC7);
                                        Keva keva = (Keva) EasySwitchAccountHelper.Cache.LIZIZ.getValue();
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("user_info_data_cache_");
                                        sb.append(strLJIILIIL);
                                        keva.storeString(StringBuilderCache.release(sb), json);
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.eas", "uca", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            }
                        }
                    });
                    return Unit.INSTANCE;
                }
            }, 201), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(444), 201)));
        }
    }
}
