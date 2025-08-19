package X;

import Y.AComparatorS72S0000000_19;
import com.bytedance.android.livesdk.dynamicstrategy.api.utils.DynamicStrategyMonitor;
import com.bytedance.android.livesdk.dynamicstrategy.impl.executor.executor.ASTRunner;
import com.bytedance.android.livesdk.dynamicstrategy.impl.nfa.EventCepNfa;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0s9N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1620020s9N {
    public static final Map<Object, InterfaceC1620450sA4> LIZ = new LinkedHashMap();
    public static final C1620160s9b LIZIZ = new C1620160s9b();
    public static final C1620240s9j LIZJ = C1620240s9j.LIZ;
    public static final Map<Class<? extends InterfaceC1620450sA4>, InterfaceC1484450oci<? extends InterfaceC1620450sA4>> LIZLLL = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(C1620130s9Y.class, new InterfaceC1484450oci<C1620130s9Y>() { // from class: X.0s9Q
        public final InterfaceC498100JYn LIZ;

        {
            C1619900s9B expressionExecutor = C1619900s9B.LIZ;
            Intrinsics.checkNotNullParameter(expressionExecutor, "expressionExecutor");
            this.LIZ = expressionExecutor;
        }

        @Override // X.InterfaceC1484450oci
        public final C1594080rTX LIZ(InterfaceC1620450sA4 interfaceC1620450sA4, Map stateMap) {
            C1620130s9Y strategy = (C1620130s9Y) interfaceC1620450sA4;
            Intrinsics.checkNotNullParameter(strategy, "strategy");
            Intrinsics.checkNotNullParameter(stateMap, "stateMap");
            CollectionsKt___CollectionsKt.sortedWith(strategy.LJIIIZ(), new AComparatorS72S0000000_19(1));
            for (C0VTZ c0vtz : strategy.LJIIIZ()) {
                if (Intrinsics.areEqual(this.LIZ.LIZ(c0vtz.LIZIZ(), stateMap), Boolean.TRUE)) {
                    final int iLIZ = c0vtz.LIZ();
                    final boolean z = false;
                    return new C1594080rTX(iLIZ, z) { // from class: X.0s9a
                        {
                            super(Integer.valueOf(iLIZ), z);
                        }
                    };
                }
            }
            final int iLJI = strategy.LJI();
            final boolean z2 = true;
            return new C1594080rTX(iLJI, z2) { // from class: X.0s9a
                {
                    super(Integer.valueOf(iLJI), z2);
                }
            };
        }
    }), TuplesKt.to(C1620090s9U.class, new InterfaceC1484450oci<C1620090s9U>() { // from class: X.0s9P
        public final InterfaceC498100JYn LIZ;

        {
            C1619900s9B expressionExecutor = C1619900s9B.LIZ;
            Intrinsics.checkNotNullParameter(expressionExecutor, "expressionExecutor");
            this.LIZ = expressionExecutor;
        }

        @Override // X.InterfaceC1484450oci
        public final C1594080rTX LIZ(InterfaceC1620450sA4 interfaceC1620450sA4, Map stateMap) {
            Object next;
            Integer numValueOf;
            C1620090s9U strategy = (C1620090s9U) interfaceC1620450sA4;
            Intrinsics.checkNotNullParameter(strategy, "strategy");
            Intrinsics.checkNotNullParameter(stateMap, "stateMap");
            ArrayList arrayList = new ArrayList();
            float fLIZJ = 0.0f;
            float fLIZIZ = 0.0f;
            for (C1620110s9W c1620110s9W : strategy.LJIIIZ()) {
                if (Intrinsics.areEqual(this.LIZ.LIZ(c1620110s9W.LIZ(), stateMap), Boolean.TRUE)) {
                    fLIZIZ += c1620110s9W.LIZIZ() * c1620110s9W.LIZJ();
                    fLIZJ += c1620110s9W.LIZJ();
                    arrayList.add(c1620110s9W);
                }
            }
            if (!arrayList.isEmpty() && fLIZJ > 0.0f) {
                float f = fLIZIZ / fLIZJ;
                Iterator<T> it = strategy.LJIIJ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (f >= ((C1620180s9d) next).LIZIZ()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C1620180s9d c1620180s9d = (C1620180s9d) next;
                if (c1620180s9d != null && (numValueOf = Integer.valueOf(c1620180s9d.LIZ())) != null) {
                    return new C1592460rQv(false, arrayList, stateMap, numValueOf.intValue());
                }
                return new C1592460rQv(true, null, stateMap, strategy.LJI());
            }
            return new C1592460rQv(true, null, stateMap, strategy.LJI());
        }
    }), TuplesKt.to(C1620100s9V.class, new InterfaceC1484450oci<C1620100s9V>() { // from class: X.0s9R
        public final InterfaceC498100JYn LIZ;

        {
            C1619900s9B expressionExecutor = C1619900s9B.LIZ;
            Intrinsics.checkNotNullParameter(expressionExecutor, "expressionExecutor");
            this.LIZ = expressionExecutor;
        }

        public static double LIZIZ(double d, C1620070s9S c1620070s9S) {
            return Math.pow(c1620070s9S.LJII() + (d * c1620070s9S.LJ()), c1620070s9S.LIZ());
        }

        public static double LIZJ(String str, Map map) {
            Number number;
            Object obj = map.get(str);
            if ((obj instanceof Number) && (number = (Number) obj) != null) {
                return number.doubleValue();
            }
            return 0.0d;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:7:0x003d  */
        @Override // X.InterfaceC1484450oci
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final X.C1594080rTX LIZ(X.InterfaceC1620450sA4 r20, java.util.Map r21) {
            /*
                Method dump skipped, instructions count: 338
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1620060s9R.LIZ(X.0sA4, java.util.Map):X.0rTX");
        }
    }), TuplesKt.to(C1619820s93.class, new InterfaceC1484450oci<C1619820s93>() { // from class: X.0s8e
        @Override // X.InterfaceC1484450oci
        public final C1594080rTX LIZ(InterfaceC1620450sA4 interfaceC1620450sA4, Map stateMap) throws JSONException {
            Object objLIZIZ;
            C1619820s93 strategy = (C1619820s93) interfaceC1620450sA4;
            Intrinsics.checkNotNullParameter(strategy, "strategy");
            Intrinsics.checkNotNullParameter(stateMap, "stateMap");
            boolean z = true;
            try {
                objLIZIZ = ASTRunner.LIZIZ(strategy, stateMap);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.dyn1.im.exe.exe.ast", "exe", "java/lang/Exception", ProfileManager.VERSION);
                String strategy2 = strategy.LIZIZ;
                String message = e.getMessage();
                if (message == null) {
                    message = "unknown";
                }
                Intrinsics.checkNotNullParameter(strategy2, "strategy");
                C1620030s9O.LJII(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("type", "ast_execute_error"), TuplesKt.to("strategy", strategy2), TuplesKt.to("info", message)), e);
                String str = strategy.LIZIZ;
                String message2 = e.getMessage();
                if (message2 == null) {
                    message2 = "ast execute error";
                }
                DynamicStrategyMonitor.LIZLLL(str, "ASTRuleStrategy", "", message2);
            }
            if (objLIZIZ == null) {
                objLIZIZ = strategy.LIZJ;
            } else {
                z = false;
            }
            return new C1594080rTX(objLIZIZ, z);
        }
    }));
    public static final Map<Class<? extends InterfaceC1620440sA3>, InterfaceC1620140s9Z<? extends InterfaceC1620440sA3>> LJ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(EventCepNfa.class, new InterfaceC1620140s9Z<EventCepNfa>() { // from class: X.0s9X
        @Override // X.InterfaceC1620140s9Z
        public final void LIZ(InterfaceC1620440sA3 interfaceC1620440sA3, String eventKey, Map eventParams) throws NumberFormatException {
            EventCepNfa nfa = (EventCepNfa) interfaceC1620440sA3;
            Intrinsics.checkNotNullParameter(nfa, "nfa");
            Intrinsics.checkNotNullParameter(eventKey, "eventKey");
            Intrinsics.checkNotNullParameter(eventParams, "eventParams");
            nfa.onNewEvent(eventKey, eventParams, true);
        }
    }));

    @JvmStatic
    public static final C1619820s93 LIZJ(C1619770s8y strategyRule) {
        Intrinsics.checkNotNullParameter(strategyRule, "strategyRule");
        LIZJ.getClass();
        String str = strategyRule.LIZIZ;
        if (str == null) {
            C1620030s9O.LIZIZ("unknown_strategy", "strategy name is null");
            return null;
        }
        if (strategyRule.LJII == null) {
            C1620030s9O.LIZIZ(str, "strategy default result is null");
            return null;
        }
        if (strategyRule.LIZLLL != 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("strategy rule type is ");
            sb.append(strategyRule.LIZLLL);
            C1620030s9O.LIZIZ(str, StringBuilderCache.release(sb));
            return null;
        }
        return new C1619820s93(strategyRule);
    }

    @JvmStatic
    public static final InterfaceC1620450sA4 LIZLLL(String strategyStr) {
        JsonElement jsonElement;
        String asString;
        AbstractC1620080s9T abstractC1620080s9T;
        Intrinsics.checkNotNullParameter(strategyStr, "strategyStr");
        InterfaceC1620450sA4 interfaceC1620450sA4 = (InterfaceC1620450sA4) ((LinkedHashMap) LIZ).get(strategyStr);
        if (interfaceC1620450sA4 != null) {
            return interfaceC1620450sA4;
        }
        C1620160s9b c1620160s9b = LIZIZ;
        c1620160s9b.getClass();
        try {
            JsonObject asJsonObject = new JsonParser().parse(strategyStr).getAsJsonObject();
            if (asJsonObject != null && (jsonElement = asJsonObject.get("type")) != null && (asString = jsonElement.getAsString()) != null) {
                int iHashCode = asString.hashCode();
                if (iHashCode != -1039745817) {
                    if (iHashCode != -791592328) {
                        if (iHashCode != -256720530 || !asString.equals("speed_formula") || (abstractC1620080s9T = (C1620100s9V) GsonProtectorUtils.fromJson(c1620160s9b.LIZ, strategyStr, C1620100s9V.class)) == null || abstractC1620080s9T.LJII().length() == 0) {
                            return null;
                        }
                        LIZ.put(strategyStr, abstractC1620080s9T);
                        return abstractC1620080s9T;
                    }
                    if (!asString.equals("weight") || (abstractC1620080s9T = (C1620090s9U) GsonProtectorUtils.fromJson(c1620160s9b.LIZ, strategyStr, C1620090s9U.class)) == null || abstractC1620080s9T.LJII().length() == 0) {
                        return null;
                    }
                    LIZ.put(strategyStr, abstractC1620080s9T);
                    return abstractC1620080s9T;
                }
                if (!asString.equals(LiveAudienceAvatarConfig.DEFAULT) || (abstractC1620080s9T = (C1620130s9Y) GsonProtectorUtils.fromJson(c1620160s9b.LIZ, strategyStr, C1620130s9Y.class)) == null || abstractC1620080s9T.LJII().length() == 0) {
                    return null;
                }
                LIZ.put(strategyStr, abstractC1620080s9T);
                return abstractC1620080s9T;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.dyn1.im.exe.par.jso27", "pa", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "unknown";
            }
            C1620030s9O.LJII(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("type", "json_strategy_parse_error"), TuplesKt.to("strategy", "unknown_strategy"), TuplesKt.to("info", message)), e);
        }
        return null;
    }

    @JvmStatic
    public static final C1594080rTX LIZIZ(InterfaceC1620450sA4 strategy, Map<String, ? extends Object> stateMap) {
        InterfaceC1484450oci<? extends InterfaceC1620450sA4> interfaceC1484450oci;
        C1594080rTX c1594080rTXLIZ;
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(stateMap, "stateMap");
        InterfaceC1484450oci<? extends InterfaceC1620450sA4> interfaceC1484450oci2 = LIZLLL.get(strategy.getClass());
        if (!(interfaceC1484450oci2 instanceof InterfaceC1484450oci) || (interfaceC1484450oci = interfaceC1484450oci2) == null || (c1594080rTXLIZ = interfaceC1484450oci.LIZ(strategy, stateMap)) == null) {
            return new C1594080rTX(strategy.LIZJ(), true);
        }
        return c1594080rTXLIZ;
    }

    @JvmStatic
    public static final void LIZ(InterfaceC1620440sA3 nfa, String eventName, Map eventParams) {
        InterfaceC1620140s9Z<? extends InterfaceC1620440sA3> interfaceC1620140s9Z;
        Intrinsics.checkNotNullParameter(nfa, "nfa");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventParams, "eventParams");
        InterfaceC1620140s9Z<? extends InterfaceC1620440sA3> interfaceC1620140s9Z2 = LJ.get(nfa.getClass());
        if ((interfaceC1620140s9Z2 instanceof InterfaceC1620140s9Z) && (interfaceC1620140s9Z = interfaceC1620140s9Z2) != null) {
            interfaceC1620140s9Z.LIZ(nfa, eventName, eventParams);
        }
    }
}
