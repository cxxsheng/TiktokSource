package X;

import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0THO, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0THO {
    public final VideoPublishEditModel LIZ;
    public final C0THP LIZIZ;

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0THP, com.bytedance.ies.xbridge.event.JsEventSubscriber] */
    public C0THO(VideoPublishEditModel videoPublishEditModel) {
        this.LIZ = videoPublishEditModel;
        ?? r1 = new JsEventSubscriber() { // from class: X.0THP
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Map<String, Object> map;
                Integer num;
                EditContextModel editContextModel;
                VideoPublishEditModel videoPublishEditModel2;
                EditContextModel editContextModel2;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                if (params != null && (map = params.toMap()) != null) {
                    C0THO c0tho = this.a;
                    Object obj = map.get("activity_video_type");
                    if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
                        int iIntValue = num.intValue();
                        VideoPublishEditModel videoPublishEditModel3 = c0tho.LIZ;
                        if (videoPublishEditModel3 != null && (editContextModel = videoPublishEditModel3.getEditContextModel()) != null && editContextModel.getActivityVideoType() == -1 && (videoPublishEditModel2 = c0tho.LIZ) != null && (editContextModel2 = videoPublishEditModel2.getEditContextModel()) != null) {
                            editContextModel2.setActivityVideoType(iIntValue);
                        }
                    }
                }
            }
        };
        this.LIZIZ = r1;
        EventCenter.registerJsEventSubscriber("event_user_type_changed", r1);
    }
}
