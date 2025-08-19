package X;

import com.bytedance.android.live.broadcastgame.api.xplay.XplayScene;
import com.bytedance.android.livesdk.config.LIVE_INTERACT_PLAY_TOOLBAR_ICON_CONFIG;
import com.bytedance.android.livesdk.config.LIVE_XPLAY_SCENE_CONFIG_NEW;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oBT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1467560oBT {
    public static final /* synthetic */ int LIZ = 0;

    public static C1477560oRb LIZ(XplayScene scene, C1477500oRV startParams) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(startParams, "startParams");
        Map<String, ? extends C1477560oRb> map = LIVE_XPLAY_SCENE_CONFIG_NEW.INSTANCE.getValue().get(String.valueOf(scene.getSceneId()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(startParams.LJ);
        sb.append('_');
        sb.append(startParams.LJFF);
        String strRelease = StringBuilderCache.release(sb);
        if (map != null) {
            C1477560oRb c1477560oRb = map.get(strRelease);
            C1477560oRb c1477560oRb2 = map.get("default");
            if (c1477560oRb == null) {
                if (c1477560oRb2 != null) {
                    return c1477560oRb2;
                }
            } else {
                return c1477560oRb;
            }
        }
        return C1477560oRb.LJFF;
    }

    public static String LIZIZ(XplayScene scene, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Map<String, ? extends Map<String, ? extends String>> value = LIVE_INTERACT_PLAY_TOOLBAR_ICON_CONFIG.INSTANCE.getValue();
        if (value == null) {
            value = MapsKt__MapsKt.emptyMap();
        }
        if (z) {
            Map<String, ? extends String> map = value.get(String.valueOf(scene.getSceneId()));
            if (map != null) {
                return map.get("anchor");
            }
            return null;
        }
        if (z2) {
            Map<String, ? extends String> map2 = value.get(String.valueOf(scene.getSceneId()));
            if (map2 != null) {
                return map2.get("enter_anim");
            }
            return null;
        }
        Map<String, ? extends String> map3 = value.get(String.valueOf(scene.getSceneId()));
        if (map3 != null) {
            return map3.get("audience");
        }
        return null;
    }
}
