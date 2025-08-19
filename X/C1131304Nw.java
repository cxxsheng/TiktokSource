package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.04Nw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1131304Nw {
    public static long LIZ(Bundle bundle) {
        long j = 0;
        if (bundle.getLong("live.intent.extra.ROOM_ID", 0L) > 0) {
            return bundle.getLong("live.intent.extra.ROOM_ID");
        }
        if (TextUtils.isEmpty(bundle.getString("live.intent.extra.ROOM_ID", ""))) {
            return 0L;
        }
        try {
            j = Long.parseLong(bundle.getString("live.intent.extra.ROOM_ID"));
            return j;
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.h.roo51", "groid", "java/lang/NumberFormatException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return j;
        }
    }
}
