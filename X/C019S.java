package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("feed_item_cover_transform_ab")
/* renamed from: X.019S, reason: invalid class name */
/* loaded from: classes.dex */
public final class C019S {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "feed_item_cover_transform_ab", 31744, false);
    }
}
