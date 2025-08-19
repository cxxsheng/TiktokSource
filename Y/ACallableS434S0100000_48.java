package Y;

import X.AbstractC21633419ej;
import X.C00DK;
import X.C01BA;
import X.C0XJ1;
import X.C1022560cbj;
import X.C1022570cbk;
import X.C1102370egS;
import X.C1745550vPq;
import X.C1745560vPr;
import X.C1867430yaQ;
import X.C1BXO;
import X.C1D93;
import X.C1D9S;
import X.C2209831BUc;
import X.C2231691CGe;
import X.C2246031Coo;
import X.C2248231CsM;
import X.C2252171Cyi;
import X.C2255231D8s;
import X.C232000oF;
import X.C412070Fz0;
import X.InterfaceC1340580ksf;
import X.InterfaceC2206011BFk;
import X.InterfaceC2253781D3d;
import X.RunnableC2250321Cvj;
import android.app.Activity;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.view.MotionEventCompat;
import bolts.Task;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.info.ECHostDeviceInfoService;
import com.ss.android.ugc.aweme.common.launch.MARelationComponent;
import com.ss.android.ugc.aweme.experiment.AwemeNoticeIssueFixSetting;
import com.ss.android.ugc.aweme.familiar.landing.component.MPFFamiliarTabLandingComponent;
import com.ss.android.ugc.aweme.familiar.repetition.data.VideoRecordDataSource;
import com.ss.android.ugc.aweme.familiar.repetition.data.db.VideoRecordDatabaseHelper;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.component.MessageTabDotHelper;
import com.ss.android.ugc.aweme.im.component.MessageTabDotHelperNew;
import com.ss.android.ugc.aweme.im.innerstream.impl.extension.step.AwemeRequestStep;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContentBuilder;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.NoticeInnerPushManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.NoticePushMessage;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonService;
import com.ss.android.ugc.aweme.pad_impl.fold.common.FoldCommonServiceImpl;
import com.ss.android.ugc.aweme.pineapple.RPFeedBtnPresenter;
import com.ss.android.ugc.aweme.pineapple.RPStorageRepo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS74S0200100_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class ACallableS434S0100000_48 implements Callable {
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
            default:
                return null;
        }
    }

    public static final Object call$15(ACallableS434S0100000_48 aCallableS434S0100000_48) {
        return C2255231D8s.LIZ((Aweme) aCallableS434S0100000_48.l0);
    }

    public static final Object call$17(ACallableS434S0100000_48 aCallableS434S0100000_48) {
        return IMUser.fromUser((User) aCallableS434S0100000_48.l0);
    }

    public static final Object call$4(ACallableS434S0100000_48 aCallableS434S0100000_48) {
        ((MessageTabDotHelper) aCallableS434S0100000_48.l0).LIZLLL();
        return null;
    }

    public static final Object call$5(ACallableS434S0100000_48 aCallableS434S0100000_48) {
        ((MessageTabDotHelper) aCallableS434S0100000_48.l0).LIZLLL();
        return null;
    }

    public static final Object call$6(ACallableS434S0100000_48 aCallableS434S0100000_48) {
        ((MessageTabDotHelperNew) aCallableS434S0100000_48.l0).LJ();
        return null;
    }

    public static final Object call$7(ACallableS434S0100000_48 aCallableS434S0100000_48) {
        ((MessageTabDotHelperNew) aCallableS434S0100000_48.l0).LJ();
        return null;
    }

    public static final Object call$10(ACallableS434S0100000_48 aCallableS434S0100000_48) {
        ((AwemeRequestStep) aCallableS434S0100000_48.l0).LJI.onBatchDetailSuccess(new ArrayList(), null);
        return Unit.INSTANCE;
    }

    public static final Object call$12(ACallableS434S0100000_48 aCallableS434S0100000_48) {
        return ((C1745550vPq) NotificationContentBuilder.LIZ.getValue()).LIZ((C1745560vPr) aCallableS434S0100000_48.l0);
    }

    public static final Object call$14(ACallableS434S0100000_48 aCallableS434S0100000_48) {
        String aid;
        C1D93 c1d93 = new C1D93();
        Aweme aweme = (Aweme) aCallableS434S0100000_48.l0;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        c1d93.LIZ = aid;
        c1d93.LIZIZ = -1;
        return c1d93;
    }

    public static final Object call$16(ACallableS434S0100000_48 aCallableS434S0100000_48) {
        DouYinSettingNewVersionActivity douYinSettingNewVersionActivity = (DouYinSettingNewVersionActivity) aCallableS434S0100000_48.l0;
        douYinSettingNewVersionActivity.getClass();
        CrashlyticsWrapper.log(3, "clear-cache", "start clear cache without disk manager");
        C2231691CGe.LIZ(douYinSettingNewVersionActivity);
        CrashlyticsWrapper.log(3, "clear-cache", "finish clear cache without disk manager");
        return null;
    }

    public static final Object call$0(ACallableS434S0100000_48 aCallableS434S0100000_48) {
        IFoldCommonService iFoldCommonServiceLJFF = FoldCommonServiceImpl.LJFF();
        if (iFoldCommonServiceLJFF != null) {
            ECHostDeviceInfoService eCHostDeviceInfoService = ECHostDeviceInfoService.INSTANCE;
            ECHostDeviceInfoService.cachedFoldStatus = Integer.valueOf(iFoldCommonServiceLJFF.getFoldStatus());
        }
        ECHostDeviceInfoService eCHostDeviceInfoService2 = ECHostDeviceInfoService.INSTANCE;
        if (eCHostDeviceInfoService2.enableCacheFoldStatus()) {
            ECHostDeviceInfoService.handler.postDelayed((RunnableC2250321Cvj) aCallableS434S0100000_48.l0, eCHostDeviceInfoService2.getCacheTTLMillis());
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS434S0100000_48 aCallableS434S0100000_48) {
        ((MARelationComponent) aCallableS434S0100000_48.l0).getClass();
        RPStorageRepo.LIZIZ().LIZJ();
        ((C412070Fz0) RPStorageRepo.LIZJ.getValue()).LIZJ();
        ((C412070Fz0) RPStorageRepo.LIZLLL.getValue()).LIZJ();
        return Unit.INSTANCE;
    }

    public static final Object call$11(ACallableS434S0100000_48 aCallableS434S0100000_48) {
        for (NoticePushMessage noticePushMessage : (List) aCallableS434S0100000_48.l0) {
            noticePushMessage.setSource("http");
            noticePushMessage.setSourceType("pull");
            NoticeInnerPushManager.mNoticeAssembleMessageList.add(noticePushMessage);
            NoticeInnerPushManager.INSTANCE.logNoticeMessageArrive(noticePushMessage, true);
            C2246031Coo.LIZLLL(noticePushMessage);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$13(ACallableS434S0100000_48 aCallableS434S0100000_48) {
        String aid;
        Aweme aweme = ((RPFeedBtnPresenter) aCallableS434S0100000_48.l0).videoItemParams.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recordPacketBtnShow ");
        sb.append(aid);
        C1102370egS.LIZIZ(StringBuilderCache.release(sb));
        RPStorageRepo.LIZ().LJ(2, aid);
        return Unit.INSTANCE;
    }

    public static final Object call$18(ACallableS434S0100000_48 aCallableS434S0100000_48) {
        C0XJ1 c0xj1 = C0XJ1.LIZIZ;
        int i = C2252171Cyi.q;
        c0xj1.getClass();
        c0xj1.LIZ.LIZLLL("SideBarCleanCacheComponent", "start clear cache without disk manager");
        C2231691CGe.LIZ((Activity) aCallableS434S0100000_48.l0);
        c0xj1.LIZ.LIZLLL("SideBarCleanCacheComponent", "finish clear cache without disk manager");
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS434S0100000_48 aCallableS434S0100000_48) {
        InterfaceC2206011BFk iMFSwipeRefreshAbility;
        ActivityResultCaller activityResultCallerYk1 = ((AbstractC21633419ej) ((MPFFamiliarTabLandingComponent) aCallableS434S0100000_48.l0).c.getValue()).Yk1();
        if (activityResultCallerYk1 instanceof C1BXO) {
            ((InterfaceC2253781D3d) activityResultCallerYk1).nf(false);
            return null;
        }
        if (!FamiliarTabService.INSTANCE.baseService().LLILL() || (iMFSwipeRefreshAbility = EzHomePage.getIMFSwipeRefreshAbility()) == null) {
            return null;
        }
        iMFSwipeRefreshAbility.lp(13, "");
        return null;
    }

    public static final Object call$3(ACallableS434S0100000_48 aCallableS434S0100000_48) throws SQLException {
        SQLiteDatabase writableDatabase = ((VideoRecordDatabaseHelper) aCallableS434S0100000_48.l0).getWritableDatabase();
        Set set = null;
        Throwable th = null;
        if (writableDatabase != null) {
            SQLiteDatabase writableDatabase2 = ((VideoRecordDatabaseHelper) aCallableS434S0100000_48.l0).getWritableDatabase();
            if (writableDatabase2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CREATE TABLE IF NOT EXISTS ");
                sb.append(VideoRecordDatabaseHelper.LJ());
                sb.append(" (_id INTEGER PRIMARY KEY AUTOINCREMENT, aid varchar(256), view_time_timestamp INTEGER, enter_from varchar(256), is_story varchar(256), is_cf varchar(256), is_mask varchar(256) )");
                writableDatabase2.execSQL(StringBuilderCache.release(sb));
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((VideoRecordDatabaseHelper) aCallableS434S0100000_48.l0).getClass();
            long millis = jCurrentTimeMillis - TimeUnit.DAYS.toMillis(C00DK.LIZ);
            VideoRecordDatabaseHelper videoRecordDatabaseHelper = (VideoRecordDatabaseHelper) aCallableS434S0100000_48.l0;
            videoRecordDatabaseHelper.getClass();
            VideoRecordDatabaseHelper.LIZLLL(new ALambdaS74S0200100_48(writableDatabase, videoRecordDatabaseHelper, millis, 0));
            ((VideoRecordDatabaseHelper) aCallableS434S0100000_48.l0).getClass();
            try {
                Cursor cursorQuery = writableDatabase.query(VideoRecordDatabaseHelper.LJ(), new String[]{"aid", "enter_from", "view_time_timestamp", "is_story", "is_cf", "is_mask"}, "view_time_timestamp BETWEEN ? AND ?", new String[]{String.valueOf(millis), String.valueOf(jCurrentTimeMillis)}, null, null, null);
                if (cursorQuery != null) {
                    try {
                        int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("aid");
                        int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow("enter_from");
                        int columnIndexOrThrow3 = cursorQuery.getColumnIndexOrThrow("view_time_timestamp");
                        int columnIndexOrThrow4 = cursorQuery.getColumnIndexOrThrow("is_story");
                        int columnIndexOrThrow5 = cursorQuery.getColumnIndexOrThrow("is_cf");
                        int columnIndexOrThrow6 = cursorQuery.getColumnIndexOrThrow("is_mask");
                        HashSet hashSet = new HashSet((int) (cursorQuery.getCount() / 0.75d));
                        while (cursorQuery.moveToNext()) {
                            String string = cursorQuery.getString(columnIndexOrThrow);
                            if (string == null) {
                                string = "";
                            }
                            String string2 = cursorQuery.getString(columnIndexOrThrow2);
                            String string3 = cursorQuery.getString(columnIndexOrThrow4);
                            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                            C1D9S c1d9s = new C1D9S(string, string2, string3, Intrinsics.areEqual(cursorQuery.getString(columnIndexOrThrow5), ProfileManager.VERSION), Intrinsics.areEqual(cursorQuery.getString(columnIndexOrThrow6), ProfileManager.VERSION), 224);
                            c1d9s.LJIIIIZZ = cursorQuery.getLong(columnIndexOrThrow3);
                            hashSet.add(c1d9s);
                        }
                        CloseableKt.closeFinally(cursorQuery, null);
                        set = hashSet;
                    } finally {
                    }
                } else {
                    set = SetsKt__SetsKt.emptySet();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.rep8.dat.db.vid22", "q", "java/lang/Exception", ProfileManager.VERSION);
                ExceptionMonitor.ensureNotReachHere(e);
                set = SetsKt__SetsKt.emptySet();
            }
            Intrinsics.checkNotNullParameter(set, "set");
            ArrayList arrayList = new ArrayList();
            for (Object obj : set) {
                if (((C1D9S) obj).LJ) {
                    arrayList.add(obj);
                }
            }
            Set set2 = CollectionsKt___CollectionsKt.toSet(arrayList);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : set) {
                if (Intrinsics.areEqual(((C1D9S) obj2).LIZIZ, "homepage_familiar")) {
                    arrayList2.add(obj2);
                }
            }
            Set set3 = CollectionsKt___CollectionsKt.toSet(CollectionsKt___CollectionsKt.minus((Iterable) arrayList2, (Iterable) set2));
            Set setMinus = SetsKt___SetsKt.minus(SetsKt___SetsKt.minus(set, (Iterable) set3), (Iterable) set2);
            Set setPlus = SetsKt___SetsKt.plus(set3, (Iterable) set2);
            CopyOnWriteArraySet<C1D9S> copyOnWriteArraySet = VideoRecordDataSource.LIZJ;
            copyOnWriteArraySet.clear();
            CollectionsKt___CollectionsKt.sortedWith(setPlus, new AComparatorS78S0000000_25(54));
            copyOnWriteArraySet.addAll(setPlus);
            Iterator it = setPlus.iterator();
            while (it.hasNext()) {
                VideoRecordDataSource.LJFF.add(((C1D9S) it.next()).LIZ);
            }
            CopyOnWriteArraySet<C1D9S> copyOnWriteArraySet2 = VideoRecordDataSource.LJ;
            copyOnWriteArraySet2.clear();
            CollectionsKt___CollectionsKt.sortedWith(setMinus, new AComparatorS78S0000000_25(55));
            copyOnWriteArraySet2.addAll(setMinus);
            Iterator it2 = setMinus.iterator();
            while (it2.hasNext()) {
                VideoRecordDataSource.LJFF.add(((C1D9S) it2.next()).LIZ);
            }
            VideoRecordDataSource.LJII = true;
        }
        return set;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$8(Y.ACallableS434S0100000_48 r15) {
        /*
            Method dump skipped, instructions count: 574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS434S0100000_48.call$8(Y.ACallableS434S0100000_48):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v48, types: [T, kotlin.Unit] */
    public static final Object call$9(ACallableS434S0100000_48 aCallableS434S0100000_48) {
        T tContinueWith;
        MessageTabDotHelperNew messageTabDotHelperNew = (MessageTabDotHelperNew) aCallableS434S0100000_48.l0;
        messageTabDotHelperNew.getClass();
        if (AccountProxyService.userService().isLogin()) {
            if (AwemeNoticeIssueFixSetting.LIZ()) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    int unreadOnShow = messageTabDotHelperNew.g.getUnreadOnShow();
                    if (unreadOnShow > 0) {
                        C2248231CsM.LJ("undelay_keva");
                        C2248231CsM.LIZLLL(System.currentTimeMillis());
                        Map<Integer, Integer> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(-1000, Integer.valueOf(unreadOnShow)));
                        int iSumOfInt = CollectionsKt___CollectionsKt.sumOfInt(mapMapOf.values());
                        C2248231CsM.LIZIZ(iSumOfInt, CollectionsKt___CollectionsKt.sumOfInt(messageTabDotHelperNew.d.values()), -1001, -1L);
                        if (iSumOfInt <= 0) {
                            IMLog2.LJIIJ(IMModuleTag.UNREAD, "MessageTabDotHelperNew_postUnreadToMainTabSync 取消更新UI,原因A", MapsKt__MapsKt.mapOf(TuplesKt.to("unreadMap", mapMapOf.toString()), TuplesKt.to("source", -1001)));
                        } else if (!messageTabDotHelperNew.LIZIZ(mapMapOf)) {
                            IMLog2.LJIIJ(IMModuleTag.UNREAD, "MessageTabDotHelperNew_postUnreadToMainTabSync 取消更新UI,原因B", MapsKt__MapsKt.mapOf(TuplesKt.to("unreadMap", mapMapOf.toString()), TuplesKt.to("lastShowUnreadCountFirstFrame", messageTabDotHelperNew.d), TuplesKt.to("source", -1001)));
                        } else {
                            InterfaceC1340580ksf interfaceC1340580ksf = C2209831BUc.LIZ;
                            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapMapOf.size()));
                            Iterator<T> it = mapMapOf.entrySet().iterator();
                            while (it.hasNext()) {
                                Map.Entry entry = (Map.Entry) it.next();
                                linkedHashMap.put(entry.getKey(), new C1022560cbj(((Number) entry.getValue()).intValue()));
                            }
                            C2209831BUc.LIZ.Vd(new C1022570cbk(linkedHashMap), true, new ALambdaS520S0200000_48((Map) mapMapOf, (Map<Integer, Integer>) messageTabDotHelperNew, (MessageTabDotHelperNew) 48));
                        }
                    } else {
                        callResult.value = Unit.INSTANCE;
                        callScope.getCallResult();
                    }
                } else {
                    callScope.getCallResult();
                }
            } else {
                ExecutorService BACKGROUND_EXECUTOR = Task.BACKGROUND_EXECUTOR;
                Intrinsics.checkNotNullExpressionValue(BACKGROUND_EXECUTOR, "BACKGROUND_EXECUTOR");
                C2248231CsM.LIZLLL(System.currentTimeMillis());
                CallScope callScope2 = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope2.getHasMatched()) {
                    CallResult callResult2 = callScope2.getCallResult();
                    if ((C232000oF.LIZ() || C01BA.LIZ()) && !C1867430yaQ.LIZ()) {
                        tContinueWith = Task.call(new ACallableS428S0100000_41(messageTabDotHelperNew, 7), BACKGROUND_EXECUTOR).continueWith(new AContinuationS692S0100000_48(messageTabDotHelperNew, 3), BACKGROUND_EXECUTOR);
                    } else {
                        Map<Integer, Integer> noticeUnReadMap = messageTabDotHelperNew.g.getNoticeUnReadMap("MessageTabDotHelperNew#showNotificationCount");
                        C2248231CsM.LJ("undelay");
                        int iSumOfInt2 = CollectionsKt___CollectionsKt.sumOfInt(noticeUnReadMap.values());
                        C2248231CsM.LIZIZ(iSumOfInt2, CollectionsKt___CollectionsKt.sumOfInt(messageTabDotHelperNew.d.values()), -1001, -1L);
                        if (iSumOfInt2 <= 0) {
                            IMLog2.LJIIJ(IMModuleTag.UNREAD, "MessageTabDotHelperNew_postUnreadToMainTabSync 取消更新UI,原因A", MapsKt__MapsKt.mapOf(TuplesKt.to("unreadMap", noticeUnReadMap.toString()), TuplesKt.to("source", -1001)));
                        } else if (!messageTabDotHelperNew.LIZIZ(noticeUnReadMap)) {
                            IMLog2.LJIIJ(IMModuleTag.UNREAD, "MessageTabDotHelperNew_postUnreadToMainTabSync 取消更新UI,原因B", MapsKt__MapsKt.mapOf(TuplesKt.to("unreadMap", noticeUnReadMap.toString()), TuplesKt.to("lastShowUnreadCountFirstFrame", messageTabDotHelperNew.d), TuplesKt.to("source", -1001)));
                        } else {
                            InterfaceC1340580ksf interfaceC1340580ksf2 = C2209831BUc.LIZ;
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(noticeUnReadMap.size()));
                            Iterator<T> it2 = noticeUnReadMap.entrySet().iterator();
                            while (it2.hasNext()) {
                                Map.Entry entry2 = (Map.Entry) it2.next();
                                linkedHashMap2.put(entry2.getKey(), new C1022560cbj(((Number) entry2.getValue()).intValue()));
                            }
                            C2209831BUc.LIZ.Vd(new C1022570cbk(linkedHashMap2), true, new ALambdaS520S0200000_48((Map) noticeUnReadMap, (Map<Integer, Integer>) messageTabDotHelperNew, (MessageTabDotHelperNew) 48));
                        }
                        tContinueWith = Unit.INSTANCE;
                    }
                    callResult2.value = tContinueWith;
                }
                callScope2.getCallResult();
            }
        }
        return Unit.INSTANCE;
    }

    public ACallableS434S0100000_48(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
