package X;

import android.app.Fragment;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.collection.RenamedSparseArrayCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.1Drb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class FragmentC2273241Drb extends Fragment {
    public final RenamedSparseArrayCompat<InterfaceC697880RIx> a = new RenamedSparseArrayCompat<>();
    public final RenamedSparseArrayCompat<InterfaceC2273271Dre> b = new RenamedSparseArrayCompat<>();
    public final List<InterfaceC2273261Drd> c = new ArrayList();
    public final Set<InterfaceC697870RIw> d = new HashSet();

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        boolean zPush = SceneContextTracker.push(this, "onActivityCreated", "fragment");
        super.onActivityCreated(bundle);
        Iterator it = new HashSet(this.d).iterator();
        while (it.hasNext()) {
            ((InterfaceC697870RIw) it.next()).onActivityCreated();
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        boolean zPush = SceneContextTracker.push(this, "onConfigurationChanged", "fragment");
        super.onConfigurationChanged(configuration);
        ArrayList arrayList = new ArrayList(this.c);
        int size = arrayList.size();
        while (true) {
            size--;
            if (size >= 0) {
                InterfaceC2273261Drd interfaceC2273261Drd = (InterfaceC2273261Drd) arrayList.get(size);
                if (interfaceC2273261Drd != null) {
                    interfaceC2273261Drd.LLILLJJLI();
                }
            } else {
                SceneContextTracker.pop(zPush);
                return;
            }
        }
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(FragmentC2273241Drb.class.getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        InterfaceC697880RIx interfaceC697880RIx = this.a.get(i);
        if (interfaceC697880RIx != null) {
            interfaceC697880RIx.LIZ(i2, intent);
            this.a.remove(i);
        }
        SceneContextTracker.pop(zPush);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    @Override // android.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRequestPermissionsResult(int r11, java.lang.String[] r12, int[] r13) {
        /*
            r10 = this;
            r2 = 102612(0x190d4, float:1.4379E-40)
            r6 = r10
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L5a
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
            if (r0 != 0) goto L5a
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I[Ljava/lang/String;[I)V"
            r9.<init>(r1, r0)
            r0 = 1747192231(0x682409a7, float:3.0985846E24)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 102612(0x190d4, float:1.4379E-40)
            java.lang.String r4 = "android/app/Fragment"
            java.lang.String r5 = "onRequestPermissionsResult"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L5a
        L47:
            androidx.collection.RenamedSparseArrayCompat<X.1Dre> r0 = r6.b
            java.lang.Object r0 = r0.get(r11)
            X.1Dre r0 = (X.InterfaceC2273271Dre) r0
            if (r0 == 0) goto L59
            r0.LIZ()
            androidx.collection.RenamedSparseArrayCompat<X.1Dre> r0 = r6.b
            r0.remove(r11)
        L59:
            return
        L5a:
            super.onRequestPermissionsResult(r11, r12, r13)
            goto L47
        */
        throw new UnsupportedOperationException("Method not decompiled: X.FragmentC2273241Drb.onRequestPermissionsResult(int, java.lang.String[], int[]):void");
    }

    public final void LIZ(final LifecycleOwner lifecycleOwner, Intent intent, final int i, Bundle bundle, InterfaceC697880RIx interfaceC697880RIx) {
        C20342614c1.LIZ();
        if (C2273811DsW.LJ(getActivity()) && lifecycleOwner.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
            if (i < 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForFragment(this, intent);
                return;
            }
            this.a.put(i, interfaceC697880RIx);
            startActivityForResult(intent, i, bundle);
            lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.1Drc
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public void onDestroy() {
                    lifecycleOwner.getLifecycle().removeObserver(this);
                    this.c.a.remove(i);
                }
            });
        }
    }
}
