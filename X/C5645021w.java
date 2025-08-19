package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.021w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5645021w {
    public static void LIZ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("shortcut_click_new", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.shortcut.ShortcutMobHelper", "com.ss.android.ugc.aweme.shortcut.ShortcutMobHelper", "mob", "(Ljava/lang/String;)V", "0");
    }
}
