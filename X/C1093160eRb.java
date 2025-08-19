package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eRb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1093160eRb {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(boolean z) {
        FragmentActivity fragmentActivity;
        final String str;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
            final Aweme awemeAl1 = C2002107m4.al1(fragmentActivity);
            if (z) {
                str = "open";
            } else {
                str = "close";
            }
            Task.callInBackground(new Callable() { // from class: X.01xO
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    String aid;
                    String authorUid;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    Aweme aweme = awemeAl1;
                    if (aweme == null || (aid = aweme.getAid()) == null) {
                        aid = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("group_id", aid);
                    eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
                    Aweme aweme2 = awemeAl1;
                    if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
                        authorUid = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
                    eventMapBuilderNewBuilder.appendParam("enter_method", str);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("autoslide_toast_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.utils.AutoPlayTracker", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.utils.AutoPlayTracker$reportAutoPlayEnableToastClick$1", "call", "()V", "0");
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static void LIZIZ(final Aweme aweme, final String enterMethod, boolean z) {
        final String str;
        final String str2;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (Intrinsics.areEqual(enterMethod, "long_press")) {
            str = enterMethod;
        } else {
            str = "";
        }
        if (z) {
            str2 = "on";
        } else {
            str2 = "off";
        }
        Task.callInBackground(new Callable() { // from class: X.03DI
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String aid;
                String authorUid;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                Aweme aweme2 = aweme;
                String str3 = null;
                if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                    aid = null;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
                Aweme aweme3 = aweme;
                if (aweme3 != null && (authorUid = aweme3.getAuthorUid()) != null) {
                    str3 = authorUid;
                }
                eventMapBuilderNewBuilder.appendParam("author_id", str3);
                eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
                eventMapBuilderNewBuilder.appendParam("panel_type", str);
                eventMapBuilderNewBuilder.appendParam("click_type", str2);
                MusicCardExtKt.appendMusicCardParams(eventMapBuilderNewBuilder, aweme);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("auto_play_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.utils.AutoPlayTracker", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.utils.AutoPlayTracker$reportAutoPlaySwitchClick$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZJ(final Aweme aweme, final String enterMethod, boolean z) {
        final String str;
        final String str2;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (Intrinsics.areEqual(enterMethod, "long_press")) {
            str = enterMethod;
        } else {
            str = "";
        }
        if (z) {
            str2 = "off";
        } else {
            str2 = "on";
        }
        Task.callInBackground(new Callable() { // from class: X.01y3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String aid;
                String authorUid;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                Aweme aweme2 = aweme;
                String str3 = null;
                if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                    aid = null;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
                Aweme aweme3 = aweme;
                if (aweme3 != null && (authorUid = aweme3.getAuthorUid()) != null) {
                    str3 = authorUid;
                }
                eventMapBuilderNewBuilder.appendParam("author_id", str3);
                eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
                eventMapBuilderNewBuilder.appendParam("panel_type", str);
                eventMapBuilderNewBuilder.appendParam("show_type", str2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("auto_play_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.utils.AutoPlayTracker", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.utils.AutoPlayTracker$reportAutoPlaySwitchShow$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        });
    }
}
