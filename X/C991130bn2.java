package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bn2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C991130bn2 implements InterfaceC991220bnB {
    public final List<InterfaceC991220bnB> LIZ = new ArrayList();

    @Override // X.InterfaceC991220bnB
    public final void onInit() {
        Iterator<InterfaceC991220bnB> it = this.LIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onInit();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.biz.plu.PluginManager", "oin", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
    }

    @Override // X.InterfaceC991220bnB
    public final void onPageResume() {
        Iterator<InterfaceC991220bnB> it = this.LIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onPageResume();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.biz.plu.PluginManager", "opagres3", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
    }

    public final void LJ(AbstractC991100bmz plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        if (((ArrayList) this.LIZ).contains(plugin)) {
            return;
        }
        ((ArrayList) this.LIZ).add(plugin);
    }

    @Override // X.InterfaceC991220bnB
    public final boolean LIZLLL(C992170boi vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Iterator<InterfaceC991220bnB> it = this.LIZ.iterator();
        while (it.hasNext()) {
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.biz.plu.PluginManager", "onCardPartialShow", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
            if (it.next().LIZLLL(vm)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC991220bnB
    public final boolean LIZIZ(View rootView, C992170boi vm) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Iterator<InterfaceC991220bnB> it = this.LIZ.iterator();
        while (it.hasNext()) {
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.biz.plu.PluginManager", "hcl", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
            if (it.next().LIZIZ(rootView, vm)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC991220bnB
    public final void LIZ(List list, boolean z, boolean z2) {
        Iterator<InterfaceC991220bnB> it = this.LIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().LIZ(list, z, z2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.biz.plu.PluginManager", "onDataGet", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
    }

    @Override // X.InterfaceC991220bnB
    public final boolean LIZJ(C992170boi vm, ViewGroup itemView, boolean z, int i) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Iterator<InterfaceC991220bnB> it = this.LIZ.iterator();
        while (it.hasNext()) {
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.biz.plu.PluginManager", "handleLongClick", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
            if (it.next().LIZJ(vm, itemView, z, i)) {
                return true;
            }
        }
        return false;
    }
}
