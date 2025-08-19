package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("studio_image_album_story_auto_play_interval")
/* renamed from: X.0Rbk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C703410Rbk {
    @JvmStatic
    public static final double LIZ() {
        return ABManager.getInstance().getDoubleValue(true, "studio_image_album_story_auto_play_interval", 31744, 2.0d);
    }
}
