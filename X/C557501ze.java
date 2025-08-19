package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01ze, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C557501ze {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(int i, int i2, String componentId, String msg) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(msg, "msg");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("component_id", componentId);
        eventMapBuilderNewBuilder.appendParam("status", i);
        eventMapBuilderNewBuilder.appendParam("code", i2);
        eventMapBuilderNewBuilder.appendParam("msg", msg);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pin_top_component_pintop_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.edit.mob.HomepagePinTopComponentCheckHelper", "com.ss.android.ugc.aweme.homepage.edit.mob.HomepagePinTopComponentCheckHelper", "checkPinTop", "(Ljava/lang/String;IILjava/lang/String;)V", ProfileManager.VERSION);
    }
}
