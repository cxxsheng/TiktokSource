package X;

import android.content.Context;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.lang.ref.WeakReference;

/* renamed from: X.0HSw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C445670HSw extends PhoneStateListener {
    public final TelephonyManager LIZ;
    public final WeakReference<C445690HSy> LIZIZ;

    public static void LIZ(TelephonyManager telephonyManager, C445670HSw c445670HSw, int i) {
        if (HeliosOptimize.shouldSkip(100913, telephonyManager)) {
            telephonyManager.listen(c445670HSw, i);
            return;
        }
        Object[] objArr = {c445670HSw, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(100913, telephonyManager, objArr)) {
            telephonyManager.listen(c445670HSw, i);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/telephony/PhoneStateListener;I)V");
        extraInfo.setHashTokenValue(920146007);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100913, "android/telephony/TelephonyManager", "listen", telephonyManager, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        telephonyManager.listen(c445670HSw, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004e A[RETURN] */
    @Override // android.telephony.PhoneStateListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSignalStrengthsChanged(android.telephony.SignalStrength r12) {
        /*
            r11 = this;
            super.onSignalStrengthsChanged(r12)
            if (r12 == 0) goto L64
            java.lang.ref.WeakReference<X.0HSy> r0 = r11.LIZIZ
            if (r0 == 0) goto L30
            java.lang.Object r9 = r0.get()
            X.0HSy r9 = (X.C445690HSy) r9
        Lf:
            com.ss.ttvideoengine.EngineGlobalConfig r0 = com.ss.ttvideoengine.EngineGlobalConfig.getInstance()
            int r0 = r0.LJIL
            long r2 = (long) r0
            r0 = 1
            boolean r0 = X.C0HKT.LJ(r2, r0)
            r10 = 1
            java.lang.String r8 = "failed to get signalStrength"
            java.lang.String r7 = "TTNetWorkListener"
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/lang/Exception"
            java.lang.String r4 = "osig1str23cha1"
            java.lang.String r3 = "c.s.tt.ttn5"
            r2 = -1
            if (r0 == 0) goto L42
            if (r9 == 0) goto L4f
            goto L32
        L30:
            r9 = 0
            goto Lf
        L32:
            int r1 = r12.getLevel()     // Catch: java.lang.Exception -> L39
            if (r1 != 0) goto L46
            goto L45
        L39:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            com.ss.ttvideoengine.utils.TTVideoEngineLog.e(r7, r8)
            r1 = -1
            goto L46
        L42:
            if (r9 == 0) goto L4f
            goto L4a
        L45:
            r1 = 1
        L46:
            r0 = 6
            r9.LIZIZ(r0, r1)
        L4a:
            int r0 = r9.LIZ
            if (r0 != 0) goto L4f
            return
        L4f:
            int r0 = r12.getLevel()     // Catch: java.lang.Exception -> L58
            if (r0 == 0) goto L56
            r10 = r0
        L56:
            r2 = r10
            goto L5f
        L58:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            com.ss.ttvideoengine.utils.TTVideoEngineLog.e(r7, r8)
        L5f:
            if (r9 == 0) goto L64
            r9.LIZ(r2)
        L64:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C445670HSw.onSignalStrengthsChanged(android.telephony.SignalStrength):void");
    }

    public C445670HSw(Context context, C445690HSy c445690HSy) {
        this.LIZIZ = new WeakReference<>(c445690HSy);
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                return;
            }
            this.LIZ = telephonyManager;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ttn5", "<i", "java/lang/Exception", ProfileManager.VERSION);
            TTVideoEngineLog.e("TTNetWorkListener", "create telephonyManager failed");
            this.LIZ = null;
        }
    }

    @Override // android.telephony.PhoneStateListener
    public final void onDataConnectionStateChanged(int i, int i2) {
        WeakReference<C445690HSy> weakReference;
        C445690HSy c445690HSy;
        super.onDataConnectionStateChanged(i, i2);
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("data connection state changed, state: ");
            sb.append(i);
            sb.append(", networkType: ");
            sb.append(i2);
            TTVideoEngineLog.d("TTNetWorkListener", StringBuilderCache.release(sb));
        }
        if (i == 2 && (weakReference = this.LIZIZ) != null && (c445690HSy = weakReference.get()) != null && c445690HSy.LIZ != 0) {
            c445690HSy.LJIIL(C445690HSy.LIZLLL(i2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.content.Context r16, X.C445670HSw r17, int r18) {
        /*
            r15 = this;
            android.telephony.TelephonyManager r4 = r15.LIZ
            if (r4 == 0) goto L6d
            r11 = r16
            if (r11 == 0) goto L6d
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 31
            r2 = r18
            r3 = r17
            if (r1 < r0) goto L73
            r1 = 102608(0x190d0, float:1.43784E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r11)
            java.lang.String r4 = "android.permission.READ_PHONE_STATE"
            if (r0 != 0) goto L6e
            r0 = 1
            java.lang.Object[] r12 = new java.lang.Object[r0]
            r6 = 0
            r12[r6] = r4
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r11, r12)
            if (r0 != 0) goto L6e
            com.bytedance.helios.statichook.api.HeliosApiHook r7 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r7.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r14 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)I"
            r14.<init>(r6, r0)
            r5 = 920146007(0x36d85057, float:6.4466544E-6)
            java.lang.String r1 = java.lang.String.valueOf(r5)
            java.lang.String r0 = "auto_cert_"
            java.lang.String r0 = r0.concat(r1)
            r14.proxyCallerToken = r0
            r14.setHashTokenValue(r5)
            r14.psm = r6
            r8 = 102608(0x190d0, float:1.43784E-40)
            java.lang.String r9 = "android/content/Context"
            java.lang.String r10 = "checkSelfPermission"
            java.lang.String r13 = "int"
            com.bytedance.helios.statichook.api.Result r1 = r7.preInvoke(r8, r9, r10, r11, r12, r13, r14)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L6e
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
        L66:
            if (r0 != 0) goto L6d
            android.telephony.TelephonyManager r0 = r15.LIZ
            LIZ(r0, r3, r2)
        L6d:
            return
        L6e:
            int r0 = r11.checkSelfPermission(r4)
            goto L66
        L73:
            LIZ(r4, r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C445670HSw.LIZIZ(android.content.Context, X.0HSw, int):void");
    }
}
