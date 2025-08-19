package X;

import android.view.View;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.AdjustPercentBar;
import com.bytedance.android.live.effect.beauty.smallitem.LiveSmallItemBeautyFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nOL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1437100nOL {
    public static LiveSmallItemBeautyFragment LIZ(LiveEffectContextFactoryDelegate$Type type, C1437150nOQ beautyTemplate) {
        AdjustPercentBar adjustPercentBar;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(beautyTemplate, "beautyTemplate");
        LiveSmallItemBeautyFragment liveSmallItemBeautyFragment = new LiveSmallItemBeautyFragment();
        liveSmallItemBeautyFragment.e = beautyTemplate.LIZ;
        View view = beautyTemplate.LIZIZ;
        if (view instanceof AdjustPercentBar) {
            adjustPercentBar = (AdjustPercentBar) view;
        } else {
            adjustPercentBar = null;
        }
        liveSmallItemBeautyFragment.f = adjustPercentBar;
        liveSmallItemBeautyFragment.g = beautyTemplate.LIZJ;
        liveSmallItemBeautyFragment.h = beautyTemplate.LIZLLL;
        liveSmallItemBeautyFragment.j = beautyTemplate.LJ;
        liveSmallItemBeautyFragment.k = type;
        return liveSmallItemBeautyFragment;
    }
}
