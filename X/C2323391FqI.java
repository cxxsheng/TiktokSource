package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter.ability.IHunterLifecycle;
import com.bytedance.ies.hunter.anniex.HunterAnnieXDelegate;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.behavior.ImageInterceptor;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import javax.xml.transform.Transformer;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1FqI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2323391FqI implements IAnnieXLifeCycle {
    public C2214791BfW a;
    public final /* synthetic */ HunterAnnieXDelegate b;

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTemplateBundleReady(TemplateBundle templateBundle) {
        IAnnieXLifeCycle.DefaultImpls.onTemplateBundleReady(this, templateBundle);
    }

    public C2323391FqI(HunterAnnieXDelegate hunterAnnieXDelegate) {
        this.b = hunterAnnieXDelegate;
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final String shouldRedirectImageUrl(String str) {
        return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str);
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onFirstScreen(this, annieXLynxView);
        C2214791BfW c2214791BfW = this.a;
        if (c2214791BfW != null) {
            C599002Fd c599002Fd = c2214791BfW.LIZIZ;
            if (c599002Fd != null) {
                c599002Fd.LIZLLL("hunter_ability", "onFirstScreen");
            }
            Set<Object> set = c2214791BfW.LIZ.get(IHunterLifecycle.class);
            if (set != null) {
                for (Object obj : set) {
                    if (obj instanceof IHunterLifecycle) {
                        try {
                            IAnnieXLifeCycle annieXLifecycle = ((IHunterLifecycle) obj).getAnnieXLifecycle();
                            if (annieXLifecycle != null) {
                                annieXLifecycle.onFirstScreen(annieXLynxView);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.hu.ann1.HunterAnnieXDelegate$lifeCycleDelegate$1", "ofirscr", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th, "hunter " + IHunterLifecycle.class + ' ' + obj.getClass().getName() + " dispatch fail");
                        }
                    }
                }
            }
            C599002Fd c599002Fd2 = c2214791BfW.LIZIZ;
            if (c599002Fd2 != null) {
                c599002Fd2.LJ("hunter_ability", "onFirstScreen");
            }
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView);
        C2214791BfW c2214791BfW = this.a;
        if (c2214791BfW != null) {
            C599002Fd c599002Fd = c2214791BfW.LIZIZ;
            if (c599002Fd != null) {
                c599002Fd.LIZLLL("hunter_ability", "onPageUpdate");
            }
            Set<Object> set = c2214791BfW.LIZ.get(IHunterLifecycle.class);
            if (set != null) {
                for (Object obj : set) {
                    if (obj instanceof IHunterLifecycle) {
                        try {
                            IAnnieXLifeCycle annieXLifecycle = ((IHunterLifecycle) obj).getAnnieXLifecycle();
                            if (annieXLifecycle != null) {
                                annieXLifecycle.onPageUpdate(annieXLynxView);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.hu.ann1.HunterAnnieXDelegate$lifeCycleDelegate$1", "opagu", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th, "hunter " + IHunterLifecycle.class + ' ' + obj.getClass().getName() + " dispatch fail");
                        }
                    }
                }
            }
            C599002Fd c599002Fd2 = c2214791BfW.LIZIZ;
            if (c599002Fd2 != null) {
                c599002Fd2.LJ("hunter_ability", "onPageUpdate");
            }
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
        IAnnieXLifeCycle.DefaultImpls.onScrollStart(this, scrollInfo);
        C2214791BfW c2214791BfW = this.a;
        if (c2214791BfW != null) {
            C599002Fd c599002Fd = c2214791BfW.LIZIZ;
            if (c599002Fd != null) {
                c599002Fd.LIZLLL("hunter_ability", "onScrollStart");
            }
            Set<Object> set = c2214791BfW.LIZ.get(IHunterLifecycle.class);
            if (set != null) {
                for (Object obj : set) {
                    if (obj instanceof IHunterLifecycle) {
                        try {
                            IAnnieXLifeCycle annieXLifecycle = ((IHunterLifecycle) obj).getAnnieXLifecycle();
                            if (annieXLifecycle != null) {
                                annieXLifecycle.onScrollStart(scrollInfo);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.hu.ann1.HunterAnnieXDelegate$lifeCycleDelegate$1", "onScrollStart", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th, "hunter " + IHunterLifecycle.class + ' ' + obj.getClass().getName() + " dispatch fail");
                        }
                    }
                }
            }
            C599002Fd c599002Fd2 = c2214791BfW.LIZIZ;
            if (c599002Fd2 != null) {
                c599002Fd2.LJ("hunter_ability", "onScrollStart");
            }
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
        IAnnieXLifeCycle.DefaultImpls.onScrollStop(this, scrollInfo);
        C2214791BfW c2214791BfW = this.a;
        if (c2214791BfW != null) {
            C599002Fd c599002Fd = c2214791BfW.LIZIZ;
            if (c599002Fd != null) {
                c599002Fd.LIZLLL("hunter_ability", "onScrollStop");
            }
            Set<Object> set = c2214791BfW.LIZ.get(IHunterLifecycle.class);
            if (set != null) {
                for (Object obj : set) {
                    if (obj instanceof IHunterLifecycle) {
                        try {
                            IAnnieXLifeCycle annieXLifecycle = ((IHunterLifecycle) obj).getAnnieXLifecycle();
                            if (annieXLifecycle != null) {
                                annieXLifecycle.onScrollStop(scrollInfo);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.hu.ann1.HunterAnnieXDelegate$lifeCycleDelegate$1", "onScrollStop", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th, "hunter " + IHunterLifecycle.class + ' ' + obj.getClass().getName() + " dispatch fail");
                        }
                    }
                }
            }
            C599002Fd c599002Fd2 = c2214791BfW.LIZIZ;
            if (c599002Fd2 != null) {
                c599002Fd2.LJ("hunter_ability", "onScrollStop");
            }
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTimingSetup(Map<String, Object> map) {
        IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map);
        C2214791BfW c2214791BfW = this.a;
        if (c2214791BfW != null) {
            C599002Fd c599002Fd = c2214791BfW.LIZIZ;
            if (c599002Fd != null) {
                c599002Fd.LIZLLL("hunter_ability", "onTimingSetup");
            }
            Set<Object> set = c2214791BfW.LIZ.get(IHunterLifecycle.class);
            if (set != null) {
                for (Object obj : set) {
                    if (obj instanceof IHunterLifecycle) {
                        try {
                            IAnnieXLifeCycle annieXLifecycle = ((IHunterLifecycle) obj).getAnnieXLifecycle();
                            if (annieXLifecycle != null) {
                                annieXLifecycle.onTimingSetup(map);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.hu.ann1.HunterAnnieXDelegate$lifeCycleDelegate$1", "otimset3", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th, "hunter " + IHunterLifecycle.class + ' ' + obj.getClass().getName() + " dispatch fail");
                        }
                    }
                }
            }
            C599002Fd c599002Fd2 = c2214791BfW.LIZIZ;
            if (c599002Fd2 != null) {
                c599002Fd2.LJ("hunter_ability", "onTimingSetup");
            }
        }
    }

    public final void LIZ(Throwable th) {
        C2214791BfW c2214791BfW = this.a;
        if (c2214791BfW != null) {
            C599002Fd c599002Fd = c2214791BfW.LIZIZ;
            if (c599002Fd != null) {
                c599002Fd.LIZLLL("hunter_ability", "onLoadFail");
            }
            Set<Object> set = c2214791BfW.LIZ.get(IHunterLifecycle.class);
            if (set != null) {
                for (Object obj : set) {
                    if (obj instanceof IHunterLifecycle) {
                        try {
                            ((IHunterLifecycle) obj).onLoadFail(th);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.ie.hu.ann1.HunterAnnieXDelegate$lifeCycleDelegate$1", "ofa", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th2, "hunter " + IHunterLifecycle.class + ' ' + obj.getClass().getName() + " dispatch fail");
                        }
                    }
                }
            }
            C599002Fd c599002Fd2 = c2214791BfW.LIZIZ;
            if (c599002Fd2 != null) {
                c599002Fd2.LJ("hunter_ability", "onLoadFail");
            }
        }
        this.b.LJII.LIZIZ(HunterLoadParams.HunterLoadStatus.FAILED);
        HunterAnnieXDelegate hunterAnnieXDelegate = this.b;
        hunterAnnieXDelegate.LJII.LIZJ = th;
        C2214791BfW c2214791BfW2 = this.a;
        if (c2214791BfW2 != null) {
            C599002Fd c599002Fd3 = c2214791BfW2.LIZIZ;
            if (c599002Fd3 != null) {
                c599002Fd3.LIZLLL("hunter_ability", "onHunterLoadEnd");
            }
            Set<Object> set2 = c2214791BfW2.LIZ.get(IHunterLifecycle.class);
            if (set2 != null) {
                for (Object obj2 : set2) {
                    if (obj2 instanceof IHunterLifecycle) {
                        try {
                            ((IHunterLifecycle) obj2).onHunterLoadEnd(hunterAnnieXDelegate.LJII);
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.b.ie.hu.ann1.HunterAnnieXDelegate$lifeCycleDelegate$1", "ofa", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th3, "hunter " + IHunterLifecycle.class + ' ' + obj2.getClass().getName() + " dispatch fail");
                        }
                    }
                }
            }
            C599002Fd c599002Fd4 = c2214791BfW2.LIZIZ;
            if (c599002Fd4 != null) {
                c599002Fd4.LJ("hunter_ability", "onHunterLoadEnd");
            }
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
        HashMap map;
        HashMap<String, Object> map2;
        IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView);
        C2322951Fpa c2322951Fpa = this.b.LJFF;
        if (c2322951Fpa != null) {
            Map<String, Object> pageDataByKey = null;
            if (annieXLynxView != null) {
                pageDataByKey = annieXLynxView.getPageDataByKey(new String[]{"preserveData"});
            }
            if ((pageDataByKey instanceof HashMap) && (map = (HashMap) pageDataByKey) != null) {
                Object obj = map.get("preserveData");
                if ((obj instanceof HashMap) && (map2 = (HashMap) obj) != null) {
                    c2322951Fpa.LIZIZ = map2;
                }
            }
        }
        C2214791BfW c2214791BfW = this.a;
        if (c2214791BfW != null) {
            C599002Fd c599002Fd = c2214791BfW.LIZIZ;
            if (c599002Fd != null) {
                c599002Fd.LIZLLL("hunter_ability", "onDataUpdated");
            }
            Set<Object> set = c2214791BfW.LIZ.get(IHunterLifecycle.class);
            if (set != null) {
                for (Object obj2 : set) {
                    if (obj2 instanceof IHunterLifecycle) {
                        try {
                            IAnnieXLifeCycle annieXLifecycle = ((IHunterLifecycle) obj2).getAnnieXLifecycle();
                            if (annieXLifecycle != null) {
                                annieXLifecycle.onDataUpdated(annieXLynxView);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.hu.ann1.HunterAnnieXDelegate$lifeCycleDelegate$1", "odupd", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th, "hunter " + IHunterLifecycle.class + ' ' + obj2.getClass().getName() + " dispatch fail");
                        }
                    }
                }
            }
            C599002Fd c599002Fd2 = c2214791BfW.LIZIZ;
            if (c599002Fd2 != null) {
                c599002Fd2.LJ("hunter_ability", "onDataUpdated");
            }
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onRuntimeReady(AnnieXLynxView annieXLynxView) {
        IAnnieXLifeCycle.DefaultImpls.onRuntimeReady(this, annieXLynxView);
        C2214791BfW c2214791BfW = this.a;
        if (c2214791BfW != null) {
            C599002Fd c599002Fd = c2214791BfW.LIZIZ;
            if (c599002Fd != null) {
                c599002Fd.LIZLLL("hunter_ability", "onJSRuntimeReady");
            }
            Set<Object> set = c2214791BfW.LIZ.get(IHunterLifecycle.class);
            if (set != null) {
                for (Object obj : set) {
                    if (obj instanceof IHunterLifecycle) {
                        try {
                            ((IHunterLifecycle) obj).onJSRuntimeReady();
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.hu.ann1.HunterAnnieXDelegate$lifeCycleDelegate$1", "orunrea2", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th, "hunter " + IHunterLifecycle.class + ' ' + obj.getClass().getName() + " dispatch fail");
                        }
                    }
                }
            }
            C599002Fd c599002Fd2 = c2214791BfW.LIZIZ;
            if (c599002Fd2 != null) {
                c599002Fd2.LJ("hunter_ability", "onJSRuntimeReady");
            }
        }
        C2214791BfW c2214791BfW2 = this.a;
        if (c2214791BfW2 != null) {
            C599002Fd c599002Fd3 = c2214791BfW2.LIZIZ;
            if (c599002Fd3 != null) {
                c599002Fd3.LIZLLL("hunter_ability", "onRuntimeReady");
            }
            Set<Object> set2 = c2214791BfW2.LIZ.get(IHunterLifecycle.class);
            if (set2 != null) {
                for (Object obj2 : set2) {
                    if (obj2 instanceof IHunterLifecycle) {
                        try {
                            IAnnieXLifeCycle annieXLifecycle = ((IHunterLifecycle) obj2).getAnnieXLifecycle();
                            if (annieXLifecycle != null) {
                                try {
                                    annieXLifecycle.onRuntimeReady(annieXLynxView);
                                } catch (Throwable th2) {
                                    th = th2;
                                    CatcherTrace.reportThrowable(th, "c.b.ie.hu.ann1.HunterAnnieXDelegate$lifeCycleDelegate$1", "orunrea2", "java/lang/Throwable", ProfileManager.VERSION);
                                    EnsureManager.ensureNotReachHere(th, "hunter " + IHunterLifecycle.class + ' ' + obj2.getClass().getName() + " dispatch fail");
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                }
            }
            C599002Fd c599002Fd4 = c2214791BfW2.LIZIZ;
            if (c599002Fd4 != null) {
                c599002Fd4.LJ("hunter_ability", "onRuntimeReady");
            }
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
        IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView, jSONObject);
        C2214791BfW c2214791BfW = this.a;
        if (c2214791BfW != null) {
            C599002Fd c599002Fd = c2214791BfW.LIZIZ;
            if (c599002Fd != null) {
                c599002Fd.LIZLLL("hunter_ability", "onFirstLoadPerfReady");
            }
            Set<Object> set = c2214791BfW.LIZ.get(IHunterLifecycle.class);
            if (set != null) {
                for (Object obj : set) {
                    if (obj instanceof IHunterLifecycle) {
                        try {
                            IAnnieXLifeCycle annieXLifecycle = ((IHunterLifecycle) obj).getAnnieXLifecycle();
                            if (annieXLifecycle != null) {
                                annieXLifecycle.onFirstLoadPerfReady(annieXLynxView, jSONObject);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.hu.ann1.HunterAnnieXDelegate$lifeCycleDelegate$1", "ofirloper2rea2", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th, "hunter " + IHunterLifecycle.class + ' ' + obj.getClass().getName() + " dispatch fail");
                        }
                    }
                }
            }
            C599002Fd c599002Fd2 = c2214791BfW.LIZIZ;
            if (c599002Fd2 != null) {
                c599002Fd2.LJ("hunter_ability", "onFirstLoadPerfReady");
            }
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
        IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str);
        LIZ(new Throwable(str));
        C2214791BfW c2214791BfW = this.a;
        if (c2214791BfW != null) {
            C599002Fd c599002Fd = c2214791BfW.LIZIZ;
            if (c599002Fd != null) {
                c599002Fd.LIZLLL("hunter_ability", "onLoadFailed");
            }
            Set<Object> set = c2214791BfW.LIZ.get(IHunterLifecycle.class);
            if (set != null) {
                for (Object obj : set) {
                    if (obj instanceof IHunterLifecycle) {
                        try {
                            IAnnieXLifeCycle annieXLifecycle = ((IHunterLifecycle) obj).getAnnieXLifecycle();
                            if (annieXLifecycle != null) {
                                annieXLifecycle.onLoadFailed(annieXLynxView, str);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.hu.ann1.HunterAnnieXDelegate$lifeCycleDelegate$1", "olofai", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th, "hunter " + IHunterLifecycle.class + ' ' + obj.getClass().getName() + " dispatch fail");
                        }
                    }
                }
            }
            C599002Fd c599002Fd2 = c2214791BfW.LIZIZ;
            if (c599002Fd2 != null) {
                c599002Fd2.LJ("hunter_ability", "onLoadFailed");
            }
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri, annieXLynxView);
        C2214791BfW c2214791BfW = this.a;
        if (c2214791BfW != null) {
            C599002Fd c599002Fd = c2214791BfW.LIZIZ;
            if (c599002Fd != null) {
                c599002Fd.LIZLLL("hunter_ability", "onLoadStart");
            }
            Set<Object> set = c2214791BfW.LIZ.get(IHunterLifecycle.class);
            if (set != null) {
                for (Object obj : set) {
                    if (obj instanceof IHunterLifecycle) {
                        try {
                            IAnnieXLifeCycle annieXLifecycle = ((IHunterLifecycle) obj).getAnnieXLifecycle();
                            if (annieXLifecycle != null) {
                                annieXLifecycle.onLoadStart(uri, annieXLynxView);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.hu.ann1.HunterAnnieXDelegate$lifeCycleDelegate$1", "olost", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th, "hunter " + IHunterLifecycle.class + ' ' + obj.getClass().getName() + " dispatch fail");
                        }
                    }
                }
            }
            C599002Fd c599002Fd2 = c2214791BfW.LIZIZ;
            if (c599002Fd2 != null) {
                c599002Fd2.LJ("hunter_ability", "onLoadStart");
            }
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onPageStart(AnnieXLynxView annieXLynxView, String str) {
        IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView, str);
        C2214791BfW c2214791BfW = this.a;
        if (c2214791BfW != null) {
            C599002Fd c599002Fd = c2214791BfW.LIZIZ;
            if (c599002Fd != null) {
                c599002Fd.LIZLLL("hunter_ability", "onPageStart");
            }
            Set<Object> set = c2214791BfW.LIZ.get(IHunterLifecycle.class);
            if (set != null) {
                for (Object obj : set) {
                    if (obj instanceof IHunterLifecycle) {
                        try {
                            IAnnieXLifeCycle annieXLifecycle = ((IHunterLifecycle) obj).getAnnieXLifecycle();
                            if (annieXLifecycle != null) {
                                annieXLifecycle.onPageStart(annieXLynxView, str);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.hu.ann1.HunterAnnieXDelegate$lifeCycleDelegate$1", "opagst", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th, "hunter " + IHunterLifecycle.class + ' ' + obj.getClass().getName() + " dispatch fail");
                        }
                    }
                }
            }
            C599002Fd c599002Fd2 = c2214791BfW.LIZIZ;
            if (c599002Fd2 != null) {
                c599002Fd2.LJ("hunter_ability", "onPageStart");
            }
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
        IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, lynxError);
        C2214791BfW c2214791BfW = this.a;
        if (c2214791BfW != null) {
            C599002Fd c599002Fd = c2214791BfW.LIZIZ;
            if (c599002Fd != null) {
                c599002Fd.LIZLLL("hunter_ability", "onReceivedError");
            }
            Set<Object> set = c2214791BfW.LIZ.get(IHunterLifecycle.class);
            if (set != null) {
                for (Object obj : set) {
                    if (obj instanceof IHunterLifecycle) {
                        try {
                            IAnnieXLifeCycle annieXLifecycle = ((IHunterLifecycle) obj).getAnnieXLifecycle();
                            if (annieXLifecycle != null) {
                                annieXLifecycle.onReceivedError(annieXLynxView, lynxError);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.hu.ann1.HunterAnnieXDelegate$lifeCycleDelegate$1", "orec3er", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th, "hunter " + IHunterLifecycle.class + ' ' + obj.getClass().getName() + " dispatch fail");
                        }
                    }
                }
            }
            C599002Fd c599002Fd2 = c2214791BfW.LIZIZ;
            if (c599002Fd2 != null) {
                c599002Fd2.LJ("hunter_ability", "onReceivedError");
            }
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTemplateReady(String resFrom, boolean z) {
        Intrinsics.checkNotNullParameter(resFrom, "resFrom");
        IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, resFrom, z);
        C2214791BfW c2214791BfW = this.a;
        if (c2214791BfW != null) {
            C599002Fd c599002Fd = c2214791BfW.LIZIZ;
            if (c599002Fd != null) {
                c599002Fd.LIZLLL("hunter_ability", "onTemplateReady");
            }
            Set<Object> set = c2214791BfW.LIZ.get(IHunterLifecycle.class);
            if (set != null) {
                for (Object obj : set) {
                    if (obj instanceof IHunterLifecycle) {
                        try {
                            IAnnieXLifeCycle annieXLifecycle = ((IHunterLifecycle) obj).getAnnieXLifecycle();
                            if (annieXLifecycle != null) {
                                annieXLifecycle.onTemplateReady(resFrom, z);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.hu.ann1.HunterAnnieXDelegate$lifeCycleDelegate$1", "otemrea2", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th, "hunter " + IHunterLifecycle.class + ' ' + obj.getClass().getName() + " dispatch fail");
                        }
                    }
                }
            }
            C599002Fd c599002Fd2 = c2214791BfW.LIZIZ;
            if (c599002Fd2 != null) {
                c599002Fd2.LJ("hunter_ability", "onTemplateReady");
            }
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
        IAnnieXLifeCycle.DefaultImpls.onUpdatePerfReady(this, annieXLynxView, jSONObject);
        C2214791BfW c2214791BfW = this.a;
        if (c2214791BfW != null) {
            C599002Fd c599002Fd = c2214791BfW.LIZIZ;
            if (c599002Fd != null) {
                c599002Fd.LIZLLL("hunter_ability", "onUpdatePerfReady");
            }
            Set<Object> set = c2214791BfW.LIZ.get(IHunterLifecycle.class);
            if (set != null) {
                for (Object obj : set) {
                    if (obj instanceof IHunterLifecycle) {
                        try {
                            IAnnieXLifeCycle annieXLifecycle = ((IHunterLifecycle) obj).getAnnieXLifecycle();
                            if (annieXLifecycle != null) {
                                annieXLifecycle.onUpdatePerfReady(annieXLynxView, jSONObject);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.hu.ann1.HunterAnnieXDelegate$lifeCycleDelegate$1", "ouper2rea2", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th, "hunter " + IHunterLifecycle.class + ' ' + obj.getClass().getName() + " dispatch fail");
                        }
                    }
                }
            }
            C599002Fd c599002Fd2 = c2214791BfW.LIZIZ;
            if (c599002Fd2 != null) {
                c599002Fd2.LJ("hunter_ability", "onUpdatePerfReady");
            }
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        IAnnieXLifeCycle.DefaultImpls.onLoadFail(this, uri, e);
        LIZ(e);
        C2214791BfW c2214791BfW = this.a;
        if (c2214791BfW != null) {
            C599002Fd c599002Fd = c2214791BfW.LIZIZ;
            if (c599002Fd != null) {
                c599002Fd.LIZLLL("hunter_ability", "onLoadFail");
            }
            Set<Object> set = c2214791BfW.LIZ.get(IHunterLifecycle.class);
            if (set != null) {
                for (Object obj : set) {
                    if (obj instanceof IHunterLifecycle) {
                        try {
                            IAnnieXLifeCycle annieXLifecycle = ((IHunterLifecycle) obj).getAnnieXLifecycle();
                            if (annieXLifecycle != null) {
                                annieXLifecycle.onLoadFail(uri, e);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.hu.ann1.HunterAnnieXDelegate$lifeCycleDelegate$1", "olofa", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th, "hunter " + IHunterLifecycle.class + ' ' + obj.getClass().getName() + " dispatch fail");
                        }
                    }
                }
            }
            C599002Fd c599002Fd2 = c2214791BfW.LIZIZ;
            if (c599002Fd2 != null) {
                c599002Fd2.LJ("hunter_ability", "onLoadFail");
            }
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onReceivedError(AnnieXLynxView annieXLynxView, String str) {
        IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, str);
        C2214791BfW c2214791BfW = this.a;
        if (c2214791BfW != null) {
            C599002Fd c599002Fd = c2214791BfW.LIZIZ;
            if (c599002Fd != null) {
                c599002Fd.LIZLLL("hunter_ability", "onReceivedError");
            }
            Set<Object> set = c2214791BfW.LIZ.get(IHunterLifecycle.class);
            if (set != null) {
                for (Object obj : set) {
                    if (obj instanceof IHunterLifecycle) {
                        try {
                            IAnnieXLifeCycle annieXLifecycle = ((IHunterLifecycle) obj).getAnnieXLifecycle();
                            if (annieXLifecycle != null) {
                                annieXLifecycle.onReceivedError(annieXLynxView, str);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.hu.ann1.HunterAnnieXDelegate$lifeCycleDelegate$1", "orec3er", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th, "hunter " + IHunterLifecycle.class + ' ' + obj.getClass().getName() + " dispatch fail");
                        }
                    }
                }
            }
            C599002Fd c599002Fd2 = c2214791BfW.LIZIZ;
            if (c599002Fd2 != null) {
                c599002Fd2.LJ("hunter_ability", "onReceivedError");
            }
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
        Map<String, Object> pageDataByKey;
        HashMap map;
        HashMap<String, Object> map2;
        IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri, annieXLynxView);
        AnnieXLynxModel annieXLynxModel = this.b.LJI;
        if (annieXLynxModel != null) {
            annieXLynxModel.getLynxViewBuilderParams();
        }
        HunterAnnieXDelegate hunterAnnieXDelegate = this.b;
        hunterAnnieXDelegate.LJIIIIZZ = true;
        C2322951Fpa c2322951Fpa = hunterAnnieXDelegate.LJFF;
        String str = null;
        if (c2322951Fpa != null) {
            if (annieXLynxView != null) {
                pageDataByKey = annieXLynxView.getPageDataByKey(new String[]{"preserveData"});
            } else {
                pageDataByKey = null;
            }
            if ((pageDataByKey instanceof HashMap) && (map = (HashMap) pageDataByKey) != null) {
                Object obj = map.get("preserveData");
                if ((obj instanceof HashMap) && (map2 = (HashMap) obj) != null && map2.isEmpty()) {
                    c2322951Fpa.LIZIZ = map2;
                }
            }
        }
        C2214791BfW c2214791BfW = this.a;
        if (c2214791BfW != null) {
            C599002Fd c599002Fd = c2214791BfW.LIZIZ;
            if (c599002Fd != null) {
                c599002Fd.LIZLLL("hunter_ability", "onLoadSuccess");
            }
            Set<Object> set = c2214791BfW.LIZ.get(IHunterLifecycle.class);
            if (set != null) {
                for (Object obj2 : set) {
                    if (obj2 instanceof IHunterLifecycle) {
                        try {
                            ((IHunterLifecycle) obj2).onLoadSuccess(str);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.hu.ann1.HunterAnnieXDelegate$lifeCycleDelegate$1", "olourisu", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th, "hunter " + IHunterLifecycle.class + ' ' + obj2.getClass().getName() + " dispatch fail");
                        }
                    }
                    str = null;
                }
            }
            C599002Fd c599002Fd2 = c2214791BfW.LIZIZ;
            if (c599002Fd2 != null) {
                c599002Fd2.LJ("hunter_ability", "onLoadSuccess");
            }
        }
        this.b.LJII.LIZIZ(HunterLoadParams.HunterLoadStatus.SUCCESS);
        C2214791BfW c2214791BfW2 = this.a;
        if (c2214791BfW2 != null) {
            HunterAnnieXDelegate hunterAnnieXDelegate2 = this.b;
            C599002Fd c599002Fd3 = c2214791BfW2.LIZIZ;
            if (c599002Fd3 != null) {
                c599002Fd3.LIZLLL("hunter_ability", "onHunterLoadEnd");
            }
            Set<Object> set2 = c2214791BfW2.LIZ.get(IHunterLifecycle.class);
            if (set2 != null) {
                for (Object obj3 : set2) {
                    if (obj3 instanceof IHunterLifecycle) {
                        try {
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        try {
                            ((IHunterLifecycle) obj3).onHunterLoadEnd(hunterAnnieXDelegate2.LJII);
                        } catch (Throwable th3) {
                            th = th3;
                            CatcherTrace.reportThrowable(th, "c.b.ie.hu.ann1.HunterAnnieXDelegate$lifeCycleDelegate$1", "olourisu", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th, "hunter " + IHunterLifecycle.class + ' ' + obj3.getClass().getName() + " dispatch fail");
                        }
                    }
                }
            }
            C599002Fd c599002Fd4 = c2214791BfW2.LIZIZ;
            if (c599002Fd4 != null) {
                c599002Fd4.LJ("hunter_ability", "onHunterLoadEnd");
            }
        }
        C2214791BfW c2214791BfW3 = this.a;
        if (c2214791BfW3 != null) {
            C599002Fd c599002Fd5 = c2214791BfW3.LIZIZ;
            if (c599002Fd5 != null) {
                c599002Fd5.LIZLLL("hunter_ability", "onLoadUriSuccess");
            }
            Set<Object> set3 = c2214791BfW3.LIZ.get(IHunterLifecycle.class);
            if (set3 != null) {
                for (Object obj4 : set3) {
                    if (obj4 instanceof IHunterLifecycle) {
                        try {
                            IAnnieXLifeCycle annieXLifecycle = ((IHunterLifecycle) obj4).getAnnieXLifecycle();
                            if (annieXLifecycle != null) {
                                try {
                                    annieXLifecycle.onLoadUriSuccess(uri, annieXLynxView);
                                } catch (Throwable th4) {
                                    th = th4;
                                    CatcherTrace.reportThrowable(th, "c.b.ie.hu.ann1.HunterAnnieXDelegate$lifeCycleDelegate$1", "olourisu", "java/lang/Throwable", ProfileManager.VERSION);
                                    EnsureManager.ensureNotReachHere(th, "hunter " + IHunterLifecycle.class + ' ' + obj4.getClass().getName() + " dispatch fail");
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    }
                }
            }
            C599002Fd c599002Fd6 = c2214791BfW3.LIZIZ;
            if (c599002Fd6 != null) {
                c599002Fd6.LJ("hunter_ability", "onLoadUriSuccess");
            }
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onModuleMethodInvoked(String str, String str2, int i) {
        IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str, str2, i);
        C2214791BfW c2214791BfW = this.a;
        if (c2214791BfW != null) {
            C599002Fd c599002Fd = c2214791BfW.LIZIZ;
            if (c599002Fd != null) {
                c599002Fd.LIZLLL("hunter_ability", "onModuleMethodInvoked");
            }
            Set<Object> set = c2214791BfW.LIZ.get(IHunterLifecycle.class);
            if (set != null) {
                for (Object obj : set) {
                    if (obj instanceof IHunterLifecycle) {
                        try {
                            IAnnieXLifeCycle annieXLifecycle = ((IHunterLifecycle) obj).getAnnieXLifecycle();
                            if (annieXLifecycle != null) {
                                annieXLifecycle.onModuleMethodInvoked(str, str2, i);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.hu.ann1.HunterAnnieXDelegate$lifeCycleDelegate$1", "onModuleMethodInvoked", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th, "hunter " + IHunterLifecycle.class + ' ' + obj.getClass().getName() + " dispatch fail");
                        }
                    }
                }
            }
            C599002Fd c599002Fd2 = c2214791BfW.LIZIZ;
            if (c599002Fd2 != null) {
                c599002Fd2.LJ("hunter_ability", "onModuleMethodInvoked");
            }
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
        IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map, map2, str);
        C2214791BfW c2214791BfW = this.a;
        if (c2214791BfW != null) {
            C599002Fd c599002Fd = c2214791BfW.LIZIZ;
            if (c599002Fd != null) {
                c599002Fd.LIZLLL("hunter_ability", "onTimingUpdate");
            }
            Set<Object> set = c2214791BfW.LIZ.get(IHunterLifecycle.class);
            if (set != null) {
                for (Object obj : set) {
                    if (obj instanceof IHunterLifecycle) {
                        try {
                            IAnnieXLifeCycle annieXLifecycle = ((IHunterLifecycle) obj).getAnnieXLifecycle();
                            if (annieXLifecycle != null) {
                                annieXLifecycle.onTimingUpdate(map, map2, str);
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.hu.ann1.HunterAnnieXDelegate$lifeCycleDelegate$1", "otimu", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th, "hunter " + IHunterLifecycle.class + ' ' + obj.getClass().getName() + " dispatch fail");
                        }
                    }
                }
            }
            C599002Fd c599002Fd2 = c2214791BfW.LIZIZ;
            if (c599002Fd2 != null) {
                c599002Fd2.LJ("hunter_ability", "onTimingUpdate");
            }
        }
    }

    @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
    public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler handler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handler, "handler");
        IAnnieXLifeCycle.DefaultImpls.loadImage(this, context, str, str2, f, f2, transformer, handler);
        C2214791BfW c2214791BfW = this.a;
        if (c2214791BfW != null) {
            C599002Fd c599002Fd = c2214791BfW.LIZIZ;
            if (c599002Fd != null) {
                c599002Fd.LIZLLL("hunter_ability", "loadImage");
            }
            Set<Object> set = c2214791BfW.LIZ.get(IHunterLifecycle.class);
            if (set != null) {
                for (Object obj : set) {
                    if (obj instanceof IHunterLifecycle) {
                        try {
                            IAnnieXLifeCycle annieXLifecycle = ((IHunterLifecycle) obj).getAnnieXLifecycle();
                            if (annieXLifecycle != null) {
                                try {
                                    annieXLifecycle.loadImage(context, str, str2, f, f2, transformer, handler);
                                } catch (Throwable th) {
                                    th = th;
                                    CatcherTrace.reportThrowable(th, "c.b.ie.hu.ann1.HunterAnnieXDelegate$lifeCycleDelegate$1", "loim", "java/lang/Throwable", ProfileManager.VERSION);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("hunter ");
                                    sb.append(IHunterLifecycle.class);
                                    sb.append(' ');
                                    sb.append(obj.getClass().getName());
                                    sb.append(" dispatch fail");
                                    EnsureManager.ensureNotReachHere(th, StringBuilderCache.release(sb));
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                }
            }
            C599002Fd c599002Fd2 = c2214791BfW.LIZIZ;
            if (c599002Fd2 != null) {
                c599002Fd2.LJ("hunter_ability", "loadImage");
            }
        }
    }
}
