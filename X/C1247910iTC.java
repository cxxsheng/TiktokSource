package X;

import android.os.Message;
import com.bytedance.helios.api.config.ApiStatistics;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0iTC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1247910iTC implements InterfaceC1248070iTS {
    public static final InterfaceC1247890iTA LIZIZ;
    public static List<ApiStatistics> LIZJ;
    public static final C1247910iTC LIZLLL = new C1247910iTC();
    public static final ArrayList<ConcurrentHashMap<String, AtomicLong>> LIZ = new ArrayList<>();

    static {
        InterfaceC1247890iTA interfaceC1247890iTALIZ;
        HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
        InterfaceC1248140iTZ interfaceC1248140iTZ = heliosEnvImpl.LJIJJ;
        if (interfaceC1248140iTZ != null) {
            interfaceC1247890iTALIZ = interfaceC1248140iTZ.LIZ("helios_api_statistics_repo");
        } else {
            interfaceC1247890iTALIZ = null;
        }
        LIZIZ = interfaceC1247890iTALIZ;
        LIZJ = CollectionsKt__CollectionsKt.emptyList();
    }

    public static String LIZ(Object... objArr) throws IOException {
        HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
        if (heliosEnvImpl.LJIIL.LJIJJLI()) {
            StringBuilder sb = new StringBuilder();
            ArraysKt.joinTo$default(objArr, sb, "##", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 124, (Object) null);
            String string = sb.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "key.joinTo(StringBuilder…r = SEPARATOR).toString()");
            return string;
        }
        String strRelease = "";
        for (Object obj : objArr) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(obj);
            String strRelease2 = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease2);
            sb3.append("##");
            strRelease = StringBuilderCache.release(sb3);
        }
        return StringsKt__StringsKt.removeSuffix(strRelease, (CharSequence) "##");
    }

    @Override // X.InterfaceC1248070iTS
    public final void onNewSettings(C1248410iU0 c1248410iU0) {
        Map<String, ?> all;
        InterfaceC1247890iTA interfaceC1247890iTA = LIZIZ;
        if (interfaceC1247890iTA != null && (all = interfaceC1247890iTA.getAll()) != null) {
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) entry.getKey(), new String[]{"##"}, false, 4, 2, (Object) null);
                if (listSplit$default.size() >= 4) {
                    String str = (String) listSplit$default.get(0);
                    String str2 = (String) listSplit$default.get(3);
                    boolean z = Boolean.parseBoolean((String) listSplit$default.get(2));
                    Object value = entry.getValue();
                    if (value != null) {
                        C1247720iSt c1247720iStLIZIZ = C1247720iSt.LIZIZ(((Long) value).longValue(), str, str2, z);
                        Intrinsics.checkExpressionValueIsNotNull(c1247720iStLIZIZ, "ApmEvent.createForApiSta…n(), entry.value as Long)");
                        C1247580iSf.LIZIZ(c1247720iStLIZIZ);
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Long");
                    }
                }
            }
        }
        InterfaceC1247890iTA interfaceC1247890iTA2 = LIZIZ;
        if (interfaceC1247890iTA2 != null) {
            interfaceC1247890iTA2.clear();
        }
        int size = LIZ.size();
        for (int i = 0; i < size; i++) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stop timer: group=");
            sb.append(i);
            C1247770iSy.LIZIZ("Helios-Frequency-Manager", StringBuilderCache.release(sb));
            QmiHandler.removeMessages2(HandlerThreadC1247410iSO.LJ(), i, "statistics");
        }
        LIZ.clear();
        List<ApiStatistics> listLJI = c1248410iU0.LJI();
        LIZJ = listLJI;
        int size2 = listLJI.size();
        for (int i2 = 0; i2 < size2; i2++) {
            LIZ.add(new ConcurrentHashMap<>());
        }
    }

    public static void LIZLLL(String str, Map map) {
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            long jLongValue = ((Number) entry.getValue()).longValue();
            if (jLongValue > 0) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) entry.getKey(), new String[]{"##"}, false, 2, 2, (Object) null);
                if (listSplit$default.size() >= 2) {
                    C1247720iSt c1247720iStLIZIZ = C1247720iSt.LIZIZ(jLongValue, str, (String) listSplit$default.get(1), Boolean.parseBoolean((String) listSplit$default.get(0)));
                    Intrinsics.checkExpressionValueIsNotNull(c1247720iStLIZIZ, "ApmEvent.createForApiSta…ys[0].toBoolean(), count)");
                    C1247580iSf.LIZIZ(c1247720iStLIZIZ);
                }
            }
        }
    }

    public static void LIZJ(final int i, final String str) throws IOException {
        if (i >= 0 && !LIZJ.isEmpty() && i <= LIZJ.size()) {
            final ApiStatistics apiStatistics = LIZJ.get(i);
            if (!QmiHandler.hasMessages2(HandlerThreadC1247410iSO.LJ(), i, "statistics")) {
                Message messageObtain = Message.obtain(HandlerThreadC1247410iSO.LJ(), new Runnable() { // from class: X.0iTD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws IOException {
                        InterfaceC1247890iTA interfaceC1247890iTA;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("time out: group=");
                        sb.append(i);
                        C1247770iSy.LIZIZ("Helios-Frequency-Manager", StringBuilderCache.release(sb));
                        ArrayList<ConcurrentHashMap<String, AtomicLong>> arrayList = C1247910iTC.LIZ;
                        if (C1247910iTC.LIZJ.get(i).LIZIZ() && (interfaceC1247890iTA = C1247910iTC.LIZIZ) != null) {
                            String strLIZ = C1247910iTC.LIZ(C1247910iTC.LIZJ.get(i).LJFF(), Integer.valueOf(i));
                            Map<String, ?> all = interfaceC1247890iTA.getAll();
                            if (all != null) {
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                for (Map.Entry<String, ?> entry : all.entrySet()) {
                                    if (StringsKt__StringsJVMKt.startsWith$default(entry.getKey(), strLIZ, false, 2, null)) {
                                        linkedHashMap.put(entry.getKey(), entry.getValue());
                                    }
                                }
                                Set setKeySet = linkedHashMap.keySet();
                                ArrayList<ConcurrentHashMap<String, AtomicLong>> arrayList2 = C1247910iTC.LIZ;
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
                                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                                    String str2 = (String) entry2.getKey();
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(strLIZ);
                                    sb2.append("##");
                                    linkedHashMap2.put(StringsKt__StringsKt.removePrefix(str2, (CharSequence) StringBuilderCache.release(sb2)), entry2.getValue());
                                }
                                C1247910iTC.LIZLLL(C1247910iTC.LIZJ.get(i).LJFF(), linkedHashMap2);
                                Iterator it = setKeySet.iterator();
                                while (it.hasNext()) {
                                    C1247910iTC.LIZIZ.remove((String) it.next());
                                }
                                return;
                            }
                            return;
                        }
                        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) CollectionsKt___CollectionsKt.getOrNull(C1247910iTC.LIZ, i);
                        if (concurrentHashMap != null) {
                            LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(concurrentHashMap.size()));
                            for (Map.Entry entry3 : concurrentHashMap.entrySet()) {
                                linkedHashMap3.put(entry3.getKey(), Long.valueOf(((AtomicLong) entry3.getValue()).get()));
                            }
                            C1247910iTC.LIZLLL(C1247910iTC.LIZJ.get(i).LJFF(), linkedHashMap3);
                            concurrentHashMap.clear();
                        }
                    }
                });
                messageObtain.what = i;
                messageObtain.obj = "statistics";
                HandlerThreadC1247410iSO.LJ().sendMessageDelayed(messageObtain, apiStatistics.LJ());
            }
            if (apiStatistics.LIZIZ() && LIZIZ != null) {
                HandlerThreadC1247410iSO.LJ().post(new Runnable() { // from class: X.0iTB
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws IOException {
                        ArrayList<ConcurrentHashMap<String, AtomicLong>> arrayList = C1247910iTC.LIZ;
                        C1247950iTG c1247950iTG = C1247950iTG.LJIILIIL;
                        Intrinsics.checkExpressionValueIsNotNull(c1247950iTG, "LifecycleMonitor.get()");
                        String strLIZ = C1247910iTC.LIZ(apiStatistics.LJFF(), Integer.valueOf(i), Boolean.valueOf(c1247950iTG.LJFF()), str);
                        InterfaceC1247890iTA interfaceC1247890iTA = C1247910iTC.LIZIZ;
                        long j = interfaceC1247890iTA.getLong(strLIZ) + 1;
                        interfaceC1247890iTA.putLong(strLIZ, j);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("store local ");
                        sb.append(strLIZ);
                        sb.append(" = ");
                        sb.append(j);
                        C1247770iSy.LIZIZ("Helios-Frequency-Manager", StringBuilderCache.release(sb));
                    }
                });
                return;
            }
            C1247950iTG c1247950iTG = C1247950iTG.LJIILIIL;
            Intrinsics.checkExpressionValueIsNotNull(c1247950iTG, "LifecycleMonitor.get()");
            String strLIZ = LIZ(Boolean.valueOf(c1247950iTG.LJFF()), str);
            ArrayList<ConcurrentHashMap<String, AtomicLong>> arrayList = LIZ;
            AtomicLong atomicLong = arrayList.get(i).get(strLIZ);
            if (atomicLong == null) {
                atomicLong = new AtomicLong(0L);
            }
            atomicLong.incrementAndGet();
            ConcurrentHashMap<String, AtomicLong> concurrentHashMap = arrayList.get(i);
            Intrinsics.checkExpressionValueIsNotNull(concurrentHashMap, "statisticsList[configIndex]");
            concurrentHashMap.put(strLIZ, atomicLong);
        }
    }
}
