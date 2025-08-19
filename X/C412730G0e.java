package X;

import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G0e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412730G0e {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Exception e, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(e, "e");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error_at_");
        sb.append(scene);
        String strRelease = StringBuilderCache.release(sb);
        String message = e.getMessage();
        if (message == null) {
            message = "";
        }
        LIZ(strRelease, message, null);
        C1015280cPz.LIZJ("local_live_virgo_exception", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, scene), TuplesKt.to("msg", e.getMessage())));
    }

    public static void LIZ(String tag, String msg, Map map) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC1912620zlJ interfaceC1912620zlJLJ = LiveLifeSaaSUtil.LJ();
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("sub_tag", tag), TuplesKt.to("msg", msg));
        if (map == null) {
            map = MapsKt__MapsKt.emptyMap();
        }
        mapMutableMapOf.putAll(map);
        interfaceC1912620zlJLJ.d("VirgoLog", mapMutableMapOf.toString());
    }
}
