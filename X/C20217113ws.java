package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("follow_feed_cold_start_aid_config")
/* renamed from: X.13ws, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20217113ws {
    public static final C20217213wt LIZ;

    static {
        C20217213wt c20217213wt = new C20217213wt(false, false, new C20217313wu(true, true, true, false, false), 1.0f);
        C20217213wt c20217213wt2 = (C20217213wt) ABManager.getInstance().getValueSafely(true, "follow_feed_cold_start_aid_config", 31744, C20217213wt.class, c20217213wt);
        if (c20217213wt2 != null) {
            c20217213wt = c20217213wt2;
        }
        LIZ = c20217213wt;
    }
}
