package X;

import com.ss.android.ugc.aweme.live.LiveOuterService;

/* renamed from: X.0a1w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C923490a1w {
    public static boolean LIZ() {
        C0B3H c0b3h;
        C0B3H c0b3h2 = new C0B3H();
        c0b3h2.LIZ = false;
        if (C2399611Ipw.LIZ.LJIIIIZZ()) {
            c0b3h = (C0B3H) LiveOuterService.LLLLLLIL().getLiveSettingValue("live_enable_open_topic", c0b3h2);
        } else {
            c0b3h = (C0B3H) LiveOuterService.LLLLLLIL().getLive().getLiveSettingValue("live_enable_open_topic", c0b3h2);
        }
        return c0b3h.LIZ;
    }
}
