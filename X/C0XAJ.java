package X;

import com.ss.android.ugc.aweme.feed.danmaku.model.bean.GuideShowLimits;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XAJ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XAJ {
    public static final GuideShowLimits.Scene LIZ(C0XAI c0xai) {
        Intrinsics.checkNotNullParameter(c0xai, "<this>");
        int iModelType = c0xai.modelType();
        if (iModelType != 0) {
            if (iModelType != 1) {
                if (iModelType != 2) {
                    if (iModelType == 3) {
                        return GuideShowLimits.Scene.CHANNEL_CARDS;
                    }
                    throw new NotImplementedError("Unknown model type");
                }
                return GuideShowLimits.Scene.LANDSCAPE;
            }
            return GuideShowLimits.Scene.RELATED_VIDEO;
        }
        return GuideShowLimits.Scene.FEED;
    }
}
