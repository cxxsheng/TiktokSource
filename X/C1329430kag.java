package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kag, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1329430kag extends BaseUriLoadDelegate {
    public final List<BaseUriLoadDelegate> a;

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewCreate() {
        Unit unit;
        super.onBulletViewCreate();
        for (IBulletLifeCycle.Base base : this.a) {
            if (base == null) {
                unit = null;
            } else {
                try {
                    base.onBulletViewCreate();
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.loa4", "obulvc", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewRelease() {
        Unit unit;
        super.onBulletViewRelease();
        for (IBulletLifeCycle.Base base : this.a) {
            if (base == null) {
                unit = null;
            } else {
                try {
                    base.onBulletViewRelease();
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.loa4", "obulvrel", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1329430kag(List<? extends BaseUriLoadDelegate> delegates) {
        Intrinsics.checkNotNullParameter(delegates, "delegates");
        this.a = delegates;
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
        Unit unit;
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onKitViewCreate(uri, iKitViewService);
        for (IBulletLifeCycle.Base base : this.a) {
            if (base == null) {
                unit = null;
            } else {
                try {
                    base.onKitViewCreate(uri, iKitViewService);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.loa4", "okivc", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadFail(Uri uri, Throwable e) {
        Unit unit;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        for (IBulletLifeCycle.Base base : this.a) {
            if (base == null) {
                unit = null;
            } else {
                try {
                    base.onLoadFail(uri, e);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.loa4", "olofa", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        Unit unit;
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onLoadStart(uri, iBulletContainer);
        for (IBulletLifeCycle.Base base : this.a) {
            if (base == null) {
                unit = null;
            } else {
                try {
                    base.onLoadStart(uri, iBulletContainer);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.loa4", "olost", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
        Unit unit;
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.onLoadUriSuccess(uri, iKitViewService);
        for (IBulletLifeCycle.Base base : this.a) {
            if (base == null) {
                unit = null;
            } else {
                try {
                    base.onLoadUriSuccess(uri, iKitViewService);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.loa4", "olourisu", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        Unit unit;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        super.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
        for (IBulletLifeCycle.Base base : this.a) {
            if (base == null) {
                unit = null;
            } else {
                try {
                    base.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
                    unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.hy.im.wr.loa4", "olomodsu", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Result.m1866constructorimpl(unit);
        }
    }
}
