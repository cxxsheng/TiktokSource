package X;

import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.scene.Scene;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iKu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1242770iKu {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, String status, String message, Function1 function1) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(message, "message");
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("trigger_source", String.valueOf(i)), TuplesKt.to("status", status), TuplesKt.to("message", message), TuplesKt.to(Scene.SCENE_SERVICE, "feed"));
        if (function1 != null) {
            function1.invoke(mapHashMapOf);
        }
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Map("ad_client_ai_rerank_trace", mapHashMapOf);
        }
    }
}
