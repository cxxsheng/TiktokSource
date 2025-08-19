package X;

import Y.AObjectS181S0100000_44;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.18Gh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21298018Gh {
    public boolean LIZ;
    public long LIZIZ;
    public String LIZJ = "HOME";
    public int LIZLLL = 10;
    public String LJ = "HOME";
    public String LJFF = "HOME";
    public String LJI = "HOME";
    public String LJII;
    public final C21297918Gg LJIIIIZZ;

    public static Activity LIZ(Context context) {
        if (context != null) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            if (context instanceof ContextWrapper) {
                return LIZ(((ContextWrapper) context).getBaseContext());
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.18Gg, android.app.Application$ActivityLifecycleCallbacks] */
    public C21298018Gh(Context context) {
        FragmentActivity fragmentActivity;
        ?? r4 = new Application.ActivityLifecycleCallbacks() { // from class: X.18Gg
            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityPaused(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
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
            public final void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                boolean zIsCurrentFeedPage = MainServiceImpl.createIMainServicebyMonsterPlugin(false).isCurrentFeedPage(ActivityStack.getValidTopActivity());
                if ((Intrinsics.areEqual(this.a.LIZJ, "HOME") || Intrinsics.areEqual(this.a.LIZJ, "PUBLISH")) && ArraysKt___ArraysKt.contains(new String[]{"MusicDetailActivity", "HotSpotDetailActivity", "MixVideoPlayActivity", "VideoRecordNewActivity", "SearchResultActivity"}, this.a.LJFF) && zIsCurrentFeedPage) {
                    this.a.LIZIZ("HOME");
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (Intrinsics.areEqual(this.a.LJFF, "HOME") || Intrinsics.areEqual(this.a.LJFF, "PUBLISH")) {
                    String name = activity.getClass().getName();
                    Intrinsics.checkNotNull(name);
                    if (StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "MusicDetailActivity", false, 2, (Object) null)) {
                        this.a.LJII = activity.getIntent().getStringExtra("from_feed_view");
                        this.a.LIZIZ("MusicDetailActivity");
                    } else {
                        if (StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "MixVideoPlayActivity", false, 2, (Object) null)) {
                            this.a.LIZIZ("MixVideoPlayActivity");
                            return;
                        }
                        if (StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "HotSpotDetailActivity", false, 2, (Object) null)) {
                            this.a.LIZIZ("HotSpotDetailActivity");
                        } else if (StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "VideoRecordNewActivity", false, 2, (Object) null)) {
                            this.a.LIZIZ("VideoRecordNewActivity");
                        } else {
                            if (!StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "SearchResultActivity", false, 2, (Object) null)) {
                                return;
                            }
                            this.a.LIZIZ("SearchResultActivity");
                        }
                    }
                }
            }
        };
        this.LJIIIIZZ = r4;
        Activity activityLIZ = LIZ(context);
        if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null) {
            AbstractC21647719h2.w.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivity);
            abstractC21647719h2LIZ.ql1(fragmentActivity, new AObjectS181S0100000_44(this, 193));
            abstractC21647719h2LIZ.ul1(fragmentActivity, new AObjectS181S0100000_44(this, 194));
            abstractC21647719h2LIZ.Cl1(fragmentActivity, new AObjectS181S0100000_44(this, 195));
            Application application = fragmentActivity.getApplication();
            if (application != 0) {
                application.registerActivityLifecycleCallbacks(r4);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21298018Gh.LIZIZ(java.lang.String):void");
    }
}
