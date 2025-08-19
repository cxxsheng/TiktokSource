package com.bytedance.android.livehostapi.business.castscreen.bean;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveCastOptionResolutionStrategyInfo {
    public final String otherSubtitle;
    public final String recommendSubtitle;
    public final int resolutionLimit;
    public final boolean resolutionStrategyEnabled;
    public final String xsgGuideResolutionLabelText;
    public final String xsgOnlyResolutionLabelText;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.resolutionStrategyEnabled), Integer.valueOf(this.resolutionLimit), this.xsgOnlyResolutionLabelText, this.xsgGuideResolutionLabelText, this.recommendSubtitle, this.otherSubtitle};
    }

    public final LiveCastOptionResolutionStrategyInfo copy(boolean z, int i, String xsgOnlyResolutionLabelText, String xsgGuideResolutionLabelText, String recommendSubtitle, String otherSubtitle) {
        Intrinsics.checkNotNullParameter(xsgOnlyResolutionLabelText, "xsgOnlyResolutionLabelText");
        Intrinsics.checkNotNullParameter(xsgGuideResolutionLabelText, "xsgGuideResolutionLabelText");
        Intrinsics.checkNotNullParameter(recommendSubtitle, "recommendSubtitle");
        Intrinsics.checkNotNullParameter(otherSubtitle, "otherSubtitle");
        return new LiveCastOptionResolutionStrategyInfo(z, i, xsgOnlyResolutionLabelText, xsgGuideResolutionLabelText, recommendSubtitle, otherSubtitle);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LiveCastOptionResolutionStrategyInfo) {
            return CheckNpe.checkEqual(((LiveCastOptionResolutionStrategyInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LiveCastOptionResolutionStrategyInfo:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getOtherSubtitle() {
        return this.otherSubtitle;
    }

    public final String getRecommendSubtitle() {
        return this.recommendSubtitle;
    }

    public final int getResolutionLimit() {
        return this.resolutionLimit;
    }

    public final boolean getResolutionStrategyEnabled() {
        return this.resolutionStrategyEnabled;
    }

    public final String getXsgGuideResolutionLabelText() {
        return this.xsgGuideResolutionLabelText;
    }

    public final String getXsgOnlyResolutionLabelText() {
        return this.xsgOnlyResolutionLabelText;
    }

    public LiveCastOptionResolutionStrategyInfo(boolean z, int i, String xsgOnlyResolutionLabelText, String xsgGuideResolutionLabelText, String recommendSubtitle, String otherSubtitle) {
        Intrinsics.checkNotNullParameter(xsgOnlyResolutionLabelText, "xsgOnlyResolutionLabelText");
        Intrinsics.checkNotNullParameter(xsgGuideResolutionLabelText, "xsgGuideResolutionLabelText");
        Intrinsics.checkNotNullParameter(recommendSubtitle, "recommendSubtitle");
        Intrinsics.checkNotNullParameter(otherSubtitle, "otherSubtitle");
        this.resolutionStrategyEnabled = z;
        this.resolutionLimit = i;
        this.xsgOnlyResolutionLabelText = xsgOnlyResolutionLabelText;
        this.xsgGuideResolutionLabelText = xsgGuideResolutionLabelText;
        this.recommendSubtitle = recommendSubtitle;
        this.otherSubtitle = otherSubtitle;
    }
}
