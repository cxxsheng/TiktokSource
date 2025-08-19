package com.bytedance.android.ec.hybrid.ui;

import X.C02YO;
import X.C589380MxJ;
import X.C589720Mxr;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;

/* loaded from: classes7.dex */
public final class ECImageCustomDiskCacheHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(104));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(106));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(103));
    public static List<C02YO> LIZLLL;
    public static Triple<Integer, String, String> LJ;

    public static C589720Mxr LIZIZ() {
        return (C589720Mxr) LIZ.getValue();
    }

    public static void LIZJ(int i, String str, String str2) {
        Triple<Integer, String, String> triple;
        Triple<Integer, String, String> triple2;
        if (str != null || str2 != null || ((triple2 = LJ) != null && triple2.getFirst().intValue() == i)) {
            Triple<Integer, String, String> triple3 = LJ;
            if (str == null && str2 == null) {
                triple = null;
            } else {
                triple = new Triple<>(Integer.valueOf(i), str, str2);
            }
            LJ = triple;
            Lazy lazy = ECMallLogUtil.LIZ;
            C589380MxJ c589380MxJ = C589380MxJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setupMallPageInfo, set ");
            sb.append(triple3);
            sb.append(" to ");
            sb.append(LJ);
            ECMallLogUtil.LIZ(c589380MxJ, StringBuilderCache.release(sb));
            return;
        }
        Lazy lazy2 = ECMallLogUtil.LIZ;
        C589380MxJ c589380MxJ2 = C589380MxJ.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setupMallPageInfo, can't set to null, expect = (");
        sb2.append(i);
        sb2.append(", null, null), current = ");
        sb2.append(LJ);
        ECMallLogUtil.LIZ(c589380MxJ2, StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(java.lang.String r14, java.lang.String r15, java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.hybrid.ui.ECImageCustomDiskCacheHelper.LIZ(java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }
}
