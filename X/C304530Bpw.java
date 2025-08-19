package X;

import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bpw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C304530Bpw {
    public static final void LIZ(String buttonType) {
        String str;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("function_type2", "chorus");
        linkedHashMap.put("function_type", "chorus");
        linkedHashMap.put("play_mode", "music");
        linkedHashMap.put("button_type", buttonType);
        if (C270760AcZ.LJIIIIZZ()) {
            str = "anchor";
        } else {
            str = "guest";
        }
        linkedHashMap.put("user_type", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_ksong_button_click", linkedHashMap, IRoom.class);
    }
}
