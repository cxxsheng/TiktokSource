package com.bytedance.android.btm.impl.page;

import X.C1F0T;
import X.C438700H2b;
import X.InterfaceC2303931F0a;
import android.app.Dialog;
import android.view.View;
import android.view.ViewParent;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.api.BtmHybridContainer;
import com.bytedance.android.btm.api.HybridContainerClass;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS137S1000000_50;
import kotlin.jvm.internal.ALambdaS99S1000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class HybridContainerFinder {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final HybridContainerFinder LIZJ = new HybridContainerFinder();

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HybridContainerFinder_");
        sb.append("find");
        LIZ = StringBuilderCache.release(sb);
        LIZIZ = "finder";
    }

    public static boolean LIZIZ(Object obj) {
        if (obj == null) {
            return false;
        }
        Iterator<HybridContainerClass> it = BtmHostDependManager.INSTANCE.getHybridContainerSet().iterator();
        while (it.hasNext()) {
            HybridContainerClass next = it.next();
            if (Intrinsics.areEqual(next.getClazz(), obj.getClass()) || obj.getClass().getName().equals(next.getClazzName())) {
                return true;
            }
        }
        if (BtmHostDependManager.INSTANCE.getEnableBtmPageAnnotation()) {
            try {
                if (((BtmHybridContainer) obj.getClass().getAnnotation(BtmHybridContainer.class)) != null) {
                    return true;
                }
                Result.m1866constructorimpl(null);
                return false;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bt.im.pag.HybridContainerFinder", "isContainer", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        return false;
    }

    public final synchronized Object LIZ(View view) {
        InterfaceC2303931F0a interfaceC2303931F0a;
        DialogFragment dialogFragment;
        Dialog dialog;
        String name = view.getClass().getName();
        ALogger.INSTANCE.btmPage(LIZ, false, new ALambdaS137S1000000_50(name, 9));
        View view2 = view;
        while (true) {
            View view3 = null;
            if (view2 != null) {
                String str = BtmPageRecorder.LIZ;
                if (!((ArrayList) BtmPageRecorder.LJIILL).contains(new C438700H2b(view2))) {
                    Fragment fragmentLIZJ = BtmPageRecorder.LIZJ(view2);
                    if (fragmentLIZJ == null) {
                        C438700H2b<DialogFragment> c438700H2b = BtmPageRecorder.LJIILIIL.get(new C438700H2b(view2));
                        if (c438700H2b != null) {
                            dialogFragment = c438700H2b.get();
                        } else {
                            dialogFragment = null;
                        }
                        if (dialogFragment != null) {
                            return dialogFragment;
                        }
                        C438700H2b<Dialog> c438700H2b2 = BtmPageRecorder.LJIILJJIL.get(new C438700H2b(view2));
                        if (c438700H2b2 != null) {
                            dialog = c438700H2b2.get();
                        } else {
                            dialog = null;
                        }
                        if (dialog != null) {
                            return dialog;
                        }
                        ViewParent parent = view2.getParent();
                        if (parent instanceof View) {
                            view3 = parent;
                        }
                        view2 = view3;
                    } else {
                        return fragmentLIZJ;
                    }
                } else {
                    return view2;
                }
            } else {
                C1F0T c1f0tLIZ = PageWoods.LIZ(view);
                if (c1f0tLIZ != null) {
                    interfaceC2303931F0a = c1f0tLIZ.c;
                } else {
                    interfaceC2303931F0a = null;
                }
                if ((interfaceC2303931F0a != null && interfaceC2303931F0a.LJIIIZ()) || (interfaceC2303931F0a != null && interfaceC2303931F0a.isContainer())) {
                    return interfaceC2303931F0a.LIZ();
                }
                BtmMonitor btmMonitor = BtmMonitor.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("find page error, view: ");
                sb.append(name);
                IMonitor.DefaultImpls.monitor$default(btmMonitor, 1114, StringBuilderCache.release(sb), null, null, false, new ALambdaS99S1000000_50(name, 0), 28, null);
                return null;
            }
        }
    }
}
