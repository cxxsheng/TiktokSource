package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* renamed from: X.0c5W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1002590c5W {
    public static final /* synthetic */ int LIZ = 0;

    public static InterfaceC994440bsN LIZIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        return C1002580c5V.LIZIZ.LIZ(pageType).LIZJ();
    }

    public static EventBus LIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        return C1002580c5V.LIZIZ.LIZ(pageType).getEventAbility().LIZ;
    }

    public static Keva LIZJ(NearbyPageType pageType, String repoName) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        return C1002580c5V.LIZIZ.LIZ(pageType).LIZ().LIZ(repoName);
    }
}
