package com.bytedance.android.livesdk.gift.platform.business.config;

import com.bytedance.android.live.api.IImageModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class DiamondConfig {
    public static final Lazy<DiamondConfig> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(82));
    public final IImageModel LIZ;
    public final String LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public DiamondConfig() {
        this((IImageModel) null, (String) (0 == true ? 1 : 0), (String) (0 == true ? 1 : 0), 15);
    }

    public /* synthetic */ DiamondConfig(IImageModel iImageModel, String str, String str2, int i) {
        this((i & 1) != 0 ? null : iImageModel, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : null);
    }

    public DiamondConfig(IImageModel iImageModel, String diamondSuffix, String diamondSuffixShort, String lowerDiamondSuffix) {
        Intrinsics.checkNotNullParameter(diamondSuffix, "diamondSuffix");
        Intrinsics.checkNotNullParameter(diamondSuffixShort, "diamondSuffixShort");
        Intrinsics.checkNotNullParameter(lowerDiamondSuffix, "lowerDiamondSuffix");
        this.LIZ = iImageModel;
        this.LIZIZ = diamondSuffixShort;
    }
}
