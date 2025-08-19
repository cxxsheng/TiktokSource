package com.alibaba.gaiax.template;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class GXProgressConfig {
    public static final Companion Companion = new Companion();
    public final boolean animated;
    public final String progressType;
    public final GXColor strokeColor;
    public final GXColor trailColor;

    private Object[] getObjects() {
        return new Object[]{this.strokeColor, this.trailColor, this.progressType, Boolean.valueOf(this.animated)};
    }

    public final GXProgressConfig copy(GXColor strokeColor, GXColor trailColor, String progressType, boolean z) {
        Intrinsics.checkNotNullParameter(strokeColor, "strokeColor");
        Intrinsics.checkNotNullParameter(trailColor, "trailColor");
        Intrinsics.checkNotNullParameter(progressType, "progressType");
        return new GXProgressConfig(strokeColor, trailColor, progressType, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GXProgressConfig) {
            return CheckNpe.checkEqual(((GXProgressConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GXProgressConfig:%s,%s,%s,%s", getObjects());
    }

    public final boolean getAnimated() {
        return this.animated;
    }

    public final String getProgressType() {
        return this.progressType;
    }

    public final GXColor getStrokeColor() {
        return this.strokeColor;
    }

    public final GXColor getTrailColor() {
        return this.trailColor;
    }

    public static final class Companion {
        public final GXProgressConfig create(JSONObject data) {
            GXColor gXColorCreateHex;
            GXColor gXColorCreateHex2;
            Intrinsics.checkNotNullParameter(data, "data");
            String strOptString = data.optString("stroke-color", null);
            if (strOptString == null || (gXColorCreateHex = GXColor.Companion.create(strOptString)) == null) {
                gXColorCreateHex = GXColor.Companion.createHex("#0000FF");
            }
            String strOptString2 = data.optString("trail-color", null);
            if (strOptString2 == null || (gXColorCreateHex2 = GXColor.Companion.create(strOptString2)) == null) {
                gXColorCreateHex2 = GXColor.Companion.createHex("#BBBBBB");
            }
            String strOptString3 = data.optString("progress-type", null);
            if (strOptString3 == null) {
                strOptString3 = "line";
            }
            return new GXProgressConfig(gXColorCreateHex, gXColorCreateHex2, strOptString3, data.optBoolean("animated", true));
        }

        public final GXProgressConfig create(GXProgressConfig srcConfig, JSONObject data) {
            GXColor strokeColor;
            GXColor trailColor;
            Intrinsics.checkNotNullParameter(srcConfig, "srcConfig");
            Intrinsics.checkNotNullParameter(data, "data");
            String strOptString = data.optString("stroke-color", null);
            if (strOptString == null || (strokeColor = GXColor.Companion.create(strOptString)) == null) {
                strokeColor = srcConfig.getStrokeColor();
            }
            String strOptString2 = data.optString("trail-color", null);
            if (strOptString2 == null || (trailColor = GXColor.Companion.create(strOptString2)) == null) {
                trailColor = srcConfig.getTrailColor();
            }
            String strOptString3 = data.optString("progress-type", null);
            if (strOptString3 == null) {
                strOptString3 = srcConfig.getProgressType();
            }
            return new GXProgressConfig(strokeColor, trailColor, strOptString3, data.optBoolean("animated", srcConfig.getAnimated()));
        }
    }

    public GXProgressConfig(GXColor strokeColor, GXColor trailColor, String progressType, boolean z) {
        Intrinsics.checkNotNullParameter(strokeColor, "strokeColor");
        Intrinsics.checkNotNullParameter(trailColor, "trailColor");
        Intrinsics.checkNotNullParameter(progressType, "progressType");
        this.strokeColor = strokeColor;
        this.trailColor = trailColor;
        this.progressType = progressType;
        this.animated = z;
    }
}
