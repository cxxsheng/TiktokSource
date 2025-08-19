package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.base.lynx.LynxError;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qHD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1548000qHD extends BaseLynxClientDelegate {
    public final List<BaseLynxClientDelegate> a;

    /* JADX WARN: Multi-variable type inference failed */
    public C1548000qHD(List<? extends BaseLynxClientDelegate> delegates) {
        Intrinsics.checkNotNullParameter(delegates, "delegates");
        this.a = delegates;
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onFirstScreen(IKitViewService iKitViewService) {
        Unit unit;
        for (ILynxClientDelegate.Base base : this.a) {
            if (base == null) {
                unit = null;
            } else {
                try {
                    base.onFirstScreen(iKitViewService);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.lyn3", "ofirscr", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onLoadSuccess(IKitViewService iKitViewService) {
        Unit unit;
        for (ILynxClientDelegate.Base base : this.a) {
            if (base == null) {
                unit = null;
            } else {
                try {
                    base.onLoadSuccess(iKitViewService);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.lyn3", "olosu", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onPageUpdate(IKitViewService iKitViewService) {
        Unit unit;
        for (ILynxClientDelegate.Base base : this.a) {
            if (base == null) {
                unit = null;
            } else {
                try {
                    base.onPageUpdate(iKitViewService);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.lyn3", "opagu", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onRuntimeReady(IKitViewService iKitViewService) {
        Unit unit;
        for (ILynxClientDelegate.Base base : this.a) {
            if (base == null) {
                unit = null;
            } else {
                try {
                    base.onRuntimeReady(iKitViewService);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.lyn3", "orunrea2", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onFirstLoadPerfReady(IKitViewService iKitViewService, JSONObject jSONObject) {
        Unit unit;
        for (ILynxClientDelegate.Base base : this.a) {
            if (base == null) {
                unit = null;
            } else {
                try {
                    base.onFirstLoadPerfReady(iKitViewService, jSONObject);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.lyn3", "ofirloper2rea2", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onLoadFailed(IKitViewService iKitViewService, String str) {
        Unit unit;
        for (ILynxClientDelegate.Base base : this.a) {
            if (base == null) {
                unit = null;
            } else {
                try {
                    base.onLoadFailed(iKitViewService, str);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.lyn3", "olofai", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onPageStart(IKitViewService iKitViewService, String str) {
        Unit unit;
        for (ILynxClientDelegate.Base base : this.a) {
            if (base == null) {
                unit = null;
            } else {
                try {
                    base.onPageStart(iKitViewService, str);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.lyn3", "opagst", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onReceivedError(IKitViewService iKitViewService, LynxError lynxError) {
        Unit unit;
        for (ILynxClientDelegate.Base base : this.a) {
            if (base == null) {
                unit = null;
            } else {
                try {
                    base.onReceivedError(iKitViewService, lynxError);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.lyn3", "orec3er", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onUpdatePerfReady(IKitViewService iKitViewService, JSONObject jSONObject) {
        Unit unit;
        for (ILynxClientDelegate.Base base : this.a) {
            if (base == null) {
                unit = null;
            } else {
                try {
                    base.onUpdatePerfReady(iKitViewService, jSONObject);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.lyn3", "ouper2rea2", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
    public final void onReceivedError(IKitViewService iKitViewService, String str) {
        Unit unit;
        for (ILynxClientDelegate.Base base : this.a) {
            if (base == null) {
                unit = null;
            } else {
                try {
                    base.onReceivedError(iKitViewService, str);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.lyn3", "orec3er", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }
}
