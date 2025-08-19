package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HiK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C452690HiK {
    public static final void LIZ(int i, int i2, int i3, String scene, int i4, boolean z) {
        int i5;
        Intrinsics.checkNotNullParameter(scene, "scene");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, scene);
        if (z) {
            i5 = 0;
        } else {
            i5 = 1;
        }
        eventMapBuilderNewBuilder.appendParam("result", i5);
        eventMapBuilderNewBuilder.appendParam("view_width", i);
        eventMapBuilderNewBuilder.appendParam("view_height", i2);
        eventMapBuilderNewBuilder.appendParam("image_width", i3);
        eventMapBuilderNewBuilder.appendParam("image_height", i4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dev_teen_image_load_info", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.common.image.ImageEventUtilsKt", "com.ss.android.ugc.aweme.teen.common.image.ImageEventUtilsKt", "monitorImageInfoEvent", "(Ljava/lang/String;ZIIII)V", ProfileManager.VERSION);
    }
}
