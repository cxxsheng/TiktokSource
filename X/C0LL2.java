package X;

import Y.AFunctionS445S0100000_12;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.services.social.IVideoEditGenerator;
import com.ss.android.ugc.aweme.services.social.StoryPublishInfo;
import com.ss.android.ugc.aweme.services.social.VideoEditGenerateInfo;
import io.reactivex.Observable;
import java.lang.ref.WeakReference;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS90S0400000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LL2, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LL2 {
    public static final /* synthetic */ int LIZ = 0;

    public static Observable LIZ(IVideoEditGenerator videoEditStickerGenerator, StoryPublishInfo publishInfo) {
        Intrinsics.checkNotNullParameter(videoEditStickerGenerator, "videoEditStickerGenerator");
        Intrinsics.checkNotNullParameter(publishInfo, "publishInfo");
        Observable<R> observableFlatMap = videoEditStickerGenerator.getHashTagStickers().flatMap(new AFunctionS445S0100000_12((Function1) new ALambdaS896S0100000_12(publishInfo, 844), 35));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return observableFlatMap;
    }

    public static Observable LIZIZ(FragmentActivity activity, VideoEditGenerateInfo info, IVideoEditGenerator videoEditStickerGenerator, Pair screenSize) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(videoEditStickerGenerator, "videoEditStickerGenerator");
        Intrinsics.checkNotNullParameter(screenSize, "screenSize");
        Observable<R> observableFlatMap = videoEditStickerGenerator.getHashTagStickers().flatMap(new AFunctionS445S0100000_12((Function1) new ALambdaS90S0400000_12(activity, (FragmentActivity) new WeakReference(activity), (WeakReference<FragmentActivity>) info, (VideoEditGenerateInfo) screenSize, (Pair<Integer, Integer>) 23), 35));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return observableFlatMap;
    }
}
