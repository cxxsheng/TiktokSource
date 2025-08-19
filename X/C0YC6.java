package X;

import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.audio.AudioUtils;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0YC6, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YC6 {
    static {
        new C0YC6();
    }

    @JvmStatic
    public static final void LIZ() {
        Task.call(new Callable() { // from class: X.0YC7
            public final /* synthetic */ String a = "video_play";

            @Override // java.util.concurrent.Callable
            public final Object call() {
                String str;
                if (AudioUtils.isOnExternalAudio(AppContextManager.INSTANCE.getApplicationContext())) {
                    str = "on";
                } else {
                    str = "off";
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("plugin_type", this.a);
                eventMapBuilderNewBuilder.appendParam("to_status", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("earphone_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.main.EarPhoneUnplugHelper", "com.ss.android.ugc.aweme.main.EarPhoneUnplugHelper$logEarPhoneStatus$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        }, MobClickHelper.getExecutorService());
    }

    @JvmStatic
    public static final void LIZIZ(Aweme aweme, String str, String str2) {
        String aid;
        String authorUid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("video_status", str);
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme != null && (authorUid = aweme.getAuthorUid()) != null) {
            str3 = authorUid;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("earphone_unplug", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.main.EarPhoneUnplugHelper", "com.ss.android.ugc.aweme.main.EarPhoneUnplugHelper", "logEarPhoneUnplug", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", ProfileManager.VERSION);
    }
}
