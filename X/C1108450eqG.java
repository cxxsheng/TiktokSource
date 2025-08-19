package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.FastImportInBenchmarkWhiteList;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0eqG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1108450eqG {
    public static final /* synthetic */ int LIZ = 0;

    public static Pair LIZ(int i, int i2, int i3, int i4) {
        Pair pair;
        boolean z;
        String str = "2160*4096";
        boolean z2 = false;
        if (TextUtils.isEmpty("2160*4096") || !new Regex("[0-9]+\\*[0-9]*").matches("2160*4096")) {
            str = "720*1280";
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"*"}, false, 0, 6, (Object) null);
        if (Intrinsics.areEqual(listSplit$default.get(1), "")) {
            pair = new Pair(Integer.valueOf(Integer.parseInt((String) listSplit$default.get(0))), -1);
        } else {
            pair = new Pair(Integer.valueOf(Integer.parseInt((String) listSplit$default.get(0))), Integer.valueOf(Integer.parseInt((String) listSplit$default.get(1))));
        }
        if (FastImportInBenchmarkWhiteList.INSTANCE.enable()) {
            ToolsLogUtil.e(C0RK8.LIZIZ, "fast import in white list");
            return new Pair(0, Boolean.TRUE);
        }
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        Pair pair2 = new Pair(Integer.valueOf(i), Integer.valueOf(i2));
        if (((Number) pair.getSecond()).intValue() > 0 ? !(((Number) pair2.getFirst()).intValue() > ((Number) pair.getFirst()).intValue() || ((Number) pair2.getSecond()).intValue() > ((Number) pair.getSecond()).intValue()) : ((Number) pair2.getFirst()).intValue() <= ((Number) pair.getFirst()).intValue()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new InterfaceC1108460eqH() { // from class: X.0eqK
                /* JADX WARN: Removed duplicated region for block: B:24:0x005d  */
                @Override // X.InterfaceC1108460eqH
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final kotlin.Pair LIZ(int r6, int r7, int r8) {
                    /*
                        r5 = this;
                        r4 = 0
                        java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
                        r3 = 1
                        r0 = 720(0x2d0, float:1.009E-42)
                        if (r6 > r0) goto L82
                        if (r3 > r6) goto L82
                        r0 = 41
                        if (r3 > r7) goto L5d
                        if (r7 >= r0) goto L1f
                        java.lang.Boolean r1 = java.lang.Boolean.TRUE
                        java.lang.Boolean r0 = java.lang.Boolean.FALSE
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r0)
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                        return r0
                    L1f:
                        r0 = 63
                        if (r7 >= r0) goto L5d
                        r0 = 28
                        if (r8 != r0) goto L40
                        boolean[] r0 = com.ss.android.ugc.aweme.property.bytebench.ExpandFastImportListByByteBenchHelper.LIZIZ
                        boolean r0 = r0[r4]
                        if (r0 == 0) goto L70
                        java.lang.Boolean r1 = java.lang.Boolean.TRUE
                        boolean[] r0 = com.ss.android.ugc.aweme.property.bytebench.ExpandFastImportListByByteBenchHelper.LIZ
                        boolean r0 = r0[r4]
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r0)
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                        return r0
                    L40:
                        r0 = 174(0xae, float:2.44E-43)
                        if (r8 != r0) goto L70
                        boolean[] r0 = com.ss.android.ugc.aweme.property.bytebench.ExpandFastImportListByByteBenchHelper.LIZIZ
                        boolean r0 = r0[r3]
                        if (r0 == 0) goto L70
                        java.lang.Boolean r1 = java.lang.Boolean.TRUE
                        boolean[] r0 = com.ss.android.ugc.aweme.property.bytebench.ExpandFastImportListByByteBenchHelper.LIZ
                        boolean r0 = r0[r3]
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r0)
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                        return r0
                    L5d:
                        boolean r0 = X.C1108500eqL.LIZ(r7, r8)
                        if (r0 == 0) goto L70
                        java.lang.Boolean r1 = java.lang.Boolean.TRUE
                        java.lang.Boolean r0 = java.lang.Boolean.FALSE
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r0)
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                        return r0
                    L70:
                        java.lang.Boolean r2 = java.lang.Boolean.TRUE
                        r0 = -3
                        java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                        java.lang.Boolean r0 = java.lang.Boolean.FALSE
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r0)
                        return r0
                    L82:
                        java.lang.Boolean r1 = java.lang.Boolean.FALSE
                        r0 = -1
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1108490eqK.LIZ(int, int, int):kotlin.Pair");
                }
            });
            arrayList.add(new InterfaceC1108460eqH() { // from class: X.0eqI
                /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
                /* JADX WARN: Removed duplicated region for block: B:37:0x00ab  */
                @Override // X.InterfaceC1108460eqH
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final kotlin.Pair LIZ(int r7, int r8, int r9) {
                    /*
                        r6 = this;
                        r0 = 0
                        java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
                        r0 = 1080(0x438, float:1.513E-42)
                        if (r7 > r0) goto Ld8
                        r0 = 721(0x2d1, float:1.01E-42)
                        if (r0 > r7) goto Ld8
                        r0 = 28
                        r5 = 63
                        r4 = -3
                        r1 = 41
                        if (r9 == r0) goto L8b
                        r0 = 174(0xae, float:2.44E-43)
                        if (r9 == r0) goto L3e
                        boolean r0 = X.C1108500eqL.LIZ(r8, r9)
                        if (r0 == 0) goto L2d
                        java.lang.Boolean r1 = java.lang.Boolean.TRUE
                        java.lang.Boolean r0 = java.lang.Boolean.FALSE
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r3, r0)
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                        return r0
                    L2d:
                        java.lang.Boolean r2 = java.lang.Boolean.TRUE
                        java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
                        java.lang.Boolean r0 = java.lang.Boolean.FALSE
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r0)
                        return r0
                    L3e:
                        if (r8 < 0) goto L7a
                        if (r8 >= r1) goto L5e
                        boolean[] r0 = com.ss.android.ugc.aweme.property.bytebench.ExpandFastImportListByByteBenchHelper.LIZIZ
                        r2 = 3
                        boolean r0 = r0[r2]
                        if (r0 == 0) goto L5c
                        java.lang.Boolean r1 = java.lang.Boolean.TRUE
                        boolean[] r0 = com.ss.android.ugc.aweme.property.bytebench.ExpandFastImportListByByteBenchHelper.LIZ
                        boolean r0 = r0[r2]
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r3, r0)
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                        return r0
                    L5c:
                        if (r1 > r8) goto L7a
                    L5e:
                        if (r8 >= r5) goto L7a
                        boolean[] r0 = com.ss.android.ugc.aweme.property.bytebench.ExpandFastImportListByByteBenchHelper.LIZIZ
                        r2 = 5
                        boolean r0 = r0[r2]
                        if (r0 == 0) goto L7a
                        java.lang.Boolean r1 = java.lang.Boolean.TRUE
                        boolean[] r0 = com.ss.android.ugc.aweme.property.bytebench.ExpandFastImportListByByteBenchHelper.LIZ
                        boolean r0 = r0[r2]
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r3, r0)
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                        return r0
                    L7a:
                        java.lang.Boolean r2 = java.lang.Boolean.TRUE
                        java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
                        java.lang.Boolean r0 = java.lang.Boolean.FALSE
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r0)
                        return r0
                    L8b:
                        if (r8 < 0) goto Lc7
                        if (r8 >= r1) goto Lab
                        boolean[] r0 = com.ss.android.ugc.aweme.property.bytebench.ExpandFastImportListByByteBenchHelper.LIZIZ
                        r2 = 2
                        boolean r0 = r0[r2]
                        if (r0 == 0) goto La9
                        java.lang.Boolean r1 = java.lang.Boolean.TRUE
                        boolean[] r0 = com.ss.android.ugc.aweme.property.bytebench.ExpandFastImportListByByteBenchHelper.LIZ
                        boolean r0 = r0[r2]
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r3, r0)
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                        return r0
                    La9:
                        if (r1 > r8) goto Lc7
                    Lab:
                        if (r8 >= r5) goto Lc7
                        boolean[] r0 = com.ss.android.ugc.aweme.property.bytebench.ExpandFastImportListByByteBenchHelper.LIZIZ
                        r2 = 4
                        boolean r0 = r0[r2]
                        if (r0 == 0) goto Lc7
                        java.lang.Boolean r1 = java.lang.Boolean.TRUE
                        boolean[] r0 = com.ss.android.ugc.aweme.property.bytebench.ExpandFastImportListByByteBenchHelper.LIZ
                        boolean r0 = r0[r2]
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r3, r0)
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                        return r0
                    Lc7:
                        java.lang.Boolean r2 = java.lang.Boolean.TRUE
                        java.lang.Integer r1 = java.lang.Integer.valueOf(r4)
                        java.lang.Boolean r0 = java.lang.Boolean.FALSE
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r0)
                        return r0
                    Ld8:
                        java.lang.Boolean r1 = java.lang.Boolean.FALSE
                        r0 = -1
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1108470eqI.LIZ(int, int, int):kotlin.Pair");
                }
            });
            final int iMax = Math.max(1081, ((Number) pair.getFirst()).intValue());
            arrayList.add(new InterfaceC1108460eqH(iMax) { // from class: X.0eqJ
                public final int LIZ;

                {
                    this.LIZ = iMax;
                }

                /* JADX WARN: Removed duplicated region for block: B:23:0x0060  */
                /* JADX WARN: Removed duplicated region for block: B:29:0x007f  */
                /* JADX WARN: Removed duplicated region for block: B:43:0x00cd  */
                /* JADX WARN: Removed duplicated region for block: B:49:0x00ec  */
                @Override // X.InterfaceC1108460eqH
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final kotlin.Pair LIZ(int r8, int r9, int r10) {
                    /*
                        Method dump skipped, instructions count: 298
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1108480eqJ.LIZ(int, int, int):kotlin.Pair");
                }
            });
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Pair pairLIZ = ((InterfaceC1108460eqH) it.next()).LIZ(i, i3, i4);
                    if (((Boolean) pairLIZ.getFirst()).booleanValue()) {
                        C0RK8 c0rk8 = C0RK8.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("fast import video: ");
                        sb.append(i);
                        sb.append('x');
                        sb.append(i2);
                        sb.append(", fps: ");
                        sb.append(i3);
                        sb.append(", fast import -> ");
                        if (((Number) ((Pair) pairLIZ.getSecond()).getFirst()).intValue() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        sb.append(z);
                        ToolsLogUtil.i(c0rk8, "import", StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("fast import video: ");
                        sb2.append(i);
                        sb2.append('x');
                        sb2.append(i2);
                        sb2.append(", fps: ");
                        sb2.append(i3);
                        sb2.append(", fast import -> ");
                        if (((Number) ((Pair) pairLIZ.getSecond()).getFirst()).intValue() == 0) {
                            z2 = true;
                        }
                        sb2.append(z2);
                        StringBuilderCache.release(sb2);
                        return (Pair) pairLIZ.getSecond();
                    }
                }
            }
            return TuplesKt.to(-1, Boolean.FALSE);
        }
        return new Pair(-11004, Boolean.FALSE);
    }
}
