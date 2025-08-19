package X;

import Y.ACallableS428S0100000_41;
import Y.AConsumerS182S0000000_19;
import Y.AFunctionS239S0000000_41;
import Y.AObjectS10S1101000_41;
import Y.AObjectS120S0000000_27;
import Y.AObjectS330S0100000_41;
import Y.AObjectS519S0100000_41;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.collection.RenamedLruCache;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.framwork.core.utils.ListUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.awemenotice.api.NoticeApi;
import com.ss.android.ugc.aweme.experiment.NoticeMultiDataOptExperiment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.IMFlavorServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.message.redPoint.NoticeHideManager;
import com.ss.android.ugc.aweme.message.redPoint.RedPointManager;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import com.ss.android.ugc.aweme.notice.api.bean.NotificationIndicator;
import com.ss.android.ugc.aweme.notice.api.bean.StrangerNoticeMessage;
import com.ss.android.ugc.aweme.notice.api.utils.NoticeLogger$ListLogger;
import com.ss.android.ugc.aweme.notice.api.utils.YellowPointMonitorUtils;
import com.ss.android.ugc.aweme.notification.ab.GeneralNoticeUpdateOptExperiment;
import com.ss.android.ugc.aweme.notification.migration.GeneralNoticeMigrationHelper;
import com.ss.android.ugc.aweme.notification.rips.GeneralNoticeSessionInteract;
import com.ss.android.ugc.aweme.notification.rips.NoticePopMenuOptSetting;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.GeneralNoticeUpdateType;
import com.ss.android.ugc.aweme.socialnotice.bean.MultiNoticeResponse;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;

