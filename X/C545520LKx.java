package X;

import Y.AFunctionS445S0100000_12;
import com.ss.android.ugc.aweme.services.social.IVideoEditGenerator;
import com.ss.android.ugc.aweme.services.social.StoryPublishInfo;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LKx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C545520LKx {
    public static final /* synthetic */ int LIZ = 0;

    public static Observable LIZ(IVideoEditGenerator videoEditStickerGenerator, StoryPublishInfo publishInfo) {
        Intrinsics.checkNotNullParameter(videoEditStickerGenerator, "videoEditStickerGenerator");
        Intrinsics.checkNotNullParameter(publishInfo, "publishInfo");
        Observable<R> observableFlatMap = videoEditStickerGenerator.getCustomStickers().flatMap(new AFunctionS445S0100000_12((Function1) new ALambdaS896S0100000_12(publishInfo, 845), 36));
        Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
        return observableFlatMap;
    }
}
