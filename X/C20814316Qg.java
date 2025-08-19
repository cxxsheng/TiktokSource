package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Qg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20814316Qg implements InterfaceC1508950pGE {
    public final String LIZ;
    public final ArrayList<C20814816Ql> LIZIZ;
    public C20814816Ql LIZJ;
    public final TransmitHandler LIZLLL;

    public final void LIZIZ() {
        C20814816Ql c20814816Ql = this.LIZJ;
        if (c20814816Ql != null) {
            c20814816Ql.LJ = false;
            String strValueOf = String.valueOf(System.currentTimeMillis());
            c20814816Ql.LJFF = strValueOf;
            C1508910pGA.LJ(C02A9.LIZJ(new C20815016Qn(c20814816Ql.LIZLLL, true, false, strValueOf)), c20814816Ql.LIZJ, c20814816Ql.LIZ);
            InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
            if (interfaceC1912620zlJLJIIIIZZ != null) {
                interfaceC1912620zlJLJIIIIZZ.i("BackInterceptManager", "InterceptControl notifyPageClose");
            }
        }
        this.LIZJ = null;
    }

    public C20814316Qg(String traceSessionId) {
        Intrinsics.checkNotNullParameter(traceSessionId, "traceSessionId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("product_detail_close_intercept_");
        sb.append(traceSessionId);
        this.LIZ = StringBuilderCache.release(sb);
        this.LIZIZ = new ArrayList<>();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BackInterceptManager_<init>_mainHandler");
        this.LIZLLL = transmitHandler;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
    
        r6.add(r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.util.List<java.lang.String> r8) {
        /*
            r7 = this;
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r5 = r8.iterator()
        L9:
            boolean r0 = r5.hasNext()
            r4 = 1
            if (r0 == 0) goto L39
            java.lang.Object r3 = r5.next()
            java.util.ArrayList<X.16Ql> r0 = r7.LIZIZ
            java.util.Iterator r2 = r0.iterator()
            r1 = 0
        L1b:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L35
            java.lang.Object r0 = r2.next()
            X.16Ql r0 = (X.C20814816Ql) r0
            java.lang.String r0 = r0.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L32
            if (r1 < 0) goto L35
            goto L9
        L32:
            int r1 = r1 + 1
            goto L1b
        L35:
            r6.add(r3)
            goto L9
        L39:
            java.util.Iterator r5 = r6.iterator()
        L3d:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L84
            java.lang.Object r1 = r5.next()
            java.lang.String r1 = (java.lang.String) r1
            X.16Ql r3 = new X.16Ql
            java.lang.String r0 = r7.LIZ
            r3.<init>(r0, r1)
            java.lang.String r1 = r3.LIZJ
            java.lang.String r0 = r3.LIZ
            X.C1508910pGA.LJI(r1, r3, r0, r4, r4)
            X.0zlJ r2 = com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt.LJIIIIZZ()
            if (r2 == 0) goto L7e
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "subscribeKey domain="
            r1.append(r0)
            java.lang.String r0 = r3.LIZ
            r1.append(r0)
            java.lang.String r0 = ", componentId="
            r1.append(r0)
            java.lang.String r0 = r3.LIZIZ
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "BackInterceptManager"
            r2.i(r0, r1)
        L7e:
            java.util.ArrayList<X.16Ql> r0 = r7.LIZIZ
            r0.add(r3)
            goto L3d
        L84:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20814316Qg.LIZJ(java.util.List):void");
    }

    @Override // X.InterfaceC1508950pGE
    public final void LIZ(String domain, Object obj, String key, Object obj2) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
        if (interfaceC1912620zlJLJIIIIZZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("valueUpdate domain=");
            sb.append(domain);
            sb.append(", key=");
            sb.append(key);
            sb.append(", value=");
            sb.append(C02A9.LIZJ(obj));
            interfaceC1912620zlJLJIIIIZZ.d("BackInterceptManager", StringBuilderCache.release(sb));
        }
        if (Intrinsics.areEqual(domain, this.LIZ) && (obj instanceof String) && Intrinsics.areEqual(key, "component_list")) {
            final ArrayList arrayList = new ArrayList();
            List listLIZIZ = C02A9.LIZIZ(String[].class, (String) obj);
            if (listLIZIZ != null && (!listLIZIZ.isEmpty())) {
                arrayList.addAll(listLIZIZ);
            }
            if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                LIZJ(arrayList);
            } else {
                this.LIZLLL.post(new Runnable() { // from class: X.16Qq
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZJ(arrayList);
                    }
                });
            }
        }
    }
}
