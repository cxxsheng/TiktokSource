package com.bytedance.android.bst.impl.boundview;

import X.C1F26;
import X.C1F2C;
import X.C1F2O;
import X.C1F2X;
import X.InterfaceC588970Mwe;
import X.InterfaceC588980Mwf;
import android.app.Activity;
import android.app.Application;
import android.view.View;
import com.bytedance.android.bst.api.ext.ExtKt;
import com.bytedance.android.bst.impl.alogemit.AppLogEmitter;
import com.bytedance.android.bst.impl.exception.PipelineExceptionKt;
import com.bytedance.android.bst.impl.filter.PageFilter;
import com.bytedance.android.bst.impl.pipeline.Pipeline;
import com.bytedance.android.bst.impl.pipeline.PipelineManager;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class BSTNodeCreatorManager {
    public final HashMap<Activity, Set<C1F2C>> LIZ = new HashMap<>();
    public final PipelineManager LIZIZ;

    public final void LIZLLL() {
        Application app2 = BtmHostDependManager.INSTANCE.getApp();
        if (app2 == null) {
            ExtKt.LIZJ("BSTModelManager", AFLambdaS348S0000000_50.get$arr$(32));
            return;
        }
        C1F2O c1f2o = new C1F2O(PageFilter.LIZJ);
        app2.registerActivityLifecycleCallbacks(c1f2o.LIZJ);
        c1f2o.LIZ(new ALambdaS931S0100000_47(this, 0));
        c1f2o.LIZIZ(new ALambdaS931S0100000_47(this, 1));
    }

    public BSTNodeCreatorManager(PipelineManager pipelineManager) {
        this.LIZIZ = pipelineManager;
    }

    public static void LJ(C1F2C c1f2c, Pipeline pipeline) {
        BSTNode bSTNode;
        BSTNode next;
        if (c1f2c.LIZ && pipeline.LJIJ && pipeline.LIZ != null && pipeline.LIZJ() != null && pipeline.LIZLLL() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onNewBstNodeCreator(");
            sb.append(c1f2c);
            sb.append(')');
            pipeline.LJIIJJI(StringBuilderCache.release(sb));
            Iterator it = pipeline.LJJIIJ.LIZ.iterator();
            while (it.hasNext()) {
                ((C1F2X) it.next()).LJI(c1f2c);
            }
            if (!c1f2c.LIZ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Pipeline onNewBstNodeCreator(");
                sb2.append(c1f2c);
                sb2.append(')');
                PipelineExceptionKt.LIZ(StringBuilderCache.release(sb2));
                return;
            }
            Iterator<BSTNode> it2 = pipeline.LJFF.iterator();
            while (true) {
                bSTNode = null;
                if (it2.hasNext()) {
                    next = it2.next();
                    BSTNode bSTNode2 = next;
                    if ((!Intrinsics.areEqual(bSTNode2.LJIILL, c1f2c.LJ)) && Intrinsics.areEqual(bSTNode2.LJIILL(), c1f2c.LJI) && Intrinsics.areEqual(bSTNode2.LJIJ.LIZIZ.getKey(), c1f2c.LJII.getKey()) && bSTNode2.LIZLLL) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            BSTNode bSTNode3 = next;
            if (bSTNode3 != null) {
                Pipeline.LJIIJ(pipeline, bSTNode3, true, false, 4);
            }
            Iterator<BSTNode> it3 = pipeline.LJFF.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                BSTNode next2 = it3.next();
                BSTNode bSTNode4 = next2;
                if (Intrinsics.areEqual(bSTNode4.LJIILL, c1f2c.LJ) && Intrinsics.areEqual(bSTNode4.LIZ, c1f2c.LIZIZ) && bSTNode4.LIZLLL) {
                    bSTNode = next2;
                    break;
                }
            }
            BSTNode bSTNode5 = bSTNode;
            if (bSTNode5 != null) {
                pipeline.LJIIJJI("current node exit,reuse it !");
                pipeline.LJIIIZ(bSTNode5, c1f2c.LJI);
                bSTNode5.LJIJ = new C1F26(c1f2c.LJFF, c1f2c.LJII, c1f2c.LJIIIZ);
                return;
            }
            AppLogEmitter appLogEmitter = pipeline.LJJIFFI;
            String str = c1f2c.LJ;
            String str2 = c1f2c.LJFF;
            BSTNode bSTNode6 = new BSTNode(str, str2, c1f2c.LJIIIIZZ, new C1F26(str2, c1f2c.LJII, c1f2c.LJIIIZ), appLogEmitter);
            bSTNode6.LJIIJJI();
            bSTNode6.LJ(pipeline);
            pipeline.LJIIIZ(bSTNode6, c1f2c.LJI);
            pipeline.LJFF.add(bSTNode6);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onCreateBstNode(");
            sb3.append(bSTNode6);
            sb3.append(')');
            pipeline.LJIIJJI(StringBuilderCache.release(sb3));
            Iterator it4 = pipeline.LJJIIJ.LIZ.iterator();
            while (it4.hasNext()) {
                ((C1F2X) it4.next()).LIZ();
            }
        }
    }

    public final void LJFF(final C1F2C c1f2c, Function1<? super Pipeline, Unit> function1, Function1<? super String, Unit> function12, InterfaceC588980Mwf interfaceC588980Mwf) {
        Pipeline pipelineLJFF = this.LIZIZ.LJFF(c1f2c.LJI);
        if (pipelineLJFF != null) {
            function1.invoke(pipelineLJFF);
            return;
        }
        this.LIZIZ.LIZJ(c1f2c.LJI);
        BSTNodeCreatorManager$searchPipeline$1 bSTNodeCreatorManager$searchPipeline$1 = new BSTNodeCreatorManager$searchPipeline$1(this, c1f2c, function1, function12);
        c1f2c.LIZJ = bSTNodeCreatorManager$searchPipeline$1;
        bSTNodeCreatorManager$searchPipeline$1.LIZIZ();
        if (interfaceC588980Mwf != null) {
            interfaceC588980Mwf.LIZ(new InterfaceC588970Mwe() { // from class: X.1F2H
                @Override // X.InterfaceC588970Mwe
                public final void onDestroy() {
                    C1F2N c1f2n = c1f2c.LIZJ;
                    if (c1f2n != null) {
                        c1f2n.cancel("view's page is destroyed");
                    }
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZJ(View view, String str, String str2, Object obj) {
        String strValueOf;
        String str3 = (String) CollectionsKt___CollectionsKt.firstOrNull(StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"_"}, false, 0, 6, (Object) null));
        if (str3 == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("btm is illegal(btm:");
            sb.append(str);
            sb.append(')');
            PipelineExceptionKt.LIZ(StringBuilderCache.release(sb));
        }
        if (obj instanceof String) {
            strValueOf = (String) obj;
        } else {
            if (obj != 0) {
                view = obj;
            }
            strValueOf = String.valueOf(System.identityHashCode(view));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str3);
        sb2.append('_');
        sb2.append(str2);
        sb2.append('_');
        sb2.append(strValueOf);
        return StringBuilderCache.release(sb2);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.view.View r14, java.lang.String r15, com.bytedance.android.bst.api.BaseBstModel r16, X.C1F2B r17, java.lang.Object r18) {
        /*
            r13 = this;
            r9 = r14
            android.app.Activity r6 = com.bytedance.android.bst.api.ext.ExtKt.getActivity(r9)
            if (r6 == 0) goto Le6
            com.bytedance.android.bst.impl.filter.PageFilter r0 = com.bytedance.android.bst.impl.filter.PageFilter.LIZJ
            boolean r0 = r0.filter(r6)
            if (r0 != 0) goto L1b
            java.util.List<java.lang.ref.WeakReference<android.app.Activity>> r1 = com.bytedance.android.bst.impl.filter.PageFilter.LIZIZ
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r6)
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.add(r0)
        L1b:
            r10 = r16
            java.lang.String r0 = r10.getKey()
            r1 = r18
            r8 = r15
            java.lang.String r7 = LIZJ(r9, r8, r0, r1)
            kotlin.jvm.internal.ALambdaS132S1000000_39 r2 = new kotlin.jvm.internal.ALambdaS132S1000000_39
            r0 = 0
            r2.<init>(r7, r0)
            java.lang.String r1 = "BSTModelManager"
            com.bytedance.android.bst.api.ext.ExtKt.LIZJ(r1, r2)
            X.1F1s r12 = com.bytedance.android.bst.impl.config.SettingsManager.LIZIZ(r10)
            java.util.HashMap<android.app.Activity, java.util.Set<X.1F2C>> r0 = r13.LIZ
            java.lang.Object r0 = r0.get(r6)
            java.util.Set r0 = (java.util.Set) r0
            r3 = 0
            if (r0 == 0) goto L68
            java.util.Iterator r4 = r0.iterator()
        L46:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Lef
            java.lang.Object r2 = r4.next()
            r0 = r2
            X.1F2C r0 = (X.C1F2C) r0
            android.view.View r0 = r0.LJI
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r9)
            if (r0 == 0) goto L46
        L5b:
            X.1F2C r2 = (X.C1F2C) r2
            if (r2 == 0) goto L68
            X.1F2N r2 = r2.LIZJ
            if (r2 == 0) goto L68
            java.lang.String r0 = "view is recycled and reused for new bst node"
            r2.cancel(r0)
        L68:
            java.util.HashMap<android.app.Activity, java.util.Set<X.1F2C>> r0 = r13.LIZ
            java.lang.Object r0 = r0.get(r6)
            java.util.Set r0 = (java.util.Set) r0
            r11 = r17
            if (r0 == 0) goto Le9
            java.util.Iterator r4 = r0.iterator()
        L78:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Le7
            java.lang.Object r5 = r4.next()
            r2 = r5
            X.1F2C r2 = (X.C1F2C) r2
            java.lang.String r0 = r2.LJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 == 0) goto L78
            java.lang.Class<? extends com.bytedance.android.bst.api.BaseBstModel> r2 = r2.LIZIZ
            java.lang.Class r0 = r10.getClass()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L78
        L99:
            X.1F2C r5 = (X.C1F2C) r5
            if (r5 == 0) goto Le9
            r5.LJII = r10
            r5.LJI = r9
            r5.LJIIIIZZ = r11
            r0 = 28
            kotlin.jvm.internal.AFLambdaS348S0000000_50 r0 = kotlin.jvm.internal.AFLambdaS348S0000000_50.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS348S0000000_50 r0 = (kotlin.jvm.internal.AFLambdaS348S0000000_50) r0
            com.bytedance.android.bst.api.ext.ExtKt.LIZJ(r1, r0)
        Lae:
            r0 = 29
            kotlin.jvm.internal.AFLambdaS348S0000000_50 r0 = kotlin.jvm.internal.AFLambdaS348S0000000_50.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS348S0000000_50 r0 = (kotlin.jvm.internal.AFLambdaS348S0000000_50) r0
            com.bytedance.android.bst.api.ext.ExtKt.LIZJ(r1, r0)
            X.1F2N r1 = r5.LIZJ
            if (r1 == 0) goto Lc2
            java.lang.String r0 = "bind again,cancel last search"
            r1.cancel(r0)
        Lc2:
            java.util.HashMap<android.app.Activity, java.util.Set<X.1F2C>> r1 = r13.LIZ
            java.lang.Object r0 = r1.get(r6)
            if (r0 != 0) goto Ld2
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r1.put(r6, r0)
        Ld2:
            java.util.Set r0 = (java.util.Set) r0
            r0.add(r5)
            kotlin.jvm.internal.ALambdaS269S0300000_47 r2 = new kotlin.jvm.internal.ALambdaS269S0300000_47
            r0 = 0
            r2.<init>(r13, r5, r6, r0)
            kotlin.jvm.internal.ALambdaS269S0300000_47 r1 = new kotlin.jvm.internal.ALambdaS269S0300000_47
            r0 = 1
            r1.<init>(r13, r5, r6, r0)
            r13.LJFF(r5, r2, r1, r3)
        Le6:
            return
        Le7:
            r5 = r3
            goto L99
        Le9:
            X.1F2C r5 = new X.1F2C
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            goto Lae
        Lef:
            r2 = r3
            goto L5b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.bst.impl.boundview.BSTNodeCreatorManager.LIZ(android.view.View, java.lang.String, com.bytedance.android.bst.api.BaseBstModel, X.1F2B, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.view.View r15, java.lang.String r16, X.C1F2A r17, X.C1F2B r18, java.lang.Object r19, X.InterfaceC588980Mwf r20) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.bst.impl.boundview.BSTNodeCreatorManager.LIZIZ(android.view.View, java.lang.String, X.1F2A, X.1F2B, java.lang.Object, X.0Mwf):void");
    }
}
