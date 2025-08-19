package X;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaPermissionService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wdo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class FragmentC1792650wdo extends Fragment implements InterfaceC1792600wdj {
    public AbstractC1792630wdm a;
    public String[] b;
    public Integer c;
    public String d;

    @Override // X.InterfaceC1792600wdj
    public final void removePermissionProxy() {
        LIZ();
    }

    public final void LIZ() {
        try {
            Activity activity = getActivity();
            if (activity == null) {
                return;
            }
            activity.getFragmentManager().beginTransaction().remove(this).commitAllowingStateLoss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp1.se.per.req1.bdp58", "unbac", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        AbstractC1792630wdm abstractC1792630wdm;
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "fragment");
        super.onDestroy();
        String[] strArr = this.b;
        if (strArr != null && (abstractC1792630wdm = this.a) != null) {
            int length = strArr.length;
            int[] iArr = new int[length];
            for (int i = 0; i < length; i++) {
                iArr[i] = -1;
            }
            abstractC1792630wdm.LIZ(strArr, iArr);
        }
        CopyOnWriteArrayList<InterfaceC1792600wdj> copyOnWriteArrayList = C1792610wdk.LIZ;
        C1792610wdk.LIZ.remove(this);
        LIZ();
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        boolean zPush = SceneContextTracker.push(this, "onCreate", "fragment");
        super.onCreate(bundle);
        setRetainInstance(true);
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public final void onAttach(Context context) {
        boolean zPush = SceneContextTracker.push(this, "onAttach", "fragment");
        super.onAttach(context);
        if (this.b != null) {
            BdpBpeaPermissionService bdpBpeaPermissionService = (BdpBpeaPermissionService) BdpManager.getInst().getService(BdpBpeaPermissionService.class);
            String[] strArr = this.b;
            Intrinsics.checkNotNull(strArr);
            String[] strArr2 = (String[]) ArraysKt___ArraysKt.toHashSet(strArr).toArray(new String[0]);
            Integer num = this.c;
            Intrinsics.checkNotNull(num);
            bdpBpeaPermissionService.requestPermissions(this, strArr2, num.intValue(), this.d);
        } else {
            LIZ();
        }
        SceneContextTracker.pop(zPush);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0067  */
    @Override // android.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRequestPermissionsResult(int r11, java.lang.String[] r12, int[] r13) {
        /*
            r10 = this;
            java.lang.String r0 = "permissions"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "grantResults"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            r2 = 102612(0x190d4, float:1.4379E-40)
            r6 = r10
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L67
            r0 = 3
            java.lang.Object[] r7 = new java.lang.Object[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r11)
            r1 = 0
            r7[r1] = r0
            r0 = 1
            r7[r0] = r12
            r0 = 2
            r7[r0] = r13
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L67
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I[Ljava/lang/String;[I)V"
            r9.<init>(r1, r0)
            r0 = 2010454918(0x77d51b86, float:8.644668E33)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 102612(0x190d4, float:1.4379E-40)
            java.lang.String r4 = "android/app/Fragment"
            java.lang.String r5 = "onRequestPermissionsResult"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L67
        L52:
            X.0wdm r0 = r6.a
            if (r0 == 0) goto L59
            r0.LIZ(r12, r13)
        L59:
            r0 = 0
            r6.b = r0
            java.util.concurrent.CopyOnWriteArrayList<X.0wdj> r0 = X.C1792610wdk.LIZ
            java.util.concurrent.CopyOnWriteArrayList<X.0wdj> r0 = X.C1792610wdk.LIZ
            r0.remove(r6)
            r6.LIZ()
            return
        L67:
            super.onRequestPermissionsResult(r11, r12, r13)
            goto L52
        */
        throw new UnsupportedOperationException("Method not decompiled: X.FragmentC1792650wdo.onRequestPermissionsResult(int, java.lang.String[], int[]):void");
    }
}
