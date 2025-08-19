package X;

import com.ss.android.ugc.aweme.publish.PublishFailOpt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.wavepublish.WavePublisherFactory;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TYO, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TYO {
    public static Executor LIZ() {
        ExecutorService value = WavePublisherFactory.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value;
    }

    public static boolean LIZIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (PublishFailOpt.LIZ().getVideoIdNullOpt()) {
            if (!CreationReviewerExtKt.j(creationData) && !CreationReviewerExtKt.LLLLLLZ(creationData) && !CreationReviewerExtKt.LLZZZZ(creationData)) {
                return true;
            }
            return false;
        }
        if (CreationReviewerExtKt.g(creationData) && !CreationReviewerExtKt.LLZZZZ(creationData)) {
            return true;
        }
        return false;
    }
}
