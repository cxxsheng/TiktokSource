package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;

/* renamed from: X.0RJL, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RJL {
    public static EventMapBuilder LIZ(boolean z, String str, String str2, String str3, boolean z2, boolean z3) {
        String str4;
        String str5;
        String str6;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("creation_id", str2);
        eventMapBuilderNewBuilder.appendParam("shoot_way", str);
        if (z2) {
            str4 = UGCMonitor.TYPE_PHOTO;
        } else {
            str4 = UGCMonitor.TYPE_VIDEO;
        }
        eventMapBuilderNewBuilder.appendParam("content_type", str4);
        if (z) {
            str5 = "upload";
        } else {
            str5 = "shoot";
        }
        eventMapBuilderNewBuilder.appendParam("content_source", str5);
        eventMapBuilderNewBuilder.appendParam("camera_type", str3);
        eventMapBuilderNewBuilder.appendParam("camera_level", SettingsManager.getInstance().getIntValue("record_camera_compat_level", 1));
        if (z3) {
            str6 = "text_edit_page";
        } else {
            str6 = "video_shoot_page";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str6);
        return eventMapBuilderNewBuilder;
    }
}