/* renamed from: X.156s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205087156s implements InterfaceC205119157y, InterfaceC205127158g {
    public InterfaceC205090156v LIZ;
    public int LIZIZ;
    public final Map<Integer, Integer> LIZJ = PlatformAbility.LIZIZ.getSocialNotice().LJJLIIJ();

    @Override // X.InterfaceC205127158g
    public final void unBindView() {
        unRegister();
        this.LIZ = null;
        C156C.LIZ.a.clear();
    }

    @Override // X.InterfaceC205127158g
    public final void unRegister() {
        EventBusWrapper.unregister(this);
        NoticeManager.LIZJ().unRegisterRedPointListener(2, this);
    }

    public C205087156s() {
        Keva.getRepo("ab_repo_cold_boot");
    }

    @Override // X.InterfaceC205127158g
    public final void register() {
        EventBusWrapper.register(this);
        NoticeManager.LIZJ().registerRedPointListener(2, this);
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "NewsPresenter_register", null);
    }

    public static void LIZJ() {
        ArrayList arrayList = new ArrayList();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (!platformAbility.getSocialNotice().LJLJLLL()) {
            DefaultFlavorService.LIZIZ().LIZ();
            arrayList.add(LJ(platformAbility.getSocialNotice().LJJIIJZLJL()));
            arrayList.add(LJ(platformAbility.getSocialNotice().LJJJLL()));
            if (platformAbility.getSocialNotice().LJJJJLL()) {
                arrayList.add(LJ(platformAbility.getSocialNotice().LJJJZ()));
            }
        }
        arrayList.add(LJ(52));
        if (C1857550yKU.LIZ() != null) {
            arrayList.add(LJ(63));
        }
        if (IMFlavorServiceImpl.LIZLLL().LIZJ()) {
            arrayList.add(LJ(59));
        }
        LIZLLL(0, arrayList, true);
    }

    public static C205079156k LJ(int i) {
        C205079156k c205079156k = new C205079156k();
        c205079156k.LIZJ(i);
        c205079156k.LIZIZ(1);
        return c205079156k;
    }

    @Override // X.InterfaceC205127158g
    public final void LIZIZ(C205128158h c205128158h) {
        this.LIZ = c205128158h;
        c205128158h.LJ();
        register();
    }

    @Subscribe
    public void onRefreshInteractiveNoticeEvent(AnonymousClass1581 anonymousClass1581) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(LJ(PlatformAbility.LIZIZ.getSocialNotice().LJJIIJZLJL()));
        LIZLLL(0, arrayList, false);
    }

    @Subscribe
    public void onRetryNoticeEvent(C157G c157g) {
        int i = this.LIZIZ;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (i <= platformAbility.getSocialNotice().LJJLJLI()) {
            platformAbility.getSocialNotice().LJJZ();
            this.LIZIZ++;
            LIZJ();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent(String str) {
        HashMap map = new HashMap();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("");
        map.put("action", StringBuilderCache.release(sb));
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "NewsPresenter_onEvent", map);
        if (TextUtils.equals("sessionListFragment-onMain", str)) {
            Task.call(new ACallableS428S0100000_41(this, 15), Task.BACKGROUND_EXECUTOR);
        }
    }

    @Subscribe
    public void onNoticeUpdateEvent(C205084156p c205084156p) {
        HashMap map = new HashMap();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c205084156p);
        sb.append("");
        map.put("event", StringBuilderCache.release(sb));
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "NewsPresenter_onNoticeUpdateEvent", map);
        ArrayList arrayList = new ArrayList();
        arrayList.add(LJ(c205084156p.LIZ));
        LIZLLL(0, arrayList, true);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onInteractiveUpdateEvent(C205089156u c205089156u) {
        InterfaceC205090156v interfaceC205090156v;
        HashMap map = new HashMap();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c205089156u);
        sb.append("");
        map.put("event", StringBuilderCache.release(sb));
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "NewsPresenter_onInteractiveUpdateEvent", map);
        List<NoticeCount> list = c205089156u.LIZ;
        for (int i = 0; i < list.size(); i++) {
            NoticeCount noticeCount = list.get(i);
            if (noticeCount.getCount() >= 0) {
                int group = noticeCount.getGroup();
                if (PlatformAbility.LIZIZ.getSocialNotice().LJLJLLL() && (interfaceC205090156v = this.LIZ) != null) {
                    interfaceC205090156v.LIZIZ(group);
                }
            }
        }
    }

    @Subscribe
    public void onNoticeDeleteEvent(C504120Jj5 c504120Jj5) {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getSocialNotice().LJL()) {
            DefaultFlavorService.LIZIZ().LIZ();
            int iLJJJLL = platformAbility.getSocialNotice().LJJJLL();
            ArrayList arrayList = new ArrayList();
            arrayList.add(LJ(iLJJJLL));
            arrayList.add(LJ(platformAbility.getSocialNotice().LJJIIJZLJL()));
            if (platformAbility.getSocialNotice().LJJJJLL()) {
                arrayList.add(LJ(platformAbility.getSocialNotice().LJJJZ()));
            }
            LIZLLL(-1, arrayList, true);
        }
    }

    @Override // X.InterfaceC205119157y
    public final void LIZ(C157B c157b) {
        if (c157b.LJII() == 11) {
            int iLJIIIIZZ = c157b.LJIIIIZZ();
            if (iLJIIIIZZ == 0) {
                IIMInternalService iIMInternalService = IMInternalProxy.get();
                if (iIMInternalService != null) {
                    Bundle bundle = new Bundle();
                    StrangerNoticeMessage strangerNoticeMessageLJIIJJI = c157b.LJIIJJI();
                    if (strangerNoticeMessageLJIIJJI != null) {
                        bundle.putLong("last_create_time", strangerNoticeMessageLJIIJJI.getCreateTime());
                        bundle.putString("from_user_id", strangerNoticeMessageLJIIJJI.getFromUser().getUid());
                        bundle.putString("from_user_name", strangerNoticeMessageLJIIJJI.getFromUser().getNickName());
                        bundle.putString("from_user_content", strangerNoticeMessageLJIIJJI.getContent());
                        bundle.putInt("from_user_msg_type", strangerNoticeMessageLJIIJJI.getMsgType());
                        bundle.putBoolean("is_recalled", strangerNoticeMessageLJIIJJI.isRecalled());
                    }
                    Lazy lazy = NoticeManager.LIZ;
                    bundle.putInt("unread_count", NoticeManager.LJI(new int[]{11}));
                    iIMInternalService.getNoticeService().LJIIIIZZ(3);
                }
                InterfaceC205090156v interfaceC205090156v = this.LIZ;
                if (interfaceC205090156v != null) {
                    interfaceC205090156v.LIZ(c157b.LJII(), c157b.LJI());
                    return;
                }
                return;
            }
            if (iLJIIIIZZ != 1) {
                return;
            }
            new Bundle();
            IMInternalProxy.get().getNoticeService().LJIIIIZZ(4);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onAggregatedEvent(C205088156t c205088156t) {
        InterfaceC205090156v interfaceC205090156v;
        HashMap map = new HashMap();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c205088156t);
        sb.append("");
        map.put("event", StringBuilderCache.release(sb));
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "NewsPresenter_onAggregatedEvent", map);
        List<NoticeCount> list = c205088156t.LIZLLL;
        if (!ListUtils.isEmpty(list)) {
            ArrayList arrayList = new ArrayList();
            for (NoticeCount noticeCount : list) {
                int count = noticeCount.getCount();
                if (count == 0) {
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    if (!platformAbility.getSocialNotice().LJLJLLL()) {
                        DefaultFlavorService.LIZIZ().LIZ();
                        int iLJJJLL = platformAbility.getSocialNotice().LJJJLL();
                        Iterator it = arrayList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((C205079156k) it.next()).LIZ() == iLJJJLL) {
                                    break;
                                }
                            } else {
                                arrayList.add(LJ(iLJJJLL));
                                break;
                            }
                        }
                    }
                } else if (count >= 0) {
                }
                int group = noticeCount.getGroup();
                PlatformAbility platformAbility2 = PlatformAbility.LIZIZ;
                if (platformAbility2.getSocialNotice().LJLJLLL() && (interfaceC205090156v = this.LIZ) != null) {
                    interfaceC205090156v.LIZIZ(group);
                }
                if (count <= 0 && noticeCount.getDeleteNoticeType() <= 0) {
                    Integer num = this.LIZJ.get(Integer.valueOf(group));
                    if (num != null) {
                        RedPointManager redPointManager = RedPointManager.y;
                        int iIntValue = num.intValue();
                        if (redPointManager.LIZJ()) {
                            AbstractC1861480yQp abstractC1861480yQpLJ = IMInternalProxy.get().getNoticeService().LJ(AbstractC1867550yac.LJJJLL(iIntValue));
                            platformAbility2.getSocialNotice().LJJJJ(abstractC1861480yQpLJ, new AObjectS519S0100000_41(abstractC1861480yQpLJ, 1));
                        }
                    }
                    GeneralNoticeUpdateOptExperiment.LIZ.getClass();
                    Iterator it2 = ((ArrayList) GeneralNoticeUpdateOptExperiment.LIZJ.getValue()).iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (((Number) it2.next()).intValue() == group) {
                            if (RedPointManager.y.LIZJ()) {
                                AbstractC1861480yQp abstractC1861480yQpLJ2 = IMInternalProxy.get().getNoticeService().LJ(AbstractC1867550yac.LJJJLL(group));
                                if (abstractC1861480yQpLJ2 instanceof GeneralNoticeSessionInteract) {
                                    AbstractC1863140yTV abstractC1863140yTV = (AbstractC1863140yTV) abstractC1861480yQpLJ2;
                                    if (abstractC1863140yTV.n != 0) {
                                        abstractC1863140yTV.n = 0;
                                        C20460614v3.LJII(abstractC1861480yQpLJ2);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    int showType = noticeCount.getShowType();
                    Integer num2 = this.LIZJ.get(Integer.valueOf(group));
                    HashMap map2 = new HashMap();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(group);
                    sb2.append("");
                    map2.put("group", StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(showType);
                    sb3.append("");
                    map2.put("showType", StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(num2);
                    sb4.append("");
                    map2.put("targetInteractiveGroup", StringBuilderCache.release(sb4));
                    IMLog2.LJIIJ(IMModuleTag.UNREAD, "NewsPresenter_initMultiNoticeListAndNotifyViewUpdate", map2);
                    if (group == 63) {
                        if (C1857550yKU.LIZ() != null) {
                            arrayList.add(LJ(63));
                        }
                    } else if (num2 != null) {
                        if (!platformAbility2.getSocialNotice().LJLJLLL()) {
                            DefaultFlavorService.LIZIZ().LIZ();
                            arrayList.add(LJ(num2.intValue()));
                        }
                    } else if (showType != 0) {
                        arrayList.add(LJ(group));
                    }
                }
            }
            int size = arrayList.size();
            if (size > 0) {
                IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("NewsPresenter_onAggregatedEvent2 multiNoticeSize=");
                sb5.append(size);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb5), null);
                LIZLLL(c205088156t.LIZIZ, arrayList, false);
                return;
            }
            IMLog2.LJIIJ(IMModuleTag.UNREAD, "NewsPresenter_onAggregatedEvent3 multiNoticeSize=empty", null);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.1564] */
    public static void LIZLLL(final int i, List list, final boolean z) {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (hashSet.add(Integer.valueOf(((C205079156k) obj).LIZ()))) {
                arrayList.add(obj);
            }
        }
        final List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        Iterator it = C205078156j.LIZ().entrySet().iterator();
        while (it.hasNext()) {
            ((InterfaceC205077156i) ((Map.Entry) it.next()).getValue()).LLLFZ(mutableList, z);
        }
        if (mutableList != null) {
            NoticeLogger$ListLogger.LIZLLL(mutableList, z);
        }
        final C156B c156b = C156C.LIZ;
        final ?? r1 = new AnonymousClass1568() { // from class: X.1564
            @Override // X.AnonymousClass1568
            public final void LIZ(MultiNoticeResponse multiNoticeResponse) {
                Intrinsics.checkNotNullParameter(multiNoticeResponse, "multiNoticeResponse");
                if (Intrinsics.areEqual(multiNoticeResponse.LJJLIIIJLLLLLLLZ(), Boolean.TRUE)) {
                    Keva keva = C14PG.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(C1857550yKU.LIZIZ());
                    sb2.append("_server_exit_");
                    sb.append(StringBuilderCache.release(sb2));
                    sb.append(-1006);
                    keva.storeBoolean(StringBuilderCache.release(sb), true);
                    IMInternalProxy.get().getNoticeService().LIZ("general_notice_migration_-1006");
                } else {
                    GeneralNoticeMigrationHelper.LIZIZ("multi");
                }
                List<AnonymousClass1561> listLJJLIIIJLJLI = multiNoticeResponse.LJJLIIIJLJLI();
                IMLog2.LJIIJ(IMModuleTag.NOTICE_LIST, "NoticeDataProcessor_fetchMultiNoticeData", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("noticeListStruct", String.valueOf(listLJJLIIIJLJLI))));
                List<C205079156k> list2 = mutableList;
                int i2 = i;
                Iterator it2 = C205078156j.LIZ().entrySet().iterator();
                while (it2.hasNext()) {
                    ((InterfaceC205077156i) ((Map.Entry) it2.next()).getValue()).LLLII(i2, list2, listLJJLIIIJLJLI);
                }
                if (listLJJLIIIJLJLI != null && !ListUtils.isEmpty(listLJJLIIIJLJLI)) {
                    AnonymousClass1567.LIZ(null, listLJJLIIIJLJLI);
                    boolean z2 = z;
                    int i3 = i;
                    Iterator it3 = C205078156j.LIZ().entrySet().iterator();
                    while (it3.hasNext()) {
                        ((InterfaceC205077156i) ((Map.Entry) it3.next()).getValue()).LLLIIIL(i3, listLJJLIIIJLJLI, z2);
                    }
                }
            }
        };
        c156b.getClass();
        PlatformAbility.LIZIZ.getHostEnv().LJIIZILJ().getClass();
        if (C1858640yMF.LJIILJJIL) {
            Single.fromObservable(Observable.just(mutableList).subscribeOn(Schedulers.io()).map(new AFunctionS239S0000000_41(z, 1)).flatMap(new Function() { // from class: X.156q
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj2) {
                    boolean z2;
                    C156B c156b2 = c156b;
                    boolean z3 = z;
                    final List list2 = (List) obj2;
                    c156b2.getClass();
                    if (((Boolean) NoticeMultiDataOptExperiment.LIZ.getValue()).booleanValue() && z3) {
                        ArrayList arrayList2 = new ArrayList();
                        ConcurrentHashMap<Integer, Integer> concurrentHashMap = RedPointManager.y.l.LIZLLL;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry<Integer, Integer> entry : concurrentHashMap.entrySet()) {
                            int iIntValue = entry.getKey().intValue();
                            if (iIntValue >= 0 && !ArraysKt___ArraysKt.contains(C205086156r.LIZ, iIntValue) && iIntValue != 106 && iIntValue != 99201) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        if (!linkedHashMap.isEmpty()) {
                            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                                if (((Integer) entry2.getValue()).intValue() > 0) {
                                    C205079156k c205079156k = new C205079156k();
                                    c205079156k.LIZJ(((Integer) entry2.getKey()).intValue());
                                    c205079156k.LIZIZ(((Integer) entry2.getValue()).intValue());
                                    arrayList2.add(c205079156k);
                                }
                            }
                        }
                        NoticeApi noticeApi = C158S.b;
                        PlatformAbility.LIZIZ.getHostEnv().LJIIZILJ().getClass();
                        final String json = null;
                        if (!C1858640yMF.LJIILJJIL || list2 == null || list2.size() <= 0) {
                            return null;
                        }
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            it2.next().getClass();
                        }
                        if (arrayList2.size() > 0) {
                            try {
                                json = GsonUtil.toJson(arrayList2);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.api.not4", "fetchMultiNoticeWithUnread", "java/lang/Exception", ProfileManager.VERSION);
                                IMLog.LIZJ("notice/multi unreadCounts toJsonString fail");
                            }
                        }
                        final int i2 = z3 ? 1 : 0;
                        return AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.155r
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                List list3 = list2;
                                int i3 = i2;
                                String str = json;
                                CallScope callScope = (CallScope) obj3;
                                callScope.on(1, new AObjectS10S1101000_41(list3, i3, str, 0));
                                return callScope.onDefault(new AObjectS10S1101000_41(list3, i3, str, 1));
                            }
                        });
                    }
                    return C158S.LIZ(list2, z3);
                }
            }).map(new Function() { // from class: X.156A
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj2) {
                    boolean z2 = z;
                    MultiNoticeResponse multiNoticeResponse = (MultiNoticeResponse) obj2;
                    List<AnonymousClass1561> listLJJLIIIJLJLI = multiNoticeResponse.LJJLIIIJLJLI();
                    Lazy lazy = NoticeHideManager.LIZ;
                    if (listLJJLIIIJLJLI != null) {
                        if (NoticePopMenuOptSetting.LIZ()) {
                            Iterator<AnonymousClass1561> it2 = listLJJLIIIJLJLI.iterator();
                            while (it2.hasNext()) {
                                AnonymousClass1561 next = it2.next();
                                if (!CollectionUtils.isEmpty(next.LJIIL())) {
                                    long jLJI = next.LJI();
                                    List<BaseNotice> listLJIIL = next.LJIIL();
                                    Intrinsics.checkNotNull(listLJIIL);
                                    if (jLJI >= listLJIIL.get(0).getCreateTime()) {
                                        it2.remove();
                                        NoticeManager.LIZ("NoticeHideManager_filterHideNotice", next.LJ());
                                        IMLog2.INSTANCE.getDelegate().logPostUnread(next.LJ(), -1, "NoticeHideManager filterHideNotice");
                                        EventBusWrapper.post(new NotificationIndicator("NoticeHideManager_filterHideNotice", next.LJ(), -1));
                                        NoticeHideManager.LIZLLL(next.LJ(), true);
                                    }
                                }
                                NoticeHideManager.LIZLLL(next.LJ(), false);
                            }
                        }
                        if (z2) {
                            HashSet hashSet2 = new HashSet();
                            for (int i2 = 0; i2 < listLJJLIIIJLJLI.size(); i2++) {
                                hashSet2.add(Integer.valueOf(listLJJLIIIJLJLI.get(i2).LJ()));
                            }
                            List<C20460314v0> listLIZJ = C20460614v3.LIZJ();
                            if (listLIZJ != null) {
                                for (int i3 = 0; i3 < listLIZJ.size(); i3++) {
                                    C20460314v0 c20460314v0 = listLIZJ.get(i3);
                                    if (!hashSet2.contains(Integer.valueOf(c20460314v0.LIZ))) {
                                        AnonymousClass1561 anonymousClass1561 = new AnonymousClass1561();
                                        anonymousClass1561.LJIIZILJ(c20460314v0.LIZ);
                                        anonymousClass1561.LJJ(GeneralNoticeUpdateType.DELETE.getValue());
                                        listLJJLIIIJLJLI.add(anonymousClass1561);
                                    }
                                }
                            }
                        }
                    }
                    return multiNoticeResponse;
                }
            })).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnSuccess(new Consumer() { // from class: X.0UoJ
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj2) {
                    final int i2 = i;
                    if (YellowPointMonitorUtils.LIZ()) {
                        Observable.just(obj2).delay(1L, TimeUnit.SECONDS).subscribeOn(Schedulers.computation()).subscribe(new Consumer() { // from class: X.1571
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Removed duplicated region for block: B:57:0x00f6  */
                            /* JADX WARN: Removed duplicated region for block: B:67:0x00e4 A[SYNTHETIC] */
                            /* JADX WARN: Removed duplicated region for block: B:73:0x008e A[SYNTHETIC] */
                            /* JADX WARN: Type inference failed for: r2v11, types: [java.util.ArrayList] */
                            /* JADX WARN: Type inference failed for: r2v6, types: [java.util.List] */
                            /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Iterable] */
                            @Override // io.reactivex.functions.Consumer
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void accept(java.lang.Object r11) throws org.json.JSONException {
                                /*
                                    r10 = this;
                                    int r3 = r1
                                    com.ss.android.ugc.aweme.socialnotice.bean.MultiNoticeResponse r11 = (com.ss.android.ugc.aweme.socialnotice.bean.MultiNoticeResponse) r11
                                    boolean r0 = com.ss.android.ugc.aweme.notice.api.utils.YellowPointMonitorUtils.LIZ()
                                    if (r0 == 0) goto Lfd
                                    if (r11 == 0) goto Lfd
                                    com.ss.android.ugc.aweme.feed.model.LogPbBean r9 = r11.getLogPbBean()
                                    boolean r0 = com.ss.android.ugc.aweme.notice.api.utils.YellowPointMonitorUtils.LIZ()
                                    r5 = 0
                                    java.lang.String r8 = ""
                                    if (r0 == 0) goto L84
                                    r0 = -1
                                    if (r3 == r0) goto L84
                                    java.util.List r1 = r11.LJJLIIIJLJLI()
                                    boolean r6 = com.bytedance.apm.util.ListUtils.isEmpty(r1)
                                    if (r1 == 0) goto L4d
                                    java.util.ArrayList r2 = new java.util.ArrayList
                                    r0 = 10
                                    int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
                                    r2.<init>(r0)
                                    java.util.Iterator r1 = r1.iterator()
                                L35:
                                    boolean r0 = r1.hasNext()
                                    if (r0 == 0) goto L51
                                    java.lang.Object r0 = r1.next()
                                    X.1561 r0 = (X.AnonymousClass1561) r0
                                    int r0 = r0.LJ()
                                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                                    r2.add(r0)
                                    goto L35
                                L4d:
                                    java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()
                                L51:
                                    androidx.collection.RenamedLruCache<java.lang.Integer, java.util.List<java.lang.Integer>> r1 = com.ss.android.ugc.aweme.notice.api.utils.YellowPointMonitorUtils.LIZ
                                    java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
                                    java.lang.Object r4 = r1.get(r0)
                                    java.util.List r4 = (java.util.List) r4
                                    if (r4 == 0) goto L84
                                    if (r9 == 0) goto L67
                                    java.lang.String r3 = r9.getImprId()
                                    if (r3 != 0) goto L68
                                L67:
                                    r3 = r8
                                L68:
                                    java.util.Set r0 = kotlin.collections.CollectionsKt.subtract(r4, r2)
                                    boolean r0 = r0.isEmpty()
                                    if (r0 != 0) goto L84
                                    if (r6 == 0) goto Lf9
                                    java.lang.String r2 = "multi_api_empy"
                                L76:
                                    X.1575 r1 = new X.1575
                                    java.lang.String r0 = r4.toString()
                                    r1.<init>(r0, r3, r2)
                                    java.lang.String r0 = "notice_abnormal_monitor_user_feel"
                                    com.ss.android.ugc.aweme.notice.api.utils.YellowPointMonitorUtils.LIZIZ(r1, r0, r5)
                                L84:
                                    java.util.List r0 = r11.LJJLIIIJLJLI()
                                    if (r0 == 0) goto Lfd
                                    java.util.Iterator r7 = r0.iterator()
                                L8e:
                                    boolean r0 = r7.hasNext()
                                    if (r0 == 0) goto Lfd
                                    java.lang.Object r4 = r7.next()
                                    X.1561 r4 = (X.AnonymousClass1561) r4
                                    java.util.List r0 = r4.LJIIL()
                                    r1 = 1
                                    r3 = 0
                                    if (r0 == 0) goto La9
                                    int r0 = r0.size()
                                    if (r0 != 0) goto La9
                                    goto L8e
                                La9:
                                    java.util.List r0 = r4.LJIIL()
                                    if (r0 == 0) goto L8e
                                    java.lang.Object r2 = r0.get(r3)
                                    com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r2 = (com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice) r2
                                    if (r2 == 0) goto L8e
                                    int r6 = r4.LJ()
                                    boolean r0 = com.ss.android.ugc.aweme.notice.api.utils.YellowPointMonitorUtils.LIZ()
                                    if (r0 == 0) goto L8e
                                    int[] r1 = new int[r1]
                                    r1[r3] = r6
                                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.notice.api.NoticeManager.LIZ
                                    int r1 = com.ss.android.ugc.aweme.notice.api.NoticeManager.LJI(r1)
                                    if (r9 == 0) goto Ld3
                                    java.lang.String r4 = r9.getImprId()
                                    if (r4 != 0) goto Ld4
                                Ld3:
                                    r4 = r8
                                Ld4:
                                    boolean r0 = r2.hasRead
                                    java.lang.String r3 = "notice_abnormal_monitor_user_unfeel"
                                    if (r0 == 0) goto Lf1
                                    if (r1 <= 0) goto Lf6
                                    java.lang.String r2 = "count_unread_multi_read"
                                Lde:
                                    int r0 = r2.length()
                                    if (r0 == 0) goto L8e
                                    X.1575 r1 = new X.1575
                                    java.lang.String r0 = java.lang.String.valueOf(r6)
                                    r1.<init>(r0, r4, r2)
                                    com.ss.android.ugc.aweme.notice.api.utils.YellowPointMonitorUtils.LIZIZ(r1, r3, r5)
                                    goto L8e
                                Lf1:
                                    if (r1 != 0) goto Lf6
                                    java.lang.String r2 = "count_read_multi_uread"
                                    goto Lde
                                Lf6:
                                    r2 = r8
                                    r3 = r8
                                    goto Lde
                                Lf9:
                                    java.lang.String r2 = "count_unread_not_find_item"
                                    goto L76
                                Lfd:
                                    return
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1571.accept(java.lang.Object):void");
                            }
                        }, new AConsumerS182S0000000_19(35));
                    }
                }
            }).doOnSuccess(new Consumer<MultiNoticeResponse>() { // from class: X.156E
                @Override // io.reactivex.functions.Consumer
                public final void accept(MultiNoticeResponse multiNoticeResponse) {
                    C20460614v3.LJ(multiNoticeResponse, z);
                }
            }).subscribe(new SingleObserver<MultiNoticeResponse>() { // from class: X.1570
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable disposable) {
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(MultiNoticeResponse multiNoticeResponse) {
                    MultiNoticeResponse multiNoticeResponse2 = multiNoticeResponse;
                    NoticeLogger$ListLogger.LJ(multiNoticeResponse2, null);
                    PlatformAbility.LIZIZ.getSocialNotice().LJLJJI(true, multiNoticeResponse2, mutableList);
                    AwemePaasTargetUtilsKt.call(new AObjectS330S0100000_41(multiNoticeResponse2, 3));
                    AnonymousClass1568 anonymousClass1568 = r1;
                    if (anonymousClass1568 != null && mutableList != null) {
                        anonymousClass1568.LIZ(multiNoticeResponse2);
                    }
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) throws JSONException {
                    RenamedLruCache<Integer, List<Integer>> renamedLruCache = YellowPointMonitorUtils.LIZ;
                    Intrinsics.checkNotNullParameter(e, "e");
                    YellowPointMonitorUtils.LIZIZ(new AnonymousClass1575("multi_api_fail", "", "multi_api_fail"), "notice_abnormal_monitor_user_feel", e);
                    String message = e.getMessage();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("notice multi fetch fail ");
                    if (message == null) {
                        message = "null msg";
                    }
                    sb.append(message);
                    NoticeLogger$ListLogger.LIZ(StringBuilderCache.release(sb));
                    PlatformAbility.LIZIZ.getSocialNotice().LJLJJI(false, null, null);
                    AwemePaasTargetUtilsKt.call(new AObjectS120S0000000_27(17));
                    CrashlyticsWrapper.logException(e);
                }
            });
        }
    }
}
