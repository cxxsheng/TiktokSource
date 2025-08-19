package Y;

import X.C1244290iNM;
import X.C1256480ih1;
import X.C1256500ih3;
import X.C1266960ixv;
import X.C1267280iyR;
import X.C1276020jCX;
import X.C1690690tzM;
import X.C19858012g3;
import X.C19858212g5;
import X.C938320aPr;
import X.InterfaceC1266970ixw;
import X.InterfaceC1266980ixx;
import X.InterfaceC1267110iyA;
import android.content.Context;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.alipay.sdk.app.PayTask;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.core.event.EventLevel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.storagehandler.StorageFilter;
import com.bytedance.storagehandlerapi.StorageCheckListener;
import com.ss.android.agilelogger.ALog;
import com.ss.android.legoimpl.StoragePolicyTask;
import com.ss.android.ugc.aweme.DetailFeedService;
import com.ss.android.ugc.aweme.DetailFeedServiceImpl;
import com.ss.android.ugc.aweme.aggregation.vm.StoryFeedViewModel;
import com.ss.android.ugc.aweme.experiment.PushDetailOptAB;
import com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository;
import com.ss.android.ugc.aweme.feed.api.FeedModuleServiceImpl;
import com.ss.android.ugc.aweme.feed.api.IFeedModuleService;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.tetris.task.MALegoTaskComponent;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.legoImp.task.BPEATask;
import com.ss.android.ugc.aweme.legoImp.task.OsFixTask;
import com.ss.android.ugc.aweme.location.LocationInitializer;
import com.ss.android.ugc.aweme.location.LocationInitializer.AsyncInitLocation;
import com.ss.android.ugc.aweme.net.NetworkInitTask;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.requestcombine.model.RateSettingCombineModel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.storage.StorageIntercepterManager;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.video.VideoBitRateABManager;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public class ACallableS122S0200000_27 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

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
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS122S0200000_27 aCallableS122S0200000_27) {
        super/*com.ss.android.ugc.bytex.async.stack.TransmitHandler*/.dispatchMessage((Message) aCallableS122S0200000_27.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$8(ACallableS122S0200000_27 aCallableS122S0200000_27) {
        ((OsFixTask) aCallableS122S0200000_27.l0).LIZ((Context) aCallableS122S0200000_27.l1);
        return null;
    }

    public static final Object call$10(ACallableS122S0200000_27 aCallableS122S0200000_27) {
        NetworkInitTask networkInitTask = (NetworkInitTask) aCallableS122S0200000_27.l0;
        Throwable th = (Throwable) aCallableS122S0200000_27.l1;
        networkInitTask.getClass();
        NetworkInitTask.LIZIZ("RxJavaPlugins.setErrorHandler failed!", th);
        return Unit.INSTANCE;
    }

    public static final Object call$14(ACallableS122S0200000_27 aCallableS122S0200000_27) {
        VideoBitRateABManager videoBitRateABManager = (VideoBitRateABManager) aCallableS122S0200000_27.l0;
        RateSettingCombineModel rateSettingCombineModel = (RateSettingCombineModel) aCallableS122S0200000_27.l1;
        videoBitRateABManager.getClass();
        videoBitRateABManager.LIZIZ(rateSettingCombineModel.getRateSetting());
        return null;
    }

    public static final Object call$15(ACallableS122S0200000_27 aCallableS122S0200000_27) {
        return new Pair((C19858212g5) aCallableS122S0200000_27.l1, new PayTask(((C19858012g3) aCallableS122S0200000_27.l0).c).pay(((C19858212g5) aCallableS122S0200000_27.l1).LIZIZ, true));
    }

    public static final Object call$4(ACallableS122S0200000_27 aCallableS122S0200000_27) {
        MALegoTaskComponent mALegoTaskComponent = (MALegoTaskComponent) aCallableS122S0200000_27.l0;
        IExternalService iExternalService = (IExternalService) aCallableS122S0200000_27.l1;
        mALegoTaskComponent.getClass();
        MALegoTaskComponent.LLFZ(3, iExternalService);
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS122S0200000_27 aCallableS122S0200000_27) {
        MALegoTaskComponent mALegoTaskComponent = (MALegoTaskComponent) aCallableS122S0200000_27.l0;
        IExternalService iExternalService = (IExternalService) aCallableS122S0200000_27.l1;
        mALegoTaskComponent.getClass();
        MALegoTaskComponent.LLFZ(4, iExternalService);
        return Unit.INSTANCE;
    }

    public static final Object call$9(ACallableS122S0200000_27 aCallableS122S0200000_27) {
        LocationInitializer locationInitializer = (LocationInitializer) aCallableS122S0200000_27.l0;
        Context context = (Context) aCallableS122S0200000_27.l1;
        locationInitializer.getClass();
        LocationInitializer.AsyncInitLocation asyncInitLocation = locationInitializer.new AsyncInitLocation();
        if (asyncInitLocation.getScheduleType() == ScheduleType.IMMEDIATELY) {
            locationInitializer.LIZLLL(context);
            return null;
        }
        Lego.INSTANCE.commit(asyncInitLocation);
        return null;
    }

    public static final Object call$2(ACallableS122S0200000_27 aCallableS122S0200000_27) {
        StoryFeedRepository storyFeedRepository;
        List<Aweme> listLIZLLL;
        User author;
        StoryFeedViewModel storyFeedViewModel = (StoryFeedViewModel) aCallableS122S0200000_27.l0;
        if (!storyFeedViewModel.u) {
            Iterator<Map.Entry<String, Aweme>> it = storyFeedViewModel.f8541m.entrySet().iterator();
            while (it.hasNext()) {
                Aweme value = it.next().getValue();
                if (TextUtils.equals(value.getAuthorUid(), ((FollowStatus) aCallableS122S0200000_27.l1).getUserId()) && (storyFeedRepository = ((StoryFeedViewModel) aCallableS122S0200000_27.l0).j.get(value.getAid())) != null && (listLIZLLL = storyFeedRepository.LIZLLL()) != null) {
                    FollowStatus followStatus = (FollowStatus) aCallableS122S0200000_27.l1;
                    for (Aweme aweme : listLIZLLL) {
                        if (aweme != null && (author = aweme.getAuthor()) != null) {
                            author.setFollowStatus(followStatus.getFollowStatus());
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS122S0200000_27 aCallableS122S0200000_27) {
        Object objCreateFailure;
        String strCertToken;
        Cert cert;
        C1244290iNM c1244290iNM = (C1244290iNM) aCallableS122S0200000_27.l0;
        BPEATask bPEATask = (BPEATask) aCallableS122S0200000_27.l1;
        try {
            if (Intrinsics.areEqual(c1244290iNM.LIZIZ, "MainCheck")) {
                StringBuilder sb = new StringBuilder("bpea_end_check_cert|");
                CertContext certContext = c1244290iNM.LIZ;
                String entryToken = null;
                if (certContext != null && (cert = certContext.getCert()) != null) {
                    strCertToken = cert.certToken();
                } else {
                    strCertToken = null;
                }
                sb.append(strCertToken);
                sb.append('|');
                CertContext certContext2 = c1244290iNM.LIZ;
                if (certContext2 != null) {
                    entryToken = certContext2.getEntryToken();
                }
                sb.append(entryToken);
                sb.append("|timeAnchor:");
                sb.append(c1244290iNM.LJ);
                ALog.i(bPEATask.a, sb.toString());
            }
            bPEATask.LIZJ(c1244290iNM);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.BPEATask$setEventListener$1$onEvent$1", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
        }
        return Result.m1865boximpl(objCreateFailure);
    }

    public static final Object call$7(ACallableS122S0200000_27 aCallableS122S0200000_27) {
        Object objCreateFailure;
        C1244290iNM c1244290iNM = (C1244290iNM) aCallableS122S0200000_27.l0;
        BPEATask bPEATask = (BPEATask) aCallableS122S0200000_27.l1;
        try {
            if (Intrinsics.areEqual(c1244290iNM.LIZIZ, "MainCheck")) {
                if (c1244290iNM.LJFF == EventLevel.WARN) {
                    bPEATask.getClass();
                    BPEATask.LIZLLL(c1244290iNM);
                }
            } else {
                EventLevel eventLevel = c1244290iNM.LJFF;
                if (eventLevel == EventLevel.WARN || eventLevel == EventLevel.ERROR) {
                    bPEATask.getClass();
                    BPEATask.LIZLLL(c1244290iNM);
                }
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.BPEATask$setEventListener$2$onEvent$1", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
        }
        return Result.m1865boximpl(objCreateFailure);
    }

    public static final Object call$1(ACallableS122S0200000_27 aCallableS122S0200000_27) {
        Keva repo;
        StorageIntercepterManager.LIZIZ = (StorageIntercepterManager.StorageIntercepterConfig) SettingsManager.getInstance().getValueSafely("storage_intercepter_key", StorageIntercepterManager.StorageIntercepterConfig.class, InterfaceC1266980ixx.LIZ);
        final StoragePolicyTask storagePolicyTask = (StoragePolicyTask) aCallableS122S0200000_27.l0;
        final Context context = (Context) aCallableS122S0200000_27.l1;
        storagePolicyTask.getClass();
        StorageIntercepterManager.StorageIntercepterConfig storageIntercepterConfig = (StorageIntercepterManager.StorageIntercepterConfig) SettingsManager.getInstance().getValueSafely("storage_holder_key", StorageIntercepterManager.StorageIntercepterConfig.class, InterfaceC1266970ixw.LIZ);
        CollectionsKt__CollectionsKt.emptyList();
        try {
            String[] SUPPORTED_ABIS = Build.SUPPORTED_ABIS;
            Intrinsics.checkNotNullExpressionValue(SUPPORTED_ABIS, "SUPPORTED_ABIS");
            List listAsList = ArraysKt___ArraysJvmKt.asList(SUPPORTED_ABIS);
            if (!listAsList.contains("x86")) {
                if (!listAsList.contains("x86_64")) {
                    long j = 0;
                    if (C1266960ixv.LIZ != null && (repo = Keva.getRepo("crash_marker_repo")) != null) {
                        j = repo.getLong("key_last_time", 0L);
                    }
                    if (System.currentTimeMillis() - j > 86400000 && StorageIntercepterManager.LIZ(storageIntercepterConfig)) {
                        InterfaceC1267110iyA interfaceC1267110iyA = C1267280iyR.LIZ().LIZ;
                        if (interfaceC1267110iyA != null) {
                            interfaceC1267110iyA.LIZIZ();
                        }
                        StorageFilter.LIZ(context);
                        StorageCheckListener storageCheckListener = new StorageCheckListener() { // from class: X.0iy7
                            @Override // com.bytedance.storagehandlerapi.StorageCheckListener
                            public final void LIZIZ() {
                            }

                            @Override // com.bytedance.storagehandlerapi.StorageCheckListener
                            public final void LJ() {
                            }

                            @Override // com.bytedance.storagehandlerapi.StorageCheckListener
                            public final void LJFF() {
                            }

                            @Override // com.bytedance.storagehandlerapi.StorageCheckListener
                            public final void LJI() {
                            }

                            @Override // com.bytedance.storagehandlerapi.StorageCheckListener
                            public final void LJII() {
                            }

                            @Override // com.bytedance.storagehandlerapi.StorageCheckListener
                            public final void LJIIIIZZ() {
                            }

                            @Override // com.bytedance.storagehandlerapi.StorageCheckListener
                            public final void onOpen() {
                            }

                            @Override // com.bytedance.storagehandlerapi.StorageCheckListener
                            public final boolean LIZJ(String str) {
                                StoragePolicyTask storagePolicyTask2 = storagePolicyTask;
                                Context context2 = context;
                                storagePolicyTask2.getClass();
                                return StoragePolicyTask.LIZ(context2, str, null);
                            }

                            @Override // com.bytedance.storagehandlerapi.StorageCheckListener
                            public final boolean LIZLLL(String str, String str2) {
                                StoragePolicyTask storagePolicyTask2 = storagePolicyTask;
                                Context context2 = context;
                                storagePolicyTask2.getClass();
                                return StoragePolicyTask.LIZ(context2, str, str2);
                            }

                            /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
                            
                                r9 = X.C443860HLx.LJII.iterator();
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
                            
                                if (r9.hasNext() == false) goto L76;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:17:0x0040, code lost:
                            
                                r1 = r9.next();
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:18:0x004a, code lost:
                            
                                if (r12.startsWith(r1) == false) goto L78;
                             */
                            /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
                            
                                if (r12.substring(r1.length()) == null) goto L41;
                             */
                            @Override // com.bytedance.storagehandlerapi.StorageCheckListener
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void LIZ(java.lang.String r12, java.lang.String r13, com.bytedance.storagehandlerapi.StorageCheckListener.Operate r14, boolean r15) throws org.json.JSONException, java.io.IOException {
                                /*
                                    Method dump skipped, instructions count: 350
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C1267080iy7.LIZ(java.lang.String, java.lang.String, com.bytedance.storagehandlerapi.StorageCheckListener$Operate, boolean):void");
                            }
                        };
                        ArrayList arrayList = new ArrayList();
                        synchronized (StorageFilter.LIZ) {
                            if (StorageFilter.LIZIZ != null) {
                                Iterator it = ((ArrayList) StorageFilter.LIZIZ).iterator();
                                while (it.hasNext()) {
                                    arrayList.add((StorageCheckListener) it.next());
                                }
                            }
                            arrayList.add(storageCheckListener);
                            StorageFilter.LIZIZ = arrayList;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.leg2.sto7", "isuns3abi", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$11(Y.ACallableS122S0200000_27 r14) {
        /*
            java.lang.String r4 = "null cannot be cast to non-null type kotlin.Boolean"
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            boolean r0 = com.ss.android.ugc.aweme.utils.NetworkUtils.isNetworkAvailable(r0)
            r7 = 0
            if (r0 == 0) goto Ld0
            java.lang.Object r6 = r14.l0     // Catch: java.lang.Exception -> Lc1
            X.0ih2 r6 = (X.C1256490ih2) r6     // Catch: java.lang.Exception -> Lc1
            java.lang.Object r0 = r14.l1     // Catch: java.lang.Exception -> Lc1
            java.lang.Object[] r0 = (java.lang.Object[]) r0     // Catch: java.lang.Exception -> Lc1
            r3 = 0
            r2 = r0[r3]     // Catch: java.lang.Exception -> Lc1
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> Lc1
            java.lang.String r5 = ""
            if (r2 == 0) goto L37
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> Lc1
            r0 = 91
            r1.append(r0)     // Catch: java.lang.Exception -> Lc1
            r1.append(r2)     // Catch: java.lang.Exception -> Lc1
            r0 = 93
            r1.append(r0)     // Catch: java.lang.Exception -> Lc1
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> Lc1
            if (r0 != 0) goto L38
        L37:
            r0 = r5
        L38:
            r6.LIZ = r0     // Catch: java.lang.Exception -> Lc1
            java.lang.Object r2 = r14.l0     // Catch: java.lang.Exception -> Lc1
            X.0ih2 r2 = (X.C1256490ih2) r2     // Catch: java.lang.Exception -> Lc1
            java.lang.Object r1 = r14.l1     // Catch: java.lang.Exception -> Lc1
            java.lang.Object[] r1 = (java.lang.Object[]) r1     // Catch: java.lang.Exception -> Lc1
            r0 = 1
            r0 = r1[r0]     // Catch: java.lang.Exception -> Lc1
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> Lc1
            if (r0 != 0) goto L4a
            r0 = r5
        L4a:
            r2.LIZIZ = r0     // Catch: java.lang.Exception -> Lc1
            r0 = 2
            r0 = r1[r0]     // Catch: java.lang.Exception -> Lc1
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> Lc1
            if (r0 == 0) goto L54
            r5 = r0
        L54:
            r2.LIZJ = r5     // Catch: java.lang.Exception -> Lc1
            r0 = 3
            r0 = r1[r0]     // Catch: java.lang.Exception -> Lc1
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r4)     // Catch: java.lang.Exception -> Lc1
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Exception -> Lc1
            boolean r13 = r0.booleanValue()     // Catch: java.lang.Exception -> Lc1
            com.ss.android.ugc.aweme.DetailFeedService r8 = com.ss.android.ugc.aweme.DetailFeedServiceImpl.LIZ()     // Catch: java.lang.Exception -> Lc1
            if (r8 == 0) goto L87
            java.lang.Object r0 = r14.l0     // Catch: java.lang.Exception -> Lc1
            X.0ih2 r0 = (X.C1256490ih2) r0     // Catch: java.lang.Exception -> Lc1
            java.lang.String r9 = r0.LIZ     // Catch: java.lang.Exception -> Lc1
            java.lang.String r10 = r0.LIZIZ     // Catch: java.lang.Exception -> Lc1
            java.lang.String r11 = r0.LIZJ     // Catch: java.lang.Exception -> Lc1
            java.lang.String r12 = ""
            com.ss.android.ugc.aweme.detail.model.BatchDetailList r5 = r8.queryBatchAweme(r9, r10, r11, r12, r13)     // Catch: java.lang.Exception -> Lc1
        L78:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.PushDetailOptAB.LIZJ     // Catch: java.lang.Exception -> Lc1
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Exception -> Lc1
            X.0jCX r0 = (X.C1276020jCX) r0     // Catch: java.lang.Exception -> Lc1
            boolean r0 = r0.LJ()     // Catch: java.lang.Exception -> Lc1
            if (r0 == 0) goto Lc0
            goto L89
        L87:
            r5 = r7
            goto L78
        L89:
            if (r5 == 0) goto Lc0
            java.lang.Object r0 = r14.l1     // Catch: java.lang.Exception -> Lc1
            java.lang.Object[] r0 = (java.lang.Object[]) r0     // Catch: java.lang.Exception -> Lc1
            int r1 = r0.length     // Catch: java.lang.Exception -> Lc1
            r0 = 5
            if (r1 < r0) goto Lc0
            java.util.List r2 = r5.getItems()     // Catch: java.lang.Exception -> Lc1
            if (r2 == 0) goto Lc0
            int r0 = r2.size()     // Catch: java.lang.Exception -> Lc1
            if (r0 <= 0) goto Lc0
            java.lang.Object r1 = r14.l1     // Catch: java.lang.Exception -> Lc1
            java.lang.Object[] r1 = (java.lang.Object[]) r1     // Catch: java.lang.Exception -> Lc1
            r0 = 4
            r0 = r1[r0]     // Catch: java.lang.Exception -> Lc1
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r4)     // Catch: java.lang.Exception -> Lc1
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Exception -> Lc1
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Exception -> Lc1
            if (r0 == 0) goto Lc0
            com.ss.android.ugc.aweme.video.IPlayerManager r1 = X.C1690690tzM.LIZJ()     // Catch: java.lang.Exception -> Lc1
            java.lang.Object r0 = r2.get(r3)     // Catch: java.lang.Exception -> Lc1
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0     // Catch: java.lang.Exception -> Lc1
            com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3 r1 = (com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3) r1     // Catch: java.lang.Exception -> Lc1
            r1.LLFF(r0)     // Catch: java.lang.Exception -> Lc1
        Lc0:
            return r5
        Lc1:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.pre1.DetailBatchPreloadHelper$preload$1"
            java.lang.String r0 = "cal"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.catchException(r4)
        Ld0:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS122S0200000_27.call$11(Y.ACallableS122S0200000_27):java.lang.Object");
    }

    public static final Object call$12(ACallableS122S0200000_27 aCallableS122S0200000_27) {
        Aweme awemeQueryAweme;
        if (NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            try {
                C1256480ih1 c1256480ih1 = (C1256480ih1) aCallableS122S0200000_27.l0;
                Object[] objArr = (Object[]) aCallableS122S0200000_27.l1;
                String str = (String) objArr[0];
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                c1256480ih1.LIZ = str;
                String str3 = (String) objArr[1];
                if (str3 == null) {
                    str3 = "";
                }
                c1256480ih1.LIZIZ = str3;
                Object obj = objArr[2];
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                c1256480ih1.LIZJ = ((Integer) obj).intValue();
                C1256480ih1 c1256480ih12 = (C1256480ih1) aCallableS122S0200000_27.l0;
                Object obj2 = ((Object[]) aCallableS122S0200000_27.l1)[3];
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                c1256480ih12.LIZLLL = ((Boolean) obj2).booleanValue();
                C1256480ih1 c1256480ih13 = (C1256480ih1) aCallableS122S0200000_27.l0;
                Object[] objArr2 = (Object[]) aCallableS122S0200000_27.l1;
                String str4 = (String) objArr2[4];
                if (str4 == null) {
                    str4 = ProfileManager.VERSION;
                }
                c1256480ih13.LJ = str4;
                String str5 = (String) objArr2[5];
                if (str5 != null) {
                    str2 = str5;
                }
                c1256480ih13.LJFF = str2;
                DetailFeedService detailFeedServiceLIZ = DetailFeedServiceImpl.LIZ();
                if (detailFeedServiceLIZ != null) {
                    C1256480ih1 c1256480ih14 = (C1256480ih1) aCallableS122S0200000_27.l0;
                    awemeQueryAweme = detailFeedServiceLIZ.queryAweme(c1256480ih14.LIZ, c1256480ih14.LIZIZ, c1256480ih14.LIZJ, "", c1256480ih14.LIZLLL, c1256480ih14.LJ, c1256480ih14.LJFF);
                } else {
                    awemeQueryAweme = null;
                }
                if (((C1276020jCX) PushDetailOptAB.LIZJ.getValue()).LJ() && awemeQueryAweme != null) {
                    Object[] objArr3 = (Object[]) aCallableS122S0200000_27.l1;
                    if (objArr3.length >= 7) {
                        Object obj3 = objArr3[6];
                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                        if (((Boolean) obj3).booleanValue()) {
                            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LLFF(awemeQueryAweme);
                        }
                    }
                }
                return awemeQueryAweme;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pre1.DetailPreloadHelper$preload$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
        }
        return null;
    }

    public static final Object call$13(ACallableS122S0200000_27 aCallableS122S0200000_27) {
        String str;
        FeedItemList feedItemList;
        List<Aweme> items;
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            return null;
        }
        try {
            C1256500ih3 c1256500ih3 = (C1256500ih3) aCallableS122S0200000_27.l0;
            Object[] objArr = (Object[]) aCallableS122S0200000_27.l1;
            c1256500ih3.LIZ = (String) objArr[0];
            String str2 = (String) objArr[1];
            c1256500ih3.LIZIZ = str2;
            if (TextUtils.isEmpty(str2)) {
                str = (String) ((Object[]) aCallableS122S0200000_27.l1)[2];
            } else {
                str = null;
            }
            c1256500ih3.LIZJ = str;
            C1256500ih3 c1256500ih32 = (C1256500ih3) aCallableS122S0200000_27.l0;
            Object[] objArr2 = (Object[]) aCallableS122S0200000_27.l1;
            c1256500ih32.LIZLLL = (String) objArr2[3];
            c1256500ih32.LJ = (String) objArr2[4];
            c1256500ih32.LJFF = (String) objArr2[5];
            Object obj = objArr2[6];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            if (!TextUtils.isEmpty(((C1256500ih3) aCallableS122S0200000_27.l0).LIZ) || !TextUtils.isEmpty(((C1256500ih3) aCallableS122S0200000_27.l0).LIZIZ) || !TextUtils.isEmpty(((C1256500ih3) aCallableS122S0200000_27.l0).LIZJ) || !TextUtils.isEmpty(((C1256500ih3) aCallableS122S0200000_27.l0).LJ)) {
                IFeedModuleService iFeedModuleServiceLIZ = FeedModuleServiceImpl.LIZ();
                C1256500ih3 c1256500ih33 = (C1256500ih3) aCallableS122S0200000_27.l0;
                Object objFetchOpenRecommendFeed = iFeedModuleServiceLIZ.fetchOpenRecommendFeed(c1256500ih33.LIZ, c1256500ih33.LIZIZ, c1256500ih33.LIZJ, c1256500ih33.LIZLLL, c1256500ih33.LJ, zBooleanValue);
                if (objFetchOpenRecommendFeed instanceof FeedItemList) {
                    feedItemList = (FeedItemList) objFetchOpenRecommendFeed;
                } else {
                    feedItemList = null;
                }
                C938320aPr.LIZIZ.LIZIZ(feedItemList, 8);
                if (((C1276020jCX) PushDetailOptAB.LIZJ.getValue()).LJ() && feedItemList != null && ((Object[]) aCallableS122S0200000_27.l1).length >= 8 && (items = feedItemList.getItems()) != null && items.size() > 0) {
                    Object obj2 = ((Object[]) aCallableS122S0200000_27.l1)[7];
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                    if (((Boolean) obj2).booleanValue()) {
                        ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LLFF(items.get(0));
                    }
                }
                return feedItemList;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pre1.RecommendFeedPreloadHelper$preload$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$3(Y.ACallableS122S0200000_27 r21) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS122S0200000_27.call$3(Y.ACallableS122S0200000_27):java.lang.Object");
    }

    public ACallableS122S0200000_27(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
