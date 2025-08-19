package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.plugin.trace.PluginStateRegistry;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1FkQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2319751FkQ {
    public static final C2319781FkT LJII;
    public static final C2319781FkT LJIIIIZZ;
    public static final C2319781FkT LJIIIZ;
    public final String LIZ;
    public C2319781FkT LIZIZ;
    public final ConcurrentHashMap<InterfaceC2318981FjB<AbstractC2319761FkR>, C2319781FkT> LIZJ;
    public final ConcurrentHashMap<Integer, ArrayList<Pair<Long, Long>>> LIZLLL;
    public final ConcurrentHashMap<Integer, Long> LJ;
    public final ConcurrentHashMap<Integer, Long> LJFF;
    public Integer LJI;

    static {
        PluginStateRegistry.Phase phase = PluginStateRegistry.Phase.PENDING;
        PluginStateRegistry.PhaseState phaseState = PluginStateRegistry.PhaseState.START;
        LJII = new C2319781FkT(phase, phaseState);
        C2319781FkT c2319781FkT = new C2319781FkT(PluginStateRegistry.Phase.DOWNLOAD, phaseState);
        LJIIIIZZ = c2319781FkT;
        LJIIIZ = c2319781FkT;
    }

    public C2319751FkQ(String plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        this.LIZ = plugin;
        this.LIZIZ = LJII;
        this.LIZJ = new ConcurrentHashMap<>();
        this.LIZLLL = new ConcurrentHashMap<>();
        this.LJ = new ConcurrentHashMap<>();
        this.LJFF = new ConcurrentHashMap<>();
    }

    public final JSONObject LIZ(Integer num) throws JSONException {
        ArrayList arrayList;
        String strJoinToString$default;
        ArrayList<Pair<Long, Long>> arrayList2 = this.LIZLLL.get(num);
        Comparable comparableMaxOrNull = null;
        if (arrayList2 != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator<Pair<Long, Long>> it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(it.next().getSecond().longValue()));
            }
        } else {
            arrayList = null;
        }
        JSONObject jSONObject = new JSONObject();
        if (arrayList != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        } else {
            strJoinToString$default = null;
        }
        jSONObject.put("call_back_durations", strJoinToString$default);
        if (arrayList != null) {
            comparableMaxOrNull = CollectionsKt___CollectionsKt.maxOrNull((Iterable<? extends Comparable>) arrayList);
        }
        jSONObject.put("max_download_duration", comparableMaxOrNull);
        jSONObject.put("start_download_duration", this.LJ.get(num));
        return jSONObject;
    }

    public final void LIZJ(int i) {
        long jLongValue;
        Long l;
        ArrayList<Pair<Long, Long>> arrayListPutIfAbsent;
        ConcurrentHashMap<Integer, ArrayList<Pair<Long, Long>>> concurrentHashMap = this.LIZLLL;
        Integer numValueOf = Integer.valueOf(i);
        ArrayList<Pair<Long, Long>> arrayList = concurrentHashMap.get(numValueOf);
        if (arrayList == null && (arrayListPutIfAbsent = concurrentHashMap.putIfAbsent(numValueOf, (arrayList = new ArrayList<>()))) != null) {
            arrayList = arrayListPutIfAbsent;
        }
        ArrayList<Pair<Long, Long>> arrayList2 = arrayList;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNull(arrayList2);
        Pair pair = (Pair) CollectionsKt___CollectionsKt.lastOrNull((List) arrayList2);
        if (pair != null && (l = (Long) pair.getFirst()) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = jCurrentTimeMillis;
        }
        arrayList2.add(TuplesKt.to(Long.valueOf(jCurrentTimeMillis), Long.valueOf(jCurrentTimeMillis - jLongValue)));
    }

    public final AbstractC2319761FkR LIZIZ(C2319781FkT c2319781FkT) {
        AbstractC2319761FkR c2319811FkW;
        Integer num;
        int i;
        int i2;
        final float f = -1.0f;
        if (c2319781FkT.LIZ(LJIIIIZZ) > 0) {
            String plugin = this.LIZ;
            Intrinsics.checkNotNullParameter(plugin, "plugin");
            AnonymousClass0874.LIZ.remove(plugin);
            int[] iArrRemove = AnonymousClass0874.LIZIZ.remove(plugin);
            if (iArrRemove != null && (i2 = iArrRemove[1] + (i = iArrRemove[0])) != 0) {
                f = i / i2;
            }
        }
        int i3 = C2319771FkS.LIZ[c2319781FkT.LIZIZ.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 == 3) {
                    final String typeName = c2319781FkT.LIZ.getTypeName();
                    c2319811FkW = new AbstractC2319761FkR(typeName, f) { // from class: X.1FkU

                        @SerializedName("consumption_ratio")
                        @Expose
                        public final float LJIIIZ;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(4, typeName);
                            Intrinsics.checkNotNullParameter(typeName, "phase");
                            this.LJIIIZ = f;
                        }
                    };
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                final String typeName2 = c2319781FkT.LIZ.getTypeName();
                c2319811FkW = new AbstractC2319761FkR(typeName2, f) { // from class: X.1FkV

                    @SerializedName("consumption_ratio")
                    @Expose
                    public final float LJIIIZ;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3, typeName2);
                        Intrinsics.checkNotNullParameter(typeName2, "phase");
                        this.LJIIIZ = f;
                    }
                };
            }
        } else {
            c2319811FkW = new C2319811FkW(c2319781FkT.LIZ.getTypeName());
        }
        Integer num2 = c2319781FkT.LIZJ;
        if (num2 != null) {
            int iIntValue = num2.intValue();
            c2319811FkW.LJFF(Integer.valueOf(iIntValue));
            c2319811FkW.LIZLLL(this.LJFF.get(Integer.valueOf(iIntValue)));
        }
        c2319811FkW.LIZJ(this.LJI);
        if (c2319781FkT.LIZ == PluginStateRegistry.Phase.DOWNLOAD && c2319781FkT.LIZIZ != PluginStateRegistry.PhaseState.START && (num = c2319781FkT.LIZJ) != null) {
            ArrayList<Pair<Long, Long>> arrayList = this.LIZLLL.get(num);
            if (arrayList != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator<Pair<Long, Long>> it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Long.valueOf(it.next().getSecond().longValue()));
                }
                c2319811FkW.LIZ(CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                c2319811FkW.LIZIZ((Long) CollectionsKt___CollectionsKt.maxOrNull((Iterable) arrayList2));
            }
            c2319811FkW.LJ(this.LJ.get(c2319781FkT.LIZJ));
        }
        return c2319811FkW;
    }

    public final C2319781FkT LJ(int i, Integer num) {
        C2319781FkT c2319781FkT = null;
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    if (i != 6) {
                        if (i != 100) {
                            if (i != 101) {
                                if (i != 10000 && i != 14113) {
                                    if (i != 30000) {
                                        if (i != 31000) {
                                            if (32000 <= i && i < 33000) {
                                                c2319781FkT = new C2319781FkT(PluginStateRegistry.Phase.LOAD, PluginStateRegistry.PhaseState.FAILED);
                                            }
                                            return c2319781FkT;
                                        }
                                        c2319781FkT = new C2319781FkT(PluginStateRegistry.Phase.LOAD, PluginStateRegistry.PhaseState.SUCCESS);
                                    } else {
                                        c2319781FkT = new C2319781FkT(PluginStateRegistry.Phase.LOAD, PluginStateRegistry.PhaseState.START);
                                    }
                                } else {
                                    c2319781FkT = new C2319781FkT(PluginStateRegistry.Phase.DOWNLOAD, PluginStateRegistry.PhaseState.START);
                                }
                            } else {
                                c2319781FkT = new C2319781FkT(PluginStateRegistry.Phase.FETCH, PluginStateRegistry.PhaseState.SUCCESS);
                            }
                        } else {
                            c2319781FkT = new C2319781FkT(PluginStateRegistry.Phase.FETCH, PluginStateRegistry.PhaseState.START);
                        }
                    } else {
                        c2319781FkT = new C2319781FkT(this.LIZIZ.LIZ, PluginStateRegistry.PhaseState.FAILED);
                    }
                } else {
                    c2319781FkT = new C2319781FkT(PluginStateRegistry.Phase.INSTALL, PluginStateRegistry.PhaseState.SUCCESS);
                }
            } else {
                c2319781FkT = new C2319781FkT(PluginStateRegistry.Phase.INSTALL, PluginStateRegistry.PhaseState.START);
            }
        } else {
            c2319781FkT = new C2319781FkT(PluginStateRegistry.Phase.DOWNLOAD, PluginStateRegistry.PhaseState.SUCCESS);
        }
        c2319781FkT.LIZJ = num;
        return c2319781FkT;
    }

    public final void LIZLLL(int i, int i2, Integer num, Long l, Long l2) {
        boolean z;
        boolean z2;
        boolean z3;
        try {
            if (!C01RJ.LIZIZ()) {
                return;
            }
            if (num != null) {
                this.LJI = num;
            }
            if (i != 2 && i != 3) {
                z = false;
                if (i == 11100 || i == 14113) {
                    if (l != null) {
                        this.LJ.put(Integer.valueOf(i2), l);
                    }
                    z = true;
                }
            } else {
                LIZJ(i2);
                if (l2 != null) {
                    this.LJFF.put(Integer.valueOf(i2), l2);
                }
                if (i == 2) {
                    AnonymousClass0874.LIZ(this.LIZ);
                }
                z = true;
            }
            C2319781FkT c2319781FkTLJ = LJ(i, Integer.valueOf(i2));
            if (c2319781FkTLJ != null) {
                this.LIZIZ = c2319781FkTLJ;
                Iterator<Map.Entry<InterfaceC2318981FjB<AbstractC2319761FkR>, C2319781FkT>> it = this.LIZJ.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<InterfaceC2318981FjB<AbstractC2319761FkR>, C2319781FkT> next = it.next();
                    if (this.LIZIZ.LIZ(next.getValue()) >= 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    InterfaceC2318981FjB<AbstractC2319761FkR> key = next.getKey();
                    AbstractC2319761FkR abstractC2319761FkRLIZIZ = LIZIZ(this.LIZIZ);
                    if (!z2 && Intrinsics.areEqual(this.LIZIZ, LJIIIZ)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    key.LIZIZ(abstractC2319761FkRLIZIZ, z3);
                    if (z2) {
                        it.remove();
                    }
                }
            }
            if (z) {
                Iterator<Map.Entry<InterfaceC2318981FjB<AbstractC2319761FkR>, C2319781FkT>> it2 = this.LIZJ.entrySet().iterator();
                while (it2.hasNext()) {
                    it2.next().getKey().LIZ(LIZ(this.LIZIZ.LIZJ));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.tra2.PluginStateRegistry$PluginLifeCycle", "onPluginStatusChanged", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
