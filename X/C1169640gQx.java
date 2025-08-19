package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gQx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1169640gQx {
    public static final /* synthetic */ C1169640gQx LIZ = new C1169640gQx();

    public static void LIZ(String type, String str, String scene) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(scene, "scene");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("type", type);
        eventMapBuilderNewBuilder.appendParam("touch_scene", scene);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_intermediate_prefetch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.prefetch.ISearchPrefetcher", "com.ss.android.ugc.aweme.search.prefetch.ISearchPrefetcher$Companion", "sendIntermediatePrefetchMob", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
