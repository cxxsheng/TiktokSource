package X;

import com.ss.android.ugc.aweme.live.combine.roomenter.enterparam.EntranceTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BB4, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BB4 {
    public final C15CB LIZ;
    public final C15CC LIZIZ;
    public final C2018607oj LIZJ;
    public final EntranceTag LIZLLL;

    public /* synthetic */ C1BB4() {
        this(new C15CB(0), new C15CC(0), new C2018607oj(null), EntranceTag.TAG_HOMEPAGE_SQUARE);
    }

    public C1BB4(C15CB photoRouteConfig, C15CC videoRouteConfig, C2018607oj liveRouteConfig, EntranceTag liveEntranceTag) {
        Intrinsics.checkNotNullParameter(photoRouteConfig, "photoRouteConfig");
        Intrinsics.checkNotNullParameter(videoRouteConfig, "videoRouteConfig");
        Intrinsics.checkNotNullParameter(liveRouteConfig, "liveRouteConfig");
        Intrinsics.checkNotNullParameter(liveEntranceTag, "liveEntranceTag");
        this.LIZ = photoRouteConfig;
        this.LIZIZ = videoRouteConfig;
        this.LIZJ = liveRouteConfig;
        this.LIZLLL = liveEntranceTag;
    }
}
