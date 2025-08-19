package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("video_search_stagger_auto_play")
/* renamed from: X.015K, reason: invalid class name */
/* loaded from: classes.dex */
public final class C015K {
    public static boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "video_search_stagger_auto_play", 31744, false);
    }
}
