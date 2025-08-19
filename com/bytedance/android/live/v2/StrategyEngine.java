package com.bytedance.android.live.v2;

import X.C2333971GHo;
import X.C2333981GHp;
import X.C948920agx;
import X.C950050aim;
import X.C950170aiy;
import X.C950180aiz;
import X.C950190aj0;
import X.C950200aj1;
import X.C950220aj3;
import X.C950230aj4;
import X.C950240aj5;
import X.C950360ajH;
import X.C950790ajy;
import X.InterfaceC950150aiw;
import X.InterfaceC950260aj7;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.rts.foundation.RTSStringKt;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS435S0000000_22;
import kotlin.jvm.internal.ALambdaS341S0300000_22;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.ALambdaS959S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class StrategyEngine {
    public C2333981GHp LIZJ;
    public InterfaceC950260aj7 LJFF;
    public String LJI;
    public Map<String, C950220aj3> LIZ = new LinkedHashMap();
    public Map<String, C950240aj5> LIZIZ = new LinkedHashMap();
    public final boolean LJ = true;
    public final C950790ajy LIZLLL = new C950790ajy();

    public final void LJ() throws IOException {
        ArrayList arrayList = new ArrayList();
        C950790ajy c950790ajy = this.LIZLLL;
        if (c950790ajy != null) {
            c950790ajy.LIZ();
        }
        C950360ajH.LIZIZ(this.LIZ, new ALambdaS959S0100000_22(arrayList, (ArrayList<String>) 14));
        C950790ajy c950790ajy2 = this.LIZLLL;
        if (c950790ajy2 != null) {
            c950790ajy2.LIZIZ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[strategy-engine]start timer, auto update charactors: ");
        sb.append(C948920agx.LJI(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList));
        Bridge.LIZJ(StringBuilderCache.release(sb));
        C2333981GHp c2333981GHp = this.LIZJ;
        if (c2333981GHp != null) {
            Intrinsics.checkNotNull(c2333981GHp);
            C2333971GHo c2333971GHo = C950050aim.LIZ.get();
            Intrinsics.checkNotNull(c2333981GHp, "null cannot be cast to non-null type com.bytedance.rts.foundation.Task");
            c2333971GHo.getClass();
            ((LinkedList) c2333971GHo.LIZ).remove(c2333981GHp);
        }
        this.LIZJ = C950050aim.LIZ.get().LIZ(C950230aj4.LJIIJ.LIZIZ, true, new ALambdaS547S0200000_22(this, (StrategyEngine) arrayList, (ArrayList<String>) 89));
    }

    public final void LIZIZ(ArrayList<C950180aiz> combine_list, Map<String, ArrayList<C950180aiz>> ab_map) throws IOException {
        Intrinsics.checkNotNullParameter(combine_list, "combine_list");
        Intrinsics.checkNotNullParameter(ab_map, "ab_map");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[strategy-engine] bind strategys, combine_list: ");
        sb.append(combine_list.size());
        sb.append(", ab_map: ");
        sb.append(ab_map.size());
        Bridge.LIZJ(StringBuilderCache.release(sb));
        for (int i = 0; i < combine_list.size(); i++) {
            C950180aiz c950180aiz = combine_list.get(i);
            Intrinsics.checkNotNullExpressionValue(c950180aiz, "get(...)");
            LIZJ(new C950200aj1(c950180aiz, "__online", true), linkedHashMap, linkedHashMap2);
        }
        C950360ajH.LIZIZ(ab_map, new ALambdaS341S0300000_22(this, (StrategyEngine) linkedHashMap, (Map<String, C950240aj5>) linkedHashMap2, (Map<String, C950220aj3>) 2));
        C950360ajH.LIZIZ(linkedHashMap, AFLambdaS435S0000000_22.get$arr$(54));
        C950790ajy c950790ajy = this.LIZLLL;
        if (c950790ajy != null) {
            c950790ajy.LIZ();
        }
        this.LIZIZ = linkedHashMap;
        this.LIZ = linkedHashMap2;
        C950790ajy c950790ajy2 = this.LIZLLL;
        if (c950790ajy2 != null) {
            c950790ajy2.LIZIZ();
        }
    }

    public final ArrayList LIZ(Object obj, String str, String str2) {
        if (str2 != null && !Intrinsics.areEqual(str2, this.LJI)) {
            return new ArrayList();
        }
        C950790ajy c950790ajy = this.LIZLLL;
        if (c950790ajy != null) {
            c950790ajy.LIZ();
        }
        C950220aj3 c950220aj3 = this.LIZ.get(str);
        C950790ajy c950790ajy2 = this.LIZLLL;
        if (c950790ajy2 != null) {
            c950790ajy2.LIZIZ();
        }
        if (c950220aj3 == null) {
            return new ArrayList();
        }
        if (Intrinsics.areEqual(c950220aj3.LIZIZ, obj)) {
            return new ArrayList();
        }
        StrategyTracker strategyTracker = StrategyTracker.LJIIIZ;
        StrategyTracker.LJIIIZ.LIZIZ(str);
        c950220aj3.LIZIZ = obj;
        return c950220aj3.LIZ();
    }

    public static void LIZJ(C950200aj1 c950200aj1, Map map, Map map2) {
        int i = 0;
        for (int i2 = 0; i2 < C948920agx.LJ(c950200aj1.LIZ()); i2++) {
            C950170aiy c950170aiy = c950200aj1.LIZ().get(i2);
            Intrinsics.checkNotNullExpressionValue(c950170aiy, "get(...)");
            C950170aiy c950170aiy2 = c950170aiy;
            String str = c950170aiy2.LIZ;
            Intrinsics.checkNotNullParameter(map, "<this>");
            if (!map.containsKey(str)) {
                map.put(c950170aiy2.LIZ, new C950240aj5(c950170aiy2, c950200aj1.LJIIJ));
            }
            Object obj = map.get(c950170aiy2.LIZ);
            Intrinsics.checkNotNull(obj);
            C950240aj5 c950240aj5 = (C950240aj5) obj;
            c950240aj5.getClass();
            C948920agx.LJIIJ(c950200aj1, c950240aj5.LIZ);
        }
        while (true) {
            ArrayList<C950190aj0> arrayList = c950200aj1.LIZLLL;
            ArrayList<C950190aj0> arrayList2 = null;
            if (arrayList == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ch_list");
                arrayList = null;
            }
            if (i < C948920agx.LJ(arrayList)) {
                ArrayList<C950190aj0> arrayList3 = c950200aj1.LIZLLL;
                if (arrayList3 != null) {
                    arrayList2 = arrayList3;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("ch_list");
                }
                C950190aj0 c950190aj0 = arrayList2.get(i);
                Intrinsics.checkNotNullExpressionValue(c950190aj0, "get(...)");
                C950190aj0 c950190aj02 = c950190aj0;
                String str2 = c950190aj02.LIZIZ;
                Intrinsics.checkNotNullParameter(map2, "<this>");
                if (!map2.containsKey(str2)) {
                    map2.put(c950190aj02.LIZIZ, new C950220aj3(c950190aj02));
                }
                Object obj2 = map2.get(c950190aj02.LIZIZ);
                Intrinsics.checkNotNull(obj2);
                C950220aj3 c950220aj3 = (C950220aj3) obj2;
                c950220aj3.getClass();
                C948920agx.LJIIJ(c950200aj1, c950220aj3.LIZ);
                i++;
            } else {
                return;
            }
        }
    }

    public static void LJFF(C950200aj1 c950200aj1, String str, Object obj) {
        if (c950200aj1.LJIIIIZZ && c950200aj1.LJII.getValue() != StrategyType.Online.getValue()) {
            Bridge bridge = Bridge.LIZIZ;
            String key = c950200aj1.LJIIIZ;
            Intrinsics.checkNotNull(key);
            Intrinsics.checkNotNullParameter(key, "key");
            InterfaceC950150aiw interfaceC950150aiw = bridge.LIZ;
            Intrinsics.checkNotNull(interfaceC950150aiw);
            interfaceC950150aiw.LIZIZ(key, true);
        }
        C950230aj4 c950230aj4 = C950230aj4.LJIIJ;
        if (!c950230aj4.LIZJ) {
            return;
        }
        if (c950230aj4.LIZLLL && c950200aj1.LJII.getValue() == StrategyType.Online.getValue()) {
            return;
        }
        if (C948920agx.LJ(c950230aj4.LJFF) > 0) {
            int i = 0;
            while (true) {
                C950230aj4 c950230aj42 = C950230aj4.LJIIJ;
                if (i < C948920agx.LJ(c950230aj42.LJFF)) {
                    String str2 = c950230aj42.LJFF.get(i);
                    Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
                    if (RTSStringKt.startsWith(null, c950200aj1.LIZ, str2)) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    return;
                }
            }
        } else if (C948920agx.LJ(c950230aj4.LJ) > 0) {
            int i2 = 0;
            while (true) {
                C950230aj4 c950230aj43 = C950230aj4.LJIIJ;
                if (i2 >= C948920agx.LJ(c950230aj43.LJ)) {
                    break;
                }
                String str3 = c950230aj43.LJ.get(i2);
                Intrinsics.checkNotNullExpressionValue(str3, "get(...)");
                if (!RTSStringKt.startsWith(null, c950200aj1.LIZ, str3)) {
                    i2++;
                } else {
                    return;
                }
            }
        }
        if (obj == null) {
            obj = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("combine_info_type", Long.valueOf(c950200aj1.LJII.getValue()));
        linkedHashMap.put("fa_name", str);
        linkedHashMap.put("fa_value", obj);
        linkedHashMap.put("detail_combine_id", c950200aj1.LIZ);
        linkedHashMap.put("combine_info_id", c950200aj1.LIZIZ);
        linkedHashMap.put(Scene.SCENE_SERVICE, "");
        C950230aj4.LJIIJ.getClass();
        linkedHashMap.put("strategy_sdk_version", "2.1.0");
        Bridge.LIZLLL("livesdk_live_strategy_info", linkedHashMap);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x022b, code lost:
    
        if (r1 != 3968) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0233, code lost:
    
        if (r2.equals("||") == false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0235, code lost:
    
        r0 = X.C948920agx.LJIIIZ(r13);
        kotlin.jvm.internal.Intrinsics.checkNotNull(r0);
        r1 = ((java.lang.Boolean) r0).booleanValue();
        r0 = X.C948920agx.LJIIIZ(r13);
        kotlin.jvm.internal.Intrinsics.checkNotNull(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x024f, code lost:
    
        if (((java.lang.Boolean) r0).booleanValue() != false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0251, code lost:
    
        if (r1 != false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0253, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0254, code lost:
    
        r13.add(java.lang.Boolean.valueOf(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x025b, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x025e, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0266, code lost:
    
        if (r2.equals("&&") == false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0268, code lost:
    
        r0 = X.C948920agx.LJIIIZ(r13);
        kotlin.jvm.internal.Intrinsics.checkNotNull(r0);
        r1 = ((java.lang.Boolean) r0).booleanValue();
        r0 = X.C948920agx.LJIIIZ(r13);
        kotlin.jvm.internal.Intrinsics.checkNotNull(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0282, code lost:
    
        if (((java.lang.Boolean) r0).booleanValue() == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0284, code lost:
    
        if (r1 == false) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0286, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0287, code lost:
    
        r13.add(java.lang.Boolean.valueOf(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x028f, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0297, code lost:
    
        if (r2.equals("!") == false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0299, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNull(X.C948920agx.LJIIIZ(r13));
        r13.add(java.lang.Boolean.valueOf(!((java.lang.Boolean) r0).booleanValue()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x02b0, code lost:
    
        r0 = r4.LIZLLL;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x02b2, code lost:
    
        if (r0 != null) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x02b4, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("ch_list");
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x02ba, code lost:
    
        r14 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x02c2, code lost:
    
        if (r14.hasNext() == false) goto L387;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x02c4, code lost:
    
        r1 = r14.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x02d1, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1.LIZ, r2) == false) goto L388;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x02d3, code lost:
    
        r1 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x02d5, code lost:
    
        if (r1 == null) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x02d7, code lost:
    
        r0 = r26.LIZLLL;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x02d9, code lost:
    
        if (r0 == null) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x02db, code lost:
    
        r0.LIZ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x02de, code lost:
    
        r14 = (X.C950220aj3) ((java.util.LinkedHashMap) r26.LIZ).get(r1.LIZIZ);
        r0 = r26.LIZLLL;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x02ec, code lost:
    
        if (r0 == null) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x02ee, code lost:
    
        r0.LIZIZ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x02f1, code lost:
    
        if (r14 == null) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x02f5, code lost:
    
        if (r14.LIZIZ != null) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x02f7, code lost:
    
        com.bytedance.android.live.v2.StrategyTracker.LJIIIZ.LIZIZ(r1.LIZIZ);
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0301, code lost:
    
        if (r1.LJI != 1) goto L276;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0303, code lost:
    
        if (r6 == null) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0305, code lost:
    
        r2 = r26.LJFF;
        kotlin.jvm.internal.Intrinsics.checkNotNull(r2);
        r14.LIZIZ = r2.LIZ(r1.LIZIZ, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0312, code lost:
    
        r14 = r14.LIZIZ;
        r2 = r1.LIZJ;
        r15 = r1.LJ;
        r1 = r1.LJFF;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x031a, code lost:
    
        if (r14 == null) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x031c, code lost:
    
        if (r1 == null) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x031e, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, "op");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, "ch_type");
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0330, code lost:
    
        switch(r15.hashCode()) {
            case -913705004: goto L151;
            case -567445985: goto L152;
            case -83901120: goto L155;
            case 60: goto L158;
            case 62: goto L183;
            case 1084: goto L208;
            case 1921: goto L213;
            case 1952: goto L238;
            case 1983: goto L251;
            case 3365: goto L241;
            case 35078: goto L244;
            case 96673: goto L248;
            default: goto L149;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0333, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0334, code lost:
    
        r13.add(java.lang.Boolean.valueOf(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x033d, code lost:
    
        r15.equals("all not");
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0349, code lost:
    
        if (r15.equals("contains") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x034b, code lost:
    
        r0 = X.C939930aSS.LIZ((java.util.ArrayList) r1, r2, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0358, code lost:
    
        if (r15.equals("!contains") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x035a, code lost:
    
        r1 = (java.util.ArrayList) r1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, "b");
        r0 = X.C939930aSS.LIZ(r1, r2, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x036e, code lost:
    
        if (r15.equals("<") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x037c, code lost:
    
        if (X.C939930aSS.LIZLLL(r2, X.C948920agx.LJIIJJI("int", "long", "double")) == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x037e, code lost:
    
        r15 = r2.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0386, code lost:
    
        if (r15 == (-1325958191)) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x038b, code lost:
    
        if (r15 == 104431) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0390, code lost:
    
        if (r15 != 3327612) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0396, code lost:
    
        if (r2.equals("long") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x03a2, code lost:
    
        if (X.C939940aST.LJ(r14) >= X.C939940aST.LJ(r1)) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x03aa, code lost:
    
        if (r2.equals("int") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x03b4, code lost:
    
        if (X.C939940aST.LIZLLL(r14) >= X.C939940aST.LIZLLL(r1)) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x03bc, code lost:
    
        if (r2.equals("double") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x03c8, code lost:
    
        if (X.C939940aST.LIZIZ(r14) >= X.C939940aST.LIZIZ(r1)) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x03d3, code lost:
    
        if (r15.equals(">") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x03e1, code lost:
    
        if (X.C939930aSS.LIZLLL(r2, X.C948920agx.LJIIJJI("int", "long", "double")) == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x03e3, code lost:
    
        r15 = r2.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x03eb, code lost:
    
        if (r15 == (-1325958191)) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x03f0, code lost:
    
        if (r15 == 104431) goto L198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x03f5, code lost:
    
        if (r15 != 3327612) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x03fb, code lost:
    
        if (r2.equals("long") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0407, code lost:
    
        if (X.C939940aST.LJ(r14) <= X.C939940aST.LJ(r1)) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x040f, code lost:
    
        if (r2.equals("int") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x0419, code lost:
    
        if (X.C939940aST.LIZLLL(r14) <= X.C939940aST.LIZLLL(r1)) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0421, code lost:
    
        if (r2.equals("double") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x042d, code lost:
    
        if (X.C939940aST.LIZIZ(r14) <= X.C939940aST.LIZIZ(r1)) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x0438, code lost:
    
        if (r15.equals("!=") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x044a, code lost:
    
        if (X.C939930aSS.LIZLLL(r2, X.C948920agx.LJIIJJI("int", "long", "double", "string", "boolean")) == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x044c, code lost:
    
        r0 = X.C939930aSS.LIZIZ(r14, r1, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x0459, code lost:
    
        if (r15.equals("<=") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x0467, code lost:
    
        if (X.C939930aSS.LIZLLL(r2, X.C948920agx.LJIIJJI("int", "long", "double")) == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0469, code lost:
    
        r15 = r2.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0471, code lost:
    
        if (r15 == (-1325958191)) goto L233;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x0476, code lost:
    
        if (r15 == 104431) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x047b, code lost:
    
        if (r15 != 3327612) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x0481, code lost:
    
        if (r2.equals("long") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x048d, code lost:
    
        if (X.C939940aST.LJ(r14) > X.C939940aST.LJ(r1)) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x0495, code lost:
    
        if (r2.equals("int") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x049f, code lost:
    
        if (X.C939940aST.LIZLLL(r14) > X.C939940aST.LIZLLL(r1)) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x04a7, code lost:
    
        if (r2.equals("double") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x04b3, code lost:
    
        if (X.C939940aST.LIZIZ(r14) > X.C939940aST.LIZIZ(r1)) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x04bc, code lost:
    
        if (r15.equals("==") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x04be, code lost:
    
        r0 = X.C939930aSS.LIZIZ(r14, r1, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x04ca, code lost:
    
        if (r15.equals("in") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x04cc, code lost:
    
        r0 = X.C939930aSS.LIZJ((java.util.ArrayList) r1, r2, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x04da, code lost:
    
        if (r15.equals("!in") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x04dc, code lost:
    
        r1 = (java.util.ArrayList) r1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, "b");
        r0 = X.C939930aSS.LIZJ(r1, r2, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x04e7, code lost:
    
        r0 = !r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x04f1, code lost:
    
        if (r15.equals("all") != false) goto L265;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x04fc, code lost:
    
        if (r15.equals(">=") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x050a, code lost:
    
        if (X.C939930aSS.LIZLLL(r2, X.C948920agx.LJIIJJI("int", "long", "double")) == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x050c, code lost:
    
        r15 = r2.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x0514, code lost:
    
        if (r15 == (-1325958191)) goto L271;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x0519, code lost:
    
        if (r15 == 104431) goto L266;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x051e, code lost:
    
        if (r15 != 3327612) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:262:0x0524, code lost:
    
        if (r2.equals("long") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x0530, code lost:
    
        if (X.C939940aST.LJ(r14) < X.C939940aST.LJ(r1)) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x0532, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:267:0x0539, code lost:
    
        if (r2.equals("int") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:269:0x0543, code lost:
    
        if (X.C939940aST.LIZLLL(r14) < X.C939940aST.LIZLLL(r1)) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x054a, code lost:
    
        if (r2.equals("double") == false) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x0556, code lost:
    
        if (X.C939940aST.LIZIZ(r14) < X.C939940aST.LIZIZ(r1)) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x0559, code lost:
    
        r2 = r26.LJFF;
        kotlin.jvm.internal.Intrinsics.checkNotNull(r2);
        r14.LIZIZ = r2.LIZIZ(r1.LIZIZ);
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x0568, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x056c, code lost:
    
        if (r1 != true) goto L353;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x056e, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNull(r4);
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x057a, code lost:
    
        if (r2 >= X.C948920agx.LJ(r4.LIZ())) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x057c, code lost:
    
        r1 = r4.LIZ().get(r2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "get(...)");
        r1 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x0591, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1.LIZ, r27) == false) goto L344;
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x0593, code lost:
    
        r2 = r1.LIZJ;
        r1 = r1.LIZIZ;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, "type");
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x059c, code lost:
    
        if (r2 == null) goto L345;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x05a2, code lost:
    
        switch(r1.hashCode()) {
            case -1325958191: goto L326;
            case -891985903: goto L329;
            case 104431: goto L332;
            case 3327612: goto L335;
            case 64711720: goto L338;
            case 97526364: goto L341;
            default: goto L289;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x05a5, code lost:
    
        r3 = com.bytedance.android.live.v2.StrategyTracker.LJIIIZ;
        r1 = r4.LIZ;
        r3.getClass();
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, "strategyId");
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x05b3, code lost:
    
        if (r3.LJII == false) goto L292;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x05b5, code lost:
    
        com.bytedance.salamander.adapter.SLThread.LIZ.runOnThread(0.0d, r3.LIZ, new kotlin.jvm.internal.ALambdaS147S1100000_22(r3, r1, 6));
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x05c4, code lost:
    
        r10 = "null";
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x05d8, code lost:
    
        if (r4.LJII.getValue() != com.bytedance.android.live.v2.StrategyType.Online.getValue()) goto L309;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x05da, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("[hit-online-group]: factor: ");
        r1.append(r27);
        r1.append(", strategy id: ");
        r1.append(r4.LIZ);
        r1.append(", value: ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x05f1, code lost:
    
        if (r2 == null) goto L297;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x05f3, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNull(r2);
        r10 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x05f7, code lost:
    
        r1.append(r10);
        com.bytedance.android.live.v2.Bridge.LIZJ(com.bytedance.memoryx.StringBuilderCache.release(r1));
        r0 = r0.LJ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x0605, code lost:
    
        if (r0 == null) goto L301;
     */
    /* JADX WARN: Code restructure failed: missing block: B:299:0x0607, code lost:
    
        r1 = r4.LIZ;
        kotlin.jvm.internal.Intrinsics.checkNotNull(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x0612, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1, r0.LIZ) != false) goto L302;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x0614, code lost:
    
        r0.LJ = r4;
        r0.LIZJ = r2;
        r0.LIZLLL = r6;
        r0.LJFF = r16;
        r1 = r26.LJFF;
        kotlin.jvm.internal.Intrinsics.checkNotNull(r1);
        r1.LIZJ(r2, r4.LIZ, r27);
     */
    /* JADX WARN: Code restructure failed: missing block: B:310:0x0661, code lost:
    
        if (r4.LJII.getValue() != com.bytedance.android.live.v2.StrategyType.ExperimentalGroup.getValue()) goto L323;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x0663, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("[hit-experimental-group]: factor: ");
        r1.append(r27);
        r1.append(", strategy id: ");
        r1.append(r4.LIZ);
        r1.append(", value: ");
     */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x067a, code lost:
    
        if (r2 == null) goto L314;
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x067c, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNull(r2);
        r10 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x0680, code lost:
    
        r1.append(r10);
        com.bytedance.android.live.v2.Bridge.LIZJ(com.bytedance.memoryx.StringBuilderCache.release(r1));
        r0 = r0.LJ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x068e, code lost:
    
        if (r0 == null) goto L318;
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:0x0690, code lost:
    
        r1 = r4.LIZ;
        kotlin.jvm.internal.Intrinsics.checkNotNull(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x069b, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1, r0.LIZ) != false) goto L302;
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x069d, code lost:
    
        r0.LJ = r4;
        r0.LIZJ = r2;
        r0.LIZLLL = r6;
        r0.LJFF = r16;
        r1 = r26.LJFF;
        kotlin.jvm.internal.Intrinsics.checkNotNull(r1);
        r1.LIZJ(r2, r4.LIZ, r27);
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x06c5, code lost:
    
        if (r29.getValue() != com.bytedance.android.live.v2.TriggerCalculateSource.FeatureUpdated.getValue()) goto L302;
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x06c9, code lost:
    
        if (r26.LJ != false) goto L302;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x06cb, code lost:
    
        LJFF(r4, r27, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x06de, code lost:
    
        if (r4.LJII.getValue() != com.bytedance.android.live.v2.StrategyType.ControlGroup.getValue()) goto L353;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x06e0, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("[hit-control-group]: factor: ");
        r1.append(r27);
        r1.append(", strategy id: ");
        r1.append(r4.LIZ);
        com.bytedance.android.live.v2.Bridge.LIZJ(com.bytedance.memoryx.StringBuilderCache.release(r1));
        r19.add(r4.LIZ);
        LJFF(r4, r27, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x070b, code lost:
    
        if (r1.equals("double") == false) goto L289;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x070d, code lost:
    
        r2 = java.lang.Double.valueOf(X.C939940aST.LIZIZ(r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x071d, code lost:
    
        if (r1.equals("string") == false) goto L289;
     */
    /* JADX WARN: Code restructure failed: missing block: B:331:0x071f, code lost:
    
        r2 = X.C939940aST.LJFF(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x0729, code lost:
    
        if (r1.equals("int") == false) goto L289;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x072b, code lost:
    
        r2 = java.lang.Integer.valueOf(X.C939940aST.LIZLLL(r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x0739, code lost:
    
        if (r1.equals("long") == false) goto L289;
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x073b, code lost:
    
        r2 = java.lang.Long.valueOf(X.C939940aST.LJ(r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x074b, code lost:
    
        if (r1.equals("boolean") != false) goto L289;
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x0755, code lost:
    
        if (r1.equals("float") == false) goto L289;
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x0757, code lost:
    
        r2 = java.lang.Float.valueOf(X.C939940aST.LIZJ(r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x0761, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x0765, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x0768, code lost:
    
        r0 = X.C948920agx.LJIIIZ(r13);
        kotlin.jvm.internal.Intrinsics.checkNotNull(r0);
        r1 = ((java.lang.Boolean) r0).booleanValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x0776, code lost:
    
        if (r1 != true) goto L278;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x0778, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNull(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x077d, code lost:
    
        if (r4.LJI <= 0) goto L280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x077f, code lost:
    
        r2 = java.lang.System.currentTimeMillis();
        r0 = r4.LJIIJJI;
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x0789, code lost:
    
        if (r0 != 0) goto L354;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x078b, code lost:
    
        r4.LJIIJJI = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x078d, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x0797, code lost:
    
        if ((r2 - r0) >= r4.LJI) goto L280;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00f6, code lost:
    
        r2 = com.bytedance.android.live.v2.StrategyTracker.LJIIIZ;
        r1 = r4.LIZ;
        r2.getClass();
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, "strategyId");
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0106, code lost:
    
        if (r2.LJII == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0108, code lost:
    
        com.bytedance.salamander.adapter.SLThread.LIZ.runOnThread(0.0d, r2.LIZ, new kotlin.jvm.internal.ALambdaS147S1100000_22(r2, r1, 7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0117, code lost:
    
        r10 = r4.LJ;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, "infix");
        r12 = new java.util.ArrayList();
        r9 = new java.util.ArrayList();
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0129, code lost:
    
        r2 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0131, code lost:
    
        if (r3 >= r10.length()) goto L368;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0133, code lost:
    
        r1 = com.bytedance.rts.foundation.RTSStringKt.charAt(r3, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x013d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1, " ") != false) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0145, code lost:
    
        if (r1.compareTo("0") < 0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x014d, code lost:
    
        if (r1.compareTo(com.bytedance.forest.chain.fetchers.GeckoXAdapter.DEFAULT_BUCKET_ID) <= 0) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0153, code lost:
    
        if (r1.compareTo("a") < 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x015b, code lost:
    
        if (r1.compareTo("z") <= 0) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0163, code lost:
    
        if (r1.compareTo("A") < 0) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x016b, code lost:
    
        if (r1.compareTo("Z") > 0) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x016d, code lost:
    
        r12.add(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0170, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0173, code lost:
    
        r0 = com.bytedance.memoryx.StringBuilderCache.get();
        r0.append(r2);
        r0.append(r1);
        r2 = com.bytedance.memoryx.StringBuilderCache.release(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0186, code lost:
    
        if (X.C950250aj6.LIZ(r2) == (-1)) goto L375;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x018e, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r2, "(") == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0190, code lost:
    
        r9.add(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0193, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x019c, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r2, ")") == false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x019e, code lost:
    
        r2 = r9.size();
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01a2, code lost:
    
        if (r2 <= 0) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01a4, code lost:
    
        r2 = r2 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01ae, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r9.get(r2), "(") != false) goto L376;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01b0, code lost:
    
        r0 = X.C948920agx.LJIIIZ(r9);
        kotlin.jvm.internal.Intrinsics.checkNotNull(r0);
        r12.add(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01bb, code lost:
    
        X.C948920agx.LJIIIZ(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01bf, code lost:
    
        r1 = r9.size();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01c3, code lost:
    
        if (r1 <= 0) goto L378;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01c5, code lost:
    
        r1 = r1 - 1;
        r11 = r9.get(r1);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, "get(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01da, code lost:
    
        if (X.C950250aj6.LIZ((java.lang.String) r11) < X.C950250aj6.LIZ(r2)) goto L379;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01dc, code lost:
    
        r0 = X.C948920agx.LJIIIZ(r9);
        kotlin.jvm.internal.Intrinsics.checkNotNull(r0);
        r12.add(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01e7, code lost:
    
        r9.add(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01ef, code lost:
    
        if (r9.size() <= 0) goto L380;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01f1, code lost:
    
        r0 = X.C948920agx.LJIIIZ(r9);
        kotlin.jvm.internal.Intrinsics.checkNotNull(r0);
        r12.add(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01fc, code lost:
    
        r13 = new java.util.ArrayList();
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0210, code lost:
    
        if (r3 >= r12.size()) goto L381;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0212, code lost:
    
        r2 = r12.get(r3);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, "get(...)");
        r2 = (java.lang.String) r2;
        r1 = r2.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0223, code lost:
    
        if (r1 == 33) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0227, code lost:
    
        if (r1 == 1216) goto L110;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZLLL(java.lang.String r27, java.lang.String r28, com.bytedance.android.live.v2.TriggerCalculateSource r29, boolean r30) {
        /*
            Method dump skipped, instructions count: 2022
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.v2.StrategyEngine.LIZLLL(java.lang.String, java.lang.String, com.bytedance.android.live.v2.TriggerCalculateSource, boolean):java.lang.Object");
    }
}
