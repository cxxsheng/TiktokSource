package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dgg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2266471Dgg {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Aweme LJ;
    public final Fragment LJFF;
    public final Fragment LJI;

    public C2266471Dgg(String eventType, String brandType, String sceneType, Aweme aweme, C1025120cfr feedItemFragment, Fragment fragment) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(brandType, "brandType");
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        Intrinsics.checkNotNullParameter(feedItemFragment, "feedItemFragment");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = eventType;
        this.LIZIZ = brandType;
        this.LIZJ = "feed_label";
        this.LIZLLL = sceneType;
        this.LJ = aweme;
        this.LJFF = feedItemFragment;
        this.LJI = fragment;
    }
}
