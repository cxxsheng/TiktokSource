package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.blender.base.core.util.Logger;
import com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.SlcElementContainer;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zQ3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1899440zQ3 implements ByteXGenericLifecycleObserver {
    public final InterfaceC1899420zQ1 a;
    public final C1EGP b;
    public final InterfaceC1899460zQ5 c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onPageCreate();
            return;
        }
        if (event == Lifecycle.Event.ON_START) {
            onPageStart();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onPageResume();
            return;
        }
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPagePause();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onPageStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onPageDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    private final void onPageCreate() {
        try {
            Logger.LJ("onPageCreate", "BlenderLifeCycle");
            InterfaceC1899460zQ5 interfaceC1899460zQ5 = this.c;
            if (interfaceC1899460zQ5 != null) {
                interfaceC1899460zQ5.onPageCreate();
            }
            Iterator<Map.Entry<String, SlcElementContainer>> it = this.a.LJJJJZI().entrySet().iterator();
            while (it.hasNext()) {
                SlcElementContainer value = it.next().getValue();
                if (SlcViewExtensionsKt.getSlcViewManager(value) instanceof AbstractC618110O6c) {
                    ISlcViewManager slcViewManager = SlcViewExtensionsKt.getSlcViewManager(value);
                    Intrinsics.checkNotNull(slcViewManager, "null cannot be cast to non-null type com.bytedance.android.blender.base.core.render.BaseViewVM<*>");
                    ((AbstractC618110O6c) slcViewManager).getClass();
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.pag3", "opagc", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZJ(th);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onPageDestroy() {
        try {
            Logger.LJ("onPageDestroy", "BlenderLifeCycle");
            InterfaceC1899460zQ5 interfaceC1899460zQ5 = this.c;
            if (interfaceC1899460zQ5 != null) {
                interfaceC1899460zQ5.onPageDestroy();
            }
            Iterator<Map.Entry<String, SlcElementContainer>> it = this.a.LJJJJZI().entrySet().iterator();
            while (it.hasNext()) {
                SlcElementContainer value = it.next().getValue();
                if (SlcViewExtensionsKt.getSlcViewManager(value) instanceof AbstractC618110O6c) {
                    ISlcViewManager slcViewManager = SlcViewExtensionsKt.getSlcViewManager(value);
                    Intrinsics.checkNotNull(slcViewManager, "null cannot be cast to non-null type com.bytedance.android.blender.base.core.render.BaseViewVM<*>");
                    ((AbstractC618110O6c) slcViewManager).LJIJ();
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.pag3", "opagdes", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZJ(th);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    private final void onPagePause() {
        try {
            Logger.LJ("onPagePause", "BlenderLifeCycle");
            InterfaceC1899460zQ5 interfaceC1899460zQ5 = this.c;
            if (interfaceC1899460zQ5 != null) {
                interfaceC1899460zQ5.LIZ();
            }
            Iterator<Map.Entry<String, SlcElementContainer>> it = this.a.LJJJJZI().entrySet().iterator();
            while (it.hasNext()) {
                SlcElementContainer value = it.next().getValue();
                if (SlcViewExtensionsKt.getSlcViewManager(value) instanceof AbstractC618110O6c) {
                    ISlcViewManager slcViewManager = SlcViewExtensionsKt.getSlcViewManager(value);
                    Intrinsics.checkNotNull(slcViewManager, "null cannot be cast to non-null type com.bytedance.android.blender.base.core.render.BaseViewVM<*>");
                    ((AbstractC618110O6c) slcViewManager).LJIJI();
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.pag3", "opagpau", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZJ(th);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private final void onPageResume() {
        try {
            Logger.LJ("onPageResume", "BlenderLifeCycle");
            InterfaceC1899460zQ5 interfaceC1899460zQ5 = this.c;
            if (interfaceC1899460zQ5 != null) {
                interfaceC1899460zQ5.onPageResume();
            }
            Iterator<Map.Entry<String, SlcElementContainer>> it = this.a.LJJJJZI().entrySet().iterator();
            while (it.hasNext()) {
                SlcElementContainer value = it.next().getValue();
                if (SlcViewExtensionsKt.getSlcViewManager(value) instanceof AbstractC618110O6c) {
                    ISlcViewManager slcViewManager = SlcViewExtensionsKt.getSlcViewManager(value);
                    Intrinsics.checkNotNull(slcViewManager, "null cannot be cast to non-null type com.bytedance.android.blender.base.core.render.BaseViewVM<*>");
                    ((AbstractC618110O6c) slcViewManager).LJIJJ();
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.pag3", "opagres3", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZJ(th);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private final void onPageStart() {
        try {
            Logger.LJ("onPageStart", "BlenderLifeCycle");
            InterfaceC1899460zQ5 interfaceC1899460zQ5 = this.c;
            if (interfaceC1899460zQ5 != null) {
                interfaceC1899460zQ5.LLJI();
            }
            Iterator<Map.Entry<String, SlcElementContainer>> it = this.a.LJJJJZI().entrySet().iterator();
            while (it.hasNext()) {
                SlcElementContainer value = it.next().getValue();
                if (SlcViewExtensionsKt.getSlcViewManager(value) instanceof AbstractC618110O6c) {
                    ISlcViewManager slcViewManager = SlcViewExtensionsKt.getSlcViewManager(value);
                    Intrinsics.checkNotNull(slcViewManager, "null cannot be cast to non-null type com.bytedance.android.blender.base.core.render.BaseViewVM<*>");
                    ((AbstractC618110O6c) slcViewManager).getClass();
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.pag3", "opagst", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZJ(th);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    private final void onPageStop() {
        try {
            Logger.LJ("onPageStop", "BlenderLifeCycle");
            InterfaceC1899460zQ5 interfaceC1899460zQ5 = this.c;
            if (interfaceC1899460zQ5 != null) {
                interfaceC1899460zQ5.LLJ();
            }
            Iterator<Map.Entry<String, SlcElementContainer>> it = this.a.LJJJJZI().entrySet().iterator();
            while (it.hasNext()) {
                SlcElementContainer value = it.next().getValue();
                if (SlcViewExtensionsKt.getSlcViewManager(value) instanceof AbstractC618110O6c) {
                    ISlcViewManager slcViewManager = SlcViewExtensionsKt.getSlcViewManager(value);
                    Intrinsics.checkNotNull(slcViewManager, "null cannot be cast to non-null type com.bytedance.android.blender.base.core.render.BaseViewVM<*>");
                    ((AbstractC618110O6c) slcViewManager).getClass();
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.pag3", "opagsto", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZJ(th);
        }
    }

    public C1899440zQ3(InterfaceC1899420zQ1 renderService, C1EGP c1egp) {
        InterfaceC1899460zQ5 interfaceC1899460zQ5LJFF;
        C1EGS c1egsLJI;
        Intrinsics.checkNotNullParameter(renderService, "renderService");
        this.a = renderService;
        this.b = c1egp;
        if (c1egp != null && (c1egsLJI = c1egp.LJI()) != null) {
            interfaceC1899460zQ5LJFF = c1egsLJI.LJFF();
        } else {
            interfaceC1899460zQ5LJFF = null;
        }
        this.c = interfaceC1899460zQ5LJFF;
    }
}
