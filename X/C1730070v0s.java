package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.root.strategy.DefaultStrategyAttrProvider;
import com.ss.android.ugc.aweme.im.business.chat.root.strategy.IMLogStrategyName;
import com.ss.android.ugc.aweme.im.business.chat.root.strategy.StrategyConfigManager;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyIndexNode;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyNode;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyTreeInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0v0s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1730070v0s {
    public final String LIZ;
    public final C1730080v0t LIZIZ;
    public final Map<Integer, StrategyIndexNode> LIZJ;

    public final boolean LJI(StrategyNode strategyNode) {
        StrategyIndexNode strategyIndexNode;
        String type;
        String strLJ;
        String strLJFF;
        String strLIZ;
        Map<Integer, StrategyIndexNode> map = this.LIZJ;
        String type2 = null;
        if (map != null) {
            strategyIndexNode = map.get(strategyNode.LIZJ());
            if (strategyIndexNode != null) {
                type2 = strategyIndexNode.getType();
            }
        } else {
            strategyIndexNode = null;
        }
        if ((type2 == null || strategyIndexNode == null || strategyIndexNode.LIZIZ() == null || strategyIndexNode == null || strategyIndexNode.LIZJ() == null) && (strategyNode == null || strategyNode.getType() == null || strategyNode == null || strategyNode.LJ() == null || strategyNode == null || strategyNode.LJFF() == null)) {
            return false;
        }
        try {
            System.currentTimeMillis();
            Object objLJFF = LJFF(strategyNode, strategyIndexNode);
            String str = "";
            if ((strategyIndexNode == null || (type = strategyIndexNode.getType()) == null) && (type = strategyNode.getType()) == null) {
                type = "";
            }
            if ((strategyIndexNode == null || (strLJ = strategyIndexNode.LIZIZ()) == null) && (strLJ = strategyNode.LJ()) == null) {
                strLJ = "";
            }
            if ((strategyIndexNode == null || (strLJFF = strategyIndexNode.LIZJ()) == null) && (strLJFF = strategyNode.LJFF()) == null) {
                strLJFF = "";
            }
            if ((strategyIndexNode != null && (strLIZ = strategyIndexNode.LIZ()) != null) || (strLIZ = strategyNode.LIZ()) != null) {
                str = strLIZ;
            }
            InterfaceC1729880v0Z.LIZ.getClass();
            boolean zLIZ = C14V6.LIZ(type).LIZ(objLJFF, strLJFF, strLJ);
            LJII(str, objLJFF, type, strLJ, strLJFF, zLIZ);
            return zLIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.roo.str.ims49", "ismat10", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LJI(e);
            return false;
        }
    }

    public final String LIZIZ(StrategyTreeInfo strategyTreeInfo, List<StrategyNode> list) {
        StrategyNode strategyNodeLIZIZ;
        String strLIZ;
        if (strategyTreeInfo != null) {
            strategyNodeLIZIZ = strategyTreeInfo.LIZIZ();
        } else {
            strategyNodeLIZIZ = null;
        }
        String str = "";
        if (strategyNodeLIZIZ == null) {
            StrategyConfigManager strategyConfigManager = StrategyConfigManager.a;
            String str2 = this.LIZ;
            if (strategyTreeInfo != null && (strLIZ = strategyTreeInfo.LIZ()) != null) {
                str = strLIZ;
            }
            StrategyConfigManager.LJJIFFI(str2, str);
            if (strategyTreeInfo == null) {
                return null;
            }
            return strategyTreeInfo.LIZ();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        StrategyNode strategyNodeLIZIZ2 = strategyTreeInfo.LIZIZ();
        Intrinsics.checkNotNull(strategyNodeLIZIZ2);
        String strLIZLLL = LIZLLL(strategyNodeLIZIZ2, list);
        IMModuleTag iMModuleTag = IMModuleTag.STRATEGY;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene ");
        sb.append(this.LIZ);
        sb.append(" findDecisionConfig  ");
        sb.append(strLIZLLL);
        sb.append(" taketime:");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (strLIZLLL == null || strLIZLLL.length() == 0) {
            strLIZLLL = strategyTreeInfo.LIZ();
        }
        StrategyConfigManager strategyConfigManager2 = StrategyConfigManager.a;
        String str3 = this.LIZ;
        if (strLIZLLL != null) {
            str = strLIZLLL;
        }
        StrategyConfigManager.LJJIFFI(str3, str);
        return strLIZLLL;
    }

    public final String LIZLLL(StrategyNode strategyNode, List<StrategyNode> list) {
        if (LJI(strategyNode)) {
            if (C1748690vUu.LIZIZ(strategyNode.LIZLLL())) {
                List<StrategyNode> listLIZLLL = strategyNode.LIZLLL();
                if (listLIZLLL != null) {
                    Iterator<T> it = listLIZLLL.iterator();
                    while (it.hasNext()) {
                        String strLIZLLL = LIZLLL((StrategyNode) it.next(), list);
                        if (C1748690vUu.LIZ(strLIZLLL)) {
                            if (list != null) {
                                list.add(strategyNode);
                            }
                            return strLIZLLL;
                        }
                    }
                }
            } else {
                String strLIZIZ = strategyNode.LIZIZ();
                if (strLIZIZ != null) {
                    C1730080v0t c1730080v0t = this.LIZIZ;
                    if (c1730080v0t != null && !c1730080v0t.LIZ(this.LIZ, strLIZIZ)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strLIZIZ);
                        sb.append("不会生效，因为checkValid 策略失败");
                        String msg = StringBuilderCache.release(sb);
                        StrategyConfigManager strategyConfigManager = StrategyConfigManager.a;
                        if (StrategyConfigManager.LJIJJLI(this.LIZ)) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                        }
                        IMLog2.LJIIJ(IMModuleTag.STRATEGY, msg, null);
                    } else {
                        if (list != null) {
                            list.add(strategyNode);
                        }
                        return strLIZIZ;
                    }
                }
            }
        }
        return null;
    }

    public final List<String> LIZ(StrategyTreeInfo strategyTreeInfo, List<StrategyNode> list) {
        String strLIZ;
        ArrayList arrayList = new ArrayList();
        if (strategyTreeInfo != null) {
            if (strategyTreeInfo.LIZIZ() == null) {
                if (strategyTreeInfo != null && (strLIZ = strategyTreeInfo.LIZ()) != null) {
                    StrategyConfigManager strategyConfigManager = StrategyConfigManager.a;
                    StrategyConfigManager.LJJIFFI(this.LIZ, strLIZ);
                    arrayList.add(strLIZ);
                }
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                StrategyNode strategyNodeLIZIZ = strategyTreeInfo.LIZIZ();
                Intrinsics.checkNotNull(strategyNodeLIZIZ);
                LIZJ(arrayList, strategyNodeLIZIZ, list);
                IMModuleTag iMModuleTag = IMModuleTag.STRATEGY;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("scene ");
                sb.append(this.LIZ);
                sb.append(" findAllDecisionConfig  ");
                sb.append(arrayList);
                sb.append(" taketime:");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (arrayList.isEmpty() && strategyTreeInfo.LIZ() != null) {
                    String strLIZ2 = strategyTreeInfo.LIZ();
                    Intrinsics.checkNotNull(strLIZ2);
                    arrayList.add(strLIZ2);
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    StrategyConfigManager strategyConfigManager2 = StrategyConfigManager.a;
                    StrategyConfigManager.LJJIFFI(this.LIZ, str);
                }
                return arrayList;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003b A[PHI: r2
      0x003b: PHI (r2v5 java.lang.String) = (r2v0 java.lang.String), (r2v6 java.lang.String) binds: [B:23:0x0039, B:21:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0041 A[PHI: r2
      0x0041: PHI (r2v4 java.lang.String) = (r2v0 java.lang.String), (r2v5 java.lang.String) binds: [B:23:0x0039, B:25:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyNode r14, com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyIndexNode r15) throws java.lang.SecurityException {
        /*
            r13 = this;
            java.lang.String r0 = r14.LIZ()
            r6 = 0
            if (r0 == 0) goto L27
            int r0 = r0.length()
            if (r0 == 0) goto L27
            r0 = 0
        Le:
            r4 = 0
            if (r0 == 0) goto L29
            if (r15 == 0) goto L1f
            java.lang.String r0 = r15.LIZ()
            if (r0 == 0) goto L1f
            int r0 = r0.length()
            if (r0 != 0) goto L29
        L1f:
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.STRATEGY
            java.lang.String r0 = "strategyNode.attribute is null"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r1, r0, r4)
            return r4
        L27:
            r0 = 1
            goto Le
        L29:
            X.0v0t r5 = r13.LIZIZ
            if (r5 == 0) goto L5b
            if (r15 == 0) goto L35
            java.lang.String r2 = r15.getType()
            if (r2 != 0) goto L3b
        L35:
            java.lang.String r2 = r14.getType()
            if (r15 == 0) goto L41
        L3b:
            java.lang.String r7 = r15.LIZ()
            if (r7 != 0) goto L45
        L41:
            java.lang.String r7 = r14.LIZ()
        L45:
            java.lang.String r1 = "libra_key_client"
            java.lang.String r0 = "hit_node"
            java.lang.String[] r0 = new java.lang.String[]{r1, r0}
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
            boolean r0 = kotlin.collections.CollectionsKt.contains(r0, r2)
            if (r0 == 0) goto L5c
            java.lang.Object r4 = r5.LIZIZ(r14, r15)
        L5b:
            return r4
        L5c:
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.reflect.Method>> r1 = X.C1730080v0t.LIZ
            java.lang.Class r0 = r5.getClass()
            java.lang.String r0 = r0.getName()
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r3 = r1.get(r0)
            r0 = r3
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto L77
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Ld6
        L77:
            long r11 = java.lang.System.currentTimeMillis()
            java.lang.Class r0 = r5.getClass()
            java.lang.reflect.Method[] r10 = r0.getMethods()
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r10)
            int r9 = r10.length
            r8 = 0
        L8d:
            if (r8 >= r9) goto Lb1
            r2 = r10[r8]
            java.lang.Class<com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyAttrKey> r0 = com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyAttrKey.class
            java.lang.annotation.Annotation r1 = r2.getAnnotation(r0)
            com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyAttrKey r1 = (com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyAttrKey) r1
            if (r1 == 0) goto Laf
            java.lang.String r0 = r1.value()
        L9f:
            boolean r0 = X.C1748690vUu.LIZ(r0)
            if (r0 == 0) goto Lac
            java.lang.String r0 = r1.value()
            r3.put(r0, r2)
        Lac:
            int r8 = r8 + 1
            goto L8d
        Laf:
            r0 = r4
            goto L9f
        Lb1:
            java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.reflect.Method>> r1 = X.C1730080v0t.LIZ
            java.lang.Class r0 = r5.getClass()
            java.lang.String r0 = r0.getName()
            r1.put(r0, r3)
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getValue init method "
            r2.append(r0)
            long r0 = java.lang.System.currentTimeMillis()
            long r0 = r0 - r11
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ(r0)
        Ld6:
            java.util.Map r3 = (java.util.Map) r3
            java.lang.Object r0 = r3.get(r7)
            if (r0 == 0) goto Led
            java.lang.Object r1 = r3.get(r7)
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1
            if (r1 == 0) goto L5b
            java.lang.Object[] r0 = new java.lang.Object[r6]
            java.lang.Object r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r1, r5, r0)
            return r4
        Led:
            java.lang.Object r4 = r5.LIZIZ(r14, r15)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1730070v0s.LJFF(com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyNode, com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyIndexNode):java.lang.Object");
    }

    public C1730070v0s(String scene, DefaultStrategyAttrProvider defaultStrategyAttrProvider, Map map) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = defaultStrategyAttrProvider;
        this.LIZJ = map;
    }

    public final boolean LIZJ(List<String> list, StrategyNode strategyNode, List<StrategyNode> list2) {
        boolean z = false;
        if (LJI(strategyNode)) {
            if (C1748690vUu.LIZIZ(strategyNode.LIZLLL())) {
                List<StrategyNode> listLIZLLL = strategyNode.LIZLLL();
                if (listLIZLLL != null) {
                    Iterator<T> it = listLIZLLL.iterator();
                    loop0: while (true) {
                        z = false;
                        while (it.hasNext()) {
                            if (LIZJ(list, (StrategyNode) it.next(), list2) || z) {
                                z = true;
                            }
                        }
                    }
                    if (z && list2 != null) {
                        list2.add(strategyNode);
                    }
                }
            } else {
                String strLIZIZ = strategyNode.LIZIZ();
                if (strLIZIZ != null) {
                    System.currentTimeMillis();
                    C1730080v0t c1730080v0t = this.LIZIZ;
                    if (c1730080v0t != null && !c1730080v0t.LIZ(this.LIZ, strLIZIZ)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strLIZIZ);
                        sb.append("不会生效，因为checkValid 策略失败");
                        String msg = StringBuilderCache.release(sb);
                        StrategyConfigManager strategyConfigManager = StrategyConfigManager.a;
                        if (StrategyConfigManager.LJIJJLI(this.LIZ)) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                        }
                        IMLog2.LJIIJ(IMModuleTag.STRATEGY, msg, null);
                        return false;
                    }
                    StrategyConfigManager strategyConfigManager2 = StrategyConfigManager.a;
                    if (StrategyConfigManager.LJIJJLI(this.LIZ)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strLIZIZ);
                        sb2.append(" 策略节点通过");
                        String msg2 = StringBuilderCache.release(sb2);
                        Intrinsics.checkNotNullParameter(msg2, "msg");
                        IMLog2.LJIIJ(IMModuleTag.STRATEGY, msg2, null);
                    }
                    ((ArrayList) list).add(strLIZIZ);
                    if (list2 != null) {
                        list2.add(strategyNode);
                        return true;
                    }
                    return true;
                }
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c A[PHI: r0 r2
      0x001c: PHI (r0v16 com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyIndexNode) = 
      (r0v1 com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyIndexNode)
      (r0v19 com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyIndexNode)
     binds: [B:9:0x001a, B:7:0x0014] A[DONT_GENERATE, DONT_INLINE]
      0x001c: PHI (r2v3 java.lang.String) = (r2v0 java.lang.String), (r2v4 java.lang.String) binds: [B:9:0x001a, B:7:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0022 A[PHI: r2
      0x0022: PHI (r2v2 java.lang.String) = (r2v0 java.lang.String), (r2v3 java.lang.String) binds: [B:9:0x001a, B:11:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(java.util.List<com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyNode> r4, java.lang.String r5, com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyNode r6, java.util.List<java.lang.String> r7) {
        /*
            r3 = this;
            java.util.Map<java.lang.Integer, com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyIndexNode> r1 = r3.LIZJ
            if (r1 == 0) goto L70
            java.lang.Integer r0 = r6.LIZJ()
            java.lang.Object r0 = r1.get(r0)
            com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyIndexNode r0 = (com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyIndexNode) r0
            if (r0 == 0) goto L16
            java.lang.String r2 = r0.getType()
            if (r2 != 0) goto L1c
        L16:
            java.lang.String r2 = r6.getType()
            if (r0 == 0) goto L22
        L1c:
            java.lang.String r1 = r0.LIZ()
            if (r1 != 0) goto L26
        L22:
            java.lang.String r1 = r6.LIZ()
        L26:
            boolean r0 = kotlin.collections.CollectionsKt.contains(r7, r1)
            if (r0 != 0) goto L32
            boolean r0 = kotlin.collections.CollectionsKt.contains(r7, r2)
            if (r0 == 0) goto L38
        L32:
            boolean r0 = r3.LJI(r6)
            if (r0 == 0) goto L72
        L38:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r0 == 0) goto L4c
            java.lang.String r0 = "hit_node"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L4c
            r0 = r4
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r6)
        L4c:
            java.util.List r0 = r6.LIZLLL()
            boolean r0 = X.C1748690vUu.LIZIZ(r0)
            if (r0 == 0) goto L72
            java.util.List r0 = r6.LIZLLL()
            if (r0 == 0) goto L72
            java.util.Iterator r1 = r0.iterator()
        L60:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L72
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyNode r0 = (com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyNode) r0
            r3.LJ(r4, r5, r0, r7)
            goto L60
        L70:
            r0 = 0
            goto L16
        L72:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1730070v0s.LJ(java.util.List, java.lang.String, com.ss.android.ugc.aweme.im.sdk.chat.strategy.StrategyNode, java.util.List):void");
    }

    public final void LJII(String str, Object obj, String str2, String str3, String str4, boolean z) {
        if (!Intrinsics.areEqual(str2, "hit_node") && !z && StringsKt__StringsKt.contains$default((CharSequence) IMLogStrategyName.LIZ.getValue(), (CharSequence) str, false, 2, (Object) null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(' ');
            sb.append(z);
            sb.append("=(");
            sb.append(obj);
            sb.append(' ');
            sb.append(str3);
            sb.append(' ');
            sb.append(str4);
            sb.append(") type:");
            sb.append(str2);
            sb.append(' ');
            String strRelease = StringBuilderCache.release(sb);
            IMModuleTag iMModuleTag = IMModuleTag.STRATEGY;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("scene ");
            sb2.append(this.LIZ);
            sb2.append(' ');
            sb2.append(strRelease);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        }
    }
}
