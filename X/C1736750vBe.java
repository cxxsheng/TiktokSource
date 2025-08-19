package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.lightcamera.LightCameraInteractiveHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.media.mango.IMMangoNewYearGreetingExp;
import com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam;
import com.ss.android.ugc.aweme.im.service.model.GenerateEmojiParam;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vBe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1736750vBe {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ(String sessionId, GenerateEmojiParam generateEmojiParam) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(generateEmojiParam, "generateEmojiParam");
        Map mapLIZ = C577070MdS.LIZ(sessionId);
        String uniqueKey = generateEmojiParam.getUniqueKey();
        if (uniqueKey != null) {
            if (mapLIZ == null) {
                mapLIZ = new LinkedHashMap();
            }
            mapLIZ.put("ext_generate_emoji_unique_word", uniqueKey);
        }
        return mapLIZ;
    }

    public static Map LIZIZ(String sessionId, VideoParam videoParam) {
        String shootEntrance;
        String stickerId;
        Map<String, String> ext;
        String stickerId2;
        String effectUGCId;
        String shootWay;
        String effectUGCId2;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Map mapLIZ = C577070MdS.LIZ(sessionId);
        Message message = LightCameraInteractiveHelper.LIZ;
        String shootWay2 = null;
        if (videoParam != null) {
            shootEntrance = videoParam.getShootEntrance();
        } else {
            shootEntrance = null;
        }
        Map mapLIZLLL = LightCameraInteractiveHelper.LIZLLL(shootEntrance);
        if (mapLIZLLL != null) {
            if (mapLIZ == null) {
                mapLIZ = new LinkedHashMap();
            }
            mapLIZ.putAll(mapLIZLLL);
        }
        if (videoParam != null) {
            stickerId = videoParam.getStickerId();
        } else {
            stickerId = null;
        }
        if (IMExtensionsKt.isNonNullOrEmpty(stickerId)) {
            if (mapLIZ == null) {
                mapLIZ = new LinkedHashMap();
            }
            String str = "";
            if (videoParam == null || (stickerId2 = videoParam.getStickerId()) == null) {
                stickerId2 = "";
            }
            mapLIZ.put("a:sticker_id", stickerId2);
            if (videoParam != null) {
                effectUGCId = videoParam.getEffectUGCId();
            } else {
                effectUGCId = null;
            }
            if (IMExtensionsKt.isNonNullOrEmpty(effectUGCId)) {
                if (videoParam != null && (effectUGCId2 = videoParam.getEffectUGCId()) != null) {
                    str = effectUGCId2;
                }
                mapLIZ.put("a:effect_ugc_id", str);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mango/share, video shootWay = ");
            if (videoParam != null) {
                shootWay = videoParam.getShootWay();
            } else {
                shootWay = null;
            }
            sb.append(shootWay);
            IMLog.i(StringBuilderCache.release(sb));
            if (IMMangoNewYearGreetingExp.LIZ()) {
                if (videoParam != null) {
                    shootWay2 = videoParam.getShootWay();
                }
                if (Intrinsics.areEqual(shootWay2, "im_mango")) {
                    mapLIZ.put("a:effect_biz_scene", "pattern_new_year");
                }
            }
        }
        if (videoParam != null && (ext = videoParam.getExt()) != null) {
            if (mapLIZ == null) {
                mapLIZ = new LinkedHashMap();
            }
            mapLIZ.putAll(ext);
        }
        return mapLIZ;
    }
}
