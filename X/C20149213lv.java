package X;

import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.13lv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20149213lv {
    public static final List<String> LIZLLL = Arrays.asList("46000", "46002", "46004", "46007", "46008");
    public static final List<String> LJ = Arrays.asList("46001", "46006", "46009");
    public static final List<String> LJFF = Arrays.asList("46003", "46005", "46011");
    public C20149113lu LIZ;
    public WeakReference<InterfaceC445700HSz> LIZIZ;
    public boolean LIZJ;

    public static int LIZ(int i) {
        if (i == -1) {
            return 1024;
        }
        if (i == 0) {
            return 32;
        }
        if (i == 1) {
            return 8;
        }
        if (i == 2) {
            return 2;
        }
        if (i == 3) {
            return 4;
        }
        if (i != 4) {
            return i != 6 ? 0 : 1;
        }
        return 16;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.13lu] */
    public final void LJ() {
        if (this.LIZ == null) {
            this.LIZ = new InterfaceC445700HSz() { // from class: X.13lu
                @Override // X.InterfaceC445700HSz
                public final /* synthetic */ void LIZIZ(int i, int i2) {
                }

                /* JADX WARN: Removed duplicated region for block: B:40:0x0152  */
                /* JADX WARN: Type inference failed for: r1v18 */
                /* JADX WARN: Type inference failed for: r1v7 */
                /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
                @Override // X.InterfaceC445700HSz
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(int r14, int r15, int r16) {
                    /*
                        Method dump skipped, instructions count: 353
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C20149113lu.LIZ(int, int, int):void");
                }
            };
            this.LIZIZ = new WeakReference<>(this.LIZ);
            C445690HSy.LJFF().LJIIJ(this.LIZIZ);
        }
    }

    public static int LIZJ() {
        Boolean bool;
        if (!PlayerSettingCenter.getTrafficEUPFConfig().LJ()) {
            return -1;
        }
        int iLIZLLL = LIZLLL();
        int i = 1;
        if (iLIZLLL != 1) {
            i = 2;
            if (iLIZLLL != 2) {
                if (iLIZLLL != 4) {
                    i = 0;
                } else {
                    i = 3;
                }
            }
        }
        C20149013lt c20149013ltLIZIZ = LIZIZ(i);
        if (c20149013ltLIZIZ == null || !c20149013ltLIZIZ.LIZLLL() || (bool = c20149013ltLIZIZ.LIZLLL) == null) {
            return -1;
        }
        if (!bool.booleanValue()) {
            return 0;
        }
        return c20149013ltLIZIZ.LIZJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZLLL() {
        /*
            android.app.Application r1 = X.C20059413Tx.LIZ
            java.lang.String r0 = "phone"
            java.lang.Object r7 = r1.getSystemService(r0)
            android.telephony.TelephonyManager r7 = (android.telephony.TelephonyManager) r7
            r2 = 0
            if (r7 == 0) goto L65
            r1 = 102048(0x18ea0, float:1.43E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r7)
            if (r0 != 0) goto L7a
            java.lang.Object[] r8 = new java.lang.Object[r2]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r7, r8)
            if (r0 != 0) goto L7a
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()I"
            r10.<init>(r2, r0)
            r0 = 637277125(0x25fc13c5, float:4.3728428E-16)
            r10.setHashTokenValue(r0)
            r10.psm = r2
            r4 = 102048(0x18ea0, float:1.43E-40)
            java.lang.String r5 = "android/telephony/TelephonyManager"
            java.lang.String r6 = "getSimState"
            java.lang.String r9 = "int"
            com.bytedance.helios.statichook.api.Result r1 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L7a
            java.lang.Object r0 = r1.getReturnValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r1 = r0.intValue()
        L4f:
            r0 = 5
            if (r1 != r0) goto L65
            java.lang.String r0 = "bpea-player_qos_speedup_ISPInfo"
            com.bytedance.bpea.cert.token.TokenCert r0 = com.bytedance.bpea.cert.token.TokenCert.with(r0)
            java.lang.String r1 = com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry.getSimOperator(r7, r0)
            java.util.List<java.lang.String> r0 = X.C20149213lv.LJ
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L66
            r2 = 2
        L65:
            return r2
        L66:
            java.util.List<java.lang.String> r0 = X.C20149213lv.LIZLLL
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L70
            r2 = 1
            return r2
        L70:
            java.util.List<java.lang.String> r0 = X.C20149213lv.LJFF
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L65
            r2 = 4
            return r2
        L7a:
            int r1 = r7.getSimState()
            goto L4f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20149213lv.LIZLLL():int");
    }

    public static C20149013lt LIZIZ(int i) {
        List<C20149013lt> listLIZ = PlayerSettingCenter.getTrafficEUPFConfig().LIZ();
        C20149013lt c20149013lt = null;
        if (!C13QW.LIZ(listLIZ)) {
            for (C20149013lt c20149013lt2 : listLIZ) {
                if (c20149013lt2 != null && c20149013lt2.LIZJ() == i) {
                    c20149013lt = c20149013lt2;
                }
            }
        }
        return c20149013lt;
    }
}
