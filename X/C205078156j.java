package X;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.collection.RenamedLruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.awemenotice.api.NoticeApi;
import com.ss.android.ugc.aweme.experiment.NoticePreferenceSwitch;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.sdk.IMFlavorServiceImpl;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.message.redPoint.RedPointManager;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import com.ss.android.ugc.aweme.notice.api.utils.NoticeLogger$ListLogger;
import com.ss.android.ugc.aweme.notification.ab.ShopNoticeSetting;
import com.ss.android.ugc.aweme.notification.migration.GeneralNoticeMigrationHelper;
import com.ss.android.ugc.aweme.notification.rips.GeneralNoticeSessionInteract;
import com.ss.android.ugc.aweme.notification.session.NoticeSessionProcessor;
import com.ss.android.ugc.aweme.notification.sidebar.SceneNoticeCount;
import com.ss.android.ugc.aweme.notification.sidebar.SideBarNoticeExperiment;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.MultiNoticeResponse;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.156j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205078156j {
    public static final AtomicBoolean LIZ = new AtomicBoolean(true);
    public static final ConcurrentHashMap<String, InterfaceC205077156i> LIZIZ = new ConcurrentHashMap<>();

    public static ConcurrentHashMap LIZ() {
        AtomicBoolean atomicBoolean = LIZ;
        if (atomicBoolean.get()) {
            atomicBoolean.set(false);
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            platformAbility.getSocialNotice().LIZ();
            platformAbility.getFollowFeed().LIZ();
            LIZIZ(new AbstractC205074156f() { // from class: X.156e
                public boolean LIZJ;

                @Override // X.InterfaceC205077156i
                public final String LLJLLIL() {
                    return "general";
                }

                @Override // X.AbstractC205074156f, X.InterfaceC205077156i
                public final void LLJZ() {
                    GeneralNoticeMigrationHelper.LIZIZ("onPreload");
                }

                @Override // X.InterfaceC205077156i
                public final void LLJLLL(int i) {
                    PlatformAbility.LIZIZ.getAccount().LJIIJ();
                    if (i == 2) {
                        AnonymousClass1584 anonymousClass1584 = AnonymousClass1584.LIZ;
                        AnonymousClass1584.LIZ();
                    }
                }

                @Override // X.InterfaceC205077156i
                public final void LLLIIII(C157B countMessage) {
                    Intrinsics.checkNotNullParameter(countMessage, "countMessage");
                    if (!LIZIZ(countMessage.LJII(), countMessage)) {
                        return;
                    }
                    AnonymousClass1584 anonymousClass1584 = AnonymousClass1584.LIZ;
                    AnonymousClass1584.LJI(countMessage.LJIJI, countMessage.LJIJJ, -1);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC205074156f, X.InterfaceC205077156i
                public final void LLLFFI(C157B countMessage) {
                    Object next;
                    Integer numValueOf;
                    List<SceneNoticeCount> list;
                    Intrinsics.checkNotNullParameter(countMessage, "countMessage");
                    if (!LIZIZ(countMessage.LJII(), countMessage)) {
                        return;
                    }
                    List arrayList = countMessage.LJIJ;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    if (SideBarNoticeExperiment.LIZ() && (list = countMessage.LJIJI) != null) {
                        AnonymousClass1584 anonymousClass1584 = AnonymousClass1584.LIZ;
                        Intrinsics.checkNotNull(list);
                        arrayList.addAll(AnonymousClass1584.LIZJ(list));
                    }
                    Set set = null;
                    if (countMessage.LJIJJLI == 1) {
                        EventBusWrapper.post(new C205081156m());
                        IMLog2.LJIIJ(IMModuleTag.UNREAD, "post clear=1 event", null);
                    } else {
                        if (countMessage.LJIJI != null && (!r0.isEmpty())) {
                            EventBusWrapper.post(new C205083156o());
                        }
                    }
                    if (!C158Z.LIZIZ.LIZJ()) {
                        return;
                    }
                    Iterable arrayList2 = countMessage.LJIL;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj : arrayList2) {
                        if (((C20461914vG) obj).LJIIJ()) {
                            arrayList3.add(obj);
                        }
                    }
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        List<Integer> listLIZLLL = ((C20461914vG) it.next()).LIZLLL();
                        if (listLIZLLL != null && listLIZLLL.size() == 1) {
                            int iIntValue = listLIZLLL.get(0).intValue();
                            InterfaceC20461314vA noticeService = IMInternalProxy.get().getNoticeService();
                            String strLJJJLL = AbstractC1867550yac.LJJJLL(iIntValue);
                            Intrinsics.checkNotNullExpressionValue(strLJJJLL, "generateSessionId(...)");
                            AbstractC1861480yQp abstractC1861480yQpLJ = noticeService.LJ(strLJJJLL);
                            if (abstractC1861480yQpLJ == null || !(abstractC1861480yQpLJ instanceof GeneralNoticeSessionInteract)) {
                                IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("officialNoticeMessageList noticeSession not get:");
                                sb.append(abstractC1861480yQpLJ);
                                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                                SparseArray<InterfaceC205119157y> sparseArray = RedPointManager.y.d;
                                if (sparseArray != null && sparseArray.get(4) != null && SideBarNoticeExperiment.LIZ()) {
                                    EventBusWrapper.post(new C205082156n());
                                }
                                C205092156x.LIZIZ("no_session");
                                return;
                            }
                        } else {
                            IMModuleTag iMModuleTag2 = IMModuleTag.UNREAD;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("officialNoticeMessageList meet unexpected data:");
                            sb2.append(arrayList3);
                            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                            C205092156x.LIZIZ("size");
                            return;
                        }
                    }
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        C20461914vG c20461914vG = (C20461914vG) it2.next();
                        List<Integer> listLIZLLL2 = c20461914vG.LIZLLL();
                        Intrinsics.checkNotNull(listLIZLLL2);
                        int iIntValue2 = listLIZLLL2.get(0).intValue();
                        Iterator it3 = arrayList.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                next = it3.next();
                                if (((NoticeCount) next).getGroup() == iIntValue2) {
                                    break;
                                }
                            } else {
                                next = set;
                                break;
                            }
                        }
                        NoticeCount noticeCount = (NoticeCount) next;
                        if (noticeCount != null) {
                            RedPointManager.y.l.LJII(noticeCount);
                            numValueOf = Integer.valueOf(C205091156w.LIZIZ(noticeCount, set));
                        } else {
                            numValueOf = set;
                        }
                        int i = AnonymousClass0356.LIZ;
                        if (iIntValue2 == i && IMInternalProxy.get().getB2CService().LIZJ()) {
                            EventBusWrapper.post(new C205084156p(i));
                        } else if (ShopNoticeSetting.LIZ() && iIntValue2 == 59) {
                            EventBusWrapper.post(new C205084156p(59));
                        } else {
                            BaseNotice baseNotice = new BaseNotice();
                            baseNotice.setGeneralNoticeStruct(new C205137158q(c20461914vG.LJIIIZ(), null, null, c20461914vG.LJ(), null, null, c20461914vG.LJII(), null, null, null, 0, null, null, null, null, null, null, null));
                            baseNotice.setNid(c20461914vG.LJFF());
                            baseNotice.setCreateTime(c20461914vG.LIZJ());
                            AnonymousClass1569.LIZJ(baseNotice, iIntValue2, numValueOf, null);
                            set = null;
                        }
                    }
                    C20460614v3.LJI(arrayList3);
                }

                public static AnonymousClass1561 LIZLLL(int i, AnonymousClass1561 anonymousClass1561) {
                    if (anonymousClass1561 == null) {
                        InterfaceC20461314vA noticeService = IMInternalProxy.get().getNoticeService();
                        String strLJJJLL = AbstractC1867550yac.LJJJLL(i);
                        Intrinsics.checkNotNullExpressionValue(strLJJJLL, "generateSessionId(...)");
                        AbstractC1861480yQp abstractC1861480yQpLJ = noticeService.LJ(strLJJJLL);
                        if (abstractC1861480yQpLJ != null && (abstractC1861480yQpLJ instanceof GeneralNoticeSessionInteract)) {
                            return ((GeneralNoticeSessionInteract) abstractC1861480yQpLJ).p;
                        }
                        return null;
                    }
                    return anonymousClass1561;
                }

                @Override // X.AbstractC205074156f, X.InterfaceC205077156i
                public final void LLLFZ(List list, boolean z) {
                    Iterator it;
                    if (!z && SideBarNoticeExperiment.LIZ()) {
                        AFLambdaS399S0000000_41 filter = AFLambdaS399S0000000_41.get$arr$(76);
                        Intrinsics.checkNotNullParameter(filter, "filter");
                        if (list != null && (it = list.iterator()) != null) {
                            while (it.hasNext()) {
                                if (((Boolean) filter.invoke(it.next())).booleanValue()) {
                                    it.remove();
                                }
                            }
                        }
                    }
                }

                @Override // X.AbstractC205074156f, X.InterfaceC205077156i
                public final void LLL(AnonymousClass1561 multiNoticeResult, String str) {
                    List<AnonymousClass1561> listLIZ;
                    Intrinsics.checkNotNullParameter(multiNoticeResult, "multiNoticeResult");
                    if (!IMFlavorServiceImpl.LIZLLL().LIZJ() && multiNoticeResult.LJ() == 59) {
                        NoticeSessionProcessor noticeSessionProcessor = C20460614v3.a;
                        C20460614v3.LIZ(59);
                        return;
                    }
                    if (TextUtils.isEmpty(str) && multiNoticeResult.LJ() == AnonymousClass0356.LIZ && IMInternalProxy.get().getB2CService().LIZJ()) {
                        List<C033G> listLJIILJJIL = multiNoticeResult.LJIILJJIL();
                        if (listLJIILJJIL != null) {
                            for (C033G c033g : listLJIILJJIL) {
                                if (Intrinsics.areEqual(c033g.LIZIZ(), ProfileManager.VERSION) && (listLIZ = c033g.LIZ()) != null) {
                                    AnonymousClass1567.LIZ(c033g.LIZIZ(), listLIZ);
                                }
                            }
                            return;
                        }
                        return;
                    }
                    int iLJ = multiNoticeResult.LJ();
                    C205080156l c205080156lLIZ = AbstractC205074156f.LIZ(multiNoticeResult);
                    IMLog2.LJIIJ(IMModuleTag.NOTICE_LIST, "GeneralNoticeHandler_handleMultiNotice", MapsKt__MapsKt.mapOf(TuplesKt.to("group", Integer.valueOf(iLJ)), TuplesKt.to(Scene.SCENE_SERVICE, String.valueOf(str)), TuplesKt.to("processAction.action", c205080156lLIZ.LIZ)));
                    int i = C205070156b.LIZ[c205080156lLIZ.LIZ.ordinal()];
                    if (i != 1 && i != 2) {
                        if (i == 3) {
                            NoticeSessionProcessor noticeSessionProcessor2 = C20460614v3.a;
                            C20460614v3.LIZ(iLJ);
                            return;
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    BaseNotice baseNotice = c205080156lLIZ.LIZIZ;
                    if (baseNotice == null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(iLJ);
                        sb.append(" has no data, can not convert session!");
                        CrashlyticsWrapper.log(4, "Notice", StringBuilderCache.release(sb));
                        return;
                    }
                    LLLIILIL(baseNotice, iLJ, multiNoticeResult, null, str);
                }

                @Override // X.AbstractC205074156f, X.InterfaceC205077156i
                public final void LLLII(int i, List list, List list2) {
                    RenamedLruCache<Integer, C1758630vkw> renamedLruCache;
                    C1758630vkw c1758630vkw;
                    ConcurrentHashMap<Integer, Long> concurrentHashMap = C205075156g.LIZ;
                    if (NoticePreferenceSwitch.LIZ()) {
                        if (i == 0) {
                            C205075156g.LIZ.put(5, Long.valueOf(SystemClock.elapsedRealtime()));
                        } else {
                            if (i == -1 || !NoticePreferenceSwitch.LIZ() || (c1758630vkw = (renamedLruCache = C205075156g.LIZIZ).get(Integer.valueOf(i))) == null) {
                                return;
                            }
                            c1758630vkw.LIZJ = SystemClock.elapsedRealtime();
                            renamedLruCache.put(Integer.valueOf(i), c1758630vkw);
                        }
                    }
                }

                @Override // X.AbstractC205074156f, X.InterfaceC205077156i
                public final void LLLIIIL(int i, List list, boolean z) {
                    C1758630vkw c1758630vkw;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : list) {
                        if (((AnonymousClass1561) obj).LJIIJJI()) {
                            arrayList2.add(obj);
                        }
                    }
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        AnonymousClass1561 anonymousClass1561 = (AnonymousClass1561) it.next();
                        C205079156k c205079156k = new C205079156k();
                        c205079156k.LIZJ(anonymousClass1561.LJ());
                        c205079156k.LIZIZ(1);
                        arrayList.add(c205079156k);
                    }
                    HashSet hashSet = new HashSet();
                    final ArrayList arrayList3 = new ArrayList();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        if (hashSet.add(Integer.valueOf(((C205079156k) next).LIZ()))) {
                            arrayList3.add(next);
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        C156C.LIZ.getClass();
                        NoticeApi noticeApi = C158S.b;
                        if (arrayList3.size() > 0) {
                            ArrayList arrayList4 = new ArrayList();
                            Iterator it3 = arrayList3.iterator();
                            while (it3.hasNext()) {
                                C205079156k c205079156k2 = (C205079156k) it3.next();
                                c205079156k2.getClass();
                                arrayList4.add(Integer.valueOf(c205079156k2.LIZ()));
                            }
                            Observable<MultiNoticeResponse> observableFetchAsyncMultiNotice = C158S.b.fetchAsyncMultiNotice(GsonUtil.toJson(arrayList4));
                            if (observableFetchAsyncMultiNotice != null) {
                                observableFetchAsyncMultiNotice.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<MultiNoticeResponse>() { // from class: X.1566
                                    public final /* synthetic */ AnonymousClass1568 a = new AnonymousClass1568() { // from class: X.1565
                                        @Override // X.AnonymousClass1568
                                        public final void LIZ(MultiNoticeResponse multiNoticeResponse) {
                                            Intrinsics.checkNotNullParameter(multiNoticeResponse, "multiNoticeResponse");
                                            List<AnonymousClass1561> listLJJLIIIJLJLI = multiNoticeResponse.LJJLIIIJLJLI();
                                            if (listLJJLIIIJLJLI != null) {
                                                AnonymousClass1567.LIZ(null, listLJJLIIIJLJLI);
                                            }
                                        }
                                    };

                                    @Override // io.reactivex.Observer
                                    public final void onComplete() {
                                    }

                                    @Override // io.reactivex.Observer
                                    public final void onSubscribe(Disposable disposable) {
                                    }

                                    @Override // io.reactivex.Observer
                                    public final void onError(Throwable th) {
                                        CrashlyticsWrapper.logException(th);
                                    }

                                    @Override // io.reactivex.Observer
                                    public final void onNext(MultiNoticeResponse multiNoticeResponse) {
                                        MultiNoticeResponse multiNoticeResponse2 = multiNoticeResponse;
                                        NoticeLogger$ListLogger.LJ(multiNoticeResponse2, "fetchAsyncMultiNoticeData");
                                        AnonymousClass1568 anonymousClass1568 = this.a;
                                        if (anonymousClass1568 != null && arrayList3 != null) {
                                            anonymousClass1568.LIZ(multiNoticeResponse2);
                                        }
                                    }
                                });
                            }
                        }
                    }
                    if (i == 0) {
                        ConcurrentHashMap<Integer, Long> concurrentHashMap = C205075156g.LIZ;
                        Long l = concurrentHashMap.get(4);
                        if (l != null) {
                            long jLongValue = l.longValue();
                            Long l2 = concurrentHashMap.get(5);
                            if (l2 != null) {
                                long jLongValue2 = l2.longValue();
                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                                c1849320y7D.LJIL(3, "notice_duration_type");
                                c1849320y7D.LJIJJLI(jLongValue2 - jLongValue, "duration_start_multi_return");
                                c1849320y7D.LJIJJLI(jElapsedRealtime - jLongValue2, "duration_multi_end");
                                c1849320y7D.LJIJJLI(jElapsedRealtime - jLongValue, "duration_total_time");
                                C205075156g.LIZ(c1849320y7D.builder());
                                concurrentHashMap.remove(4);
                                concurrentHashMap.remove(5);
                            }
                        }
                    } else {
                        ConcurrentHashMap<Integer, Long> concurrentHashMap2 = C205075156g.LIZ;
                        if (i != -1 && NoticePreferenceSwitch.LIZ() && (c1758630vkw = C205075156g.LIZIZ.get(Integer.valueOf(i))) != null) {
                            InterfaceC1866720yZH mobEvent = PlatformAbility.LIZIZ.getMobEvent();
                            C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
                            c1849320y7D2.LJIL(2, "notice_duration_type");
                            c1849320y7D2.LJIJJLI(c1758630vkw.LIZIZ - c1758630vkw.LIZ, "duration_start_count_return");
                            c1849320y7D2.LJIJJLI(c1758630vkw.LIZJ - c1758630vkw.LIZIZ, "duration_count_return_multi_return");
                            c1849320y7D2.LJIJJLI(SystemClock.elapsedRealtime() - c1758630vkw.LIZJ, "duration_multi_return_end");
                            c1849320y7D2.LJIJJLI(SystemClock.elapsedRealtime() - c1758630vkw.LIZ, "duration_total_time");
                            Map<String, String> mapBuilder = c1849320y7D2.builder();
                            Intrinsics.checkNotNull(mapBuilder, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            mobEvent.LIZIZ("notice_preformance_monitor", new JSONObject(mapBuilder), null, null, 0, false);
                        }
                    }
                    if (z && i == 0 && !this.LIZJ && !PlatformAbility.LIZIZ.getApplication().LJIIL()) {
                        IMInternalProxy.get().getNoticeService().LJII();
                        this.LIZJ = true;
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:34:0x0089  */
                /* JADX WARN: Removed duplicated region for block: B:36:0x008d  */
                /* JADX WARN: Removed duplicated region for block: B:42:0x00ac A[PHI: r3
                  0x00ac: PHI (r3v4 java.lang.String) = (r3v1 java.lang.String), (r3v5 java.lang.String) binds: [B:35:0x008b, B:33:0x0087] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:59:0x011b  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static X.AbstractC1861480yQp LIZJ(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r10, int r11, X.AnonymousClass1561 r12, java.lang.Integer r13) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 363
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C205073156e.LIZJ(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice, int, X.1561, java.lang.Integer):X.0yQp");
                }

                /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
                @Override // X.AbstractC205074156f, X.InterfaceC205077156i
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final boolean LLLIILIL(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r5, int r6, X.AnonymousClass1561 r7, java.lang.Integer r8, java.lang.String r9) throws org.json.JSONException {
                    /*
                        r4 = this;
                        java.lang.String r0 = "notice"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                        r0 = -1
                        r2 = 0
                        if (r0 != r6) goto L12
                        java.lang.String r3 = "transformNoticeToSession->group error "
                        r1 = 6
                        java.lang.String r0 = "Notice"
                        com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r0, r3)
                        return r2
                    L12:
                        com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
                        X.157D r0 = r0.getSocialNotice()
                        r0.LJJJJZI()
                        r3 = 52
                        if (r7 == 0) goto L91
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "NoticeSession: groupKind="
                        r1.append(r0)
                        int r0 = r7.LJFF()
                        r1.append(r0)
                        java.lang.String r0 = ", group="
                        r1.append(r0)
                        r1.append(r6)
                        java.lang.String r0 = ", unreadCount="
                        r1.append(r0)
                        r1.append(r8)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
                        int r1 = r7.LJFF()
                        r0 = 2
                        if (r1 != r0) goto L81
                        if (r6 != r3) goto La4
                        com.ss.android.ugc.aweme.notification.rips.UrgeSessionInteract r3 = new com.ss.android.ugc.aweme.notification.rips.UrgeSessionInteract
                        r3.<init>(r6, r5, r7)
                    L54:
                        r3.k = r9
                        boolean r0 = android.text.TextUtils.isEmpty(r9)
                        if (r0 != 0) goto L7c
                        boolean r0 = r3 instanceof com.ss.android.ugc.aweme.notification.rips.GeneralNoticeSessionInteract
                        if (r0 == 0) goto L7c
                        r0 = 90
                        if (r6 != r0) goto L7c
                        com.ss.android.ugc.aweme.im.service.IIMInternalService r0 = com.ss.android.ugc.aweme.im.IMInternalProxy.get()
                        X.0W4v r0 = r0.getB2CService()
                        boolean r0 = r0.LJ()
                        if (r0 == 0) goto L7c
                        r1 = r3
                        com.ss.android.ugc.aweme.notification.rips.GeneralNoticeSessionInteract r1 = (com.ss.android.ugc.aweme.notification.rips.GeneralNoticeSessionInteract) r1
                        r0 = 99991(0x18697, float:1.40117E-40)
                        r1.i = r0
                        r1.q = r2
                    L7c:
                        X.C20460614v3.LJII(r3)
                        r2 = 1
                    L80:
                        return r2
                    L81:
                        int r0 = r7.LJFF()
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                        X.C205076156h.LIZ(r6, r0)
                        X.0yQp r3 = LIZJ(r5, r6, r7, r8)
                        goto La8
                    L91:
                        if (r6 != r3) goto L9f
                        X.1561 r0 = LIZLLL(r6, r7)
                        if (r0 == 0) goto L80
                        com.ss.android.ugc.aweme.notification.rips.UrgeSessionInteract r3 = new com.ss.android.ugc.aweme.notification.rips.UrgeSessionInteract
                        r3.<init>(r6, r5, r0)
                        goto L54
                    L9f:
                        X.0yQp r3 = LIZJ(r5, r6, r7, r8)
                        goto La8
                    La4:
                        X.0yQp r3 = LIZJ(r5, r6, r7, r8)
                    La8:
                        if (r3 == 0) goto L80
                        goto L54
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C205073156e.LLLIILIL(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice, int, X.1561, java.lang.Integer, java.lang.String):boolean");
                }
            });
        }
        return LIZIZ;
    }

    public static void LIZIZ(AbstractC205074156f handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (!TextUtils.isEmpty(handler.LLJLLIL()) && LIZ().get(handler.LLJLLIL()) == null) {
            LIZ().put(handler.LLJLLIL(), handler);
        }
    }

    public static boolean LIZJ(NoticeCount noticeCount) {
        Intrinsics.checkNotNullParameter(noticeCount, "noticeCount");
        Iterator it = LIZ().entrySet().iterator();
        while (it.hasNext()) {
            if (!((InterfaceC205077156i) ((Map.Entry) it.next()).getValue()).LLJZIJLIL(noticeCount)) {
                return false;
            }
        }
        return true;
    }
}
