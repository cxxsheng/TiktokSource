package X;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qK4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1549770qK4 extends BaseBulletActivityDelegate {
    public final List<BaseBulletActivityDelegate> a;

    /* JADX WARN: Multi-variable type inference failed */
    public C1549770qK4(List<? extends BaseBulletActivityDelegate> delegates) {
        Intrinsics.checkNotNullParameter(delegates, "delegates");
        this.a = delegates;
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onDestroy(Activity activity) {
        Unit unit;
        Intrinsics.checkNotNullParameter(activity, "activity");
        for (BaseBulletActivityDelegate baseBulletActivityDelegate : this.a) {
            if (baseBulletActivityDelegate == null) {
                unit = null;
            } else {
                try {
                    baseBulletActivityDelegate.onDestroy(activity);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.api.act4", "odes", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onPause(Activity activity) {
        Unit unit;
        Intrinsics.checkNotNullParameter(activity, "activity");
        for (BaseBulletActivityDelegate baseBulletActivityDelegate : this.a) {
            if (baseBulletActivityDelegate == null) {
                unit = null;
            } else {
                try {
                    baseBulletActivityDelegate.onPause(activity);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.api.act4", "opau", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onResume(Activity activity) {
        Unit unit;
        Intrinsics.checkNotNullParameter(activity, "activity");
        for (BaseBulletActivityDelegate baseBulletActivityDelegate : this.a) {
            if (baseBulletActivityDelegate == null) {
                unit = null;
            } else {
                try {
                    baseBulletActivityDelegate.onResume(activity);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.api.act4", "ores3", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onStart(Activity activity) {
        Unit unit;
        Intrinsics.checkNotNullParameter(activity, "activity");
        for (BaseBulletActivityDelegate baseBulletActivityDelegate : this.a) {
            if (baseBulletActivityDelegate == null) {
                unit = null;
            } else {
                try {
                    baseBulletActivityDelegate.onStart(activity);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.api.act4", "ost", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onStop(Activity activity) {
        Unit unit;
        Intrinsics.checkNotNullParameter(activity, "activity");
        for (BaseBulletActivityDelegate baseBulletActivityDelegate : this.a) {
            if (baseBulletActivityDelegate == null) {
                unit = null;
            } else {
                try {
                    baseBulletActivityDelegate.onStop(activity);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.api.act4", "osto", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final boolean shouldInterceptBackPressedEvent(Activity activity) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Iterator<T> it = this.a.iterator();
        do {
            boolean zShouldInterceptBackPressedEvent = false;
            if (!it.hasNext()) {
                return false;
            }
            BaseBulletActivityDelegate baseBulletActivityDelegate = (BaseBulletActivityDelegate) it.next();
            if (baseBulletActivityDelegate != null) {
                try {
                    zShouldInterceptBackPressedEvent = baseBulletActivityDelegate.shouldInterceptBackPressedEvent(activity);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.api.act4", "shointbacpre6e", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
            }
            objCreateFailure = Boolean.valueOf(zShouldInterceptBackPressedEvent);
            Result.m1866constructorimpl(objCreateFailure);
            Boolean bool = Boolean.FALSE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
        } while (!((Boolean) objCreateFailure).booleanValue());
        return true;
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onConfigurationChanged(Activity activity, Configuration configuration) {
        Unit unit;
        Intrinsics.checkNotNullParameter(activity, "activity");
        for (BaseBulletActivityDelegate baseBulletActivityDelegate : this.a) {
            if (baseBulletActivityDelegate == null) {
                unit = null;
            } else {
                try {
                    baseBulletActivityDelegate.onConfigurationChanged(activity, configuration);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.api.act4", "ocon22cha1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onCreate(Activity activity, Bundle bundle) {
        Unit unit;
        Intrinsics.checkNotNullParameter(activity, "activity");
        for (BaseBulletActivityDelegate baseBulletActivityDelegate : this.a) {
            if (baseBulletActivityDelegate == null) {
                unit = null;
            } else {
                try {
                    baseBulletActivityDelegate.onCreate(activity, bundle);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.api.act4", "oc", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onRestoreInstanceState(Activity activity, Bundle bundle) {
        Unit unit;
        Intrinsics.checkNotNullParameter(activity, "activity");
        for (BaseBulletActivityDelegate baseBulletActivityDelegate : this.a) {
            if (baseBulletActivityDelegate == null) {
                unit = null;
            } else {
                try {
                    baseBulletActivityDelegate.onRestoreInstanceState(activity, bundle);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.api.act4", "ores7ins1sta1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onSaveInstanceState(Activity activity, Bundle bundle) {
        Unit unit;
        Intrinsics.checkNotNullParameter(activity, "activity");
        for (BaseBulletActivityDelegate baseBulletActivityDelegate : this.a) {
            if (baseBulletActivityDelegate == null) {
                unit = null;
            } else {
                try {
                    baseBulletActivityDelegate.onSaveInstanceState(activity, bundle);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.api.act4", "osains1sta1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onWindowFocusChanged(Activity activity, boolean z) {
        Unit unit;
        Intrinsics.checkNotNullParameter(activity, "activity");
        for (BaseBulletActivityDelegate baseBulletActivityDelegate : this.a) {
            if (baseBulletActivityDelegate == null) {
                unit = null;
            } else {
                try {
                    baseBulletActivityDelegate.onWindowFocusChanged(activity, z);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.api.act4", "owifoccha1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onActivityResult(Activity activity, int i, int i2, Intent intent) {
        Unit unit;
        Intrinsics.checkNotNullParameter(activity, "activity");
        for (BaseBulletActivityDelegate baseBulletActivityDelegate : this.a) {
            if (baseBulletActivityDelegate == null) {
                unit = null;
            } else {
                try {
                    baseBulletActivityDelegate.onActivityResult(activity, i, i2, intent);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.api.act4", "oacres", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onRequestPermissionsResult(Activity activity, int i, String[] permissions, int[] grantResults) {
        Unit unit;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        for (BaseBulletActivityDelegate baseBulletActivityDelegate : this.a) {
            if (baseBulletActivityDelegate == null) {
                unit = null;
            } else {
                try {
                    baseBulletActivityDelegate.onRequestPermissionsResult(activity, i, permissions, grantResults);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.api.act4", "oreper4res", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }
}
