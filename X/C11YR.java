package X;

import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.android.gamecp.downloadad.api.constant.AdBaseConstants;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.vivo.push.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.Stack;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11YR, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11YR {
    public static final CopyOnWriteArrayList<C11XA> LIZ = new CopyOnWriteArrayList<>();
    public static final ConcurrentLinkedDeque<C11XA> LIZIZ = new ConcurrentLinkedDeque<>();
    public static final AtomicInteger LIZJ = new AtomicInteger(0);
    public static final AtomicInteger LIZLLL = new AtomicInteger(0);
    public static final AtomicBoolean LJ = new AtomicBoolean(false);
    public static final String LJFF = C11YR.class.getSimpleName();
    public static volatile C11YR LJI;

    public static C11YR LJ() {
        if (LJI == null) {
            synchronized (C11X9.class) {
                if (LJI == null) {
                    LJI = new C11YR();
                }
            }
        }
        return LJI;
    }

    public static String LIZIZ() {
        StringBuilder sb = new StringBuilder();
        CopyOnWriteArrayList<C11XA> copyOnWriteArrayList = LIZ;
        if (!copyOnWriteArrayList.isEmpty()) {
            Iterator<C11XA> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                C11XA next = it.next();
                if (next != null) {
                    sb.append(next.LIZ.LJFF);
                    sb.append("---");
                    sb.append(C11YS.LJI(next.LIZ.LJIIIZ));
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            if (sb.length() > 0) {
                return sb.substring(0, sb.length() - 1);
            }
            return null;
        }
        return null;
    }

    public static String LIZJ() {
        StringBuilder sb = new StringBuilder();
        ConcurrentLinkedDeque<C11XA> concurrentLinkedDeque = LIZIZ;
        if (!concurrentLinkedDeque.isEmpty()) {
            Iterator<C11XA> it = concurrentLinkedDeque.iterator();
            while (it.hasNext()) {
                C11XA next = it.next();
                if (next != null) {
                    sb.append(next.LIZ.LJFF);
                    sb.append("---");
                    sb.append(C11YS.LJI(next.LIZ.LJIIIZ));
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            return sb.substring(0, sb.length() - 1);
        }
        return null;
    }

    public static void LJIIL() {
        JSONArray jSONArray = new JSONArray();
        Iterator<C11XA> it = LIZ.iterator();
        while (it.hasNext()) {
            C11XA next = it.next();
            if (next != null) {
                jSONArray.put(next.LIZ.LIZ);
            }
        }
        final String string = jSONArray.toString();
        JSONArray jSONArray2 = new JSONArray();
        Iterator<C11XA> it2 = LIZIZ.iterator();
        while (it2.hasNext()) {
            C11XA next2 = it2.next();
            if (next2 != null) {
                jSONArray2.put(next2.LIZ.LIZ);
            }
        }
        final String string2 = jSONArray2.toString();
        C11L7.LIZ.LIZLLL(new Runnable() { // from class: X.11Ut
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SharedPreferences sharedPreferencesLIZIZ = C11L3.LIZIZ("sp_game_opt_download_task_queue");
                if (sharedPreferencesLIZIZ != null) {
                    SharedPreferences.Editor editorEdit = sharedPreferencesLIZIZ.edit();
                    editorEdit.putString("downloading_task_list", string);
                    editorEdit.putString("waiting_task_list", string2);
                    editorEdit.apply();
                }
            }
        }, false);
    }

    public static C11XA LJI(long j) {
        Iterator<C11XA> it = LIZIZ.iterator();
        while (it.hasNext()) {
            C11XA next = it.next();
            if (next != null && next.LIZ.LIZ == j) {
                it.remove();
                return next;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(C11XA c11xa) {
        Stack stack = new Stack();
        while (LIZJ.get() > 0) {
            ConcurrentLinkedDeque<C11XA> concurrentLinkedDeque = LIZIZ;
            if (concurrentLinkedDeque.size() <= 0) {
                break;
            } else {
                stack.push(concurrentLinkedDeque.removeLast());
            }
        }
        LIZIZ.addLast(c11xa);
        if (stack.size() > 0) {
            Iterator it = stack.iterator();
            while (it.hasNext()) {
                it.next();
                LIZIZ.addLast(stack.pop());
            }
        }
        int iIncrementAndGet = LIZLLL.incrementAndGet();
        String str = LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add failed task and failedTaskSize: ");
        sb.append(iIncrementAndGet);
        C11W1.LJ(str, "addFailedInWaitingList", StringBuilderCache.release(sb));
        stack.clear();
    }

    public static JSONObject LIZLLL(C11XA c11xa) {
        String strOptString;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("download_url", c11xa.LIZ.LJIIJ);
            jSONObject.putOpt(Constants.PACKAGE_NAME, c11xa.LIZ.LJFF);
            JSONObject jSONObject2 = c11xa.LIZ.LJIIIZ;
            if (jSONObject2 != null) {
                try {
                    strOptString = jSONObject2.optJSONObject("dygame_info").optString("game_id");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.DownloadInsideHelper", "ggaidfex", "java/lang/Exception", ProfileManager.VERSION);
                    C1303280juV.LIZ.monitorException(true, true, e, "get game id error");
                }
            } else {
                strOptString = null;
            }
            jSONObject.putOpt("game_id", strOptString);
            jSONObject.putOpt("nativeDownloadModel", c11xa.LJI());
            return jSONObject;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.do.add1.DownloadTaskQueueManagementManager", "getExtJsonObject", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return jSONObject;
        }
    }

    public static void LJII(C11XA c11xa) throws JSONException {
        C11XA c11xaRemove;
        String str = LJFF;
        C11W1.LJ(str, "handleDownloadContinue", "handleClickContinue");
        String str2 = null;
        LJIILIIL(103, c11xa, "bdal_download_task_before_replace", null);
        boolean z = false;
        if (LJFF(c11xa.LIZ.LIZ, false) != null) {
            return;
        }
        int iOptInt = DownloadSetting.obtain(c11xa.LJFF).optInt("max_concurrency_thread_count", 0);
        if (iOptInt == 0) {
            iOptInt = AdBaseConstants.LIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current max concurrent size is: ");
        sb.append(iOptInt);
        C11W1.LJ(str, "handleDownloadContinue", StringBuilderCache.release(sb));
        C11XA c11xaLJI = LJI(c11xa.LIZ.LIZ);
        if (c11xaLJI == null) {
            C11W1.LJ(str, "handleDownloadContinue", "get removed task model from waiting list error");
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("download_task_fail_code", 501);
                jSONObject.putOpt("download_task_fail_info", "get removed task model from waiting list error");
                LJIILIIL(103, c11xa, "bdal_download_task_handle_failed", jSONObject);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.DownloadTaskQueueManagementManager", "handleDownloadContinue", "java/lang/Exception", ProfileManager.VERSION);
                C1303280juV.LIZ.monitorException(true, true, e, "send task queue click continue fail event error");
                return;
            }
        }
        c11xaLJI.LJJIZ = 1;
        CopyOnWriteArrayList<C11XA> copyOnWriteArrayList = LIZ;
        if (copyOnWriteArrayList.size() >= iOptInt) {
            c11xaRemove = copyOnWriteArrayList.remove(0);
            JSONObject jSONObjectLIZLLL = LIZLLL(c11xaRemove);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("do call back package is:");
            sb2.append(c11xaRemove.LIZ.LJFF);
            C11W1.LJ(str, "handleDownloadContinue", StringBuilderCache.release(sb2));
            InterfaceC19552211Uv interfaceC19552211Uv = C11XO.LJIILIIL;
            C11U1 c11u1 = C19530411Ml.LIZ;
            JSONObject jSONObject2 = c11xaRemove.LIZ.LJJJJJL;
            c11u1.getClass();
            interfaceC19552211Uv.handleDownloadTask(C11U1.LJI(jSONObject2, 11), jSONObjectLIZLLL);
            LIZIZ.addFirst(c11xaRemove);
            z = true;
        } else {
            AtomicInteger atomicInteger = LIZLLL;
            if (atomicInteger.get() > 0 && atomicInteger.get() + LIZJ.get() == LIZIZ.size() + 1) {
                int iDecrementAndGet = atomicInteger.decrementAndGet();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("remove failed task and failedTaskSize: ");
                sb3.append(iDecrementAndGet);
                C11W1.LJ(str, "handleDownloadContinue", StringBuilderCache.release(sb3));
            } else {
                int iDecrementAndGet2 = LIZJ.decrementAndGet();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("remove manual paused task and manualTaskSize: ");
                sb4.append(iDecrementAndGet2);
                C11W1.LJ(str, "handleDownloadContinue", StringBuilderCache.release(sb4));
            }
            c11xaRemove = null;
        }
        copyOnWriteArrayList.add(c11xaLJI);
        LJIIL();
        JSONObject jSONObject3 = new JSONObject();
        if (z) {
            try {
                str2 = c11xaRemove.LIZ.LJFF;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.g.do.add1.DownloadTaskQueueManagementManager", "handleDownloadContinue", "java/lang/Exception", ProfileManager.VERSION);
                C1303280juV.LIZ.monitorException(true, true, e2, "send task queue click continue event error");
            }
        }
        jSONObject3.putOpt("added_waiting_task", str2);
        jSONObject3.putOpt("added_downloading_task", c11xa.LIZ.LJFF);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("-----------handle click continue downloading list is: ");
        sb5.append(LIZIZ());
        C11W1.LJ(str, "handleDownloadContinue", StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("-----------handle click continue waiting list is: ");
        sb6.append(LIZJ());
        C11W1.LJ(str, "handleDownloadContinue", StringBuilderCache.release(sb6));
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("-----------handle click continue manual paused task size is: ");
        sb7.append(LIZJ.get());
        C11W1.LJ(str, "handleDownloadContinue", StringBuilderCache.release(sb7));
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("-----------handle click continue failed task size is: ");
        sb8.append(LIZLLL.get());
        C11W1.LJ(str, "handleDownloadContinue", StringBuilderCache.release(sb8));
        LJIILIIL(103, c11xa, "bdal_download_task_after_replaced", jSONObject3);
    }

    public static void LJIIIIZZ(C11XA c11xa) throws JSONException {
        C11XA c11xaPeekFirst;
        char c;
        boolean z;
        boolean z2;
        String str = LJFF;
        C11W1.LJ(str, "handleDownloadFailed", "handleDownloadFailed");
        C11XA c11xa2 = null;
        LJIILIIL(106, c11xa, "bdal_download_task_before_replace", null);
        int i = 0;
        if (!DownloadUtils.isNetworkConnected(C11XO.LIZ())) {
            C11W1.LJ(str, "handleDownloadFailed", "all network is failed");
            while (true) {
                CopyOnWriteArrayList<C11XA> copyOnWriteArrayList = LIZ;
                if (copyOnWriteArrayList.size() <= 0) {
                    break;
                }
                C11XA c11xa3 = copyOnWriteArrayList.get(0);
                copyOnWriteArrayList.remove(0);
                if (c11xa3 != null) {
                    LIZIZ.add(c11xa3);
                }
            }
            c11xaPeekFirst = null;
            c = 0;
            z = false;
            z2 = false;
        } else {
            C11XA c11xaLJFF = LJFF(c11xa.LIZ.LIZ, true);
            if (c11xaLJFF != null) {
                ConcurrentLinkedDeque<C11XA> concurrentLinkedDeque = LIZIZ;
                if (!concurrentLinkedDeque.isEmpty()) {
                    c11xaPeekFirst = concurrentLinkedDeque.peekFirst();
                    if (c11xaPeekFirst != null && c11xaPeekFirst.LJJIZ != 1) {
                        AtomicInteger atomicInteger = LIZLLL;
                        if (atomicInteger.get() > 0 && LIZJ.get() + atomicInteger.get() == concurrentLinkedDeque.size()) {
                            int iDecrementAndGet = atomicInteger.decrementAndGet();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("remove failed task and failedTaskSize: ");
                            sb.append(iDecrementAndGet);
                            C11W1.LJ(str, "handleDownloadFailed", StringBuilderCache.release(sb));
                        }
                        LIZ.add(concurrentLinkedDeque.removeFirst());
                        LIZ(c11xaLJFF);
                        JSONObject jSONObjectLIZLLL = LIZLLL(c11xaPeekFirst);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("--------------do call back package is :");
                        sb2.append(c11xaPeekFirst.LIZ.LJFF);
                        C11W1.LJ(str, "handleDownloadFailed", StringBuilderCache.release(sb2));
                        InterfaceC19552211Uv interfaceC19552211Uv = C11XO.LJIILIIL;
                        C11U1 c11u1 = C19530411Ml.LIZ;
                        JSONObject jSONObject = c11xaPeekFirst.LIZ.LJJJJJL;
                        c11u1.getClass();
                        interfaceC19552211Uv.handleDownloadTask(C11U1.LJI(jSONObject, 11), jSONObjectLIZLLL);
                        LJIIL();
                        z = true;
                        z2 = true;
                        c11xa2 = c11xaLJFF;
                        c = 1;
                    } else {
                        c11xa2 = c11xaLJFF;
                        c = 1;
                    }
                } else {
                    c11xaPeekFirst = null;
                    c11xa2 = c11xaLJFF;
                    c = 0;
                }
            } else {
                C11XA c11xaLJI = LJI(c11xa.LIZ.LIZ);
                if (c11xaLJI != null) {
                    if (c11xaLJI.LJJIZ != 1) {
                        LIZ(c11xaLJI);
                        LJIIL();
                    }
                    c11xaPeekFirst = null;
                    c11xa2 = c11xaLJI;
                    c = 2;
                } else {
                    C11W1.LJ(str, "handleDownloadFailed", "get download failed task model error");
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.putOpt("download_task_fail_code", Integer.valueOf(BuildConfig.VERSION_CODE));
                        jSONObject2.putOpt("download_task_fail_info", "get download failed task model error");
                        LJIILIIL(106, c11xa, "bdal_download_task_handle_failed", jSONObject2);
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.DownloadTaskQueueManagementManager", "handleDownloadFailed", "java/lang/Exception", ProfileManager.VERSION);
                        C1303280juV.LIZ.monitorException(true, true, e, "send task queue download fail event error");
                        return;
                    }
                }
            }
            z = true;
            z2 = false;
        }
        JSONObject jSONObject3 = new JSONObject();
        try {
            if (c == 1) {
                jSONObject3.putOpt("failed_task_source", "downloading_queue");
                if (z2) {
                    jSONObject3.putOpt("added_waiting_task", c11xaPeekFirst.LIZ.LJFF);
                }
            } else if (c == 2) {
                jSONObject3.putOpt("failed_task_source", "waiting_queue");
                if (c11xa2.LJJIZ != 0) {
                    i = 1;
                }
                jSONObject3.putOpt("remove_manual_paused_task", Integer.valueOf(i));
            } else if (!z) {
                jSONObject3.putOpt("network_available", 0);
            }
            String str2 = LJFF;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("-----------handle download failed downloading list is: ");
            sb3.append(LIZIZ());
            C11W1.LJ(str2, "handleDownloadFailed", StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("-----------handle download failed waiting list is: ");
            sb4.append(LIZJ());
            C11W1.LJ(str2, "handleDownloadFailed", StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("-----------handle download failed manual paused task size is: ");
            sb5.append(LIZJ.get());
            C11W1.LJ(str2, "handleDownloadFailed", StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("-----------handle download failed failed task size is: ");
            sb6.append(LIZLLL.get());
            C11W1.LJ(str2, "handleDownloadFailed", StringBuilderCache.release(sb6));
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.do.add1.DownloadTaskQueueManagementManager", "handleDownloadFailed", "java/lang/Exception", ProfileManager.VERSION);
            C1303280juV.LIZ.monitorException(true, true, e2, "send task queue download failed event error");
        }
        LJIILIIL(106, c11xa, "bdal_download_task_after_replaced", jSONObject3);
    }

    public static void LJIIIZ(C11XA c11xa) throws JSONException {
        boolean z;
        C11XA c11xaRemoveFirst;
        String str = LJFF;
        C11W1.LJ(str, "handleDownloadFinish", "handleDownloadFinish");
        String str2 = null;
        LJIILIIL(104, c11xa, "bdal_download_task_before_replace", null);
        C11XA c11xaLJFF = LJFF(c11xa.LIZ.LIZ, true);
        if (c11xaLJFF == null) {
            C11W1.LJ(str, "handleDownloadFinish", "get removed task model from downloading list error");
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("download_task_fail_code", 502);
                jSONObject.putOpt("download_task_fail_info", "get removed task model from downloading list error");
                LJIILIIL(104, c11xa, "bdal_download_task_handle_failed", jSONObject);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.DownloadTaskQueueManagementManager", "hdowfin1", "java/lang/Exception", ProfileManager.VERSION);
                C1303280juV.LIZ.monitorException(true, true, e, "send task queue download finish fail event error");
                return;
            }
        }
        ConcurrentLinkedDeque<C11XA> concurrentLinkedDeque = LIZIZ;
        if (!concurrentLinkedDeque.isEmpty() && concurrentLinkedDeque.peekFirst() != null && concurrentLinkedDeque.peekFirst().LJJIZ != 1) {
            AtomicInteger atomicInteger = LIZLLL;
            if (atomicInteger.get() > 0 && atomicInteger.get() + LIZJ.get() == concurrentLinkedDeque.size()) {
                int iDecrementAndGet = atomicInteger.decrementAndGet();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("remove failed task and failedTaskSize: ");
                sb.append(iDecrementAndGet);
                C11W1.LJ(str, "handleDownloadFinish", StringBuilderCache.release(sb));
            }
            c11xaRemoveFirst = concurrentLinkedDeque.removeFirst();
            LIZ.add(c11xaRemoveFirst);
            JSONObject jSONObjectLIZLLL = LIZLLL(c11xaRemoveFirst);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("do call back package is :");
            sb2.append(c11xaRemoveFirst.LIZ.LJFF);
            C11W1.LJ(str, "handleDownloadFinish", StringBuilderCache.release(sb2));
            InterfaceC19552211Uv interfaceC19552211Uv = C11XO.LJIILIIL;
            C11U1 c11u1 = C19530411Ml.LIZ;
            JSONObject jSONObject2 = c11xaRemoveFirst.LIZ.LJJJJJL;
            c11u1.getClass();
            interfaceC19552211Uv.handleDownloadTask(C11U1.LJI(jSONObject2, 11), jSONObjectLIZLLL);
            z = true;
        } else {
            z = false;
            c11xaRemoveFirst = null;
        }
        LJIIL();
        JSONObject jSONObject3 = new JSONObject();
        if (z) {
            try {
                str2 = c11xaRemoveFirst.LIZ.LJFF;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.g.do.add1.DownloadTaskQueueManagementManager", "hdowfin1", "java/lang/Exception", ProfileManager.VERSION);
                C1303280juV.LIZ.monitorException(true, true, e2, "send task queue download finish event error");
            }
        }
        jSONObject3.putOpt("added_downloading_task", str2);
        jSONObject3.putOpt("removed_task", c11xaLJFF.LIZ.LJFF);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("-----------handle download finish downloading list is: ");
        sb3.append(LIZIZ());
        C11W1.LJ(str, "handleDownloadFinish", StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("-----------handle download finish waiting list is: ");
        sb4.append(LIZJ());
        C11W1.LJ(str, "handleDownloadFinish", StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("-----------handle download finish manual paused task size is: ");
        sb5.append(LIZJ.get());
        C11W1.LJ(str, "handleDownloadFinish", StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("-----------handle download finish failed task size is: ");
        sb6.append(LIZLLL.get());
        C11W1.LJ(str, "handleDownloadFinish", StringBuilderCache.release(sb6));
        LJIILIIL(104, c11xa, "bdal_download_task_after_replaced", jSONObject3);
    }

    public static void LJIIJ(C11XA c11xa) throws JSONException {
        String str;
        String str2 = LJFF;
        C11W1.LJ(str2, "handleDownloadPause", "handleClickPause");
        LJIILIIL(102, c11xa, "bdal_download_task_before_replace", null);
        C11XA c11xaLJFF = LJFF(c11xa.LIZ.LIZ, true);
        if (c11xaLJFF != null) {
            c11xaLJFF.LJJIZ = 1;
            ConcurrentLinkedDeque<C11XA> concurrentLinkedDeque = LIZIZ;
            concurrentLinkedDeque.addLast(c11xaLJFF);
            AtomicInteger atomicInteger = LIZJ;
            int iIncrementAndGet = atomicInteger.incrementAndGet();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("add manual paused task and manualTaskSize: ");
            sb.append(iIncrementAndGet);
            C11W1.LJ(str2, "handleDownloadPause", StringBuilderCache.release(sb));
            C11XA c11xaPeekFirst = concurrentLinkedDeque.peekFirst();
            if (c11xaPeekFirst != null) {
                AtomicInteger atomicInteger2 = LIZLLL;
                if (atomicInteger2.get() > 0 && atomicInteger2.get() + atomicInteger.get() == concurrentLinkedDeque.size() + 1) {
                    int iDecrementAndGet = atomicInteger2.decrementAndGet();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("remove failed task and failedTaskSize: ");
                    sb2.append(iDecrementAndGet);
                    C11W1.LJ(str2, "handleDownloadPause", StringBuilderCache.release(sb2));
                }
                if (c11xaPeekFirst.LJJIZ != 1) {
                    concurrentLinkedDeque.removeFirst();
                    LIZ.add(c11xaPeekFirst);
                    JSONObject jSONObjectLIZLLL = LIZLLL(c11xaPeekFirst);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("do call back package is:");
                    sb3.append(c11xaPeekFirst.LIZ.LJFF);
                    C11W1.LJ(str2, "handleDownloadPause", StringBuilderCache.release(sb3));
                    InterfaceC19552211Uv interfaceC19552211Uv = C11XO.LJIILIIL;
                    C11U1 c11u1 = C19530411Ml.LIZ;
                    JSONObject jSONObject = c11xaPeekFirst.LIZ.LJJJJJL;
                    c11u1.getClass();
                    interfaceC19552211Uv.handleDownloadTask(C11U1.LJI(jSONObject, 11), jSONObjectLIZLLL);
                } else {
                    C11W1.LJ(str2, "handleDownloadPause", "the first task in waiting list is manual paused");
                }
            } else {
                C11W1.LJ(str2, "handleDownloadPause", "Get model from waiting list error");
            }
            LJIIL();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.putOpt("added_waiting_task", c11xa.LIZ.LJFF);
                if (c11xaPeekFirst != null) {
                    if (c11xaPeekFirst.LJJIZ != 1) {
                        str = null;
                    } else {
                        str = c11xaPeekFirst.LIZ.LJFF;
                    }
                    jSONObject2.putOpt("added_downloading_task", str);
                } else {
                    jSONObject2.putOpt("added_downloading_task", 0);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.DownloadTaskQueueManagementManager", "handleDownloadPause", "java/lang/Exception", ProfileManager.VERSION);
                C1303280juV.LIZ.monitorException(true, true, e, "send task queue click pause event error");
            }
            String str3 = LJFF;
            C11W1.LJ(str3, "handleDownloadPause", "-----------handle click pause downloading list is: " + LIZIZ());
            C11W1.LJ(str3, "handleDownloadPause", "-----------handle click pause waiting list is: " + LIZJ());
            C11W1.LJ(str3, "handleDownloadPause", "-----------handle click pause manual paused task size is: " + LIZJ.get());
            C11W1.LJ(str3, "handleDownloadPause", "-----------handle click pause failed task size is: " + LIZLLL.get());
            LJIILIIL(102, c11xa, "bdal_download_task_after_replaced", jSONObject2);
            return;
        }
        C11W1.LJ(str2, "handleDownloadPause", "get removed task model from downloading list error");
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.putOpt("download_task_fail_code", 502);
            jSONObject3.putOpt("download_task_fail_info", "get removed task model from downloading list error");
            LJIILIIL(102, c11xa, "bdal_download_task_handle_failed", jSONObject3);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("-----------handle click pause downloading list is: ");
            sb4.append(LIZIZ());
            C11W1.LJ(str2, "handleDownloadPause", StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("-----------handle click pause waiting list is: ");
            sb5.append(LIZJ());
            C11W1.LJ(str2, "handleDownloadPause", StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("-----------handle click pause manual paused task size is: ");
            sb6.append(LIZJ.get());
            C11W1.LJ(str2, "handleDownloadPause", StringBuilderCache.release(sb6));
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("-----------handle click pause failed task size is: ");
            sb7.append(LIZLLL.get());
            C11W1.LJ(str2, "handleDownloadPause", StringBuilderCache.release(sb7));
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.do.add1.DownloadTaskQueueManagementManager", "handleDownloadPause", "java/lang/Exception", ProfileManager.VERSION);
            C1303280juV.LIZ.monitorException(true, true, e2, "send task queue click pause fail event error");
        }
    }

    public static void LJIIJJI(C11XA c11xa) throws JSONException {
        C11XA c11xaRemove;
        String str = LJFF;
        C11W1.LJ(str, "handleDownloadStart", "handleClickStart");
        int iOptInt = DownloadSetting.obtain(c11xa.LJFF).optInt("max_concurrency_thread_count", 0);
        if (iOptInt == 0) {
            iOptInt = AdBaseConstants.LIZ;
        }
        LJIILIIL(101, c11xa, "bdal_download_task_before_replace", null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current max concurrent size is: ");
        sb.append(iOptInt);
        C11W1.LJ(str, "handleDownloadStart", StringBuilderCache.release(sb));
        CopyOnWriteArrayList<C11XA> copyOnWriteArrayList = LIZ;
        if (copyOnWriteArrayList.size() >= iOptInt && iOptInt > 0) {
            c11xaRemove = copyOnWriteArrayList.remove(0);
            if (c11xaRemove != null) {
                JSONObject jSONObjectLIZLLL = LIZLLL(c11xaRemove);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("do call back package is :");
                sb2.append(c11xaRemove.LIZ.LJFF);
                C11W1.LJ(str, "handleDownloadStart", StringBuilderCache.release(sb2));
                InterfaceC19552211Uv interfaceC19552211Uv = C11XO.LJIILIIL;
                C11U1 c11u1 = C19530411Ml.LIZ;
                JSONObject jSONObject = c11xaRemove.LIZ.LJJJJJL;
                c11u1.getClass();
                interfaceC19552211Uv.handleDownloadTask(C11U1.LJI(jSONObject, 11), jSONObjectLIZLLL);
                LIZIZ.addFirst(c11xaRemove);
            } else {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("download_task_fail_code", 502);
                    jSONObject2.putOpt("download_task_fail_info", "get removed task model from downloading list error");
                    LJIILIIL(101, c11xa, "bdal_download_task_handle_failed", jSONObject2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("handle click pause downloading list is: ");
                    sb3.append(LIZIZ());
                    C11W1.LJ(str, "handleDownloadStart", StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("handle click pause waiting list is: ");
                    sb4.append(LIZJ());
                    C11W1.LJ(str, "handleDownloadStart", StringBuilderCache.release(sb4));
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("handle click pause manual paused task size is: ");
                    sb5.append(LIZJ.get());
                    C11W1.LJ(str, "handleDownloadStart", StringBuilderCache.release(sb5));
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("handle click pause failed task size is: ");
                    sb6.append(LIZLLL.get());
                    C11W1.LJ(str, "handleDownloadStart", StringBuilderCache.release(sb6));
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.DownloadTaskQueueManagementManager", "handleDownloadStart", "java/lang/Exception", ProfileManager.VERSION);
                    C1303280juV.LIZ.monitorException(true, true, e, "send task queue click pause fail event error");
                }
            }
        } else {
            c11xaRemove = null;
        }
        LIZ.add(c11xa);
        LJIIL();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.putOpt("added_downloading_task", c11xa.LIZ.LJFF);
            if (c11xaRemove == null) {
                jSONObject3.putOpt("added_waiting_task", null);
            } else {
                jSONObject3.putOpt("added_waiting_task", c11xaRemove.LIZ.LJFF);
            }
            String str2 = LJFF;
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("handle click start downloading list is: ");
            sb7.append(LIZIZ());
            C11W1.LJ(str2, "handleDownloadStart", StringBuilderCache.release(sb7));
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("handle click start waiting list is: ");
            sb8.append(LIZJ());
            C11W1.LJ(str2, "handleDownloadStart", StringBuilderCache.release(sb8));
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("handle click start manual paused task size is: ");
            sb9.append(LIZJ.get());
            C11W1.LJ(str2, "handleDownloadStart", StringBuilderCache.release(sb9));
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("handle click start failed task size is: ");
            sb10.append(LIZLLL.get());
            C11W1.LJ(str2, "handleDownloadStart", StringBuilderCache.release(sb10));
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.do.add1.DownloadTaskQueueManagementManager", "handleDownloadStart", "java/lang/Exception", ProfileManager.VERSION);
            C1303280juV.LIZ.monitorException(true, true, e2, "send task queue click start event error");
        }
        LJIILIIL(101, c11xa, "bdal_download_task_after_replaced", jSONObject3);
    }

    public static C11XA LJFF(long j, boolean z) {
        if (LIZ.size() > 0) {
            int i = 0;
            while (true) {
                CopyOnWriteArrayList<C11XA> copyOnWriteArrayList = LIZ;
                if (i < copyOnWriteArrayList.size()) {
                    if (copyOnWriteArrayList.get(i) != null && copyOnWriteArrayList.get(i).LIZ.LIZ == j) {
                        if (z) {
                            return copyOnWriteArrayList.remove(i);
                        }
                        return copyOnWriteArrayList.get(i);
                    }
                    i++;
                } else {
                    return null;
                }
            }
        } else {
            return null;
        }
    }

    public static void LJIILIIL(int i, C11XA c11xa, String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.DownloadTaskQueueManagementManager", "sendDownloadTaskQueueUserEvent", "java/lang/Exception", ProfileManager.VERSION);
                C1303280juV.LIZ.monitorException(true, true, e, "send user event error in DownloadTaskQueue and scene is " + i);
                return;
            }
        }
        jSONObject.putOpt("downloading_num", Integer.valueOf(LIZ.size()));
        jSONObject.putOpt("waiting_num", Integer.valueOf(LIZIZ.size()));
        jSONObject.putOpt("failed_num", Integer.valueOf(LIZLLL.get()));
        jSONObject.putOpt("manual_paused_num", Integer.valueOf(LIZJ.get()));
        jSONObject.putOpt("downloading_queue", LIZIZ());
        jSONObject.putOpt("waiting_queue", LIZJ());
        jSONObject.putOpt("download_task_replaced_scene", Integer.valueOf(i));
        jSONObject.putOpt("current_handle_task", c11xa.LIZ.LJFF);
        C19531211Mt.LIZ.getClass();
        AdEventHandler.LJIILLIIL(c11xa, str, jSONObject);
    }
}
