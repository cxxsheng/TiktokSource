package X;

import android.app.Activity;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.keyboard.utils.OpenAlbumState;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.composer.flow.result.CommentDurationCache;
import com.ss.android.ugc.aweme.services.composer.flow.result.DurationParam;

/* renamed from: X.0dgp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1064160dgp {
    public static long LIZIZ;
    public static boolean LIZJ;
    public static C1055690dTA LIZLLL;
    public static final MutableLiveData<OpenAlbumState> LIZ = new MutableLiveData<>();
    public static final C1064150dgo LJ = new ByteXGenericLifecycleObserver() { // from class: X.0dgo
        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_RESUME) {
                onResume();
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
        public final void onResume() {
            String str;
            String str2;
            String uid;
            Long lValueOf;
            Integer numValueOf;
            Integer numValueOf2;
            Integer numValueOf3;
            Integer numValueOf4;
            String enterMethod;
            CommentRoot<?> commentRoot;
            User userLIZIZ;
            CommentRoot<?> commentRoot2;
            ComponentActivity componentActivity;
            Lifecycle lifecycle;
            if (C1064160dgp.LIZJ) {
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if ((currentActivity instanceof FragmentActivity) && (componentActivity = (ComponentActivity) currentActivity) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
                    lifecycle.removeObserver(C1064160dgp.LJ);
                }
                CommentDurationCache commentDurationCache = CommentDurationCache.INSTANCE;
                DurationParam durationParam = commentDurationCache.getDurationParam();
                if (durationParam != null) {
                    durationParam.setDuration(System.currentTimeMillis() - C1064160dgp.LIZIZ);
                }
                C1055690dTA c1055690dTA = C1064160dgp.LIZLLL;
                DurationParam durationParam2 = commentDurationCache.getDurationParam();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                if (c1055690dTA != null) {
                    str = c1055690dTA.q;
                } else {
                    str = null;
                }
                eventMapBuilderNewBuilder.appendParam("enter_from", str);
                if (c1055690dTA != null && (commentRoot2 = c1055690dTA.d) != null) {
                    str2 = commentRoot2.LIZ;
                } else {
                    str2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", str2);
                if (c1055690dTA != null && (commentRoot = c1055690dTA.d) != null && (userLIZIZ = commentRoot.LIZIZ()) != null) {
                    uid = userLIZIZ.getUid();
                } else {
                    uid = null;
                }
                eventMapBuilderNewBuilder.appendParam("author_id", uid);
                if (durationParam2 != null) {
                    lValueOf = Long.valueOf(durationParam2.getDuration());
                } else {
                    lValueOf = null;
                }
                eventMapBuilderNewBuilder.appendParam("duration", lValueOf);
                if (durationParam2 != null) {
                    numValueOf = Integer.valueOf(durationParam2.isPicAdd());
                } else {
                    numValueOf = null;
                }
                eventMapBuilderNewBuilder.appendParam("is_pic_add", numValueOf);
                if (durationParam2 != null) {
                    numValueOf2 = Integer.valueOf(durationParam2.isSlide());
                } else {
                    numValueOf2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("is_slide", numValueOf2);
                if (durationParam2 != null) {
                    numValueOf3 = Integer.valueOf(durationParam2.isClickAll());
                } else {
                    numValueOf3 = null;
                }
                eventMapBuilderNewBuilder.appendParam("is_click_all_photo", numValueOf3);
                if (durationParam2 != null) {
                    numValueOf4 = Integer.valueOf(durationParam2.isShowLimitPrompt());
                } else {
                    numValueOf4 = null;
                }
                eventMapBuilderNewBuilder.appendParam("is_show_limit_prompt", numValueOf4);
                if (durationParam2 != null) {
                    enterMethod = durationParam2.getEnterMethod();
                } else {
                    enterMethod = null;
                }
                eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("cmt_pic_page_close", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentViewStatistics", "mobImageDuration", "(Lcom/ss/android/ugc/aweme/comment/keyboard/refactor/CmtInputContext;Lcom/ss/android/ugc/aweme/services/composer/flow/result/DurationParam;)V", ProfileManager.VERSION);
                C1064160dgp.LIZ.setValue(OpenAlbumState.Close);
                commentDurationCache.setDurationParam(null);
                C1064160dgp.LIZIZ = 0L;
                C1064160dgp.LIZJ = false;
            }
        }
    };

    public static void LIZ(FragmentActivity fragmentActivity) {
        Lifecycle lifecycle;
        if (fragmentActivity != null && (lifecycle = fragmentActivity.getLifecycle()) != null) {
            lifecycle.removeObserver(LJ);
        }
        LIZLLL = null;
    }

    public static void LIZIZ(FragmentActivity fragmentActivity) {
        LIZ.setValue(OpenAlbumState.Start);
        CommentDurationCache commentDurationCache = CommentDurationCache.INSTANCE;
        commentDurationCache.setDurationParam(null);
        LIZIZ = 0L;
        LIZJ = false;
        commentDurationCache.setDurationParam(new DurationParam(0L, 0, 0, 0, 0, null));
        if (fragmentActivity != null) {
            Lifecycle lifecycle = fragmentActivity.getLifecycle();
            if (lifecycle != null) {
                lifecycle.removeObserver(LJ);
            }
            Lifecycle lifecycle2 = fragmentActivity.getLifecycle();
            if (lifecycle2 != null) {
                lifecycle2.addObserver(LJ);
            }
        }
        LIZJ = true;
        LIZIZ = System.currentTimeMillis();
    }
}
