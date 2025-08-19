package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("live_gamecp_downloader_config")
/* renamed from: X.11Og, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19535111Og {
    public static final C19535811On LIZ;

    static {
        C19535811On c19535811On = new C19535811On();
        C19535811On c19535811On2 = (C19535811On) ABManager.getInstance().getValueSafely(true, "live_gamecp_downloader_config", 31744, C19535811On.class, c19535811On);
        if (c19535811On2 != null) {
            c19535811On = c19535811On2;
        }
        LIZ = c19535811On;
    }
}
