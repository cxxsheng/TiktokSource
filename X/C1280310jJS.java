package X;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.bytedance.android.ug.legacy.shortcut.ShortcutDelegateActivity;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jJS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1280310jJS implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ ShortcutDelegateActivity a;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public C1280310jJS(ShortcutDelegateActivity shortcutDelegateActivity) {
        this.a = shortcutDelegateActivity;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof IMainActivity) {
            final ShortcutDelegateActivity shortcutDelegateActivity = this.a;
            shortcutDelegateActivity.getClass();
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).asyncServiceWithActivity(shortcutDelegateActivity, "os_3dtouch", new SimpleServiceLoadCallback() { // from class: X.0kdI
                @Override // com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback, com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onFailed() {
                    shortcutDelegateActivity.finish();
                }

                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onLoad(AsyncAVService service, long j) {
                    Intrinsics.checkNotNullParameter(service, "service");
                    RecordConfig.Builder builder = new RecordConfig.Builder();
                    builder.shootWay("os_3dtouch");
                    builder.enterMethod("click_3d_touch");
                    builder.enterFrom("os_3dtouch");
                    service.uiService().recordService().startRecord(shortcutDelegateActivity, builder.build());
                    shortcutDelegateActivity.finish();
                }
            });
            ApplicationHolder.getApplication().unregisterActivityLifecycleCallbacks(this);
        }
    }
}
