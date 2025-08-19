package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletRLContext;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.hunter.ability.IHunterLifecycle;
import com.bytedance.ies.hunter.ability.TemplateBundleSourceEnum;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.bullet.HunterBulletDelegate;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FpY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2322931FpY extends IBulletLifeCycle.Base {
    public C2214791BfW a;
    public final /* synthetic */ HunterBulletDelegate b;

    public C2322931FpY(HunterBulletDelegate hunterBulletDelegate) {
        this.b = hunterBulletDelegate;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.b.LIZJ = iKitViewService;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onRuntimeReady(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onRuntimeReady(uri, iKitViewService);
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
                            CatcherTrace.reportThrowable(th, "c.b.ie.hu.bul.HunterBulletDelegate$lifeCycleDelegate$1", "orunrea2", "java/lang/Throwable", ProfileManager.VERSION);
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
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadFail(Uri uri, Throwable e) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        super.onLoadFail(uri, e);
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
                            ((IHunterLifecycle) obj).onLoadFail(e);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.hu.bul.HunterBulletDelegate$lifeCycleDelegate$1", "olofa", "java/lang/Throwable", ProfileManager.VERSION);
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
        this.b.LJII.LIZIZ(HunterLoadParams.HunterLoadStatus.FAILED);
        HunterBulletDelegate hunterBulletDelegate = this.b;
        hunterBulletDelegate.LJII.LIZJ = e;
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
                            ((IHunterLifecycle) obj2).onHunterLoadEnd(hunterBulletDelegate.LJII);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.ie.hu.bul.HunterBulletDelegate$lifeCycleDelegate$1", "olofa", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th2, "hunter " + IHunterLifecycle.class + ' ' + obj2.getClass().getName() + " dispatch fail");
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

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
        String str;
        BulletContext bulletContext;
        BulletRLContext resourceContext;
        Intrinsics.checkNotNullParameter(uri, "uri");
        BulletContainerView bulletContainerView = this.b.LIZIZ;
        if (bulletContainerView == null || (bulletContext = bulletContainerView.getBulletContext()) == null || (resourceContext = bulletContext.getResourceContext()) == null || (str = resourceContext.LIZ) == null) {
            str = "unknown";
        }
        this.b.LIZJ = iKitViewService;
        if (Intrinsics.areEqual(str, "templateBundle")) {
            HunterContext hunterContext = this.b.LIZLLL;
            if (hunterContext != null) {
                TemplateBundleSourceEnum templateBundleSourceEnum = hunterContext.LJIIIZ;
                if (templateBundleSourceEnum == null) {
                    templateBundleSourceEnum = TemplateBundleSourceEnum.FROM_CACHE;
                }
                hunterContext.LIZIZ(templateBundleSourceEnum);
            }
        } else {
            HunterContext hunterContext2 = this.b.LIZLLL;
            if (hunterContext2 != null) {
                hunterContext2.LJIIIIZZ = str;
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
                for (Object obj : set) {
                    if (obj instanceof IHunterLifecycle) {
                        try {
                            ((IHunterLifecycle) obj).onLoadSuccess(null);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.hu.bul.HunterBulletDelegate$lifeCycleDelegate$1", "olourisu", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th, "hunter " + IHunterLifecycle.class + ' ' + obj.getClass().getName() + " dispatch fail");
                        }
                    }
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
            HunterBulletDelegate hunterBulletDelegate = this.b;
            C599002Fd c599002Fd3 = c2214791BfW2.LIZIZ;
            if (c599002Fd3 != null) {
                c599002Fd3.LIZLLL("hunter_ability", "onHunterLoadEnd");
            }
            Set<Object> set2 = c2214791BfW2.LIZ.get(IHunterLifecycle.class);
            if (set2 != null) {
                for (Object obj2 : set2) {
                    if (obj2 instanceof IHunterLifecycle) {
                        try {
                            ((IHunterLifecycle) obj2).onHunterLoadEnd(hunterBulletDelegate.LJII);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.ie.hu.bul.HunterBulletDelegate$lifeCycleDelegate$1", "olourisu", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th2, "hunter " + IHunterLifecycle.class + ' ' + obj2.getClass().getName() + " dispatch fail");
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

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        C2214791BfW c2214791BfW = this.a;
        if (c2214791BfW != null) {
            C599002Fd c599002Fd = c2214791BfW.LIZIZ;
            if (c599002Fd != null) {
                c599002Fd.LIZLLL("hunter_ability", "onDestroy");
            }
            Set<Object> set = c2214791BfW.LIZ.get(IHunterLifecycle.class);
            if (set != null) {
                for (Object obj : set) {
                    if (obj instanceof IHunterLifecycle) {
                        try {
                            ((IHunterLifecycle) obj).onDestroy();
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.ie.hu.bul.HunterBulletDelegate$lifeCycleDelegate$1", "okivdes", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th2, "hunter " + IHunterLifecycle.class + ' ' + obj.getClass().getName() + " dispatch fail");
                        }
                    }
                }
            }
            C599002Fd c599002Fd2 = c2214791BfW.LIZIZ;
            if (c599002Fd2 != null) {
                c599002Fd2.LJ("hunter_ability", "onDestroy");
            }
        }
    }
}
