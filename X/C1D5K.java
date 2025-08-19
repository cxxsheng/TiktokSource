package X;

import Y.AComparatorS97S0000000_48;
import Y.ARunnableS384S0100000_48;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.classpreload.TriggerEvent;
import com.ss.android.ugc.aweme.classpreload.experiment.PreloadClassConfig;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.class_preloader_api.IClassPreloadContainer;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.FakeHandlerThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.HandlerHub;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.PriorityQueue;

/* renamed from: X.1D5K, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D5K {
    public static final FakeHandlerThread LIZ;
    public static final Handler LIZIZ;
    public static final Map<String, TriggerEvent> LIZJ;
    public static final Map<TriggerEvent, PriorityQueue<PreloadClassConfig>> LIZLLL;
    public static final AComparatorS97S0000000_48 LJ;
    public static boolean LJFF;

    public static synchronized void LIZJ() {
        PreloadClassConfig[] preloadClassConfigArr = C2248331CsW.LIZIZ;
        if (!(!LJFF)) {
            return;
        }
        LJFF = true;
        if (preloadClassConfigArr != null && preloadClassConfigArr.length != 0) {
            LIZ(preloadClassConfigArr);
            C1267820izJ.LIZ.subscribe(new Consumer() { // from class: X.1D5J
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    Runnable runnable;
                    try {
                        PriorityQueue priorityQueue = (PriorityQueue) ((HashMap) C1D5K.LIZLLL).get(obj);
                        if (priorityQueue == null || priorityQueue.isEmpty()) {
                            return;
                        }
                        while (!priorityQueue.isEmpty()) {
                            PreloadClassConfig preloadClassConfig = (PreloadClassConfig) priorityQueue.poll();
                            if (preloadClassConfig != null && (runnable = preloadClassConfig.f) != null) {
                                C1D5K.LIZIZ.postDelayed(runnable, preloadClassConfig.LIZJ());
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cla10.cla11", "tritawcer2e", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }, new Consumer() { // from class: X.01bu
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    String message;
                    Throwable th = (Throwable) obj;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("observeEventError: ");
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = "";
                    }
                    sb.append(message);
                    CrashlyticsWrapper.log("ClassPreloadFacade", StringBuilderCache.release(sb));
                }
            });
        } else {
            LIZ.quit();
        }
    }

    static {
        FakeHandlerThread fakeHandlerThread = new FakeHandlerThread("class-preload-handler-thread");
        LIZ = fakeHandlerThread;
        HashMap map = new HashMap(32);
        LIZJ = map;
        LIZLLL = new HashMap();
        LJ = new AComparatorS97S0000000_48(3);
        LJFF = false;
        ThreadMethodProxy.start(fakeHandlerThread);
        final Looper looper = fakeHandlerThread.getLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.02H8
            @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
            public final void dispatchMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    try {
                        super.dispatchMessage(message);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cla10.ClassPreloadFacade$1", "com_ss_android_ugc_aweme_classpreload_ClassPreloadFacade$1_fork_by_async_dispatchMessage", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "ClassPreloadFacade_<clinit>");
        LIZIZ = HandlerHub.createHandler(transmitHandler);
        map.put("ON_COLD_BOOT_FINISH", TriggerEvent.ON_COLD_BOOT_FINISH);
        map.put("ON_FIRST_FEED_FIRST_FRAME", TriggerEvent.ON_FIRST_FEED_FIRST_FRAME);
        map.put("ON_FIRST_FEED_BIND", TriggerEvent.ON_FIRST_FEED_BIND);
        map.put("ON_COMMENT_BTN_CLICK", TriggerEvent.ON_COMMENT_BTN_CLICK);
        map.put("ON_CREATE_USER_PROFILE_FRAGMENT_INSTANCE", TriggerEvent.ON_CREATE_USER_PROFILE_FRAGMENT_INSTANCE);
        map.put("ON_CREATE_SESSION_LIST_FRAGMENT_INSTANCE", TriggerEvent.ON_CREATE_SESSION_LIST_FRAGMENT_INSTANCE);
        map.put("ON_TAB_NAME_MAIN_CLICK", TriggerEvent.ON_TAB_NAME_MAIN_CLICK);
        map.put("ON_TAB_NAME_FOLLOW_CLICK", TriggerEvent.ON_TAB_NAME_FOLLOW_CLICK);
        map.put("ON_TAB_NAME_NOTIFICATION_CLICK", TriggerEvent.ON_TAB_NAME_NOTIFICATION_CLICK);
        map.put("ON_TAB_NAME_PROFILE_CLICK", TriggerEvent.ON_TAB_NAME_PROFILE_CLICK);
        map.put("ON_TAB_NAME_PUBLISH_CLICK", TriggerEvent.ON_TAB_NAME_PUBLISH_CLICK);
        map.put("ON_TAB_NAME_SECOND_CLICK", TriggerEvent.ON_TAB_NAME_SECOND_CLICK);
    }

    public static synchronized void LIZIZ() {
        if (!(!LJFF)) {
            return;
        }
        LJFF = true;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C1106870eni());
        arrayList.add(new C2292411EhQ());
        arrayList.add(new C19292110Su());
        arrayList.add(new C0CTC());
        arrayList.add(new C0CTD());
        arrayList.add(new C21577719Pw());
        arrayList.add(new C19W0());
        arrayList.add(new C2266321DgR());
        arrayList.add(new C0CT5());
        arrayList.add(new C0CT6());
        arrayList.add(new C0CT8());
        arrayList.add(new C0CT9());
        arrayList.add(new C0CTA());
        arrayList.add(new C0CTB());
        arrayList.add(new C0CT7());
        arrayList.add(new C0UD5());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            IClassPreloadContainer iClassPreloadContainer = (IClassPreloadContainer) it.next();
            if (iClassPreloadContainer != null) {
                iClassPreloadContainer.doPreloadClasses();
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static void LIZ(PreloadClassConfig[] preloadClassConfigArr) {
        Object c0ctd;
        for (PreloadClassConfig preloadClassConfig : preloadClassConfigArr) {
            if (preloadClassConfig.LIZ()) {
                Object obj = ((HashMap) LIZJ).get(preloadClassConfig.LJ());
                HashMap map = (HashMap) LIZLLL;
                PriorityQueue priorityQueue = (PriorityQueue) map.get(obj);
                if (priorityQueue == null) {
                    priorityQueue = new PriorityQueue(5, LJ);
                    map.put(obj, priorityQueue);
                }
                String strLIZIZ = preloadClassConfig.LIZIZ();
                strLIZIZ.getClass();
                switch (strLIZIZ.hashCode()) {
                    case -2024088982:
                        if (strLIZIZ.equals("CommentListPageFragmentClasses")) {
                            c0ctd = new C0CT8();
                            preloadClassConfig.f = new ARunnableS384S0100000_48(c0ctd, 29);
                            priorityQueue.add(preloadClassConfig);
                            break;
                        } else {
                            break;
                        }
                    case -1821740276:
                        if (strLIZIZ.equals("AbTestManagerClasses")) {
                            c0ctd = new C21577719Pw();
                            preloadClassConfig.f = new ARunnableS384S0100000_48(c0ctd, 29);
                            priorityQueue.add(preloadClassConfig);
                            break;
                        } else {
                            break;
                        }
                    case -1121796885:
                        if (strLIZIZ.equals("Feed0VvManagerClasses")) {
                            c0ctd = new C19W0();
                            preloadClassConfig.f = new ARunnableS384S0100000_48(c0ctd, 29);
                            priorityQueue.add(preloadClassConfig);
                            break;
                        } else {
                            break;
                        }
                    case -992116965:
                        if (strLIZIZ.equals("OnUIPlayListenerWrapperRenderFirstFrameClasses")) {
                            c0ctd = new C2266321DgR();
                            preloadClassConfig.f = new ARunnableS384S0100000_48(c0ctd, 29);
                            priorityQueue.add(preloadClassConfig);
                            break;
                        } else {
                            break;
                        }
                    case -804229073:
                        if (strLIZIZ.equals("ProfileListFragmentImplClasses")) {
                            c0ctd = new C0CTC();
                            preloadClassConfig.f = new ARunnableS384S0100000_48(c0ctd, 29);
                            priorityQueue.add(preloadClassConfig);
                            break;
                        } else {
                            break;
                        }
                    case -459134199:
                        if (strLIZIZ.equals("QUiManagerBindInvokeClasses")) {
                            c0ctd = new C2292411EhQ();
                            preloadClassConfig.f = new ARunnableS384S0100000_48(c0ctd, 29);
                            priorityQueue.add(preloadClassConfig);
                            break;
                        } else {
                            break;
                        }
                    case -363185282:
                        if (strLIZIZ.equals("ProfileBeforeOnCreateViewClasses")) {
                            c0ctd = new C19292110Su();
                            preloadClassConfig.f = new ARunnableS384S0100000_48(c0ctd, 29);
                            priorityQueue.add(preloadClassConfig);
                            break;
                        } else {
                            break;
                        }
                    case -351441626:
                        if (strLIZIZ.equals("CommentNestedLayoutClasses")) {
                            c0ctd = new C0CT9();
                            preloadClassConfig.f = new ARunnableS384S0100000_48(c0ctd, 29);
                            priorityQueue.add(preloadClassConfig);
                            break;
                        } else {
                            break;
                        }
                    case 66781476:
                        if (strLIZIZ.equals("ChatRoomActivityClasses")) {
                            c0ctd = new C0CT5();
                            preloadClassConfig.f = new ARunnableS384S0100000_48(c0ctd, 29);
                            priorityQueue.add(preloadClassConfig);
                            break;
                        } else {
                            break;
                        }
                    case 185132861:
                        if (strLIZIZ.equals("CommentViewPagerLayoutClasses")) {
                            c0ctd = new C0CTA();
                            preloadClassConfig.f = new ARunnableS384S0100000_48(c0ctd, 29);
                            priorityQueue.add(preloadClassConfig);
                            break;
                        } else {
                            break;
                        }
                    case 480568477:
                        if (strLIZIZ.equals("MainFragmentClasses")) {
                            c0ctd = new C1106870eni();
                            preloadClassConfig.f = new ARunnableS384S0100000_48(c0ctd, 29);
                            priorityQueue.add(preloadClassConfig);
                            break;
                        } else {
                            break;
                        }
                    case 793212011:
                        if (strLIZIZ.equals("JavaBridge")) {
                            c0ctd = new C0CT7();
                            preloadClassConfig.f = new ARunnableS384S0100000_48(c0ctd, 29);
                            priorityQueue.add(preloadClassConfig);
                            break;
                        } else {
                            break;
                        }
                    case 1473046754:
                        if (strLIZIZ.equals("SessionListFragmentClasses")) {
                            c0ctd = new C0CT6();
                            preloadClassConfig.f = new ARunnableS384S0100000_48(c0ctd, 29);
                            priorityQueue.add(preloadClassConfig);
                            break;
                        } else {
                            break;
                        }
                    case 1620618497:
                        if (strLIZIZ.equals("FeedCommentPresenter$OnCommentClickClasses")) {
                            c0ctd = new C0CTB();
                            preloadClassConfig.f = new ARunnableS384S0100000_48(c0ctd, 29);
                            priorityQueue.add(preloadClassConfig);
                            break;
                        } else {
                            break;
                        }
                    case 2057381259:
                        if (strLIZIZ.equals("ProfileOnViewCreatedClasses")) {
                            c0ctd = new C0CTD();
                            preloadClassConfig.f = new ARunnableS384S0100000_48(c0ctd, 29);
                            priorityQueue.add(preloadClassConfig);
                            break;
                        } else {
                            break;
                        }
                }
            }
        }
    }
}
