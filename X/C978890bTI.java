package X;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.activityentrance.ExtraData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bTI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C978890bTI {
    public static void LIZ(final boolean z, final C980110bVG c980110bVG, final String str, String str2, Long l, Boolean bool, int i) {
        final Long l2 = l;
        final String str3 = str2;
        final Boolean bool2 = null;
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            l2 = null;
        }
        if ((i & 32) == 0) {
            bool2 = bool;
        }
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0bTJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Long removeTime;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("result", C547560LSt.LIZ(Boolean.valueOf(z)));
                C980110bVG c980110bVG2 = c980110bVG;
                String str4 = str3;
                Long l3 = l2;
                String str5 = str;
                Boolean bool3 = bool2;
                if (c980110bVG2 != null) {
                    String str6 = c980110bVG2.LIZ;
                    if (str6 != null) {
                        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, str6);
                    }
                    ExtraData extraData = c980110bVG2.LIZJ;
                    if (extraData != null && (removeTime = extraData.getRemoveTime()) != null) {
                        eventMapBuilderNewBuilder.appendParam("remove_time", removeTime.longValue() * 1000);
                    }
                }
                if (str4 != null) {
                    eventMapBuilderNewBuilder.appendParam("err_msg", str4);
                }
                if (l3 != null) {
                    eventMapBuilderNewBuilder.appendParam("load_duration", l3.longValue());
                }
                if (str5 != null) {
                    eventMapBuilderNewBuilder.appendParam("resource_type", str5);
                }
                if (bool3 != null) {
                    eventMapBuilderNewBuilder.appendParam("show_anim", C547560LSt.LIZ(Boolean.valueOf(bool3.booleanValue())));
                }
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ("nearby_top_activity_entrance_monitor", mapBuilder);
            }
        });
    }
}
