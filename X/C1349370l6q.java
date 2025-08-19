package X;

import com.ss.android.ugc.aweme.feed.adapter.IFeedAdapterService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.service.FeedComponentServiceImpl;
import com.ss.android.ugc.aweme.feed.service.IFeedComponentService;

/* renamed from: X.0l6q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1349370l6q {
    public static volatile IFeedComponentService LIZ;

    public static IFeedAdapterService LIZ() {
        return LIZIZ().LJIIJ();
    }

    public static IFeedComponentService LIZIZ() {
        if (LIZ == null) {
            LIZ = FeedComponentServiceImpl.LIZ();
        }
        return LIZ;
    }

    public static int LIZJ() {
        return LIZIZ().getSpeedInKBps();
    }

    public static InterfaceC792450Uw4 LIZLLL() {
        return LIZIZ().LJIIJJI();
    }

    public static void onFeedVideoEvent(int i, Aweme aweme) {
        LIZIZ().onFeedVideoEvent(i, aweme);
    }
}
