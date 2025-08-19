package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("live_gamecp_init_config")
/* renamed from: X.11mf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19644211mf {
    public static final C19645211mp LIZ;

    static {
        C19645211mp c19645211mp = new C19645211mp();
        C19645211mp c19645211mp2 = (C19645211mp) ABManager.getInstance().getValueSafely(true, "live_gamecp_init_config", 31744, C19645211mp.class, c19645211mp);
        if (c19645211mp2 != null) {
            c19645211mp = c19645211mp2;
        }
        LIZ = c19645211mp;
    }
}
