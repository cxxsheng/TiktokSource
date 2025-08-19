package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("recommend_feed_duplicate_consumption")
/* renamed from: X.0cdx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1023940cdx {
    public static final C1023940cdx LIZ = new C1023940cdx();
    public static final boolean LIZIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "recommend_feed_duplicate_consumption", 31744, 0) <= 0) {
            z = false;
        }
        LIZIZ = z;
    }
}
