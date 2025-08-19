package com.bytedance.android.ec.yata.store.frontier;

import X.C0E6A;
import X.C0E6B;
import X.C0E6M;
import X.C0E6Q;
import X.C0E6S;
import X.C0E6U;
import X.C0E6V;
import X.C363470E6s;
import X.C363640E7j;
import X.C363660E7l;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.error.YataErrorManager;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.common.perf.YataRefreshPerfMonitor;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.ec.yata.common.protocol.YataProtocol;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkData;
import com.bytedance.android.ec.yata.common.utils.YataThreadExtKt;
import com.bytedance.android.ec.yata.store.core.YataState;
import com.bytedance.android.ec.yata.store.core.YataStoreData;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS178S1100000_1;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class YataFrontierMessageDispatcher {
    public static final YataFrontierMessageDispatcher LIZLLL = new YataFrontierMessageDispatcher();
    public static final ConcurrentHashMap<String, WeakReference<IYaTaInstance>> LIZ = new ConcurrentHashMap<>();
    public static final C0E6U LIZIZ = new C0E6U();
    public static final Set<String> LIZJ = new LinkedHashSet();

    public static void LIZ(C0E6Q c0e6q) {
        String strLJ;
        C0E6U c0e6u = LIZIZ;
        synchronized (c0e6u.LIZIZ) {
            C0E6M c0e6mLJIIIZ = c0e6q.LIZIZ.LJIIIZ();
            if (c0e6mLJIIIZ != null && (strLJ = c0e6mLJIIIZ.LJ()) != null) {
                List<C0E6Q> arrayList = (List) ((LinkedHashMap) c0e6u.LIZ).get(strLJ);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    c0e6u.LIZ.put(strLJ, arrayList);
                }
                arrayList.add(c0e6q);
            }
        }
    }

    public final void LJII(IYaTaInstance iYaTaInstance) {
        ConcurrentHashMap<String, WeakReference<IYaTaInstance>> concurrentHashMap = LIZ;
        if (concurrentHashMap.containsKey(iYaTaInstance.LIZ)) {
            YaTaLog.INSTANCE.d("YataFrontierMessageDispatcher", new ALambdaS838S0100000_7(iYaTaInstance, 108));
        } else {
            YaTaLog.INSTANCE.d("YataFrontierMessageDispatcher", new ALambdaS838S0100000_7(iYaTaInstance, 109));
            concurrentHashMap.put(iYaTaInstance.LIZ, new WeakReference<>(iYaTaInstance));
        }
    }

    public final void LIZIZ(IYaTaInstance iYaTaInstance) {
        String strLJIILIIL;
        YaTaLog.INSTANCE.d("YataFrontierMessageDispatcher", new ALambdaS838S0100000_7(iYaTaInstance, 106));
        LIZ.remove(iYaTaInstance.LIZ);
        YataProtocol yataProtocolLIZIZ = iYaTaInstance.LJIJJ().LIZIZ();
        if (yataProtocolLIZIZ != null && (strLJIILIIL = yataProtocolLIZIZ.LJIILIIL()) != null) {
            LIZIZ.LIZ(strLJIILIIL);
            LIZJ.add(strLJIILIIL);
        }
        String str = iYaTaInstance.LJIILL.LJFF;
        C0E6U c0e6u = LIZIZ;
        synchronized (c0e6u.LIZIZ) {
            c0e6u.LIZ.remove(str);
        }
        LIZJ.add(str);
    }

    public static void LJFF(C0E6Q c0e6q) throws JSONException {
        String strLJ;
        String strLIZJ;
        Long lLIZLLL;
        C363470E6s c363470E6s;
        String str;
        String strLJIILIIL;
        String strLJIIIIZZ;
        Long lLIZ;
        YataState yataStateLJIJJ;
        YataProtocol yataProtocolLIZIZ;
        DownLinkData downLinkData = c0e6q.LIZIZ;
        C0E6M c0e6mLJIIIZ = downLinkData.LJIIIZ();
        if (c0e6mLJIIIZ != null) {
            strLJ = c0e6mLJIIIZ.LJ();
        } else {
            strLJ = null;
        }
        C0E6M c0e6mLJIIIZ2 = downLinkData.LJIIIZ();
        if (c0e6mLJIIIZ2 != null) {
            strLIZJ = c0e6mLJIIIZ2.LIZJ();
        } else {
            strLIZJ = null;
        }
        C0E6M c0e6mLJIIIZ3 = downLinkData.LJIIIZ();
        if (c0e6mLJIIIZ3 != null) {
            lLIZLLL = c0e6mLJIIIZ3.LIZLLL();
        } else {
            lLIZLLL = null;
        }
        YaTaLog.INSTANCE.d("YataFrontierMessageDispatcher", new ALambdaS178S1100000_1(strLJ, lLIZLLL, 2));
        if (strLJ != null && !StringsKt__StringsKt.isBlank(strLJ)) {
            if (LIZJ.contains(strLJ)) {
                YaTaLog.LIZJ("YataFrontierMessageDispatcher", AFLambdaS303S0000000_7.get$arr$(212));
                c363470E6s = new C363470E6s(FrontierMessageHandleType.DISCARD, null, "yata_already_destroyed", null);
            } else {
                Iterator<Map.Entry<String, WeakReference<IYaTaInstance>>> it = LIZ.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    IYaTaInstance iYaTaInstance = it.next().getValue().get();
                    if (iYaTaInstance != null && (yataStateLJIJJ = iYaTaInstance.LJIJJ()) != null && (yataProtocolLIZIZ = yataStateLJIJJ.LIZIZ()) != null) {
                        strLJIILIIL = yataProtocolLIZIZ.LJIILIIL();
                    } else {
                        strLJIILIIL = null;
                    }
                    if (Intrinsics.areEqual(strLJIILIIL, strLJ)) {
                        if (iYaTaInstance != null) {
                            if (iYaTaInstance.LJI) {
                                YaTaLog.INSTANCE.d("YataFrontierMessageDispatcher", AFLambdaS303S0000000_7.get$arr$(214));
                                c363470E6s = new C363470E6s(FrontierMessageHandleType.DISCARD, iYaTaInstance, "yata_is_destroying", null);
                            } else if (lLIZLLL == null) {
                                if (strLIZJ != null && !StringsKt__StringsKt.isBlank(strLIZJ)) {
                                    YaTaLog.INSTANCE.d("YataFrontierMessageDispatcher", AFLambdaS303S0000000_7.get$arr$(217));
                                    YataErrorManager yataErrorManagerLIZLLL = iYaTaInstance.LIZLLL();
                                    C363660E7l c363660E7lLJIIIIZZ = C363640E7j.LJIIIIZZ();
                                    c363660E7lLJIIIIZZ.LIZ("protocol_id_error");
                                    c363660E7lLJIIIIZZ.LJIIIIZZ("patch_log_id", c0e6q.LIZJ);
                                    c363660E7lLJIIIIZZ.LJIIIIZZ("originReceivedProtocolId", strLIZJ);
                                    c363660E7lLJIIIIZZ.LJIIIIZZ("patch_log_id", c0e6q.LIZJ);
                                    c363660E7lLJIIIIZZ.LJIIIZ = true;
                                    c363660E7lLJIIIIZZ.LJIIJ = "长链消息中的ProtocolId数据格式不正确 无法解析出数字进行大小比较";
                                    yataErrorManagerLIZLLL.LIZIZ(c363660E7lLJIIIIZZ);
                                    c363470E6s = new C363470E6s(FrontierMessageHandleType.DISCARD, iYaTaInstance, "received_pid_not_valid", null);
                                } else if (LJ(c0e6q.LIZIZ, iYaTaInstance)) {
                                    YaTaLog.INSTANCE.d("YataFrontierMessageDispatcher", AFLambdaS303S0000000_7.get$arr$(215));
                                    c363470E6s = new C363470E6s(FrontierMessageHandleType.DISCARD, iYaTaInstance, "timeout", Long.valueOf(System.currentTimeMillis() - iYaTaInstance.LJIILL.LIZJ));
                                } else {
                                    YaTaLog.INSTANCE.d("YataFrontierMessageDispatcher", AFLambdaS303S0000000_7.get$arr$(216));
                                    c363470E6s = new C363470E6s(FrontierMessageHandleType.CACHE_AND_CONSUME, iYaTaInstance, "received_pid_null_or_blank", Long.valueOf(System.currentTimeMillis() - iYaTaInstance.LJIILL.LIZJ));
                                }
                            } else {
                                YataProtocol yataProtocolLIZIZ2 = iYaTaInstance.LJIJJ().LIZIZ();
                                if (yataProtocolLIZIZ2 != null) {
                                    strLJIIIIZZ = yataProtocolLIZIZ2.LJIIIIZZ();
                                    String strLJIIIIZZ2 = yataProtocolLIZIZ2.LJIIIIZZ();
                                    if (strLJIIIIZZ2 != null && (lLIZ = C0E6S.LIZ(strLJIIIIZZ2)) != null) {
                                        if (lLIZLLL.longValue() > lLIZ.longValue()) {
                                            YaTaLog.INSTANCE.d("YataFrontierMessageDispatcher", new ALambdaS526S0200000_1(lLIZLLL, lLIZ, 3));
                                            c363470E6s = new C363470E6s(FrontierMessageHandleType.CACHE, iYaTaInstance, "received_pid>page_pid", null);
                                        } else if (Intrinsics.areEqual(lLIZLLL, lLIZ)) {
                                            long j = iYaTaInstance.LJIILL.LIZIZ.get();
                                            if (lLIZLLL.longValue() < j) {
                                                YaTaLog.INSTANCE.d("YataFrontierMessageDispatcher", AFLambdaS303S0000000_7.get$arr$(206));
                                                c363470E6s = new C363470E6s(FrontierMessageHandleType.CACHE, iYaTaInstance, "received_pid<local_pid", null);
                                            } else if (lLIZLLL.longValue() == j) {
                                                if (LJ(c0e6q.LIZIZ, iYaTaInstance)) {
                                                    YaTaLog.INSTANCE.d("YataFrontierMessageDispatcher", AFLambdaS303S0000000_7.get$arr$(207));
                                                    c363470E6s = new C363470E6s(FrontierMessageHandleType.DISCARD, iYaTaInstance, "timeout", Long.valueOf(System.currentTimeMillis() - iYaTaInstance.LJIILL.LIZJ));
                                                } else {
                                                    YaTaLog.INSTANCE.d("YataFrontierMessageDispatcher", AFLambdaS303S0000000_7.get$arr$(208));
                                                    c363470E6s = new C363470E6s(FrontierMessageHandleType.CACHE_AND_CONSUME, iYaTaInstance, "received_pid=local_pid", Long.valueOf(System.currentTimeMillis() - iYaTaInstance.LJIILL.LIZJ));
                                                }
                                            } else {
                                                YaTaLog.INSTANCE.d("YataFrontierMessageDispatcher", AFLambdaS303S0000000_7.get$arr$(209));
                                                c363470E6s = new C363470E6s(FrontierMessageHandleType.DISCARD, iYaTaInstance, "received_pid>local_pid", null);
                                            }
                                        } else if (lLIZLLL.longValue() < lLIZ.longValue()) {
                                            YaTaLog yaTaLog = YaTaLog.INSTANCE;
                                            AFLambdaS303S0000000_7 aFLambdaS303S0000000_7 = AFLambdaS303S0000000_7.get$arr$(210);
                                            yaTaLog.getClass();
                                            YaTaLog.LIZJ("YataFrontierMessageDispatcher", aFLambdaS303S0000000_7);
                                            c363470E6s = new C363470E6s(FrontierMessageHandleType.DISCARD, iYaTaInstance, "received_pid<page_pid", null);
                                        } else {
                                            c363470E6s = new C363470E6s(FrontierMessageHandleType.DISCARD, iYaTaInstance, "unknown", null);
                                        }
                                    }
                                } else {
                                    strLJIIIIZZ = null;
                                }
                                YaTaLog.INSTANCE.d("YataFrontierMessageDispatcher", AFLambdaS303S0000000_7.get$arr$(218));
                                YataErrorManager yataErrorManagerLIZLLL2 = iYaTaInstance.LIZLLL();
                                C363660E7l c363660E7lLJIIIIZZ2 = C363640E7j.LJIIIIZZ();
                                c363660E7lLJIIIIZZ2.LIZ("page_protocol_id_convert_int_error");
                                c363660E7lLJIIIIZZ2.LJIIIIZZ("originEndPointProtocolId", strLJIIIIZZ);
                                c363660E7lLJIIIIZZ2.LJIIIIZZ("patch_log_id", c0e6q.LIZJ);
                                c363660E7lLJIIIIZZ2.LJIIIZ = true;
                                c363660E7lLJIIIIZZ2.LJIIJ = "页面协议中ProtocolId无法转为Int进行大小比较";
                                yataErrorManagerLIZLLL2.LIZIZ(c363660E7lLJIIIIZZ2);
                                c363470E6s = new C363470E6s(FrontierMessageHandleType.DISCARD, iYaTaInstance, "page_pid_not_valid", null);
                            }
                        }
                    }
                }
                YaTaLog.INSTANCE.d("YataFrontierMessageDispatcher", AFLambdaS303S0000000_7.get$arr$(213));
                c363470E6s = new C363470E6s(FrontierMessageHandleType.CACHE, null, "no_yata_matched", null);
            }
        } else {
            YaTaLog.LIZJ("YataFrontierMessageDispatcher", AFLambdaS303S0000000_7.get$arr$(211));
            c363470E6s = new C363470E6s(FrontierMessageHandleType.DISCARD, null, "received_yata_session_invalid", null);
        }
        FrontierMessageHandleType frontierMessageHandleType = c363470E6s.LIZ;
        c0e6q.LIZ = frontierMessageHandleType;
        int i = C0E6V.LIZ[frontierMessageHandleType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                LIZ(c0e6q);
                if (c363470E6s.LIZIZ == null) {
                    YaTaLog.INSTANCE.getClass();
                    YaTaLog.LIZIZ("YataFrontierMessageDispatcher", "类型是缓存且立即消费时Yata实例不可以为null");
                }
                IYaTaInstance iYaTaInstance2 = c363470E6s.LIZIZ;
                if (iYaTaInstance2 != null) {
                    iYaTaInstance2.LIZJ(new YataStoreData(iYaTaInstance2, null, C0E6B.LIZIZ, YataStoreData.StoreType.MERGE, null, null, new YataRefreshPerfMonitor(System.currentTimeMillis(), "biz_patch"), new C0E6A(null, null, "biz_patch", "patch"), null, null, 816));
                }
            }
        } else {
            LIZ(c0e6q);
        }
        int i2 = C0E6V.LIZIZ[c363470E6s.LIZ.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    str = "message_error";
                } else {
                    str = "message_consume_immediately";
                }
            } else {
                str = "message_discard";
            }
        } else {
            str = "message_cache";
        }
        LJI(str, c363470E6s.LIZJ, new ALambdaS480S0200000_7(c0e6q, c363470E6s, 11));
    }

    public static boolean LJ(DownLinkData downLinkData, IYaTaInstance iYaTaInstance) {
        Long lLJFF = downLinkData.LJFF();
        if (lLJFF == null) {
            return false;
        }
        long jLongValue = lLJFF.longValue();
        if (jLongValue <= 0 || System.currentTimeMillis() - iYaTaInstance.LJIILL.LIZJ <= jLongValue) {
            return false;
        }
        return true;
    }

    public static void LJI(String str, String str2, Function1 function1) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        jSONObject.put("EVENT_PAGE_TECHNOLOGY", "YATA_Android");
        jSONObject.put("yata_version", "1.21.0");
        jSONObject.put("type", str);
        jSONObject.put("detail", str2);
        function1.invoke(jSONObject);
        YataThreadExtKt.LIZIZ(new ALambdaS838S0100000_7(jSONObject, 107));
    }

    public final List<C0E6Q> LIZJ(Strategy strategy, String str, String str2) throws JSONException {
        List<C0E6Q> listLIZLLL = LIZLLL(str, str2, true);
        for (C0E6Q c0e6q : listLIZLLL) {
            if (c0e6q.LIZ == FrontierMessageHandleType.CACHE) {
                YataFrontierMessageDispatcher yataFrontierMessageDispatcher = LIZLLL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("check_when_");
                sb.append(strategy.getMode());
                String strRelease = StringBuilderCache.release(sb);
                ALambdaS891S0100000_7 aLambdaS891S0100000_7 = new ALambdaS891S0100000_7(c0e6q, 46);
                yataFrontierMessageDispatcher.getClass();
                LJI("message_consume_when_check", strRelease, aLambdaS891S0100000_7);
            }
        }
        return listLIZLLL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    public static List LIZLLL(String str, String str2, boolean z) {
        boolean z2;
        ?? EmptyList;
        String strLIZJ;
        boolean z3;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            YaTaLog.INSTANCE.d("YataFrontierMessageDispatcher", AFLambdaS303S0000000_7.get$arr$(204));
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (str2 == null) {
            YaTaLog.INSTANCE.d("YataFrontierMessageDispatcher", AFLambdaS303S0000000_7.get$arr$(205));
            return CollectionsKt__CollectionsKt.emptyList();
        }
        C0E6U c0e6u = LIZIZ;
        synchronized (c0e6u.LIZIZ) {
            List list = (List) ((LinkedHashMap) c0e6u.LIZ).get(str);
            if (list != null) {
                EmptyList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    C0E6Q c0e6q = (C0E6Q) it.next();
                    C0E6M c0e6mLJIIIZ = c0e6q.LIZIZ.LJIIIZ();
                    if (c0e6mLJIIIZ != null) {
                        strLIZJ = c0e6mLJIIIZ.LIZJ();
                    } else {
                        strLIZJ = null;
                    }
                    if (strLIZJ != null && !StringsKt__StringsKt.isBlank(strLIZJ)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z3 || Intrinsics.areEqual(str2, strLIZJ)) {
                        if (z) {
                            it.remove();
                        }
                        EmptyList.add(c0e6q);
                    }
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
        }
        YaTaLog.INSTANCE.d("YataFrontierMessageDispatcher", new ALambdaS832S0100000_1((List) EmptyList, 3));
        return EmptyList;
    }
}
