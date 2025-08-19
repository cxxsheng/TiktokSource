package X;

import Y.ACallableS414S0100000_27;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.apm.util.ThreadUtils;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeFeedServiceImpl;
import com.ss.android.ugc.aweme.commercialize.util.UnDisplayAdHelp;
import com.ss.android.ugc.aweme.feed.experiment.OpenPushFeedRequestExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.netdetector.fetchfeed.NoNetDetectHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.service.IPerfService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0ilp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1259460ilp {
    public static Boolean LIZ = null;
    public static long LIZIZ = -1;
    public static boolean LIZJ;
    public static final long LIZLLL;

    static {
        new ArrayList();
        LIZJ = false;
        LIZLLL = TimeUnit.SECONDS.toMillis(3L);
    }

    public static void LIZIZ(FeedItemList feedItemList, int i) {
        Unit unit;
        Long creativeId;
        Aweme aweme;
        CommercializeFeedServiceImpl.LJJJJZI().LJJJJJL().LIZ(feedItemList.getItems());
        LIZJ(i, feedItemList.getRequestId(), feedItemList.getItems());
        List<Aweme> items = feedItemList.getItems();
        if (items == null) {
            Set<String> set = C1259500ilt.LIZ;
        } else {
            int i2 = C1259500ilt.LIZLLL + 1;
            C1259500ilt.LIZLLL = i2;
            C1259500ilt.LJII.put(Integer.valueOf(i2), Float.valueOf(System.currentTimeMillis() / 1000));
            double dOptDouble = 0.0d;
            for (Aweme aweme2 : items) {
                if (aweme2 != null) {
                    aweme2.setFeedFetchCount(C1259500ilt.LIZLLL);
                    if (aweme2.getAid() != null) {
                        Set<String> set2 = C1259500ilt.LIZ;
                        String aid = aweme2.getAid();
                        Intrinsics.checkNotNull(aid);
                        set2.add(aid);
                        if (aweme2.isAd()) {
                            try {
                                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
                                if (awemeRawAdLIZIZ != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
                                    C1259500ilt.LIZIZ.add(Long.valueOf(creativeId.longValue()));
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.uti.add12", "aint7dis14cidse", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                        String requestId = aweme2.getRequestId();
                        if (requestId != null) {
                            C1259500ilt.LJ = requestId;
                        }
                    }
                    if (aweme2.isAd()) {
                        try {
                            String str = aweme2.itemPitayaParam;
                            if (str != null) {
                                dOptDouble += new JSONObject(str).optDouble("price", 0.0d);
                                unit = Unit.INSTANCE;
                            } else {
                                unit = null;
                            }
                            Result.m1866constructorimpl(unit);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.uti.add12", "onFeedFetch", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                }
            }
            C1259500ilt.LJFF = dOptDouble;
            C1259500ilt.LJI += dOptDouble;
            Lazy lazy = UnDisplayAdHelp.LIZ;
            UnDisplayAdHelp.LIZ(C1259500ilt.LIZIZ);
        }
        C938320aPr.LIZIZ.LIZIZ(feedItemList, 14);
        if (C1259360ilf.LIZ && feedItemList.getLocalExtra() != null) {
            String str2 = feedItemList.getLocalExtra().get("aweme_id");
            C1259320ilb c1259320ilbLIZIZ = C1259320ilb.LJFF.LIZIZ();
            List<Aweme> items2 = feedItemList.getItems();
            if (items2 == null) {
                c1259320ilbLIZIZ.getClass();
            } else {
                synchronized (c1259320ilbLIZIZ) {
                    c1259320ilbLIZIZ.LIZIZ();
                    Iterator<Aweme> it = items2.iterator();
                    while (it.hasNext()) {
                        Aweme next = it.next();
                        if (next != null && !StringUtils.equal(str2, next.getAid())) {
                            Iterator it2 = ((ArrayList) c1259320ilbLIZIZ.LIZIZ).iterator();
                            while (it2.hasNext()) {
                                C1259330ilc c1259330ilc = (C1259330ilc) it2.next();
                                if (c1259330ilc != null && StringUtils.equal(c1259330ilc.LIZ, next.getAid())) {
                                    it.remove();
                                }
                            }
                        }
                    }
                }
            }
        }
        List<Aweme> items3 = feedItemList.getItems();
        if (items3 != null && items3.size() > 0) {
            HashSet hashSet = new HashSet(items3.size());
            for (int i3 = 0; i3 < items3.size(); i3++) {
                hashSet.add(items3.get(i3).getAid());
            }
            Lazy lazy2 = NoticeManager.LIZ;
            NoticeManager.LIZJ().setCouldReduceUnreadDotCountAwemeIds(53, hashSet);
        }
        C410240Fw3.LIZ(feedItemList.getItems());
        List<Aweme> items4 = feedItemList.getItems();
        if (items4 != null && items4.size() > 0 && C1020550cYU.LIZ.compareAndSet(false, true) && (aweme = items4.get(0)) != null && aweme.isLive()) {
            C1020550cYU.LIZ(2);
        }
        C938320aPr.LIZIZ.LIZIZ(feedItemList, 15);
    }

    public static void LIZJ(int i, String str, List list) {
        int i2;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                Aweme awemeLLIIIZ = (Aweme) list.get(i3);
                awemeLLIIIZ.setRequestId(str);
                if (awemeLLIIIZ.isAd()) {
                    if (i == 0) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    awemeLLIIIZ = AwemeService.LJIJI().updateAweme(awemeLLIIIZ, i2);
                } else if (!awemeLLIIIZ.isLive()) {
                    awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(awemeLLIIIZ);
                }
                IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(awemeLLIIIZ.getAid());
                sb.append(i);
                iRequestIdServiceLJ.LIZJ(i3, StringBuilderCache.release(sb), str);
                list.set(i3, awemeLLIIIZ);
            }
        }
    }

    public static void LIZ(final int i, final int i2, final WeakHandler weakHandler, final Callable callable, final int i3, final boolean z) {
        final TransmitHandler transmitHandler;
        final Callable callable2;
        if ((z || (OpenPushFeedRequestExp.LIZIZ() && LIZ == null)) && i == 0 && ((LIZ == null || (i2 == 0 && ABManager.getInstance().getBooleanValue(true, "warm_boot_feed_reuse_enable", 31744, true))) && weakHandler != null)) {
            LIZ = Boolean.TRUE;
            TransmitHandler transmitHandler2 = new TransmitHandler(weakHandler) { // from class: X.0UtY
                public final Handler r;

                {
                    this.r = weakHandler;
                }

                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        super.handleMessage(message);
                        C1259460ilp.LIZ = Boolean.FALSE;
                        this.r.handleMessage(message);
                    } finally {
                        StackCarrier.restore();
                    }
                }
            };
            QmiHandler.setName2(transmitHandler2, "Feed0VVManager_commit_temp");
            transmitHandler = transmitHandler2;
            callable2 = new Callable(callable) { // from class: X.0ilg
                public final Callable a;

                @Override // java.util.concurrent.Callable
                public final Object call() throws InterruptedException {
                    boolean z2;
                    boolean z3;
                    InputStream inputStreamOpen;
                    ByteArrayOutputStream byteArrayOutputStream;
                    if (!StringsKt__StringsJVMKt.equals("startupTest", C1259390ili.LIZ, true) && !StringsKt__StringsJVMKt.equals("MTraceStartup", C1259390ili.LIZ, true) && !StringsKt__StringsJVMKt.equals("MTraceStartupDiff", C1259390ili.LIZ, true)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        try {
                            inputStreamOpen = AppContextManager.INSTANCE.getApplicationContext().getAssets().open("feed_response.json");
                            try {
                                byte[] bArr = new byte[1024];
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                while (true) {
                                    try {
                                        int i4 = inputStreamOpen.read(bArr);
                                        if (i4 == -1) {
                                            break;
                                        }
                                        byteArrayOutputStream.write(bArr, 0, i4);
                                    } catch (Throwable th) {
                                        th = th;
                                        try {
                                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.fee19", "gmocfe", "java/lang/Throwable", ProfileManager.VERSION);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                            return null;
                                        } finally {
                                            FileUtils.LIZIZ(inputStreamOpen);
                                            FileUtils.LIZIZ(byteArrayOutputStream);
                                        }
                                    }
                                }
                                FeedItemList feedItemList = (FeedItemList) GsonProvider.CC.get().getGson().fromJson(new String(byteArrayOutputStream.toByteArray()), FeedItemList.class);
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                long j = C1259460ilp.LIZLLL;
                                if (jCurrentTimeMillis2 < j) {
                                    Thread.sleep(j - jCurrentTimeMillis2);
                                }
                                return feedItemList;
                            } catch (Throwable th2) {
                                th = th2;
                                byteArrayOutputStream = null;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            inputStreamOpen = null;
                            byteArrayOutputStream = null;
                        }
                    } else {
                        AwemeService.LJIJI();
                        C1259320ilb.LJFF.LIZIZ();
                        IPerfService iPerfService = C1232400i4B.LIZ;
                        if (iPerfService.checkPreloadValid(true)) {
                            FeedItemList data = C1023200ccl.LIZIZ.LIZ().getData();
                            if (data != null) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            iPerfService.markPreloadHit(z3);
                            if (data != null) {
                                C773750UGs.LIZ = true;
                                return data;
                            }
                        }
                        if (C1259400ilj.LJ) {
                            if (!C1259400ilj.LIZLLL && C1269840j2Z.LIZJ) {
                                Task.delay(5000L).continueWith((Continuation<Void, TContinuationResult>) new Continuation() { // from class: X.0ilh
                                    @Override // bolts.Continuation
                                    public final Object then(Task task) {
                                        CountDownLatch countDownLatch = C1259400ilj.LIZ;
                                        C1259400ilj.LIZLLL = true;
                                        C1259400ilj.LIZIZ.countDown();
                                        return Unit.INSTANCE;
                                    }
                                }, ThreadPoolHelper.getIOExecutor());
                                C1259400ilj.LIZIZ.await();
                            }
                            if (!C1259400ilj.LIZJ) {
                                C1259400ilj.LIZ.await();
                            }
                            C1259400ilj.LJ = false;
                        }
                        return this.a.call();
                    }
                }

                {
                    this.a = callable;
                }
            };
        } else {
            transmitHandler = weakHandler;
            callable2 = callable;
        }
        if (i == 1 || i == 0) {
            synchronized (NoNetDetectHelper.LJIIIIZZ) {
                HandlerC1234280i7D handlerC1234280i7D = new HandlerC1234280i7D(weakHandler);
                QmiHandler.setName2(handlerC1234280i7D, "NoNetDetectHelper_updateNoNetDetectCancelableHandlerWrapper_sNoNetDetectCancelableHandlerWrapper");
                NoNetDetectHelper.LJII = handlerC1234280i7D;
            }
        }
        Task.call(new ACallableS414S0100000_27(new Runnable() { // from class: X.0ilr
            @Override // java.lang.Runnable
            public final void run() throws Exception {
                Throwable illegalArgumentException;
                Object objCall;
                boolean z2;
                LogPbBean logPb;
                Callable callable3 = callable2;
                Handler handler = transmitHandler;
                int i4 = i;
                int i5 = i3;
                int i6 = i2;
                boolean z3 = z;
                try {
                    illegalArgumentException = null;
                    objCall = callable3.call();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.fee19", "lam33", "java/lang/Exception", ProfileManager.VERSION);
                    illegalArgumentException = e;
                    objCall = e;
                }
                boolean z4 = true;
                if (handler != null && objCall != null) {
                    boolean z5 = objCall instanceof FeedItemList;
                    Object obj = objCall;
                    if (z5) {
                        FeedItemList feedItemList = (FeedItemList) objCall;
                        C938320aPr.LIZIZ.LIZIZ(feedItemList, 12);
                        if (feedItemList.getProvider() != null) {
                            feedItemList.getProvider();
                        }
                        if (feedItemList.getRequestId() != null && (logPb = feedItemList.getLogPb()) != null) {
                            logPb.getImprId();
                        }
                        obj = objCall;
                        if (!CollectionUtils.isEmpty(feedItemList.getItems())) {
                            try {
                                C1259460ilp.LIZIZ((FeedItemList) objCall, i4);
                                obj = objCall;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.fee19", "lam33", "java/lang/Throwable", ProfileManager.VERSION);
                                illegalArgumentException = new IllegalArgumentException(th);
                                obj = illegalArgumentException;
                            }
                        }
                    }
                    CrashlyticsWrapper.log(4, "Feed0VVManager", "start to post message,type:" + i4);
                    Message messageObtainMessage = handler.obtainMessage(i5);
                    messageObtainMessage.obj = obj;
                    C1259490ils.LIZ.getClass();
                    if (C1259490ils.LIZIZ) {
                        C1259490ils.LIZJ = true;
                        Object obj2 = C1259490ils.LIZLLL;
                        try {
                            synchronized (obj2) {
                                if (C1259490ils.LIZIZ) {
                                    obj2.wait(5000L);
                                }
                            }
                        } catch (InterruptedException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.fee19", "lam33", "java/lang/InterruptedException", ProfileManager.VERSION);
                        }
                    }
                    if (!C1259460ilp.LIZJ) {
                        C1259460ilp.LIZJ = true;
                        long j = C205300jw.LIZIZ;
                        if (j > 0 && z3 && i4 == 0 && i6 == 0 && C997103oM.LIZ.LJ) {
                            ThreadUtils.sleepSafely(j);
                        }
                    }
                    handler.sendMessage(messageObtainMessage);
                    CrashlyticsWrapper.log(4, "Feed0VVManager", "end to post message,type:" + i4);
                    C1022820cc9.LIZIZ("feed_post_data_duration");
                } else {
                    StringBuilder sb = new StringBuilder("callHandler is null:");
                    if (handler == null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    sb.append(z2);
                    sb.append(",result is null:");
                    if (objCall != null) {
                        z4 = false;
                    }
                    sb.append(z4);
                    CrashlyticsWrapper.log(6, "Feed0VVManager", sb.toString());
                }
                if (illegalArgumentException instanceof IllegalArgumentException) {
                    CrashlyticsWrapper.log(6, "Feed0VVManager", "commit#targetRunnable error:" + illegalArgumentException.toString());
                    CrashlyticsWrapper.logException(illegalArgumentException);
                    ExceptionMonitor.ensureNotReachHere(illegalArgumentException);
                    try {
                        JSONObject jSONObject = new JSONObject();
                        String stackTraceString = Log.getStackTraceString(illegalArgumentException);
                        if (stackTraceString.length() > 4096) {
                            stackTraceString = stackTraceString.substring(0, 4096);
                        }
                        jSONObject.put("error_stack", stackTraceString);
                        jSONObject.put("errorType", "feed_load_error");
                        TerminalMonitor.monitorCommonLog("aweme_error_find_bug", jSONObject);
                        return;
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.fee19", "lam33", "java/lang/Throwable", ProfileManager.VERSION);
                        CrashlyticsWrapper.log(4, "Feed0VVManager", "report error:" + th2);
                        return;
                    }
                }
                CrashlyticsWrapper.log(4, "Feed0VVManager", "commit#targetRunnable success");
            }
        }, 13), ThreadPoolHelper.getIOExecutor());
    }
}
