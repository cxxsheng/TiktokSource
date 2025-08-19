package X;

import android.app.Activity;
import android.view.View;
import com.bytedance.android.ec.common.api.marketing.IMarketingLiveLynxViewService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O8Y, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O8Y implements InterfaceC618350O7a {
    public IMarketingLiveLynxViewService LIZ;

    public final View LIZ() {
        IMarketingLiveLynxViewService iMarketingLiveLynxViewService = this.LIZ;
        if (iMarketingLiveLynxViewService != null) {
            return iMarketingLiveLynxViewService.getKitView();
        }
        return null;
    }

    @Override // X.InterfaceC618350O7a
    public final View getHybridView() {
        IMarketingLiveLynxViewService iMarketingLiveLynxViewService = this.LIZ;
        if (iMarketingLiveLynxViewService != null) {
            return iMarketingLiveLynxViewService.getView();
        }
        return null;
    }

    @Override // X.InterfaceC618350O7a
    public final void release() {
        Unit unit;
        try {
            IMarketingLiveLynxViewService iMarketingLiveLynxViewService = this.LIZ;
            if (iMarketingLiveLynxViewService != null) {
                iMarketingLiveLynxViewService.release();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mar.sd.im.hy.liv230", "rel", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LIZIZ(String eventName, Object obj) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        IMarketingLiveLynxViewService iMarketingLiveLynxViewService = this.LIZ;
        if (iMarketingLiveLynxViewService != null) {
            iMarketingLiveLynxViewService.sendJSEvent(eventName, obj);
        }
    }

    public C0O8Y(Activity activity, String url, C0OCT callback) {
        IMarketingLiveLynxViewService iMarketingLiveLynxViewServiceCreateLynxComponent;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            IMarketingLiveLynxViewService iMarketingLiveLynxViewService = (IMarketingLiveLynxViewService) ServiceManager.get().getService(IMarketingLiveLynxViewService.class);
            if (iMarketingLiveLynxViewService != null) {
                iMarketingLiveLynxViewServiceCreateLynxComponent = iMarketingLiveLynxViewService.createLynxComponent(activity, url, callback);
            } else {
                iMarketingLiveLynxViewServiceCreateLynxComponent = null;
            }
            this.LIZ = iMarketingLiveLynxViewServiceCreateLynxComponent;
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mar.sd.im.hy.liv230", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
