package X;

import com.bytedance.scene.Scene;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.1Cd7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2238781Cd7 {
    public static Integer LIZ(String str, Integer num) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str, 10);
        if (intOrNull == null) {
            C1002310c54.LIZJ("local_live_number_convert_error", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, "safeToInt"), TuplesKt.to("tag", "")));
            return num;
        }
        return intOrNull;
    }

    public static Long LIZIZ(String str, String businessTag, int i) {
        boolean z;
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 4) != 0) {
            businessTag = "";
        }
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(businessTag, "businessTag");
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str, 10);
        if (longOrNull == null) {
            if (z) {
                C1002310c54.LIZJ("local_live_number_convert_error", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, "safeToLong"), TuplesKt.to("tag", businessTag)));
            }
            return null;
        }
        return longOrNull;
    }
}
