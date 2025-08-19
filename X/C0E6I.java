package X;

import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0E6I, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E6I {
    public final C0E72 LIZ = new C0E72(0);
    public final ConcurrentHashMap<String, C0E72> LIZIZ = new ConcurrentHashMap<>();
    public final Map<String, Long> LIZJ = new LinkedHashMap();
    public final Map<String, AtomicInteger> LIZLLL = new LinkedHashMap();
    public final IYaTaInstance LJ;

    public C0E6I(IYaTaInstance iYaTaInstance) {
        this.LJ = iYaTaInstance;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r12, java.util.Map<java.lang.String, ? extends java.lang.Object> r13) {
        /*
            r11 = this;
            com.bytedance.android.ec.yata.common.biz.IYaTaInstance r0 = r11.LJ
            java.lang.String r6 = r0.getBizCode()
            long r4 = java.lang.System.currentTimeMillis()
            r3 = 100
            long r0 = (long) r3
            long r4 = r4 % r0
            r0 = 1
            long r4 = r4 + r0
            com.bytedance.android.ec.yata.common.init.YataSDK r0 = com.bytedance.android.ec.yata.common.init.YataSDK.INSTANCE
            r0.getClass()
            com.bytedance.android.ec.yata.common.init.IYataSdkConfig r0 = com.bytedance.android.ec.yata.common.init.YataSDK.LIZ()
            r7 = r12
            if (r0 == 0) goto L5a
            java.util.Map r2 = r0.LIZIZ()
            if (r2 == 0) goto L5a
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r6)
            r0 = 43
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.Object r0 = r2.get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L5a
            int r1 = r0.intValue()
        L42:
            boolean r0 = com.bytedance.android.ec.yata.common.init.YataSDK.LIZIZ()
            if (r0 != 0) goto L49
            r3 = r1
        L49:
            long r1 = (long) r3
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 > 0) goto L59
            kotlin.jvm.internal.ALambdaS34S2200000_7 r5 = new kotlin.jvm.internal.ALambdaS34S2200000_7
            r9 = 0
            r10 = 0
            r8 = r13
            r5.<init>(r6, r7, r8, r9, r10)
            com.bytedance.android.ec.yata.common.utils.YataThreadExtKt.LIZIZ(r5)
        L59:
            return
        L5a:
            r1 = 100
            goto L42
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0E6I.LIZ(java.lang.String, java.util.Map):void");
    }
}
