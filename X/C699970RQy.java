package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("music_stream_download_network_speed_level")
/* renamed from: X.0RQy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C699970RQy {
    @JvmStatic
    public static final int LIZ() {
        return ABManager.getInstance().getIntValue(true, "music_stream_download_network_speed_level", 31744, 4);
    }
}
