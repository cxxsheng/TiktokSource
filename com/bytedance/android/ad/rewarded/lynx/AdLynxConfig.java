package com.bytedance.android.ad.rewarded.lynx;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.excitingvideo.model.SdkAbTestParams;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class AdLynxConfig {
    public static final Companion Companion = new Companion();
    public final boolean disableDynamicJsMemoryCache;
    public final boolean disableTemplateMemoryCache;
    public final boolean enableComponentTemplateUseForest;
    public final boolean enableExternalJSUseForest;
    public final boolean enableVsyncAlignedMessageLoop;
    public final float fontScale;
    public final Integer lynxThreadStrategyRender;

    public AdLynxConfig() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdLynxConfig)) {
            return false;
        }
        AdLynxConfig adLynxConfig = (AdLynxConfig) obj;
        return this.disableTemplateMemoryCache == adLynxConfig.disableTemplateMemoryCache && this.disableDynamicJsMemoryCache == adLynxConfig.disableDynamicJsMemoryCache && this.enableComponentTemplateUseForest == adLynxConfig.enableComponentTemplateUseForest && this.enableExternalJSUseForest == adLynxConfig.enableExternalJSUseForest && this.enableVsyncAlignedMessageLoop == adLynxConfig.enableVsyncAlignedMessageLoop && Intrinsics.areEqual(this.lynxThreadStrategyRender, adLynxConfig.lynxThreadStrategyRender) && Float.compare(this.fontScale, adLynxConfig.fontScale) == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6, types: [boolean] */
    public final int hashCode() {
        boolean z = this.disableTemplateMemoryCache;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        ?? r02 = this.disableDynamicJsMemoryCache;
        int i2 = r02;
        if (r02 != 0) {
            i2 = 1;
        }
        int i3 = (i + i2) * 31;
        ?? r03 = this.enableComponentTemplateUseForest;
        int i4 = r03;
        if (r03 != 0) {
            i4 = 1;
        }
        int i5 = (i3 + i4) * 31;
        ?? r04 = this.enableExternalJSUseForest;
        int i6 = r04;
        if (r04 != 0) {
            i6 = 1;
        }
        int i7 = (((i5 + i6) * 31) + (this.enableVsyncAlignedMessageLoop ? 1 : 0)) * 31;
        Integer num = this.lynxThreadStrategyRender;
        return ((i7 + (num == null ? 0 : num.hashCode())) * 31) + Float.floatToIntBits(this.fontScale);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdLynxConfig(disableTemplateMemoryCache=");
        sb.append(this.disableTemplateMemoryCache);
        sb.append(", disableDynamicJsMemoryCache=");
        sb.append(this.disableDynamicJsMemoryCache);
        sb.append(", enableComponentTemplateUseForest=");
        sb.append(this.enableComponentTemplateUseForest);
        sb.append(", enableExternalJSUseForest=");
        sb.append(this.enableExternalJSUseForest);
        sb.append(", enableVsyncAlignedMessageLoop=");
        sb.append(this.enableVsyncAlignedMessageLoop);
        sb.append(", lynxThreadStrategyRender=");
        sb.append(this.lynxThreadStrategyRender);
        sb.append(", fontScale=");
        sb.append(this.fontScale);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getDisableDynamicJsMemoryCache() {
        return this.disableDynamicJsMemoryCache;
    }

    public final boolean getDisableTemplateMemoryCache() {
        return this.disableTemplateMemoryCache;
    }

    public final boolean getEnableComponentTemplateUseForest() {
        return this.enableComponentTemplateUseForest;
    }

    public final boolean getEnableExternalJSUseForest() {
        return this.enableExternalJSUseForest;
    }

    public final boolean getEnableVsyncAlignedMessageLoop() {
        return this.enableVsyncAlignedMessageLoop;
    }

    public final float getFontScale() {
        return this.fontScale;
    }

    public final Integer getLynxThreadStrategyRender() {
        return this.lynxThreadStrategyRender;
    }

    public /* synthetic */ AdLynxConfig(int i) {
        this(false, false, false, false, false, null, 1.0f);
    }

    /* loaded from: classes40.dex */
    public static final class Companion {
        public final AdLynxConfig create(Context context, VideoAd videoAd) {
            SdkAbTestParams sdkAbTestParams;
            if (videoAd != null && (sdkAbTestParams = videoAd.getSdkAbTestParams()) != null) {
                return new AdLynxConfig(sdkAbTestParams.getDisableTemplateMemoryCache(), sdkAbTestParams.getDisableDynamicJsMemoryCache(), sdkAbTestParams.LJJIIJ().LIZ(), sdkAbTestParams.LJJIIJ().LIZIZ(), sdkAbTestParams.LJJI(), sdkAbTestParams.getLynxThreadStrategyRender(), ExtensionsKt.calculateLynxFontScale(context, videoAd));
            }
            return new AdLynxConfig(0);
        }
    }

    public AdLynxConfig(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, Integer num, float f) {
        this.disableTemplateMemoryCache = z;
        this.disableDynamicJsMemoryCache = z2;
        this.enableComponentTemplateUseForest = z3;
        this.enableExternalJSUseForest = z4;
        this.enableVsyncAlignedMessageLoop = z5;
        this.lynxThreadStrategyRender = num;
        this.fontScale = f;
    }
}
