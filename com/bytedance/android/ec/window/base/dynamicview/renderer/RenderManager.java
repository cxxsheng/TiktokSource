package com.bytedance.android.ec.window.base.dynamicview.renderer;

import X.AbstractC616440Nzr;
import X.C0O03;
import X.C0O0D;
import X.C0O0E;
import X.C0O0F;
import X.C0O0G;
import X.C0O0H;
import X.C0O0I;
import X.C0O0J;
import X.C616450Nzs;
import android.view.View;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public abstract class RenderManager {
    public final List<C0O0G<?, ?>> LIZ;
    public final Lazy LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public RenderManager(List<? extends C0O0G<?, ?>> enabledRenderers) {
        Intrinsics.checkNotNullParameter(enabledRenderers, "enabledRenderers");
        this.LIZ = enabledRenderers;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 75));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.Map, java.util.Map<X.0Nzr, ? extends X.0O0F<? extends X.0O0J>>] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.HashMap, java.util.LinkedHashMap, java.util.Map<X.0Nzr, ? extends X.0O0F<? extends X.0O0J>>] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.bytedance.android.ec.window.base.dynamicview.renderer.RenderManager] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C616450Nzs r9, X.C0O0D r10) {
        /*
            r8 = this;
            java.lang.String r0 = "viewProvider"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.util.Map<X.0Nzr, ? extends X.0O0F<? extends X.0O0J>> r5 = r10.LIZIZ
            if (r5 == 0) goto L3a
            java.util.Map<X.0Nzr, java.lang.String> r2 = r10.LIZ
            if (r2 == 0) goto Ld7
            int r1 = r5.size()
            int r0 = r2.size()
            if (r1 < r0) goto L3a
            java.util.Set r0 = r2.entrySet()
            java.util.Iterator r1 = r0.iterator()
        L24:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Ld7
            java.lang.Object r0 = r1.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getKey()
            boolean r0 = r5.containsKey(r0)
            if (r0 != 0) goto L24
        L3a:
            java.util.Map<X.0Nzr, java.lang.String> r1 = r10.LIZ
            r7 = 0
            if (r1 == 0) goto Ld2
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto Ld2
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            java.util.Set r0 = r1.entrySet()
            java.util.Iterator r6 = r0.iterator()
        L52:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Ld5
            java.lang.Object r0 = r6.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r4 = r0.getKey()
            X.0Nzr r4 = (X.AbstractC616440Nzr) r4
            java.lang.Object r2 = r0.getValue()
            java.lang.String r2 = (java.lang.String) r2
            android.view.View r1 = r9.LIZ(r4)
            if (r1 != 0) goto L84
            boolean r0 = X.C0O03.LIZ
            if (r0 != 0) goto L52
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "view "
            r1.append(r0)
            r1.append(r4)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L52
        L84:
            r0 = 2131375041(0x7f0a33c1, float:1.8370219E38)
            java.lang.Object r3 = r1.getTag(r0)
            boolean r0 = r3 instanceof java.lang.String
            if (r0 == 0) goto Ld0
            java.lang.String r3 = (java.lang.String) r3
        L91:
            java.lang.String r0 = "viewType"
            X.C0O0M.LIZ(r3, r0)
            if (r3 == 0) goto L52
            kotlin.Lazy r0 = r8.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r1 = r0.get(r3)
            java.lang.String r0 = "transformer"
            X.C0O0M.LIZ(r1, r0)
            kotlin.reflect.KFunction r1 = (kotlin.reflect.KFunction) r1
            if (r1 == 0) goto Lc9
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.lang.Object r2 = r1.invoke(r2)
            java.lang.String r0 = "generated vo"
            X.C0O0M.LIZ(r2, r0)
            X.0O0J r2 = (X.C0O0J) r2
        Lba:
            if (r2 == 0) goto L52
            X.0O0F r1 = new X.0O0F
            java.lang.Class r0 = r2.getClass()
            r1.<init>(r0, r3, r2)
            r5.put(r4, r1)
            goto L52
        Lc9:
            X.0O0I r0 = X.C0O0I.LIZLLL
            X.0O0J r2 = r0.LIZLLL(r2)
            goto Lba
        Ld0:
            r3 = r7
            goto L91
        Ld2:
            boolean r0 = X.C0O03.LIZ
            return
        Ld5:
            r10.LIZIZ = r5
        Ld7:
            r8.LIZ(r5, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.window.base.dynamicview.renderer.RenderManager.LIZIZ(X.0Nzs, X.0O0D):void");
    }

    public final void LIZJ(C616450Nzs viewProvider, C0O0D data) {
        Object next;
        Intrinsics.checkNotNullParameter(viewProvider, "viewProvider");
        Intrinsics.checkNotNullParameter(data, "data");
        Map<AbstractC616440Nzr, ? extends C0O0F<? extends C0O0J>> map = data.LIZIZ;
        if (map == null) {
            return;
        }
        for (Map.Entry<AbstractC616440Nzr, ? extends C0O0F<? extends C0O0J>> entry : map.entrySet()) {
            AbstractC616440Nzr uniqueId = entry.getKey();
            C0O0F<? extends C0O0J> value = entry.getValue();
            Iterator<T> it = this.LIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C0O0G) next).LIZJ, value.LIZIZ)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C0O0G c0o0g = (C0O0G) next;
            if (c0o0g != null) {
                Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
                View viewLIZ = viewProvider.LIZ(uniqueId);
                if (viewLIZ == null) {
                    if (!C0O03.LIZ) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("reset: view not found for uniqueId '");
                        sb.append(uniqueId);
                        sb.append("' in viewProvider '");
                        sb.append(viewProvider);
                        sb.append('\'');
                        StringBuilderCache.release(sb);
                    }
                } else if (!viewLIZ.getClass().isAssignableFrom(c0o0g.LIZ)) {
                    if (!C0O03.LIZ) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("reset: view type mismatch, ");
                        sb2.append(c0o0g.LIZ);
                        sb2.append(" is expected, but ");
                        sb2.append(viewLIZ.getClass());
                        sb2.append(" actually");
                        StringBuilderCache.release(sb2);
                    }
                } else {
                    c0o0g.LIZJ(viewLIZ);
                }
            }
        }
    }

    public final void LIZ(Map map, C616450Nzs viewProvider, C0O0E voProvider) {
        View view;
        Object next;
        int paddingLeft;
        int paddingTop;
        int paddingRight;
        int paddingBottom;
        for (Map.Entry entry : map.entrySet()) {
            AbstractC616440Nzr uniqueId = (AbstractC616440Nzr) entry.getKey();
            C0O0F c0o0f = (C0O0F) entry.getValue();
            Iterator<T> it = this.LIZ.iterator();
            while (true) {
                view = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C0O0G) next).LIZJ, c0o0f.LIZIZ)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C0O0G c0o0g = (C0O0G) next;
            if (c0o0g == null) {
                if (!C0O03.LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("doRender: renderer not found for renderType ");
                    sb.append(c0o0f.LIZIZ);
                    sb.append(", using default");
                    StringBuilderCache.release(sb);
                }
                c0o0g = C0O0I.LIZLLL;
            } else if (!C0O03.LIZ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("doRender: renderer ");
                sb2.append(c0o0g);
                sb2.append(" rendering ");
                sb2.append(c0o0f.LIZJ);
                StringBuilderCache.release(sb2);
            }
            c0o0g.getClass();
            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
            Intrinsics.checkNotNullParameter(viewProvider, "viewProvider");
            Intrinsics.checkNotNullParameter(voProvider, "voProvider");
            View viewLIZ = viewProvider.LIZ(uniqueId);
            if (viewLIZ instanceof View) {
                view = viewLIZ;
            }
            if (view == null) {
                if (!C0O03.LIZ) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("render: view not found for uniqueId '");
                    sb3.append(uniqueId);
                    sb3.append("' in viewProvider '");
                    sb3.append(viewProvider);
                    sb3.append('\'');
                    StringBuilderCache.release(sb3);
                }
            } else if (!c0o0g.LIZ.isAssignableFrom(view.getClass())) {
                if (!C0O03.LIZ) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("render: view type mismatch, ");
                    sb4.append(c0o0g.LIZ);
                    sb4.append(" is expected, but ");
                    sb4.append(view.getClass());
                    sb4.append(" actually");
                    StringBuilderCache.release(sb4);
                }
            } else {
                C0O0F c0o0fLIZ = voProvider.LIZ(c0o0g.LIZIZ, uniqueId);
                if (c0o0fLIZ == null) {
                    if (!C0O03.LIZ) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("render: vo not found for uniqueId '");
                        sb5.append(uniqueId);
                        sb5.append("' in voProvider '");
                        sb5.append(voProvider);
                        sb5.append('\'');
                        StringBuilderCache.release(sb5);
                    }
                } else {
                    VO vo = c0o0fLIZ.LIZJ;
                    String strLIZIZ = vo.LIZIZ();
                    if (Intrinsics.areEqual(strLIZIZ, "visible")) {
                        view.setVisibility(0);
                    } else if (Intrinsics.areEqual(strLIZIZ, "gone")) {
                        view.setVisibility(8);
                    }
                    C0O0H c0o0hLIZ = vo.LIZ();
                    if (c0o0hLIZ != null) {
                        Float fLIZIZ = c0o0hLIZ.LIZIZ();
                        if (fLIZIZ != null) {
                            paddingLeft = ECDensityUtil.INSTANCE.getDp(fLIZIZ);
                        } else {
                            paddingLeft = view.getPaddingLeft();
                        }
                        Float fLIZLLL = c0o0hLIZ.LIZLLL();
                        if (fLIZLLL != null) {
                            paddingTop = ECDensityUtil.INSTANCE.getDp(fLIZLLL);
                        } else {
                            paddingTop = view.getPaddingTop();
                        }
                        Float fLIZJ = c0o0hLIZ.LIZJ();
                        if (fLIZJ != null) {
                            paddingRight = ECDensityUtil.INSTANCE.getDp(fLIZJ);
                        } else {
                            paddingRight = view.getPaddingRight();
                        }
                        Float fLIZ = c0o0hLIZ.LIZ();
                        if (fLIZ != null) {
                            paddingBottom = ECDensityUtil.INSTANCE.getDp(fLIZ);
                        } else {
                            paddingBottom = view.getPaddingBottom();
                        }
                        view.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
                    }
                    c0o0g.LIZIZ(view, c0o0fLIZ.LIZJ);
                }
            }
        }
    }
}
