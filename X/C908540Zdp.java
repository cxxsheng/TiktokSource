package X;

import com.ss.android.ugc.aweme.feed.wormhole.WormholePreview;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zdp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C908540Zdp {
    public static void LIZ(WormholePreview.LiveIoDemandEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!C224800n5.LIZ) {
            return;
        }
        C13J7.LIZ().LIZJ(1014, event.getValue());
        C1EWD.LIZJ(4, "VodLiveBusinessEvent-WormholePreview", event.name());
    }
}
