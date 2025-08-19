package com.amap.api.mapcore2d;

import android.content.Context;
import android.os.Build;
import android.os.HandlerThread;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellLocation;
import android.telephony.NeighboringCellInfo;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import android.telephony.gsm.GsmCellLocation;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.mark.proxy.DeviceInfoProxy;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes41.dex */
public final class gn {
    public int a;
    public TelephonyManager c;
    public CellLocation e;
    public Context l;
    public gl p;
    public Object q;
    public ArrayList<gm> b = new ArrayList<>();

    /* renamed from: m, reason: collision with root package name */
    public String f5196m = null;
    public ArrayList<gm> n = new ArrayList<>();
    public int o = -113;
    public long d = 0;
    public int r = 0;
    public long s = 0;
    public boolean f = false;
    public PhoneStateListener g = null;
    public String h = null;
    public boolean i = false;
    public StringBuilder j = null;
    public HandlerThread k = null;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5197t = false;
    public Object u = new Object();

    public class a extends TransmitHandlerThread {
        public CallbackRunnable _d_p;

        public a(String str) {
            super(str);
        }

        public final void com_amap_api_mapcore2d_gn$a_fork_by_async_onLooperPrepared() {
            try {
                super.onLooperPrepared();
                synchronized (gn.this.u) {
                    if (!gn.this.f5197t) {
                        gn.this.k();
                    }
                }
            } catch (Throwable unused) {
            }
        }

        @Override // android.os.HandlerThread
        public final void onLooperPrepared() {
            try {
                StackCarrier.replay((IContextGetter) this);
                com_amap_api_mapcore2d_gn$a_fork_by_async_onLooperPrepared();
            } finally {
                StackCarrier.restore((IContextGetter) this);
            }
        }

