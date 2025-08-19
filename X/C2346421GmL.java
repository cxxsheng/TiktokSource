package X;

import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.livesdk.livecommerce.actionrecord.event.EventType;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.AbstractCollection;
import java.util.AbstractSequentialList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GmL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2346421GmL {
    public final C1878970yt2 LIZ = new C1878970yt2();
    public volatile Map<String, LinkedList<C2346561GmZ>> LIZIZ = new ConcurrentHashMap();
    public volatile Map<String, String> LIZJ = new ConcurrentHashMap();

    public final void LIZ(C2346561GmZ c2346561GmZ) {
        LinkedList linkedList;
        String string = c2346561GmZ.LIZ.toString();
        String str = (String) ((ConcurrentHashMap) this.LIZJ).get(string);
        ((ConcurrentHashMap) this.LIZJ).remove(string);
        if (str != null && str.length() != 0 && (linkedList = (LinkedList) ((ConcurrentHashMap) this.LIZIZ).get(str)) != null) {
            linkedList.clear();
        }
    }

    public final String LIZJ(C2346561GmZ c2346561GmZ) {
        boolean z;
        String str = (String) ((ConcurrentHashMap) this.LIZJ).get(c2346561GmZ.LIZ.toString());
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ActionRecordServiceImpl");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ActionUUID is Empty, Node is: ");
            sb.append(c2346561GmZ);
            ILogger.DefaultImpls.w$default(eCLoggerTag, StringBuilderCache.release(sb), null, 2, null);
            return null;
        }
        AbstractCollection abstractCollection = (AbstractCollection) ((ConcurrentHashMap) this.LIZIZ).get(str);
        if (abstractCollection != null && !abstractCollection.isEmpty()) {
            return str;
        }
        ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("ActionRecordServiceImpl");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("LinkedList is Empty, Node is: ");
        sb2.append(c2346561GmZ);
        ILogger.DefaultImpls.w$default(eCLoggerTag2, StringBuilderCache.release(sb2), null, 2, null);
        return null;
    }

    public final void LIZLLL(C2346561GmZ node) {
        Intrinsics.checkNotNullParameter(node, "node");
        if (!EComABUtils.isArsEnable()) {
            return;
        }
        if (node instanceof C2346541GmX) {
            final C2346541GmX c2346541GmX = (C2346541GmX) node;
            try {
                C1F86.LIZ().submit(new Runnable() { // from class: X.1GmR
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2346421GmL c2346421GmL = this.a;
                        C2346541GmX c2346541GmX2 = c2346541GmX;
                        c2346421GmL.getClass();
                        c2346421GmL.LIZ.LIZ(C2346441GmN.LIZ(c2346541GmX2, EventType.RATE_SINGLE, "ec_live_quality_monitor_single_event", c2346541GmX2.LIZJ));
                    }
                });
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.act5.se.act12", "sensinnod", "java/lang/Exception", ProfileManager.VERSION);
                ECLogService.INSTANCE.tag("ActionRecordServiceImpl").e("sendSingleNode:", e);
                return;
            }
        }
        if (node instanceof C2346571Gma) {
            final C2346571Gma c2346571Gma = (C2346571Gma) node;
            final String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            try {
                C1F86.LIZ().submit(new Runnable() { // from class: X.1GmP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZ(c2346571Gma);
                        C2346421GmL c2346421GmL = this.a;
                        C2346571Gma c2346571Gma2 = c2346571Gma;
                        String str = string;
                        ((ConcurrentHashMap) c2346421GmL.LIZJ).put(c2346571Gma2.LIZ.toString(), str);
                        Intrinsics.checkNotNullParameter(str, "<set-?>");
                        c2346571Gma2.LIZIZ = str;
                        System.currentTimeMillis();
                        LinkedList linkedList = new LinkedList();
                        linkedList.add(c2346571Gma2);
                        ((ConcurrentHashMap) c2346421GmL.LIZIZ).put(str, linkedList);
                        this.a.LIZIZ(c2346571Gma, EventType.RATE_START, "ec_live_quality_monitor_start", string);
                    }
                });
                return;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.liv.act5.se.act12", "sto1dis2stnod", "java/lang/Exception", ProfileManager.VERSION);
                ECLogService.INSTANCE.tag("ActionRecordServiceImpl").e("storeDispatchStartNode:", e2);
                return;
            }
        }
        if (node instanceof C2346531GmW) {
            final C2346531GmW c2346531GmW = (C2346531GmW) node;
            try {
                C1F86.LIZ().submit(new Runnable() { // from class: X.1GmQ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String strLIZJ = this.a.LIZJ(c2346531GmW);
                        if (strLIZJ == null) {
                            return;
                        }
                        C2346531GmW c2346531GmW2 = c2346531GmW;
                        c2346531GmW2.getClass();
                        c2346531GmW2.LIZIZ = strLIZJ;
                        C2346531GmW c2346531GmW3 = c2346531GmW;
                        System.currentTimeMillis();
                        c2346531GmW3.getClass();
                        LinkedList linkedList = (LinkedList) ((ConcurrentHashMap) this.a.LIZIZ).get(strLIZJ);
                        if (linkedList != null) {
                            linkedList.add(c2346531GmW);
                        }
                    }
                });
                return;
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.li.liv.act5.se.act12", "ainod", "java/lang/Exception", ProfileManager.VERSION);
                ECLogService.INSTANCE.tag("ActionRecordServiceImpl").e("addInfoNode: ", e3);
                return;
            }
        }
        if (node instanceof C2346521GmV) {
            final C2346521GmV c2346521GmV = (C2346521GmV) node;
            try {
                C1F86.LIZ().submit(new Runnable() { // from class: X.1GmS
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2346421GmL c2346421GmL = this.a;
                        C2346521GmV c2346521GmV2 = c2346521GmV;
                        EventType eventType = EventType.RATE_FAILURE;
                        String strLIZJ = c2346421GmL.LIZJ(c2346521GmV2);
                        if (strLIZJ != null) {
                            c2346521GmV2.LIZIZ = strLIZJ;
                            System.currentTimeMillis();
                            c2346421GmL.LIZIZ(c2346521GmV2, eventType, "ec_live_quality_monitor_failure", strLIZJ);
                            c2346421GmL.LIZ(c2346521GmV2);
                        }
                    }
                });
                return;
            } catch (Exception e4) {
                CatcherTrace.reportThrowable(e4, "c.b.a.li.liv.act5.se.act12", "sto1dis2fai1nod", "java/lang/Exception", ProfileManager.VERSION);
                ECLogService.INSTANCE.tag("ActionRecordServiceImpl").e("storeDispatchFailureNode: ", e4);
                return;
            }
        }
        if (node instanceof C2346581Gmb) {
            final C2346581Gmb c2346581Gmb = (C2346581Gmb) node;
            try {
                C1F86.LIZ().submit(new Runnable() { // from class: X.1GmT
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2346421GmL c2346421GmL = this.a;
                        C2346581Gmb c2346581Gmb2 = c2346581Gmb;
                        EventType eventType = EventType.RATE_SUCCESS;
                        String strLIZJ = c2346421GmL.LIZJ(c2346581Gmb2);
                        if (strLIZJ != null) {
                            c2346581Gmb2.LIZIZ = strLIZJ;
                            System.currentTimeMillis();
                            c2346421GmL.LIZIZ(c2346581Gmb2, eventType, "ec_live_quality_monitor_success", strLIZJ);
                            c2346421GmL.LIZ(c2346581Gmb2);
                        }
                    }
                });
                return;
            } catch (Exception e5) {
                CatcherTrace.reportThrowable(e5, "c.b.a.li.liv.act5.se.act12", "sto1dis2sunod", "java/lang/Exception", ProfileManager.VERSION);
                ECLogService.INSTANCE.tag("ActionRecordServiceImpl").e("storeDispatchSuccessNode: ", e5);
                return;
            }
        }
        ECLogService.INSTANCE.tag("ActionRecordServiceImpl").i("code is not correct");
    }

    public final void LIZIZ(C2346561GmZ c2346561GmZ, EventType eventType, String str, String str2) {
        C2346531GmW c2346531GmW;
        Map<String, String> map;
        AbstractSequentialList abstractSequentialList = (AbstractSequentialList) ((ConcurrentHashMap) this.LIZIZ).get(str2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (abstractSequentialList != null) {
            Iterator it = abstractSequentialList.iterator();
            while (it.hasNext()) {
                C2346561GmZ c2346561GmZ2 = (C2346561GmZ) it.next();
                if ((c2346561GmZ2 instanceof C2346531GmW) && (c2346531GmW = (C2346531GmW) c2346561GmZ2) != null && (map = c2346531GmW.LIZJ) != null) {
                    linkedHashMap.putAll(map);
                }
            }
        }
        this.LIZ.LIZ(C2346441GmN.LIZ(c2346561GmZ, eventType, str, linkedHashMap));
    }
}
