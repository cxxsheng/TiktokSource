package X;

import Y.AConsumerS136S0100000_49;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.blender.base.core.network.prefetch.DslLoadType;
import com.bytedance.android.blender.base.core.util.Logger;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.plugins.RxJavaPlugins;
import java.lang.ref.WeakReference;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS408S0000000_49;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.ALambdaS985S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1EGD, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EGD {
    public final Context LIZ;
    public final String LIZIZ;
    public C1EGP LIZJ;
    public C1EGI LIZLLL;
    public AnonymousClass0294 LJ;
    public InterfaceC1899420zQ1 LJFF;
    public AnonymousClass0293 LJI;
    public AnonymousClass0292 LJII;
    public InterfaceC1899400zPz LJIIIIZZ;
    public C1EGU LJIIIZ;
    public InterfaceC2282831EGw LJIIJ;
    public C0O6V LJIIJJI;
    public C1EGO LJIIL;
    public InterfaceC1899460zQ5 LJIILIIL;
    public ViewGroup LJIILJJIL;
    public View LJIILL;

    public final WeakReference<C1EGP> LIZIZ() {
        return new WeakReference<>(this.LIZJ);
    }

    public final void LJ() {
        Logger.LJ("[block][engine] render blender view", "RenderBlenderView");
        ViewGroup viewGroup = this.LJIILJJIL;
        if (viewGroup != null && this.LJIILL != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            ViewGroup viewGroup2 = this.LJIILJJIL;
            if (viewGroup2 != null) {
                viewGroup2.addView(this.LJIILL);
            }
        }
    }

    public final void LIZLLL() {
        try {
            C1EGI c1egi = this.LIZLLL;
            if (c1egi != null) {
                c1egi.LIZIZ();
            }
            String sessionId = this.LIZIZ;
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            C1EGP c1egpRemove = C1AKX.LIZ.remove(sessionId);
            if (c1egpRemove != null) {
                c1egpRemove.destory();
            }
            InterfaceC1899420zQ1 interfaceC1899420zQ1 = this.LJFF;
            if (interfaceC1899420zQ1 != null) {
                interfaceC1899420zQ1.destroy();
            }
            InterfaceC1899400zPz interfaceC1899400zPz = this.LJIIIIZZ;
            if (interfaceC1899400zPz != null) {
                interfaceC1899400zPz.destroy();
            }
            InterfaceC2282831EGw interfaceC2282831EGw = this.LJIIJ;
            if (interfaceC2282831EGw != null) {
                interfaceC2282831EGw.LJJJZ();
            }
            ViewGroup viewGroup = this.LJIILJJIL;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.ecb", "odes", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZIZ("[framework][ECBlenderInstance] destroy error", th);
        }
    }

    public C1EGD(Context context, String sessionId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.LIZ = context;
        this.LIZIZ = sessionId;
    }

    public final void LIZ(String str, JSONObject jSONObject) {
        C1EGI c1egi;
        View viewLJJII;
        try {
            InterfaceC1899400zPz interfaceC1899400zPz = this.LJIIIIZZ;
            if (interfaceC1899400zPz != null) {
                interfaceC1899400zPz.LJJIJIIJIL(str, jSONObject);
            }
            C1EGO c1ego = this.LJIIL;
            if (c1ego != null) {
                c1ego.LJIIL();
            }
            InterfaceC1899420zQ1 interfaceC1899420zQ1 = this.LJFF;
            if (interfaceC1899420zQ1 != null) {
                interfaceC1899420zQ1.LJIIZILJ();
            }
            InterfaceC1899420zQ1 interfaceC1899420zQ12 = this.LJFF;
            if (interfaceC1899420zQ12 != null && (viewLJJII = interfaceC1899420zQ12.LJJII()) != null) {
                this.LJIILL = viewLJJII;
            }
            LJ();
            C1EGI c1egi2 = this.LIZLLL;
            if ((c1egi2 == null || !c1egi2.LJJIZ()) && ((c1egi = this.LIZLLL) == null || !c1egi.LJJI())) {
                return;
            }
            Logger.LJ("[block][engine] emit dispatch action", "DslCallbackEmitDispatchOperation");
            C1EGU c1egu = this.LJIIIZ;
            if (c1egu != null) {
                c1egu.LJJIJIIJI();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.ecb", "dscal1", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZIZ("[block][engine] render error", th);
        }
    }

    public final void LIZJ(String str, String str2) {
        SlcRenderContext slcRenderContextLIZ;
        boolean z;
        C20306614Qz c20306614QzLJJJJLI;
        Context context;
        MutableContextWrapper mutableContextWrapper;
        AnnieXLynxView second;
        C2282551EFu c2282551EFuLIZIZ;
        C2282551EFu c2282551EFuLIZIZ2;
        C1EGO c1ego;
        C1EGI c1egi;
        AnonymousClass0292 anonymousClass0292;
        AnonymousClass0294 anonymousClass0294;
        InterfaceC1899420zQ1 interfaceC1899420zQ1;
        AnonymousClass0293 anonymousClass0293;
        InterfaceC1899400zPz interfaceC1899400zPz;
        C1EGU c1egu;
        InterfaceC2282831EGw interfaceC2282831EGw;
        C0O6V c0o6v;
        InterfaceC1899460zQ5 interfaceC1899460zQ5LJFF;
        C1EGS c1egsLJI;
        try {
            if (RxJavaPlugins.LIZIZ() == null) {
                RxJavaPlugins.LIZLLL(new AConsumerS136S0100000_49((Function1) AFLambdaS408S0000000_49.get$arr$(2), 1));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.ecb", "sedefrxerhan", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZIZ("RxJavaPlugins.setErrorHandler failed!", th);
        }
        Pair<String, JSONObject> pairLJJ = null;
        try {
            String sessionId = this.LIZIZ;
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            C1EGP c1egp = C1AKX.LIZ.get(sessionId);
            this.LIZJ = c1egp;
            if (c1egp == null) {
                c1ego = null;
            } else {
                c1ego = (C1EGO) c1egp.getService(C1EGO.class);
            }
            this.LJIIL = c1ego;
            C1EGP c1egp2 = this.LIZJ;
            if (c1egp2 != null) {
                c1egi = (C1EGI) c1egp2.getService(C1EGI.class);
            } else {
                c1egi = null;
            }
            this.LIZLLL = c1egi;
            C1EGP c1egp3 = this.LIZJ;
            if (c1egp3 != null) {
                anonymousClass0292 = (AnonymousClass0292) c1egp3.getService(AnonymousClass0292.class);
            } else {
                anonymousClass0292 = null;
            }
            this.LJII = anonymousClass0292;
            C1EGP c1egp4 = this.LIZJ;
            if (c1egp4 != null) {
                anonymousClass0294 = (AnonymousClass0294) c1egp4.getService(AnonymousClass0294.class);
            } else {
                anonymousClass0294 = null;
            }
            this.LJ = anonymousClass0294;
            C1EGP c1egp5 = this.LIZJ;
            if (c1egp5 != null) {
                interfaceC1899420zQ1 = (InterfaceC1899420zQ1) c1egp5.getService(InterfaceC1899420zQ1.class);
            } else {
                interfaceC1899420zQ1 = null;
            }
            this.LJFF = interfaceC1899420zQ1;
            C1EGP c1egp6 = this.LIZJ;
            if (c1egp6 != null) {
                anonymousClass0293 = (AnonymousClass0293) c1egp6.getService(AnonymousClass0293.class);
            } else {
                anonymousClass0293 = null;
            }
            this.LJI = anonymousClass0293;
            C1EGP c1egp7 = this.LIZJ;
            if (c1egp7 != null) {
                interfaceC1899400zPz = (InterfaceC1899400zPz) c1egp7.getService(InterfaceC1899400zPz.class);
            } else {
                interfaceC1899400zPz = null;
            }
            this.LJIIIIZZ = interfaceC1899400zPz;
            C1EGP c1egp8 = this.LIZJ;
            if (c1egp8 != null) {
                c1egu = (C1EGU) c1egp8.getService(C1EGU.class);
            } else {
                c1egu = null;
            }
            this.LJIIIZ = c1egu;
            C1EGP c1egp9 = this.LIZJ;
            if (c1egp9 != null) {
                interfaceC2282831EGw = (InterfaceC2282831EGw) c1egp9.getService(InterfaceC2282831EGw.class);
            } else {
                interfaceC2282831EGw = null;
            }
            this.LJIIJ = interfaceC2282831EGw;
            C1EGP c1egp10 = this.LIZJ;
            if (c1egp10 != null) {
                c0o6v = (C0O6V) c1egp10.getService(C0O6V.class);
            } else {
                c0o6v = null;
            }
            this.LJIIJJI = c0o6v;
            C1EGP c1egp11 = this.LIZJ;
            if (c1egp11 != null && (c1egsLJI = c1egp11.LJI()) != null) {
                interfaceC1899460zQ5LJFF = c1egsLJI.LJFF();
            } else {
                interfaceC1899460zQ5LJFF = null;
            }
            this.LJIILIIL = interfaceC1899460zQ5LJFF;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.bl.ba.co.ecb", "incon5andser5", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZIZ("[framework][ECBlenderInstance] initContextAndServices error", th2);
        }
        C1EGO c1ego2 = this.LJIIL;
        if (c1ego2 != null) {
            c1ego2.onActivityCreate();
        }
        C1EGI c1egi2 = this.LIZLLL;
        if (c1egi2 != null) {
            c1egi2.LJII(new ALambdaS985S0100000_49(this, 0));
        }
        try {
            C1EGP c1egp12 = this.LIZJ;
            if (c1egp12 != null && (c2282551EFuLIZIZ2 = c1egp12.LIZIZ()) != null && !c2282551EFuLIZIZ2.LIZ) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Logger.LJ("[framework][lynxPreCreate] not pre-create lynx view", "DoNotPreCreateLynx");
            } else {
                AnonymousClass0294 anonymousClass02942 = this.LJ;
                if (anonymousClass02942 != null && (c20306614QzLJJJJLI = anonymousClass02942.LJJJJLI()) != null) {
                    C1EGP c1egp13 = this.LIZJ;
                    if (c1egp13 != null && (c2282551EFuLIZIZ = c1egp13.LIZIZ()) != null && !c2282551EFuLIZIZ.LIZ) {
                        Logger.LJ("[framework][lynxPreCreate] not pre-create lynx view", "DoNotPreCreateLynx");
                    } else if (c20306614QzLJJJJLI.LIZJ) {
                        Pair<AnnieXLynxModel, AnnieXLynxView> pair = c20306614QzLJJJJLI.LJ;
                        if (pair != null && (second = pair.getSecond()) != null) {
                            context = second.getContext();
                        } else {
                            context = null;
                        }
                        if ((context instanceof MutableContextWrapper) && (mutableContextWrapper = (MutableContextWrapper) context) != null) {
                            Logger.LJ("[framework][lynxPreCreate] lynx view replace context", "ReplacePreCreateViewContext");
                            mutableContextWrapper.setBaseContext(this.LIZ);
                        }
                    }
                }
            }
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.a.bl.ba.co.ecb", "hpre1clyv", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.LIZIZ("[framework][framework][lynxPreCreate] create error", th3);
        }
        C1EGP c1egp14 = this.LIZJ;
        if (c1egp14 != null) {
            Context context2 = this.LIZ;
            InterfaceC1899420zQ1 interfaceC1899420zQ12 = this.LJFF;
            if (interfaceC1899420zQ12 != null) {
                interfaceC1899420zQ12.LIZJ(context2);
            }
            InterfaceC1899420zQ1 interfaceC1899420zQ13 = this.LJFF;
            if (interfaceC1899420zQ13 != null && (slcRenderContextLIZ = interfaceC1899420zQ13.LIZ()) != null) {
                slcRenderContextLIZ.registerService("blenderContext", c1egp14);
            }
            InterfaceC1899420zQ1 interfaceC1899420zQ14 = this.LJFF;
            if (interfaceC1899420zQ14 != null) {
                interfaceC1899420zQ14.LJJJI();
            }
        }
        Logger.LJ("[framework][block] render block", "RenderBlock");
        C1EGI c1egi3 = this.LIZLLL;
        if (c1egi3 != null) {
            pairLJJ = c1egi3.LJJ();
        }
        if (Intrinsics.areEqual(str2, ProfileManager.VERSION) && str != null) {
            Logger.LJ("[framework][block] render static dsl", "RenderStaticDsl");
            LIZ("inner_static", new JSONObject(str));
            return;
        }
        if (pairLJJ == null) {
            Logger.LJ("[framework][block] get null dsl", "GetNullDsl");
            C1EGI c1egi4 = this.LIZLLL;
            if (c1egi4 != null) {
                c1egi4.LIZLLL(new ALambdaS921S0100000_37(this, 4));
            }
            if (str == null) {
                return;
            }
            Logger.LJ("[framework][block] render static dsl", "RenderStaticDsl");
            LIZ("inner_static", new JSONObject(str));
            return;
        }
        if (!Intrinsics.areEqual(pairLJJ.getFirst(), DslLoadType.SERVER.getValue())) {
            Logger.LJ("[framework][block] do not get server dsl", "GetCacheDsl");
            C1EGI c1egi5 = this.LIZLLL;
            if (c1egi5 != null) {
                c1egi5.LIZLLL(new ALambdaS921S0100000_37(this, 4));
            }
        } else {
            Logger.LJ("[framework][block] get server dsl", "GetServerDsl");
        }
        LIZ(pairLJJ.getFirst(), pairLJJ.getSecond());
    }
}
