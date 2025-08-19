package X;

import android.content.Context;
import android.os.SystemClock;
import android.view.OrientationEventListener;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k8o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1312150k8o {
    public final Context LIZ;
    public final boolean LIZIZ;
    public final C1312170k8q LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public long LJFF;
    public Function0<Unit> LJI;
    public Function0<Unit> LJII;
    public Function0<Boolean> LJIIIIZZ;
    public Function0<Boolean> LJIIIZ;
    public final C1312140k8n LJIIJ;

    /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r11 = this;
            boolean r0 = r11.LIZIZ
            if (r0 != 0) goto L44
            X.0k8q r2 = r11.LIZJ
            android.content.ContentResolver r7 = r2.LIZIZ
            r3 = 100601(0x188f9, float:1.40972E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            if (r0 != 0) goto L4a
            r0 = 1
            java.lang.Object[] r8 = new java.lang.Object[r0]
            r1 = 0
            r8[r1] = r2
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L4a
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/database/ContentObserver;)V"
            r10.<init>(r1, r0)
            r0 = 2093899845(0x7cce6045, float:8.572526E36)
            r10.setHashTokenValue(r0)
            r10.psm = r1
            r4 = 100601(0x188f9, float:1.40972E-40)
            java.lang.String r5 = "android/content/ContentResolver"
            java.lang.String r6 = "unregisterContentObserver"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L4a
        L44:
            X.0k8n r0 = r11.LJIIJ
            r0.disable()
            return
        L4a:
            r7.unregisterContentObserver(r2)
            goto L44
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1312150k8o.LIZ():void");
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0k8n] */
    public C1312150k8o(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = false;
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "TeenOrientationObserveHelper_<init>");
        this.LIZJ = new C1312170k8q(transmitHandler);
        this.LIZLLL = true;
        this.LJ = true;
        this.LJFF = 400L;
        this.LJIIJ = new OrientationEventListener(context) { // from class: X.0k8n
            public long LIZ = -1;
            public long LIZIZ = -1;

            @Override // android.view.OrientationEventListener
            public final void onOrientationChanged(int i) {
                boolean z;
                Function0<Boolean> function0;
                Integer num;
                if (60 <= i && i < 121) {
                    z = true;
                } else {
                    z = false;
                }
                if (z || (240 <= i && i < 301)) {
                    this.LIZJ.LIZLLL = false;
                }
                if (i < 30 || i > 330) {
                    this.LIZJ.LJ = false;
                }
                C1312150k8o c1312150k8o = this.LIZJ;
                if (!c1312150k8o.LIZIZ && ((num = c1312150k8o.LIZJ.LIZ) == null || num.intValue() != 1)) {
                    return;
                }
                C1312150k8o c1312150k8o2 = this.LIZJ;
                Function0<Unit> function02 = c1312150k8o2.LJI;
                if (function02 != null && c1312150k8o2.LIZ.getResources().getConfiguration().orientation != 1) {
                    if (i >= 30 && i <= 330) {
                        this.LIZ = -1L;
                    } else if (this.LIZ == -1) {
                        this.LIZ = SystemClock.elapsedRealtime();
                    } else if (SystemClock.elapsedRealtime() - this.LIZ > c1312150k8o2.LJFF && ((function0 = c1312150k8o2.LJIIIIZZ) == null || function0.invoke().booleanValue())) {
                        function02.invoke();
                        this.LIZ = -1L;
                    }
                }
                C1312150k8o c1312150k8o3 = this.LIZJ;
                Function0<Unit> function03 = c1312150k8o3.LJII;
                if (function03 != null && c1312150k8o3.LIZ.getResources().getConfiguration().orientation != 2) {
                    if (60 <= i && (i < 121 || (240 <= i && i < 301))) {
                        if (this.LIZIZ == -1) {
                            this.LIZIZ = SystemClock.elapsedRealtime();
                            return;
                        }
                        if (SystemClock.elapsedRealtime() - this.LIZIZ <= c1312150k8o3.LJFF) {
                            return;
                        }
                        Function0<Boolean> function04 = c1312150k8o3.LJIIIZ;
                        if (function04 != null && !function04.invoke().booleanValue()) {
                            return;
                        }
                        function03.invoke();
                        this.LIZIZ = -1L;
                        return;
                    }
                    this.LIZIZ = -1L;
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(X.C1312150k8o r12) {
        /*
            boolean r0 = r12.LIZIZ
            if (r0 != 0) goto L71
            X.0k8q r3 = r12.LIZJ
            r3.getClass()
            java.lang.String r6 = "accelerometer_rotation"
            android.content.ContentResolver r0 = r3.LIZIZ     // Catch: android.provider.Settings.SettingNotFoundException -> L18
            int r0 = android.provider.Settings.System.getInt(r0, r6)     // Catch: android.provider.Settings.SettingNotFoundException -> L18
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: android.provider.Settings.SettingNotFoundException -> L18
            r3.LIZ = r0     // Catch: android.provider.Settings.SettingNotFoundException -> L18
            goto L24
        L18:
            r5 = move-exception
            java.lang.String r4 = "c.s.a.u.aw.te.ba.ut.dev17"
            java.lang.String r2 = "regrotsetobs1"
            java.lang.String r1 = "android/provider/Settings$SettingNotFoundException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r2, r1, r0)
        L24:
            android.content.ContentResolver r8 = r3.LIZIZ
            android.net.Uri r2 = android.provider.Settings.System.getUriFor(r6)
            com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier.captureAndSet(r3)
            r5 = 100600(0x188f8, float:1.4097E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r8)
            r1 = 0
            if (r0 != 0) goto L77
            r0 = 3
            java.lang.Object[] r9 = new java.lang.Object[r0]
            r9[r1] = r2
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            r0 = 1
            r9[r0] = r4
            r0 = 2
            r9[r0] = r3
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r8, r9)
            if (r0 != 0) goto L77
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V"
            r11.<init>(r1, r0)
            r0 = -1255491482(0xffffffffb52ab866, float:-6.359827E-7)
            r11.setHashTokenValue(r0)
            r11.psm = r1
            r5 = 100600(0x188f8, float:1.4097E-40)
            java.lang.String r6 = "android/content/ContentResolver"
            java.lang.String r7 = "registerContentObserver"
            java.lang.String r10 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L77
        L71:
            X.0k8n r0 = r12.LJIIJ
            r0.enable()
            return
        L77:
            r8.registerContentObserver(r2, r1, r3)
            goto L71
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1312150k8o.LIZIZ(X.0k8o):void");
    }
}
