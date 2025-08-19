package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.poi.toolkit.lifedataboard.LifeDataBoardServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.poi.service.ILifeDataBoardService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Qh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20814416Qh implements InterfaceC1509010pGK {
    public final String LIZ;
    public final ArrayList<C20814916Qm> LIZIZ;
    public C20814916Qm LIZJ;
    public final TransmitHandler LIZLLL;

    public final void LIZIZ() {
        C20814916Qm c20814916Qm = this.LIZJ;
        if (c20814916Qm != null) {
            c20814916Qm.LJ = false;
            ILifeDataBoardService iLifeDataBoardServiceLJIIJ = LifeDataBoardServiceImpl.LJIIJ();
            if (iLifeDataBoardServiceLJIIJ != null) {
                String strValueOf = String.valueOf(System.currentTimeMillis());
                c20814916Qm.LJFF = strValueOf;
                iLifeDataBoardServiceLJIIJ.LJI(C02A9.LIZJ(new C20815116Qo(c20814916Qm.LIZLLL, true, false, strValueOf)), c20814916Qm.LIZJ, c20814916Qm.LIZ);
                ALog.i("BackInterceptManager", "InterceptControl notifyPageClose");
            }
        }
        this.LIZJ = null;
    }

    public C20814416Qh(String traceSessionId) {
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

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        r5.add(r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.util.List<java.lang.String> r10) {
        /*
            r9 = this;
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r4 = r10.iterator()
        L9:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L38
            java.lang.Object r3 = r4.next()
            java.util.ArrayList<X.16Qm> r0 = r9.LIZIZ
            java.util.Iterator r2 = r0.iterator()
            r1 = 0
        L1a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L34
            java.lang.Object r0 = r2.next()
            X.16Qm r0 = (X.C20814916Qm) r0
            java.lang.String r0 = r0.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L31
            if (r1 < 0) goto L34
            goto L9
        L31:
            int r1 = r1 + 1
            goto L1a
        L34:
            r5.add(r3)
            goto L9
        L38:
            java.util.Iterator r2 = r5.iterator()
        L3c:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L85
            java.lang.Object r1 = r2.next()
            java.lang.String r1 = (java.lang.String) r1
            X.16Qm r5 = new X.16Qm
            java.lang.String r0 = r9.LIZ
            r5.<init>(r0, r1)
            com.ss.android.ugc.aweme.poi.service.ILifeDataBoardService r3 = com.bytedance.ies.ugc.aweme.poi.toolkit.lifedataboard.LifeDataBoardServiceImpl.LJIIJ()
            if (r3 == 0) goto L7f
            java.lang.String r4 = r5.LIZJ
            java.lang.String r6 = r5.LIZ
            r7 = 1
            r8 = r7
            r3.LJ(r4, r5, r6, r7, r8)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "subscribeKey domain="
            r1.append(r0)
            java.lang.String r0 = r5.LIZ
            r1.append(r0)
            java.lang.String r0 = ", componentId="
            r1.append(r0)
            java.lang.String r0 = r5.LIZIZ
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "BackInterceptManager"
            com.ss.android.agilelogger.ALog.i(r0, r1)
        L7f:
            java.util.ArrayList<X.16Qm> r0 = r9.LIZIZ
            r0.add(r5)
            goto L3c
        L85:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20814416Qh.LIZJ(java.util.List):void");
    }

    @Override // X.InterfaceC1509010pGK
    public final void LIZ(String domain, Object obj, String key, Object obj2) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("valueUpdate domain=");
        sb.append(domain);
        sb.append(", key=");
        sb.append(key);
        sb.append(", value=");
        sb.append(C02A9.LIZJ(obj));
        ALog.d("BackInterceptManager", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(domain, this.LIZ) && (obj instanceof String) && Intrinsics.areEqual(key, "component_list")) {
            final ArrayList arrayList = new ArrayList();
            List listLIZIZ = C02A9.LIZIZ(String[].class, (String) obj);
            if (listLIZIZ != null && (!listLIZIZ.isEmpty())) {
                arrayList.addAll(listLIZIZ);
            }
            if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                LIZJ(arrayList);
            } else {
                this.LIZLLL.post(new Runnable() { // from class: X.16Qr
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
