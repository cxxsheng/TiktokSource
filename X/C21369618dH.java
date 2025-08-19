package X;

import android.content.Context;
import com.ss.android.ad.splash.core.slide.SlideStrategyType;
import com.ss.android.ad.splash.core.slide.strategy.NormalSlideStrategy;
import com.ss.android.ad.splash.core.slide.strategy.TrackSlideStrategy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18dH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21369618dH {
    public static final /* synthetic */ int LIZ = 0;

    public static InterfaceC21363318cG LIZ(Context context, C21369718dI slideModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(slideModel, "slideModel");
        int i = slideModel.LIZJ;
        if (i == SlideStrategyType.SLIDE_STRATEGY_NORMAL.getValue()) {
            return new NormalSlideStrategy(context, slideModel);
        }
        if (i == SlideStrategyType.SLIDE_STRATEGY_TRACK.getValue()) {
            return new TrackSlideStrategy(context, slideModel);
        }
        if (i == SlideStrategyType.SLIDE_STRATEGY_NORMAL_OR_TRACK.getValue()) {
            return new C21369518dG(context, slideModel);
        }
        return null;
    }
}
