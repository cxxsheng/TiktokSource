package com.bytedance.android.btm.impl.startnode;

import X.C1F0R;
import X.C2304051F0m;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.model.StartNodeInfo;
import com.bytedance.android.btm.impl.page.BtmPageRecorder;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.android.btm.impl.thread.ThreadUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS107S1000000_9;
import kotlin.jvm.internal.ALambdaS70S0010000_39;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes47.dex */
public final class StartNodeManager {
    public static StartNodeInfo LIZ;
    public static Object LIZIZ;
    public static Object LIZJ;
    public static String LIZLLL;
    public static Object LJ;
    public static Runnable LJFF;
    public static final Handler LJI = ThreadUtils.LIZ();
    public static final CopyOnWriteArrayList<C1F0R> LJII = new CopyOnWriteArrayList<>();
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(201));

    public static Object LIZIZ() {
        return LIZIZ;
    }

    public static boolean LIZ() {
        if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJIILL() != 1) {
            return true;
        }
        return false;
    }

    public static final class PageRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public final boolean a;

        @Override // java.lang.Runnable
        public final void run() {
            Object obj;
            ALogger.INSTANCE.btm("StartNodeManager_PageRunnable", false, new ALambdaS881S0100000_50(this, 53));
            if (StartNodeManager.LIZIZ() == null && (obj = StartNodeManager.LJ) != null) {
                StartNodeManager.LJIIIIZZ(obj);
                StartNodeManager.LJ = null;
                StartNodeManager.LJFF = null;
            }
            if (this.a && StartNodeManager.LIZIZ() != null) {
                StartNodeManager.LJIIJ(StartNodeManager.LIZIZ());
            }
        }

        public PageRunnable(boolean z) {
            this.a = z;
        }
    }

    public static void LJI() {
        if (LIZ()) {
            ALogger.INSTANCE.btm("StartNodeManager_recoveryFromCache", false, AFLambdaS348S0000000_50.get$arr$(195));
            return;
        }
        C2304051F0m c2304051F0m = (C2304051F0m) LJIIIIZZ.getValue();
        if (c2304051F0m != null) {
            String strLIZIZ = c2304051F0m.LIZIZ("key_start_node_info", "");
            if (!TextUtils.isEmpty(strLIZIZ)) {
                StartNodeInfo startNodeInfo = new StartNodeInfo();
                if (strLIZIZ == null) {
                    Intrinsics.throwNpe();
                }
                startNodeInfo.parse(strLIZIZ);
                LIZ = startNodeInfo;
                ALogger.INSTANCE.btm("StartNodeManager_recoveryFromCache", false, new ALambdaS107S1000000_9(strLIZIZ, 0));
            }
            c2304051F0m.LIZJ("key_start_node_info", "");
            return;
        }
        ALogger.INSTANCE.btm("StartNodeManager_recoveryFromCache", false, AFLambdaS348S0000000_50.get$arr$(196));
    }

    public static void LJII() throws JSONException {
        if (LIZ()) {
            ALogger.INSTANCE.btm("StartNodeManager_saveToCache", false, AFLambdaS348S0000000_50.get$arr$(197));
            return;
        }
        StartNodeInfo startNodeInfo = LIZ;
        if (startNodeInfo != null) {
            String strSave = startNodeInfo.save();
            C2304051F0m c2304051F0m = (C2304051F0m) LJIIIIZZ.getValue();
            if (c2304051F0m != null) {
                c2304051F0m.LIZ("key_start_node_info", strSave);
            }
            ALogger.INSTANCE.btm("StartNodeManager_saveToCache", false, new ALambdaS107S1000000_9(strSave, 1));
        }
        if (LIZ == null) {
            ALogger.INSTANCE.btm("StartNodeManager_saveToCache", false, AFLambdaS348S0000000_50.get$arr$(198));
        }
    }

    public static void LJIIIIZZ(Object obj) {
        LIZIZ = obj;
    }

    public static void LIZLLL(Object obj) {
        ALogger aLogger = ALogger.INSTANCE;
        aLogger.btm("StartNodeManager_onPageDestroy", false, AFLambdaS345S0000000_47.get$arr$(2));
        if (LIZ()) {
            aLogger.btm("StartNodeManager_onPageDestroy", false, AFLambdaS348S0000000_50.get$arr$(187));
            return;
        }
        if (LIZ == null) {
            aLogger.btm("StartNodeManager_onPageDestroy", false, AFLambdaS348S0000000_50.get$arr$(188));
            return;
        }
        if (LIZJ == obj) {
            LIZJ = null;
        }
        if (Intrinsics.areEqual(LIZIZ, obj)) {
            LIZIZ = null;
            StartNodeInfo startNodeInfo = LIZ;
            if (startNodeInfo != null) {
                startNodeInfo.setExpire(true);
            }
        }
    }

    public static void LJIIIZ(StartNodeInfo startNodeInfo) {
        ALogger aLogger = ALogger.INSTANCE;
        aLogger.btm("StartNodeManager_setStartNodeInfo", false, AFLambdaS345S0000000_47.get$arr$(4));
        if (LIZ()) {
            aLogger.btm("StartNodeManager_setStartNodeInfo", false, AFLambdaS348S0000000_50.get$arr$(199));
            return;
        }
        LIZIZ = null;
        LIZJ = null;
        LJ = null;
        LJFF = null;
        StartNodeInfo startNodeInfo2 = LIZ;
        if (startNodeInfo2 != null) {
            startNodeInfo2.setExpire(true);
        }
        aLogger.btm("StartNodeManager_reset", false, AFLambdaS329S0000000_31.get$arr$(61));
        LIZ = startNodeInfo;
        if (startNodeInfo != null) {
            startNodeInfo.setExpire(false);
        }
        aLogger.btm("StartNodeManager_setStartNodeInfo", false, AFLambdaS348S0000000_50.get$arr$(CameraPositionSearchWaitTime.DEFAULT));
    }

    public static void LJIIJ(Object obj) {
        ALogger aLogger = ALogger.INSTANCE;
        aLogger.btm("StartNodeManager_setTargetPageInfo", false, new ALambdaS835S0100000_4(obj, 5));
        String pageId = null;
        if (obj != null) {
            LIZJ = obj;
            String str = BtmPageRecorder.LIZ;
            PageInfo pageInfoLJII = BtmPageRecorder.LJII(obj);
            if (pageInfoLJII != null) {
                pageId = pageInfoLJII.getPageId();
            }
            LIZLLL = pageId;
            aLogger.btm("StartNodeManager_setTargetPageInfo", false, new ALambdaS881S0100000_50(obj, 55));
            Iterator<C1F0R> it = LJII.iterator();
            while (it.hasNext()) {
                it.next().LIZ();
            }
            return;
        }
        LIZJ = null;
        LIZLLL = null;
    }

    public static void LJFF(Object obj, Bundle bundle) {
        boolean z;
        if (LIZ()) {
            ALogger.INSTANCE.btm("StartNodeManager_onPageSaveInstance", false, AFLambdaS348S0000000_50.get$arr$(194));
            return;
        }
        Object obj2 = LIZJ;
        boolean z2 = true;
        if (obj == obj2) {
            if (obj == obj2) {
                z = true;
            } else {
                z = false;
            }
            bundle.putBoolean("is_target_page", z);
        }
        Object obj3 = LIZIZ;
        if (obj == obj3) {
            if (obj != obj3) {
                z2 = false;
            }
            bundle.putBoolean("is_next_page", z2);
        }
    }

    public static void LIZJ(Object obj, Bundle bundle) {
        ALogger aLogger = ALogger.INSTANCE;
        aLogger.btm("StartNodeManager_onPageCreate", false, new ALambdaS837S0100000_6(obj, 1));
        if (!LIZ() && bundle != null) {
            boolean z = bundle.getBoolean("is_target_page", false);
            aLogger.btm("StartNodeManager_onPageCreate", false, new ALambdaS70S0010000_39(z, 0));
            if (z) {
                LJIIJ(obj);
            }
            boolean z2 = bundle.getBoolean("is_next_page", false);
            if (z2) {
                LIZIZ = obj;
            }
            aLogger.btm("StartNodeManager_onPageCreate", false, new ALambdaS70S0010000_39(z2, 1));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(java.lang.Object r6, boolean r7) {
        /*
            com.bytedance.android.btm.api.inner.ALogger r5 = com.bytedance.android.btm.api.inner.ALogger.INSTANCE
            java.lang.String r1 = "StartNodeManager_onPageResume"
            r4 = 0
            r0 = 3
            kotlin.jvm.internal.AFLambdaS345S0000000_47 r0 = kotlin.jvm.internal.AFLambdaS345S0000000_47.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS345S0000000_47 r0 = (kotlin.jvm.internal.AFLambdaS345S0000000_47) r0
            r5.btm(r1, r4, r0)
            boolean r0 = LIZ()
            if (r0 == 0) goto L23
            java.lang.String r1 = "StartNodeManager_onPageResume"
            r0 = 189(0xbd, float:2.65E-43)
            kotlin.jvm.internal.AFLambdaS348S0000000_50 r0 = kotlin.jvm.internal.AFLambdaS348S0000000_50.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS348S0000000_50 r0 = (kotlin.jvm.internal.AFLambdaS348S0000000_50) r0
            r5.btm(r1, r4, r0)
            return
        L23:
            com.bytedance.android.btm.api.model.StartNodeInfo r0 = com.bytedance.android.btm.impl.startnode.StartNodeManager.LIZ
            if (r0 == 0) goto L35
            boolean r0 = r0.getExpire()
            if (r0 != 0) goto L35
            java.lang.Object r0 = com.bytedance.android.btm.impl.startnode.StartNodeManager.LIZJ
            if (r0 == 0) goto L43
            java.lang.Object r0 = com.bytedance.android.btm.impl.startnode.StartNodeManager.LIZIZ
            if (r0 == 0) goto L43
        L35:
            java.lang.String r1 = "StartNodeManager_onPageResume"
            r0 = 190(0xbe, float:2.66E-43)
            kotlin.jvm.internal.AFLambdaS348S0000000_50 r0 = kotlin.jvm.internal.AFLambdaS348S0000000_50.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS348S0000000_50 r0 = (kotlin.jvm.internal.AFLambdaS348S0000000_50) r0
            r5.btm(r1, r4, r0)
            return
        L43:
            java.lang.Object r0 = com.bytedance.android.btm.impl.startnode.StartNodeManager.LIZIZ
            if (r0 == 0) goto L6b
            java.lang.String r1 = "StartNodeManager_onPageResume"
            r0 = 191(0xbf, float:2.68E-43)
            kotlin.jvm.internal.AFLambdaS348S0000000_50 r0 = kotlin.jvm.internal.AFLambdaS348S0000000_50.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS348S0000000_50 r0 = (kotlin.jvm.internal.AFLambdaS348S0000000_50) r0
            r5.btm(r1, r4, r0)
            java.lang.Object r0 = com.bytedance.android.btm.impl.startnode.StartNodeManager.LIZJ
            if (r0 != 0) goto L6a
            if (r7 == 0) goto L6a
            java.lang.String r1 = "StartNodeManager_onPageResume"
            r0 = 192(0xc0, float:2.69E-43)
            kotlin.jvm.internal.AFLambdaS348S0000000_50 r0 = kotlin.jvm.internal.AFLambdaS348S0000000_50.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS348S0000000_50 r0 = (kotlin.jvm.internal.AFLambdaS348S0000000_50) r0
            r5.btm(r1, r4, r0)
            LJIIJ(r6)
        L6a:
            return
        L6b:
            boolean r0 = r6 instanceof android.app.Activity
            if (r0 != 0) goto L7f
            if (r7 != 0) goto L81
            java.lang.String r1 = "StartNodeManager_onPageResume"
            r0 = 193(0xc1, float:2.7E-43)
            kotlin.jvm.internal.AFLambdaS348S0000000_50 r0 = kotlin.jvm.internal.AFLambdaS348S0000000_50.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS348S0000000_50 r0 = (kotlin.jvm.internal.AFLambdaS348S0000000_50) r0
            r5.btm(r1, r4, r0)
            return
        L7f:
            if (r7 == 0) goto Ld0
        L81:
            com.bytedance.android.btm.api.model.StartNodeInfo r0 = com.bytedance.android.btm.impl.startnode.StartNodeManager.LIZ
            if (r0 != 0) goto L88
            kotlin.jvm.internal.Intrinsics.throwNpe()
        L88:
            java.lang.String r0 = r0.getTargetBtm()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Ld0
            java.lang.String r0 = com.bytedance.android.btm.impl.page.BtmPageRecorder.LIZ
            com.bytedance.android.btm.impl.page.model.PageInfo r3 = com.bytedance.android.btm.impl.page.BtmPageRecorder.LJII(r6)
            java.lang.String r2 = "StartNodeManager_onPageResume"
            kotlin.jvm.internal.ALambdaS881S0100000_50 r1 = new kotlin.jvm.internal.ALambdaS881S0100000_50
            r0 = 54
            r1.<init>(r3, r0)
            r5.btm(r2, r4, r1)
            if (r3 == 0) goto Ld0
            java.lang.String r0 = r3.getPageBtm()
            if (r0 == 0) goto Ld0
            java.lang.String r1 = r3.getPageBtm()
            if (r1 != 0) goto Lb5
            kotlin.jvm.internal.Intrinsics.throwNpe()
        Lb5:
            com.bytedance.android.btm.api.model.StartNodeInfo r0 = com.bytedance.android.btm.impl.startnode.StartNodeManager.LIZ
            if (r0 != 0) goto Lbc
            kotlin.jvm.internal.Intrinsics.throwNpe()
        Lbc:
            java.lang.String r0 = r0.getTargetBtm()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = kotlin.text.StringsKt.contains(r1, r0, r4)
            if (r0 == 0) goto Ld0
            com.bytedance.android.btm.impl.startnode.StartNodeManager.LIZIZ = r6
            LJIIJ(r6)
            return
        Ld0:
            com.bytedance.android.btm.impl.startnode.StartNodeManager.LJ = r6
            java.lang.Runnable r1 = com.bytedance.android.btm.impl.startnode.StartNodeManager.LJFF
            if (r1 == 0) goto Ldb
            android.os.Handler r0 = com.bytedance.android.btm.impl.startnode.StartNodeManager.LJI
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r0, r1)
        Ldb:
            com.bytedance.android.btm.impl.startnode.StartNodeManager$PageRunnable r3 = new com.bytedance.android.btm.impl.startnode.StartNodeManager$PageRunnable
            r3.<init>(r7)
            com.bytedance.android.btm.impl.startnode.StartNodeManager.LJFF = r3
            android.os.Handler r2 = com.bytedance.android.btm.impl.startnode.StartNodeManager.LJI
            com.bytedance.android.btm.impl.setting.BtmSetting r0 = com.bytedance.android.btm.impl.setting.BtmSetting.LIZLLL
            X.1Ez3 r0 = r0.LIZIZ()
            X.1Eyu r0 = r0.LIZJ()
            long r0 = r0.LJJIJIL()
            r2.postDelayed(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.btm.impl.startnode.StartNodeManager.LJ(java.lang.Object, boolean):void");
    }
}