        @Override // com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2, android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
        public final void run() {
            try {
                try {
                    super.run();
                } catch (Throwable unused) {
                    DeviceInfoProxy.listen(gn.this.c, gn.this.g, 0, TokenCert.with("bpea-auto_create_com_amap_api_mapcore2d_gn$a_run_android_telephony_TelephonyManager_listen"));
                    gn.this.g = null;
                    quit();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public gn(Context context) {
        this.c = null;
        this.p = null;
        this.l = context;
        this.c = (TelephonyManager) gy.a(context, "phone");
        j();
        this.p = new gl();
    }

    private CellLocation a(Object obj, String str, Object... objArr) {
        CellLocation cellLocation;
        if (obj == null) {
            return null;
        }
        try {
            Object objA = gw.a(obj, str, objArr);
            cellLocation = objA != null ? (CellLocation) objA : null;
        } catch (Throwable unused) {
        }
        if (b(cellLocation)) {
            return cellLocation;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0076 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v6, types: [com.amap.api.mapcore2d.gm] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [android.telephony.cdma.CdmaCellLocation] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.telephony.CellLocation a(java.util.List<android.telephony.CellInfo> r12) {
        /*
            r11 = this;
            r4 = 0
            if (r12 == 0) goto La6
            boolean r0 = r12.isEmpty()
            if (r0 != 0) goto La6
            r3 = 0
        La:
            int r0 = r12.size()
            if (r3 >= r0) goto L73
            java.lang.Object r2 = r12.get(r3)
            android.telephony.CellInfo r2 = (android.telephony.CellInfo) r2
            if (r2 == 0) goto L70
            boolean r1 = r2.isRegistered()     // Catch: java.lang.Throwable -> L70
            boolean r0 = r2 instanceof android.telephony.CellInfoCdma     // Catch: java.lang.Throwable -> L70
            if (r0 == 0) goto L31
            android.telephony.CellInfoCdma r2 = (android.telephony.CellInfoCdma) r2     // Catch: java.lang.Throwable -> L70
            android.telephony.CellIdentityCdma r0 = r2.getCellIdentity()     // Catch: java.lang.Throwable -> L70
            boolean r0 = a(r0)     // Catch: java.lang.Throwable -> L70
            if (r0 == 0) goto L70
            com.amap.api.mapcore2d.gm r3 = r11.a(r2, r1)     // Catch: java.lang.Throwable -> L70
            goto L74
        L31:
            boolean r0 = r2 instanceof android.telephony.CellInfoGsm     // Catch: java.lang.Throwable -> L70
            if (r0 == 0) goto L46
            android.telephony.CellInfoGsm r2 = (android.telephony.CellInfoGsm) r2     // Catch: java.lang.Throwable -> L70
            android.telephony.CellIdentityGsm r0 = r2.getCellIdentity()     // Catch: java.lang.Throwable -> L70
            boolean r0 = a(r0)     // Catch: java.lang.Throwable -> L70
            if (r0 == 0) goto L70
            com.amap.api.mapcore2d.gm r3 = a(r2, r1)     // Catch: java.lang.Throwable -> L70
            goto L74
        L46:
            boolean r0 = r2 instanceof android.telephony.CellInfoWcdma     // Catch: java.lang.Throwable -> L70
            if (r0 == 0) goto L5b
            android.telephony.CellInfoWcdma r2 = (android.telephony.CellInfoWcdma) r2     // Catch: java.lang.Throwable -> L70
            android.telephony.CellIdentityWcdma r0 = r2.getCellIdentity()     // Catch: java.lang.Throwable -> L70
            boolean r0 = a(r0)     // Catch: java.lang.Throwable -> L70
            if (r0 == 0) goto L70
            com.amap.api.mapcore2d.gm r3 = a(r2, r1)     // Catch: java.lang.Throwable -> L70
            goto L74
        L5b:
            boolean r0 = r2 instanceof android.telephony.CellInfoLte     // Catch: java.lang.Throwable -> L70
            if (r0 == 0) goto L73
            android.telephony.CellInfoLte r2 = (android.telephony.CellInfoLte) r2     // Catch: java.lang.Throwable -> L70
            android.telephony.CellIdentityLte r0 = r2.getCellIdentity()     // Catch: java.lang.Throwable -> L70
            boolean r0 = a(r0)     // Catch: java.lang.Throwable -> L70
            if (r0 == 0) goto L70
            com.amap.api.mapcore2d.gm r3 = a(r2, r1)     // Catch: java.lang.Throwable -> L70
            goto L74
        L70:
            int r3 = r3 + 1
            goto La
        L73:
            r3 = r4
        L74:
            if (r3 == 0) goto L9e
            int r1 = r3.k     // Catch: java.lang.Throwable -> La0
            r0 = 2
            if (r1 != r0) goto L8e
            android.telephony.cdma.CdmaCellLocation r5 = new android.telephony.cdma.CdmaCellLocation     // Catch: java.lang.Throwable -> La0
            r5.<init>()     // Catch: java.lang.Throwable -> La0
            int r6 = r3.i     // Catch: java.lang.Throwable -> La1
            int r7 = r3.e     // Catch: java.lang.Throwable -> La1
            int r8 = r3.f     // Catch: java.lang.Throwable -> La1
            int r9 = r3.g     // Catch: java.lang.Throwable -> La1
            int r10 = r3.h     // Catch: java.lang.Throwable -> La1
            r5.setCellLocationData(r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> La1
            goto La1
        L8e:
            android.telephony.gsm.GsmCellLocation r2 = new android.telephony.gsm.GsmCellLocation     // Catch: java.lang.Throwable -> La0
            r2.<init>()     // Catch: java.lang.Throwable -> La0
            int r1 = r3.c     // Catch: java.lang.Throwable -> L9b
            int r0 = r3.d     // Catch: java.lang.Throwable -> L9b
            r2.setLacAndCid(r1, r0)     // Catch: java.lang.Throwable -> L9b
            goto La3
        L9b:
            r5 = r4
            r4 = r2
            goto La1
        L9e:
            r2 = r4
            goto La3
        La0:
            r5 = r4
        La1:
            r2 = r4
            r4 = r5
        La3:
            if (r4 != 0) goto La6
            return r2
        La6:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.mapcore2d.gn.a(java.util.List):android.telephony.CellLocation");
    }

    public static gm a(int i, boolean z, int i2, int i3, int i4, int i5, int i6) {
        gm gmVar = new gm(i, z);
        gmVar.a = i2;
        gmVar.b = i3;
        gmVar.c = i4;
        gmVar.d = i5;
        gmVar.j = i6;
        return gmVar;
    }

    private gm a(CellInfoCdma cellInfoCdma, boolean z) {
        int i;
        CellIdentityCdma cellIdentity = cellInfoCdma.getCellIdentity();
        String[] strArrA = gy.a(this.c);
        int i2 = 0;
        try {
            i = Integer.parseInt(strArrA[0]);
            try {
                i2 = Integer.parseInt(strArrA[1]);
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            i = 0;
        }
        gm gmVarA = a(2, z, i, i2, 0, 0, cellInfoCdma.getCellSignalStrength().getCdmaDbm());
        gmVarA.g = cellIdentity.getSystemId();
        gmVarA.h = cellIdentity.getNetworkId();
        gmVarA.i = cellIdentity.getBasestationId();
        gmVarA.e = cellIdentity.getLatitude();
        gmVarA.f = cellIdentity.getLongitude();
        return gmVarA;
    }

    public static gm a(CellInfoGsm cellInfoGsm, boolean z) {
        CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
        return a(1, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getLac(), cellIdentity.getCid(), cellInfoGsm.getCellSignalStrength().getDbm());
    }

    public static gm a(CellInfoLte cellInfoLte, boolean z) {
        CellIdentityLte cellIdentity = cellInfoLte.getCellIdentity();
        gm gmVarA = a(3, z, cellIdentity.getMcc(), cellIdentity.getMnc(), com_amap_api_mapcore2d_gn_1985278641_android_telephony_CellIdentityLte_getTac(cellIdentity), cellIdentity.getCi(), cellInfoLte.getCellSignalStrength().getDbm());
        gmVarA.o = cellIdentity.getPci();
        return gmVarA;
    }

    public static gm a(CellInfoWcdma cellInfoWcdma, boolean z) {
        CellIdentityWcdma cellIdentity = cellInfoWcdma.getCellIdentity();
        gm gmVarA = a(4, z, cellIdentity.getMcc(), cellIdentity.getMnc(), cellIdentity.getLac(), cellIdentity.getCid(), cellInfoWcdma.getCellSignalStrength().getDbm());
        gmVarA.o = cellIdentity.getPsc();
        return gmVarA;
    }

    public static gm a(NeighboringCellInfo neighboringCellInfo, String[] strArr) {
        try {
            gm gmVar = new gm(1, false);
            gmVar.a = Integer.parseInt(strArr[0]);
            gmVar.b = Integer.parseInt(strArr[1]);
            gmVar.c = gw.b(neighboringCellInfo, "getLac", new Object[0]);
            gmVar.d = neighboringCellInfo.getCid();
            gmVar.j = gy.a(neighboringCellInfo.getRssi());
            return gmVar;
        } catch (Throwable th) {
            gu.a(th, "CgiManager", "getGsm");
            return null;
        }
    }

    private void a(CellLocation cellLocation, String[] strArr) {
        List<NeighboringCellInfo> list;
        gm gmVarA;
        if (cellLocation == null || this.c == null) {
            return;
        }
        this.b.clear();
        if (b(cellLocation)) {
            this.a = 1;
            this.b.add(c(cellLocation, strArr));
            if (Build.VERSION.SDK_INT > 28 || (list = (List) gw.a(this.c, "getNeighboringCellInfo", new Object[0])) == null || list.isEmpty()) {
                return;
            }
            for (NeighboringCellInfo neighboringCellInfo : list) {
                if (neighboringCellInfo != null && a(neighboringCellInfo.getLac(), neighboringCellInfo.getCid()) && (gmVarA = a(neighboringCellInfo, strArr)) != null && !this.b.contains(gmVarA)) {
                    this.b.add(gmVarA);
                }
            }
        }
    }

    public static boolean a(int i) {
        return i > 0 && i <= 15;
    }

    public static boolean a(int i, int i2) {
        return (i == -1 || i == 0 || i > 65535 || i2 == -1 || i2 == 0 || i2 == 65535 || i2 >= 268435455) ? false : true;
    }

    public static boolean a(CellIdentityCdma cellIdentityCdma) {
        return cellIdentityCdma != null && cellIdentityCdma.getSystemId() > 0 && cellIdentityCdma.getNetworkId() >= 0 && cellIdentityCdma.getBasestationId() >= 0;
    }

    public static boolean a(CellIdentityGsm cellIdentityGsm) {
        return cellIdentityGsm != null && c(cellIdentityGsm.getLac()) && d(cellIdentityGsm.getCid());
    }

    public static boolean a(CellIdentityLte cellIdentityLte) {
        return cellIdentityLte != null && c(m190xca21b2be(cellIdentityLte)) && d(cellIdentityLte.getCi());
    }

    public static boolean a(CellIdentityWcdma cellIdentityWcdma) {
        return cellIdentityWcdma != null && c(cellIdentityWcdma.getLac()) && d(cellIdentityWcdma.getCid());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i) {
        ArrayList<gm> arrayList;
        if (i == -113) {
            this.o = -113;
            return;
        }
        this.o = i;
        int i2 = this.a;
        if ((i2 != 1 && i2 != 2) || (arrayList = this.b) == null || arrayList.isEmpty()) {
            return;
        }
        try {
            this.b.get(0).j = this.o;
        } catch (Throwable unused) {
        }
    }

    private void b(CellLocation cellLocation, String[] strArr) {
        if (cellLocation == null) {
            return;
        }
        this.b.clear();
        if (gy.c() < 5) {
            return;
        }
        try {
            boolean z = true;
            if (this.q != null) {
                try {
                    Field declaredField = cellLocation.getClass().getDeclaredField("mGsmCellLoc");
                    if (!declaredField.isAccessible()) {
                        declaredField.setAccessible(true);
                    }
                    GsmCellLocation gsmCellLocation = (GsmCellLocation) declaredField.get(cellLocation);
                    if (gsmCellLocation != null && b(gsmCellLocation)) {
                        a(gsmCellLocation, strArr);
                        return;
                    }
                } catch (Throwable unused) {
                }
            }
            if (b(cellLocation)) {
                this.a = 2;
                gm gmVar = new gm(2, true);
                gmVar.a = Integer.parseInt(strArr[0]);
                gmVar.b = Integer.parseInt(strArr[1]);
                gmVar.g = gw.b(cellLocation, "getSystemId", new Object[0]);
                gmVar.h = gw.b(cellLocation, "getNetworkId", new Object[0]);
                gmVar.i = gw.b(cellLocation, "getBaseStationId", new Object[0]);
                gmVar.j = this.o;
                gmVar.e = gw.b(cellLocation, "getBaseStationLatitude", new Object[0]);
                int iB = gw.b(cellLocation, "getBaseStationLongitude", new Object[0]);
                gmVar.f = iB;
                int i = gmVar.e;
                if (i != iB || i <= 0) {
                    z = false;
                    if (i >= 0) {
                        if (iB >= 0 || i == Integer.MAX_VALUE || iB == Integer.MAX_VALUE || z) {
                        }
                    }
                    gmVar.e = 0;
                    gmVar.f = 0;
                } else if (iB >= 0) {
                    gmVar.e = 0;
                    gmVar.f = 0;
                } else {
                    gmVar.e = 0;
                    gmVar.f = 0;
                }
                if (this.b.contains(gmVar)) {
                    return;
                }
                this.b.add(gmVar);
            }
        } catch (Throwable th) {
            gu.a(th, "CgiManager", "hdlCdmaLocChange");
        }
    }

    private boolean b(CellLocation cellLocation) {
        boolean zA = a(cellLocation);
        if (!zA) {
            this.a = 0;
        }
        return zA;
    }

    private int c(CellLocation cellLocation) {
        int i = 0;
        if (this.i || cellLocation == null) {
            return 0;
        }
        if (cellLocation instanceof GsmCellLocation) {
            return 1;
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.telephony.cdma.CdmaCellLocation");
            i = 2;
            return 2;
        } catch (Throwable th) {
            gu.a(th, "Utils", "getCellLocT");
            return i;
        }
    }

    private gm c(CellLocation cellLocation, String[] strArr) {
        GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
        gm gmVar = new gm(1, true);
        gmVar.a = gy.d(strArr[0]);
        gmVar.b = gy.d(strArr[1]);
        gmVar.c = com_amap_api_mapcore2d_gn_1785593278_android_telephony_gsm_GsmCellLocation_getLac(gsmCellLocation);
        gmVar.d = com_amap_api_mapcore2d_gn_1785593278_android_telephony_gsm_GsmCellLocation_getCid(gsmCellLocation);
        gmVar.j = this.o;
        return gmVar;
    }

    public static boolean c(int i) {
        return (i == -1 || i == 0 || i > 65535) ? false : true;
    }

    /* renamed from: com_amap_api_mapcore2d_gn_-147944881_android_telephony_CellIdentityLte_getTac, reason: not valid java name */
    public static int m190xca21b2be(CellIdentityLte cellIdentityLte) {
        if (HeliosOptimize.shouldSkip(102016, cellIdentityLte)) {
            return cellIdentityLte.getTac();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102016, cellIdentityLte, objArr)) {
            return cellIdentityLte.getTac();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(-147944881);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102016, "android/telephony/CellIdentityLte", "getTac", cellIdentityLte, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102016, "android/telephony/CellIdentityLte", "getTac", cellIdentityLte, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int tac = cellIdentityLte.getTac();
        heliosApiHook.postInvoke(102016, "android/telephony/CellIdentityLte", "getTac", cellIdentityLte, objArr, Integer.valueOf(tac), extraInfo, true);
        return tac;
    }

    public static int com_amap_api_mapcore2d_gn_1785593278_android_telephony_gsm_GsmCellLocation_getCid(GsmCellLocation gsmCellLocation) {
        if (HeliosOptimize.shouldSkip(100906, gsmCellLocation)) {
            return gsmCellLocation.getCid();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100906, gsmCellLocation, objArr)) {
            return gsmCellLocation.getCid();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(1785593278);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100906, "android/telephony/gsm/GsmCellLocation", "getCid", gsmCellLocation, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : gsmCellLocation.getCid();
    }

    public static int com_amap_api_mapcore2d_gn_1785593278_android_telephony_gsm_GsmCellLocation_getLac(GsmCellLocation gsmCellLocation) {
        if (HeliosOptimize.shouldSkip(100907, gsmCellLocation)) {
            return gsmCellLocation.getLac();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100907, gsmCellLocation, objArr)) {
            return gsmCellLocation.getLac();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(1785593278);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100907, "android/telephony/gsm/GsmCellLocation", "getLac", gsmCellLocation, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : gsmCellLocation.getLac();
    }

    public static int com_amap_api_mapcore2d_gn_1985278641_android_telephony_CellIdentityLte_getTac(CellIdentityLte cellIdentityLte) {
        if (HeliosOptimize.shouldSkip(102016, cellIdentityLte)) {
            return cellIdentityLte.getTac();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102016, cellIdentityLte, objArr)) {
            return cellIdentityLte.getTac();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(1985278641);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102016, "android/telephony/CellIdentityLte", "getTac", cellIdentityLte, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102016, "android/telephony/CellIdentityLte", "getTac", cellIdentityLte, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int tac = cellIdentityLte.getTac();
        heliosApiHook.postInvoke(102016, "android/telephony/CellIdentityLte", "getTac", cellIdentityLte, objArr, Integer.valueOf(tac), extraInfo, true);
        return tac;
    }

    public static int com_amap_api_mapcore2d_gn_43170239_android_telephony_gsm_GsmCellLocation_getCid(GsmCellLocation gsmCellLocation) {
        if (HeliosOptimize.shouldSkip(100906, gsmCellLocation)) {
            return gsmCellLocation.getCid();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100906, gsmCellLocation, objArr)) {
            return gsmCellLocation.getCid();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(43170239);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100906, "android/telephony/gsm/GsmCellLocation", "getCid", gsmCellLocation, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : gsmCellLocation.getCid();
    }

    public static int com_amap_api_mapcore2d_gn_43170239_android_telephony_gsm_GsmCellLocation_getLac(GsmCellLocation gsmCellLocation) {
        if (HeliosOptimize.shouldSkip(100907, gsmCellLocation)) {
            return gsmCellLocation.getLac();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100907, gsmCellLocation, objArr)) {
            return gsmCellLocation.getLac();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()I");
        extraInfo.setHashTokenValue(43170239);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100907, "android/telephony/gsm/GsmCellLocation", "getLac", gsmCellLocation, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : gsmCellLocation.getLac();
    }

    public static boolean d(int i) {
        return (i == -1 || i == 0 || i == 65535 || i >= 268435455) ? false : true;
    }

    private void j() {
        Object objA;
        TelephonyManager telephonyManager = this.c;
        if (telephonyManager == null) {
            return;
        }
        try {
            this.a = c(DeviceInfoProxy.getCellLocation(telephonyManager, TokenCert.with("bpea-auto_create_com_amap_api_mapcore2d_gn_j_android_telephony_TelephonyManager_getCellLocation")));
        } catch (SecurityException e) {
            this.h = e.getMessage();
        } catch (Throwable th) {
            this.h = null;
            gu.a(th, "CgiManager", "CgiManager");
            this.a = 0;
        }
        try {
            int iU = u();
            this.r = iU;
            if (iU != 1) {
                objA = gy.a(iU != 2 ? this.l : this.l, "phone2");
            } else {
                objA = gy.a(this.l, "phone_msim");
            }
            this.q = objA;
        } catch (Throwable unused) {
        }
        if (this.k == null) {
            a aVar = new a("listenerPhoneStateThread");
            this.k = aVar;
            ThreadMethodProxy.start(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        int iB;
        this.g = new PhoneStateListener() { // from class: com.amap.api.mapcore2d.gn.1
            @Override // android.telephony.PhoneStateListener
            public final void onCellLocationChanged(CellLocation cellLocation) {
                Object[] objArr = {cellLocation};
                if (!(HeliosOptimize.shouldSkip(100911, this, objArr) | HeliosOptimize.shouldSkip(100911, this))) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/telephony/CellLocation;)V");
                    extraInfo.setHashTokenValue(1143076869);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(100911, "com/amap/api/mapcore2d/gn$1", "onCellLocationChanged", this, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
                try {
                    if (gn.this.a(cellLocation)) {
                        gn gnVar = gn.this;
                        gnVar.e = cellLocation;
                        gnVar.f = true;
                        gnVar.s = gy.b();
                    }
                } catch (Throwable unused) {
                }
            }

            @Override // android.telephony.PhoneStateListener
            public final void onServiceStateChanged(ServiceState serviceState) {
                Object[] objArr = {serviceState};
                if (!(HeliosOptimize.shouldSkip(100923, this, objArr) | HeliosOptimize.shouldSkip(100923, this))) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/telephony/ServiceState;)V");
                    extraInfo.setHashTokenValue(-799092997);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(100923, "com/amap/api/mapcore2d/gn$1", "onServiceStateChanged", this, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
                try {
                    int state = serviceState.getState();
                    if (state == 0) {
                        gn.this.f();
                    } else if (state == 1) {
                        gn.this.h();
                    }
                } catch (Throwable unused) {
                }
            }

            @Override // android.telephony.PhoneStateListener
            public final void onSignalStrengthChanged(int i) {
                try {
                    int i2 = gn.this.a;
                    gn.this.b((i2 == 1 || i2 == 2) ? gy.a(i) : -113);
                } catch (Throwable unused) {
                }
            }

            @Override // android.telephony.PhoneStateListener
            public final void onSignalStrengthsChanged(SignalStrength signalStrength) {
                if (signalStrength == null) {
                    return;
                }
                try {
                    int i = gn.this.a;
                    gn.this.b(i != 1 ? i != 2 ? -113 : signalStrength.getCdmaDbm() : gy.a(signalStrength.getGsmSignalStrength()));
                } catch (Throwable unused) {
                }
            }
        };
        try {
            iB = gw.b("android.telephony.PhoneStateListener", gy.c() < 7 ? "LISTEN_SIGNAL_STRENGTH" : "LISTEN_SIGNAL_STRENGTHS");
        } catch (Throwable unused) {
            iB = 0;
        }
        if (iB == 0) {
            try {
                DeviceInfoProxy.listen(this.c, this.g, 16, TokenCert.with("bpea-auto_create_com_amap_api_mapcore2d_gn_k_android_telephony_TelephonyManager_listen"));
            } catch (Throwable unused2) {
            }
        } else {
            try {
                DeviceInfoProxy.listen(this.c, this.g, iB | 16, TokenCert.with("bpea-auto_create_com_amap_api_mapcore2d_gn_k_android_telephony_TelephonyManager_listen"));
            } catch (Throwable unused3) {
            }
        }
    }

    private CellLocation l() {
        TelephonyManager telephonyManager = this.c;
        if (telephonyManager != null) {
            try {
                CellLocation cellLocation = DeviceInfoProxy.getCellLocation(telephonyManager, TokenCert.with("bpea-auto_create_com_amap_api_mapcore2d_gn_l_android_telephony_TelephonyManager_getCellLocation"));
                this.h = null;
                if (b(cellLocation)) {
                    this.e = cellLocation;
                    return cellLocation;
                }
            } catch (SecurityException e) {
                this.h = e.getMessage();
                return null;
            } catch (Throwable th) {
                this.h = null;
                gu.a(th, "CgiManager", "getCellLocation");
            }
        }
        return null;
    }

    private boolean m() {
        return !this.i && gy.b() - this.d >= ImSdkSlowDbOpCostLimitSettings.DEFAULT;
    }

    private void n() {
        h();
    }

    private void o() {
        int iD = d();
        if (iD == 1) {
            if (this.b.isEmpty()) {
                this.a = 0;
            }
        } else if (iD == 2 && this.b.isEmpty()) {
            this.a = 0;
        }
    }

    private void p() {
        if (!this.i && this.c != null) {
            CellLocation cellLocationQ = q();
            if (!b(cellLocationQ)) {
                cellLocationQ = r();
            }
            if (b(cellLocationQ)) {
                this.e = cellLocationQ;
                this.s = gy.b();
            } else if (gy.b() - this.s > 60000) {
                this.e = null;
                this.b.clear();
                this.n.clear();
            }
        }
        CellLocation cellLocation = this.e;
        this.f = true;
        if (b(cellLocation)) {
            String[] strArrA = gy.a(this.c);
            int iC = c(this.e);
            if (iC == 1) {
                a(this.e, strArrA);
            } else if (iC == 2) {
                b(this.e, strArrA);
            }
        }
        try {
            if (gy.c() >= 18) {
                t();
            }
        } catch (Throwable unused) {
        }
        TelephonyManager telephonyManager = this.c;
        if (telephonyManager != null) {
            String networkOperator = telephonyManager.getNetworkOperator();
            this.f5196m = networkOperator;
            if (TextUtils.isEmpty(networkOperator)) {
                return;
            }
            this.a |= 8;
        }
    }

    private CellLocation q() {
        TelephonyManager telephonyManager = this.c;
        CellLocation cellLocationA = null;
        if (telephonyManager == null) {
            return null;
        }
        CellLocation cellLocationL = l();
        if (b(cellLocationL)) {
            return cellLocationL;
        }
        if (gy.c() >= 18) {
            try {
                cellLocationA = a(DeviceInfoProxy.getAllCellInfo(telephonyManager, TokenCert.with("bpea-auto_create_com_amap_api_mapcore2d_gn_q_android_telephony_TelephonyManager_getAllCellInfo")));
            } catch (SecurityException e) {
                this.h = e.getMessage();
            }
        }
        if (cellLocationA != null) {
            return cellLocationA;
        }
        CellLocation cellLocationA2 = a(telephonyManager, "getCellLocationExt", 1);
        return cellLocationA2 != null ? cellLocationA2 : a(telephonyManager, "getCellLocationGemini", 1);
    }

    private CellLocation r() {
        Object obj = this.q;
        CellLocation cellLocationA = null;
        if (obj == null) {
            return null;
        }
        try {
            Class<?> clsS = s();
            if (clsS.isInstance(obj)) {
                Object objCast = clsS.cast(obj);
                CellLocation cellLocationA2 = a(objCast, "getCellLocation", new Object[0]);
                if (cellLocationA2 != null) {
                    return cellLocationA2;
                }
                CellLocation cellLocationA3 = a(objCast, "getCellLocation", 1);
                if (cellLocationA3 != null) {
                    return cellLocationA3;
                }
                CellLocation cellLocationA4 = a(objCast, "getCellLocationGemini", 1);
                if (cellLocationA4 != null) {
                    return cellLocationA4;
                }
                cellLocationA = a(objCast, "getAllCellInfo", 1);
                if (cellLocationA != null) {
                    return cellLocationA;
                }
            }
        } catch (Throwable th) {
            gu.a(th, "CgiManager", "getSim2Cgi");
        }
        return cellLocationA;
    }

    private Class<?> s() {
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        int i = this.r;
        Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass = null;
        try {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(systemClassLoader, i != 0 ? i != 1 ? i != 2 ? null : "android.telephony.TelephonyManager2" : "android.telephony.MSimTelephonyManager" : "android.telephony.TelephonyManager");
            return clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass;
        } catch (Throwable th) {
            gu.a(th, "CgiManager", "getSim2TmClass");
            return clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void t() {
        /*
            r10 = this;
            android.telephony.TelephonyManager r2 = r10.c
            if (r2 != 0) goto L5
            return
        L5:
            java.util.ArrayList<com.amap.api.mapcore2d.gm> r7 = r10.n
            com.amap.api.mapcore2d.gl r6 = r10.p
            r1 = 0
            java.lang.String r0 = "bpea-auto_create_com_amap_api_mapcore2d_gn_t_android_telephony_TelephonyManager_getAllCellInfo"
            com.bytedance.bpea.cert.token.TokenCert r0 = com.bytedance.bpea.cert.token.TokenCert.with(r0)     // Catch: java.lang.SecurityException -> L17
            java.util.List r9 = com.bytedance.helios.mark.proxy.DeviceInfoProxy.getAllCellInfo(r2, r0)     // Catch: java.lang.SecurityException -> L17
            r10.h = r1     // Catch: java.lang.SecurityException -> L1a
            goto L21
        L17:
            r0 = move-exception
            r9 = r1
            goto L1b
        L1a:
            r0 = move-exception
        L1b:
            java.lang.String r0 = r0.getMessage()
            r10.h = r0
        L21:
            if (r9 == 0) goto Lbf
            int r8 = r9.size()
            if (r8 == 0) goto Lbf
            if (r7 == 0) goto L2e
            r7.clear()
        L2e:
            r5 = 0
        L2f:
            if (r5 >= r8) goto Lbf
            java.lang.Object r4 = r9.get(r5)
            android.telephony.CellInfo r4 = (android.telephony.CellInfo) r4
            if (r4 == 0) goto Lbb
            boolean r1 = r4.isRegistered()     // Catch: java.lang.Throwable -> Lbb
            boolean r0 = r4 instanceof android.telephony.CellInfoCdma     // Catch: java.lang.Throwable -> Lbb
            r2 = 65535(0xffff, double:3.23786E-319)
            if (r0 == 0) goto L64
            android.telephony.CellInfoCdma r4 = (android.telephony.CellInfoCdma) r4     // Catch: java.lang.Throwable -> Lbb
            android.telephony.CellIdentityCdma r0 = r4.getCellIdentity()     // Catch: java.lang.Throwable -> Lbb
            boolean r0 = a(r0)     // Catch: java.lang.Throwable -> Lbb
            if (r0 == 0) goto Lbb
            com.amap.api.mapcore2d.gm r4 = r10.a(r4, r1)     // Catch: java.lang.Throwable -> Lbb
            long r0 = r6.a(r4)     // Catch: java.lang.Throwable -> Lbb
            long r0 = java.lang.Math.min(r2, r0)     // Catch: java.lang.Throwable -> Lbb
        L5c:
            int r2 = (int) r0     // Catch: java.lang.Throwable -> Lbb
            short r0 = (short) r2     // Catch: java.lang.Throwable -> Lbb
            r4.l = r0     // Catch: java.lang.Throwable -> Lbb
            r7.add(r4)     // Catch: java.lang.Throwable -> Lbb
            goto Lbb
        L64:
            boolean r0 = r4 instanceof android.telephony.CellInfoGsm     // Catch: java.lang.Throwable -> Lbb
            if (r0 == 0) goto L81
            android.telephony.CellInfoGsm r4 = (android.telephony.CellInfoGsm) r4     // Catch: java.lang.Throwable -> Lbb
            android.telephony.CellIdentityGsm r0 = r4.getCellIdentity()     // Catch: java.lang.Throwable -> Lbb
            boolean r0 = a(r0)     // Catch: java.lang.Throwable -> Lbb
            if (r0 == 0) goto Lbb
            com.amap.api.mapcore2d.gm r4 = a(r4, r1)     // Catch: java.lang.Throwable -> Lbb
            long r0 = r6.a(r4)     // Catch: java.lang.Throwable -> Lbb
            long r0 = java.lang.Math.min(r2, r0)     // Catch: java.lang.Throwable -> Lbb
            goto L5c
        L81:
            boolean r0 = r4 instanceof android.telephony.CellInfoWcdma     // Catch: java.lang.Throwable -> Lbb
            if (r0 == 0) goto L9e
            android.telephony.CellInfoWcdma r4 = (android.telephony.CellInfoWcdma) r4     // Catch: java.lang.Throwable -> Lbb
            android.telephony.CellIdentityWcdma r0 = r4.getCellIdentity()     // Catch: java.lang.Throwable -> Lbb
            boolean r0 = a(r0)     // Catch: java.lang.Throwable -> Lbb
            if (r0 == 0) goto Lbb
            com.amap.api.mapcore2d.gm r4 = a(r4, r1)     // Catch: java.lang.Throwable -> Lbb
            long r0 = r6.a(r4)     // Catch: java.lang.Throwable -> Lbb
            long r0 = java.lang.Math.min(r2, r0)     // Catch: java.lang.Throwable -> Lbb
            goto L5c
        L9e:
            boolean r0 = r4 instanceof android.telephony.CellInfoLte     // Catch: java.lang.Throwable -> Lbb
            if (r0 == 0) goto Lbb
            android.telephony.CellInfoLte r4 = (android.telephony.CellInfoLte) r4     // Catch: java.lang.Throwable -> Lbb
            android.telephony.CellIdentityLte r0 = r4.getCellIdentity()     // Catch: java.lang.Throwable -> Lbb
            boolean r0 = a(r0)     // Catch: java.lang.Throwable -> Lbb
            if (r0 == 0) goto Lbb
            com.amap.api.mapcore2d.gm r4 = a(r4, r1)     // Catch: java.lang.Throwable -> Lbb
            long r0 = r6.a(r4)     // Catch: java.lang.Throwable -> Lbb
            long r0 = java.lang.Math.min(r2, r0)     // Catch: java.lang.Throwable -> Lbb
            goto L5c
        Lbb:
            int r5 = r5 + 1
            goto L2f
        Lbf:
            if (r7 == 0) goto Ld0
            int r0 = r7.size()
            if (r0 <= 0) goto Ld0
            int r0 = r10.a
            r0 = r0 | 4
            r10.a = r0
            r6.a(r7)
        Ld0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.mapcore2d.gn.t():void");
    }

    private int u() {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.telephony.MSimTelephonyManager");
            this.r = 1;
        } catch (Throwable unused) {
        }
        if (this.r == 0) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.telephony.TelephonyManager2");
                this.r = 2;
            } catch (Throwable unused2) {
            }
        }
        return this.r;
    }

    public final ArrayList<gm> a() {
        return this.b;
    }

    public final boolean a(CellLocation cellLocation) {
        String str;
        if (cellLocation == null) {
            return false;
        }
        int iC = c(cellLocation);
        boolean zA = true;
        if (iC != 1) {
            if (iC == 2) {
                try {
                    if (gw.b(cellLocation, "getSystemId", new Object[0]) <= 0 || gw.b(cellLocation, "getNetworkId", new Object[0]) < 0) {
                        return false;
                    }
                    return gw.b(cellLocation, "getBaseStationId", new Object[0]) >= 0;
                } catch (Throwable th) {
                    th = th;
                    str = "cgiUseful Cgi.I_CDMA_T";
                }
            }
            return zA;
        }
        try {
            GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
            zA = a(com_amap_api_mapcore2d_gn_43170239_android_telephony_gsm_GsmCellLocation_getLac(gsmCellLocation), com_amap_api_mapcore2d_gn_43170239_android_telephony_gsm_GsmCellLocation_getCid(gsmCellLocation));
            return zA;
        } catch (Throwable th2) {
            th = th2;
            str = "cgiUseful Cgi.I_GSM_T";
        }
        gu.a(th, "CgiManager", str);
        return zA;
    }

    public final ArrayList<gm> b() {
        return this.n;
    }

    public final int c() {
        return this.a;
    }

    public final int d() {
        return this.a & 3;
    }

    public final TelephonyManager e() {
        return this.c;
    }

    public final void f() {
        try {
            this.i = gy.a(this.l);
            if (m() || this.b.isEmpty()) {
                p();
                this.d = gy.b();
            }
            if (this.i) {
                n();
            } else {
                o();
            }
        } catch (SecurityException e) {
            this.h = e.getMessage();
        } catch (Throwable th) {
            gu.a(th, "CgiManager", "refresh");
        }
    }

    public final void g() {
        PhoneStateListener phoneStateListener;
        this.p.a();
        this.s = 0L;
        synchronized (this.u) {
            this.f5197t = true;
        }
        TelephonyManager telephonyManager = this.c;
        if (telephonyManager != null && (phoneStateListener = this.g) != null) {
            try {
                DeviceInfoProxy.listen(telephonyManager, phoneStateListener, 0, TokenCert.with("bpea-auto_create_com_amap_api_mapcore2d_gn_g_android_telephony_TelephonyManager_listen"));
            } catch (Throwable th) {
                gu.a(th, "CgiManager", "destroy");
            }
        }
        this.g = null;
        HandlerThread handlerThread = this.k;
        if (handlerThread != null) {
            handlerThread.quit();
            this.k = null;
        }
        this.o = -113;
        this.c = null;
        this.q = null;
    }

    public final void h() {
        this.h = null;
        this.e = null;
        this.a = 0;
        this.b.clear();
        this.n.clear();
    }

    public final String i() {
        return this.f5196m;
    }
}
