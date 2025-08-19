package X;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdFeedServiceDefault;
import com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdFeedService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0khq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1333870khq extends BaseBulletActivityDelegate {
    public final InterfaceC1330510kcQ a;

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onDestroy(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onPause(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C787810Uoa.LIZ(hashCode());
        this.a.onPause(activity);
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onResume(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C787810Uoa.LIZIZ(hashCode());
        this.a.onResume(activity);
    }

    public C1333870khq(Context context) {
        final Activity currentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof Activity) {
            currentActivity = (Activity) context;
        } else {
            currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        }
        if (currentActivity != null) {
            currentActivity.getApplication().registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0khr
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity) {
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

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    if (Intrinsics.areEqual(activity, currentActivity)) {
                        C787810Uoa.LIZJ(this.hashCode(), ConvertPageType.LANDING_PAGE);
                    }
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    if (Intrinsics.areEqual(activity, currentActivity)) {
                        C787810Uoa.LJ(this.hashCode(), ConvertPageType.LANDING_PAGE);
                        currentActivity.getApplication().unregisterActivityLifecycleCallbacks(this);
                    }
                }
            });
        }
        this.a = C21400218iD.LJFF().LJIIJ();
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onCreate(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        IRewardedAdFeedService iRewardedAdFeedServiceLIZ = RewardedAdFeedServiceDefault.LIZ();
        Bundle extras = activity.getIntent().getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        iRewardedAdFeedServiceLIZ.onEnterWebPage(activity, extras);
        if (activity.getIntent().getIntExtra("feed_turnarounds", 0) == 1) {
            try {
                StatusBarUtils.setTransparentSystemUI(activity);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.con.adf14", "oc", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            C1107704Eu c1107704EuLIZJ = this.a.LIZJ(activity, activity, activity.getIntent());
            if (c1107704EuLIZJ != null) {
                this.a.LIZ(activity);
                ((ViewGroup) activity.findViewById(R.id.content)).addView(c1107704EuLIZJ);
            }
        }
    }
}
