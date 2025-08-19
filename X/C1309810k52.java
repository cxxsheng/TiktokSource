package X;

import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import kotlin.jvm.internal.ALambdaS8S0002000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0k52, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1309810k52 {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZIZ() {
        if (C1295300jhd.LIZ()) {
            return UnitUtils.dp2px(540);
        }
        return RangesKt___RangesKt.coerceAtMost(UiExtKt.LJIILIIL(), UiExtKt.LJIIL());
    }

    public static void LIZ(View videoContainer, FrameLayout videoPlayerWrapper, SmartImageView smartImageView, Aweme aweme) {
        Integer numValueOf;
        boolean z;
        int iLIZIZ;
        int iMin;
        Intrinsics.checkNotNullParameter(videoContainer, "videoContainer");
        Intrinsics.checkNotNullParameter(videoPlayerWrapper, "videoPlayerWrapper");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Video video = aweme.getVideo();
        Integer numValueOf2 = null;
        if (video != null) {
            numValueOf = Integer.valueOf(video.getHeight());
        } else {
            numValueOf = null;
        }
        int iLJI = C0G0D.LJI(numValueOf);
        Video video2 = aweme.getVideo();
        if (video2 != null) {
            numValueOf2 = Integer.valueOf(video2.getWidth());
        }
        int iLJI2 = C0G0D.LJI(numValueOf2);
        if (iLJI >= iLJI2) {
            z = true;
        } else {
            z = false;
        }
        float f = iLJI / iLJI2;
        if (z) {
            iLIZIZ = (int) (LIZIZ() * 0.6f);
        } else {
            iLIZIZ = LIZIZ() - UnitUtils.dp2px(32);
        }
        float f2 = iLIZIZ;
        int i = (int) (f * f2);
        int i2 = (int) (f2 * 1.7777778f);
        if (z) {
            iMin = Math.min(i, i2);
        } else {
            iMin = i;
        }
        UiExtKt.LIZJ(UnitUtils.dp2px(8), videoContainer);
        UiExtKt.LIZLLL(videoContainer, new ALambdaS8S0002000_28(iMin, iLIZIZ, 0));
        UiExtKt.LIZLLL(videoPlayerWrapper, new ALambdaS8S0002000_28(i, iLIZIZ, 1));
        if (smartImageView != null) {
            UiExtKt.LIZLLL(smartImageView, new ALambdaS8S0002000_28(i, iLIZIZ, 2));
        }
    }
}
