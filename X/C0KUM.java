package X;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.replay.setting.ReplaySdkExp;
import com.ss.android.ugc.aweme.replay.setting.ReplayUploadExp;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0KUM, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KUM {
    public static final Map<String, String> LIZ;

    static {
        EventBusWrapper.register(new C0KUM());
        LIZ = new LinkedHashMap();
    }

    @Subscribe
    public final void onPlayerFeedback(C0FYS event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1240910iHu c1240910iHu = C1240910iHu.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayerFeedback id: ");
        sb.append(event.LIZ);
        sb.append(", screen shot size: ");
        sb.append(event.LIZIZ.size());
        c1240910iHu.info("ReplayUploader", StringBuilderCache.release(sb));
        if ((ReplayUploadExp.LIZ() & 1) != 0 && ReplaySdkExp.LIZ()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("trigger", "feed_player_back");
            eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, "start");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("replay_upload", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feedback.ReplayUploader2", "com.ss.android.ugc.aweme.feedback.ReplayUploader2", "onPlayerFeedback", "(Lcom/ss/android/ugc/aweme/feed/event/PlayerFeedbackSuccessEvent;)V", "0");
            if (event.LIZ <= 0) {
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("trigger", "feed_player_back");
                eventMapBuilderNewBuilder2.appendParam(MiPushCommandMessage.KEY_REASON, "feedback_id_invalid");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("replay_upload", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.feedback.ReplayUploader2", "com.ss.android.ugc.aweme.feedback.ReplayUploader2", "onPlayerFeedback", "(Lcom/ss/android/ugc/aweme/feed/event/PlayerFeedbackSuccessEvent;)V", "0");
                return;
            }
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            ArrayList arrayList = new ArrayList();
            boolean z = !event.LIZIZ.isEmpty();
            Iterator<T> it = event.LIZIZ.iterator();
            int i = 0;
            while (true) {
                String str = "";
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C0KUX c0kux = (C0KUX) next;
                MediaModel mediaModelLIZLLL = C703580Rc1.LIZLLL(applicationContext, c0kux.LIZLLL.toString());
                if (mediaModelLIZLLL != null) {
                    String fileLocalUriPath = mediaModelLIZLLL.getFileLocalUriPath();
                    String[] strArr = C0IJX.LJ;
                    if (C468590IJa.LIZ(fileLocalUriPath)) {
                        String fileLocalUriPath2 = mediaModelLIZLLL.getFileLocalUriPath();
                        Intrinsics.checkNotNullExpressionValue(fileLocalUriPath2, "getFileLocalUriPath(...)");
                        String strSubstringAfterLast$default = StringsKt__StringsKt.substringAfterLast$default(fileLocalUriPath2, "/", (String) null, 2, (Object) null);
                        String strLIZ = c0kux.LIZ();
                        if (strLIZ != null) {
                            str = strLIZ;
                        }
                        arrayList.add(new Pair(strSubstringAfterLast$default, str));
                    }
                }
                i = i2;
            }
            if (!arrayList.isEmpty()) {
                EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                C0KUO c0kuo = new C0KUW() { // from class: X.0KUO
                    @Override // X.C0KUW
                    public final String getTypeName() {
                        return "feed_player_back";
                    }
                };
                eventMapBuilderNewBuilder3.appendParam("trigger", "feed_player_back");
                eventMapBuilderNewBuilder3.appendParam(MiPushCommandMessage.KEY_REASON, "screen_shot");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("replay_upload", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.feedback.ReplayUploader2", "com.ss.android.ugc.aweme.feedback.ReplayUploader2", "onPlayerFeedback", "(Lcom/ss/android/ugc/aweme/feed/event/PlayerFeedbackSuccessEvent;)V", "0");
                C851880XNf.LJFF(c0kuo, C468610IJc.LIZ, arrayList, String.valueOf(event.LIZ));
                return;
            }
            if (!z) {
                EventMapBuilder eventMapBuilderNewBuilder4 = EventMapBuilder.newBuilder();
                C0KUN c0kun = C0KUN.LIZ;
                eventMapBuilderNewBuilder4.appendParam("trigger", "feed_player_back");
                eventMapBuilderNewBuilder4.appendParam(MiPushCommandMessage.KEY_REASON, "by_times");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("replay_upload", eventMapBuilderNewBuilder4.builder(), "com.ss.android.ugc.aweme.feedback.ReplayUploader2", "com.ss.android.ugc.aweme.feedback.ReplayUploader2", "onPlayerFeedback", "(Lcom/ss/android/ugc/aweme/feed/event/PlayerFeedbackSuccessEvent;)V", "0");
                C851880XNf.LJI(new C0KUW() { // from class: X.0KUO
                    @Override // X.C0KUW
                    public final String getTypeName() {
                        return "feed_player_back";
                    }
                }, c0kun, CollectionsKt__CollectionsKt.mutableListOf(new Pair(Long.valueOf(System.currentTimeMillis()), "")), String.valueOf(event.LIZ), Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
                return;
            }
            EventMapBuilder eventMapBuilderNewBuilder5 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder5.appendParam("trigger", "feed_player_back");
            eventMapBuilderNewBuilder5.appendParam(MiPushCommandMessage.KEY_REASON, "error_image");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("replay_upload", eventMapBuilderNewBuilder5.builder(), "com.ss.android.ugc.aweme.feedback.ReplayUploader2", "com.ss.android.ugc.aweme.feedback.ReplayUploader2", "onPlayerFeedback", "(Lcom/ss/android/ugc/aweme/feed/event/PlayerFeedbackSuccessEvent;)V", "0");
        }
    }
}
