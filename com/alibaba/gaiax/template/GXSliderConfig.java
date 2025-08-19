package com.alibaba.gaiax.template;

import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class GXSliderConfig {
    public static final Companion Companion = new Companion();
    public final boolean hasIndicator;
    public final GXColor indicatorSelectedColor;
    public final GXColor indicatorUnselectedColor;
    public final boolean infinityScroll;
    public final long scrollTimeInterval;
    public final int selectedIndex;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.scrollTimeInterval), Boolean.valueOf(this.infinityScroll), Boolean.valueOf(this.hasIndicator), Integer.valueOf(this.selectedIndex), this.indicatorSelectedColor, this.indicatorUnselectedColor};
    }

    public final GXSliderConfig copy(long j, boolean z, boolean z2, int i, GXColor indicatorSelectedColor, GXColor indicatorUnselectedColor) {
        Intrinsics.checkNotNullParameter(indicatorSelectedColor, "indicatorSelectedColor");
        Intrinsics.checkNotNullParameter(indicatorUnselectedColor, "indicatorUnselectedColor");
        return new GXSliderConfig(j, z, z2, i, indicatorSelectedColor, indicatorUnselectedColor);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GXSliderConfig) {
            return CheckNpe.checkEqual(((GXSliderConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GXSliderConfig:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getHasIndicator() {
        return this.hasIndicator;
    }

    public final GXColor getIndicatorSelectedColor() {
        return this.indicatorSelectedColor;
    }

    public final GXColor getIndicatorUnselectedColor() {
        return this.indicatorUnselectedColor;
    }

    public final boolean getInfinityScroll() {
        return this.infinityScroll;
    }

    public final long getScrollTimeInterval() {
        return this.scrollTimeInterval;
    }

    public final int getSelectedIndex() {
        return this.selectedIndex;
    }

    public static final class Companion {
        public final GXSliderConfig create(JSONObject data) {
            boolean zBooleanValue;
            boolean zBooleanValue2;
            GXColor gXColorCreateHex;
            GXColor gXColorCreateHex2;
            Intrinsics.checkNotNullParameter(data, "data");
            long jOptLong = data.optLong("slider-scroll-time-interval", PageSessionHandleDelay.DEFAULT);
            Boolean bool = getBoolean(data, "slider-infinity-scroll");
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = true;
            }
            Boolean bool2 = getBoolean(data, "slider-has-indicator");
            if (bool2 != null) {
                zBooleanValue2 = bool2.booleanValue();
            } else {
                zBooleanValue2 = true;
            }
            int iOptInt = data.optInt("slider-selected-index", 0);
            String strOptString = data.optString("slider-indicator-selected-color", null);
            if (strOptString == null || (gXColorCreateHex = GXColor.Companion.create(strOptString)) == null) {
                gXColorCreateHex = GXColor.Companion.createHex("#FFFFFF");
            }
            String strOptString2 = data.optString("slider-indicator-unselected-color", null);
            if (strOptString2 == null || (gXColorCreateHex2 = GXColor.Companion.create(strOptString2)) == null) {
                gXColorCreateHex2 = GXColor.Companion.createHex("#BBBBBB");
            }
            return new GXSliderConfig(jOptLong, zBooleanValue, zBooleanValue2, iOptInt, gXColorCreateHex, gXColorCreateHex2);
        }

        private final Boolean getBoolean(JSONObject jSONObject, String str) {
            if (jSONObject.has(str)) {
                return Boolean.valueOf(jSONObject.optBoolean(str));
            }
            return null;
        }

        public final GXSliderConfig create(GXSliderConfig srcConfig, JSONObject data) {
            boolean infinityScroll;
            boolean hasIndicator;
            GXColor indicatorSelectedColor;
            GXColor indicatorUnselectedColor;
            Intrinsics.checkNotNullParameter(srcConfig, "srcConfig");
            Intrinsics.checkNotNullParameter(data, "data");
            long jOptLong = data.optLong("slider-scroll-time-interval", srcConfig.getScrollTimeInterval());
            Boolean bool = getBoolean(data, "slider-infinity-scroll");
            if (bool != null) {
                infinityScroll = bool.booleanValue();
            } else {
                infinityScroll = srcConfig.getInfinityScroll();
            }
            Boolean bool2 = getBoolean(data, "slider-has-indicator");
            if (bool2 != null) {
                hasIndicator = bool2.booleanValue();
            } else {
                hasIndicator = srcConfig.getHasIndicator();
            }
            int iOptInt = data.optInt("slider-selected-index", srcConfig.getSelectedIndex());
            String strOptString = data.optString("slider-indicator-selected-color", null);
            if (strOptString == null || (indicatorSelectedColor = GXColor.Companion.create(strOptString)) == null) {
                indicatorSelectedColor = srcConfig.getIndicatorSelectedColor();
            }
            String strOptString2 = data.optString("slider-indicator-unselected-color", null);
            if (strOptString2 == null || (indicatorUnselectedColor = GXColor.Companion.create(strOptString2)) == null) {
                indicatorUnselectedColor = srcConfig.getIndicatorUnselectedColor();
            }
            return new GXSliderConfig(jOptLong, infinityScroll, hasIndicator, iOptInt, indicatorSelectedColor, indicatorUnselectedColor);
        }
    }

    public GXSliderConfig(long j, boolean z, boolean z2, int i, GXColor indicatorSelectedColor, GXColor indicatorUnselectedColor) {
        Intrinsics.checkNotNullParameter(indicatorSelectedColor, "indicatorSelectedColor");
        Intrinsics.checkNotNullParameter(indicatorUnselectedColor, "indicatorUnselectedColor");
        this.scrollTimeInterval = j;
        this.infinityScroll = z;
        this.hasIndicator = z2;
        this.selectedIndex = i;
        this.indicatorSelectedColor = indicatorSelectedColor;
        this.indicatorUnselectedColor = indicatorUnselectedColor;
    }
}
