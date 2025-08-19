package com.bytedance.android.dynamic;

import X.C950340ajF;
import X.C950390ajK;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes16.dex */
public final class RequestKt {
    public static final void LIZ(String str, Function0 function0, boolean z) {
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("room_id", str), TuplesKt.to("hide_all", Boolean.valueOf(z)));
        Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        C950340ajF.LIZ(new C950390ajK(Boolean.TRUE, "https://webcast.amemv.com/webcast/moment/hide_video/", "GET", null, TypeIntrinsics.asMutableMap(mapMutableMapOf), null, 8168), new ALambdaS906S0100000_22(function0, (Function0<Unit>) 45));
    }

    public static final void LIZIZ(String str, Function0 function0, boolean z) {
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("room_id", str), TuplesKt.to("open_all", Boolean.valueOf(z)));
        Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        C950340ajF.LIZ(new C950390ajK(Boolean.TRUE, "https://webcast.amemv.com/webcast/moment/open_video/", "GET", null, TypeIntrinsics.asMutableMap(mapMutableMapOf), null, 8168), new ALambdaS906S0100000_22(function0, (Function0<Unit>) 46));
    }

    public static final void LIZJ(String appointmentId, String enterFromMerge, String enterMethod, String str, Function0<Unit> onSuccess) {
        Map mapAsMutableMap;
        Intrinsics.checkNotNullParameter(appointmentId, "appointmentId");
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        if (str != null) {
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("appointment_id", appointmentId), TuplesKt.to("enter_from_merge", enterFromMerge), TuplesKt.to("enter_method", enterMethod), TuplesKt.to("source", str), TuplesKt.to("version", 1));
            Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            mapAsMutableMap = TypeIntrinsics.asMutableMap(mapMutableMapOf);
        } else {
            Map mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("appointment_id", appointmentId), TuplesKt.to("enter_from_merge", enterFromMerge), TuplesKt.to("enter_method", enterMethod), TuplesKt.to("version", 1));
            Intrinsics.checkNotNull(mapMutableMapOf2, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
            mapAsMutableMap = TypeIntrinsics.asMutableMap(mapMutableMapOf2);
        }
        C950340ajF.LIZ(new C950390ajK(Boolean.TRUE, "https://webcast.amemv.com/webcast/appointment/make/", "POST", null, mapAsMutableMap, null, 8168), new ALambdaS906S0100000_22(onSuccess, (Function0<Unit>) 48));
    }
}
