package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tp1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1684280tp1 {
    public static final /* synthetic */ int LIZ = 0;

    public static C1684260toz LIZ(String eventType, Aweme aweme, int i, int i2) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Bundle bundle = new Bundle();
        bundle.putString("extra_event_type", eventType);
        bundle.putInt("extra_page_type", i);
        bundle.putString("extra_business_type", "long_video_player_activity");
        bundle.putInt("preview_mode", i2);
        bundle.putString("fragment_type", "COMMON_VIDEO_COVER");
        C1684260toz c1684260toz = new C1684260toz();
        c1684260toz.setArguments(bundle);
        c1684260toz.e = aweme;
        return c1684260toz;
    }
}
