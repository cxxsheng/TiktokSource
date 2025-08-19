package X;

import com.ss.android.ugc.aweme.feed.feedtypeconfig.LiveFeedTypeConfigKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a4H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C924940a4H {
    public static final C924940a4H LIZ = new C924940a4H();

    public static int LIZ(Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (Intrinsics.areEqual(eventType, "homepage_hot") && aweme != null && aweme.isLive()) {
            return 1;
        }
        if (Intrinsics.areEqual(eventType, "homepage_hot") && aweme != null && !aweme.isLive()) {
            return 2;
        }
        if (Intrinsics.areEqual(eventType, "homepage_video_hotsoon") && aweme != null && aweme.isLive()) {
            return 1;
        }
        if (Intrinsics.areEqual(eventType, "homepage_video_hotsoon") && aweme != null && !aweme.isLive()) {
            return 2;
        }
        if (Intrinsics.areEqual(eventType, "homepage_follow") && aweme != null && !aweme.isLive()) {
            return 21;
        }
        if (Intrinsics.areEqual(eventType, "homepage_follow") && aweme != null && aweme.isLive()) {
            return 5;
        }
        if (Intrinsics.areEqual(eventType, "homepage_follow_ecom") && aweme != null && !aweme.isLive()) {
            return 21;
        }
        if (Intrinsics.areEqual(eventType, "homepage_follow_ecom") && aweme != null && aweme.isLive()) {
            return 380;
        }
        if (Intrinsics.areEqual(eventType, "homepage_ecom_follow") && aweme != null && !aweme.isLive()) {
            return 21;
        }
        if (Intrinsics.areEqual(eventType, "homepage_ecom_follow") && aweme != null && aweme.isLive()) {
            return 380;
        }
        if (Intrinsics.areEqual(eventType, "homepage_familiar") && aweme != null && aweme.isLive()) {
            return 108;
        }
        if (Intrinsics.areEqual(eventType, "homepage_familiar") && aweme != null && !aweme.isLive()) {
            return 107;
        }
        if (Intrinsics.areEqual(eventType, "homepage_fresh") && aweme != null && aweme.isLive()) {
            return 6;
        }
        if (Intrinsics.areEqual(eventType, "homepage_fresh") && aweme != null && !aweme.isLive()) {
            return 17;
        }
        if (Intrinsics.areEqual(eventType, "others_homepage") && aweme != null && !aweme.isLive()) {
            return 209;
        }
        if (Intrinsics.areEqual(eventType, "homepage_trending") && aweme != null && aweme.isLive()) {
            return 1;
        }
        if (Intrinsics.areEqual(eventType, "homepage_trending") && aweme != null && !aweme.isLive()) {
            return 2;
        }
        if (Intrinsics.areEqual(eventType, "co_creator_head") && aweme != null && aweme.isLive()) {
            return 523;
        }
        if (Intrinsics.areEqual(eventType, "co_creator_head") && aweme != null && !aweme.isLive()) {
            return 523;
        }
        if (Intrinsics.areEqual(eventType, "homepage_tablive") && aweme != null && aweme.isLive()) {
            return 3;
        }
        if (LiveFeedTypeConfigKt.LJI.invoke(aweme, eventType).booleanValue()) {
            return 346;
        }
        return 183;
    }
}
