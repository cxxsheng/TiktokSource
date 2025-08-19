package X;

import com.bytedance.scene.Scene;
import com.google.common.cache.CacheBuilder;
import java.util.List;
import java.util.concurrent.ConcurrentMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jkw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C505270Jkw {
    public static final ConcurrentMap<Long, List<Long>> LIZ;

    static {
        CacheBuilder<Object, Object> cacheBuilderNewBuilder = CacheBuilder.newBuilder();
        cacheBuilderNewBuilder.maximumSize(100L);
        LIZ = cacheBuilderNewBuilder.build().asMap();
    }

    public static void LIZ(int i, int i2, int i3, String convId, String msgId, String scene) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        C1866710yZG.LJFF("im_read_state_privacy_report", MapsKt__MapsKt.mapOf(TuplesKt.to("cid", convId), TuplesKt.to("msgId", msgId), TuplesKt.to(Scene.SCENE_SERVICE, scene), TuplesKt.to("unSafeReaderSize", String.valueOf(i)), TuplesKt.to("safeReaderSize", String.valueOf(i2)), TuplesKt.to("offSize", String.valueOf(i3)), TuplesKt.to("valid", "false")));
    }
}
