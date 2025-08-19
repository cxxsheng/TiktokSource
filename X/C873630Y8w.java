package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_music_video_new_style")
/* renamed from: X.0Y8w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C873630Y8w {
    public static final int LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_music_video_new_style", 31744, 0);
        LIZ = intValue;
        if (intValue == 0) {
            z = false;
        }
        LIZIZ = z;
    }
}
