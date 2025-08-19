package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.netdetector.fetchfeed.NoNetDetectHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i6x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1234120i6x {
    public static boolean LIZIZ() {
        return !Boolean.valueOf(NoNetDetectHelper.LIZ.get()).booleanValue();
    }

    public static boolean LIZ() {
        Boolean boolValueOf;
        if (NoNetDetectHelper.LIZJ.get()) {
            boolValueOf = Boolean.valueOf(NoNetDetectHelper.LIZIZ.get());
        } else if (NoNetDetectHelper.LJ.get()) {
            boolValueOf = Boolean.valueOf(NoNetDetectHelper.LIZLLL.get());
        } else if (NoNetDetectHelper.LJFF.get()) {
            boolValueOf = Boolean.valueOf(NoNetDetectHelper.LJI.get());
        } else {
            boolValueOf = Boolean.FALSE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isInFirstOrLastFeed : ");
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        Intrinsics.checkNotNullExpressionValue(boolValueOf, "apply(...)");
        return boolValueOf.booleanValue();
    }
}
