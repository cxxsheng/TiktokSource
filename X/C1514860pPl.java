package X;

import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;

/* renamed from: X.0pPl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1514860pPl {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String str2, String str3, String str4) {
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("is_success", 0);
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            eventMapBuilderNewBuilder.appendParam("group_id", str2);
            eventMapBuilderNewBuilder.appendParam("author_id", str3);
            eventMapBuilderNewBuilder.appendParam("reason_for_failure", str4);
            iAppLogDepend.onEventV3Map("show_front_gif_layer", eventMapBuilderNewBuilder.builder());
        }
    }
}
