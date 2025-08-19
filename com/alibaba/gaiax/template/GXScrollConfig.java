package com.alibaba.gaiax.template;

import android.graphics.Rect;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class GXScrollConfig {
    public static final Companion Companion = new Companion();
    public final JSONObject data;
    public final int direction;
    public final Rect edgeInsets;
    public int gravity;
    public final int itemSpacing;

    public final GXScrollConfig copy(JSONObject data, int i, int i2, Rect edgeInsets, int i3) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(edgeInsets, "edgeInsets");
        return new GXScrollConfig(data, i, i2, edgeInsets, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GXScrollConfig)) {
            return false;
        }
        GXScrollConfig gXScrollConfig = (GXScrollConfig) obj;
        return Intrinsics.areEqual(this.data, gXScrollConfig.data) && this.direction == gXScrollConfig.direction && this.itemSpacing == gXScrollConfig.itemSpacing && Intrinsics.areEqual(this.edgeInsets, gXScrollConfig.edgeInsets) && this.gravity == gXScrollConfig.gravity;
    }

    public int hashCode() {
        JSONObject jSONObject = this.data;
        int iHashCode = (((((jSONObject != null ? jSONObject.hashCode() : 0) * 31) + this.direction) * 31) + this.itemSpacing) * 31;
        Rect rect = this.edgeInsets;
        return ((iHashCode + (rect != null ? rect.hashCode() : 0)) * 31) + this.gravity;
    }

    public final JSONObject getData() {
        return this.data;
    }

    public final int getDirection() {
        return this.direction;
    }

    public final Rect getEdgeInsets() {
        return this.edgeInsets;
    }

    public final int getGravity() {
        return this.gravity;
    }

    public final int getItemSpacing() {
        return this.itemSpacing;
    }

    public final boolean isHorizontal() {
        if (this.direction == 0) {
            return true;
        }
        return false;
    }

    public final boolean isVertical() {
        if (this.direction == 1) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GXScrollConfig(direction=");
        sb.append(this.direction);
        sb.append(", itemSpacing=");
        sb.append(this.itemSpacing);
        sb.append(", edgeInsets=");
        sb.append(this.edgeInsets);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setGravity(int i) {
        this.gravity = i;
    }

    public static final class Companion {
        public final GXScrollConfig create(GXScrollConfig srcConfig, JSONObject data) {
            int itemSpacing;
            Rect edgeInsets;
            Intrinsics.checkNotNullParameter(srcConfig, "srcConfig");
            Intrinsics.checkNotNullParameter(data, "data");
            String strOptString = data.optString("edge-insets", null);
            String strOptString2 = data.optString("item-spacing", null);
            if (strOptString2 == null) {
                strOptString2 = data.optString("line-spacing", null);
            }
            JSONObject data2 = srcConfig.getData();
            int direction = srcConfig.getDirection();
            if (strOptString2 != null) {
                itemSpacing = GXContainerConvert.INSTANCE.spacing(strOptString2);
            } else {
                itemSpacing = srcConfig.getItemSpacing();
            }
            if (strOptString == null || (edgeInsets = GXContainerConvert.INSTANCE.edgeInsets(strOptString)) == null) {
                edgeInsets = srcConfig.getEdgeInsets();
            }
            return new GXScrollConfig(data2, direction, itemSpacing, edgeInsets, srcConfig.getGravity());
        }

        public final GXScrollConfig create(JSONObject data, String str, String str2, String str3, Integer num) {
            int iIntValue;
            Intrinsics.checkNotNullParameter(data, "data");
            GXContainerConvert gXContainerConvert = GXContainerConvert.INSTANCE;
            if (str == null) {
                str = "vertical";
            }
            int iDirection = gXContainerConvert.direction(str);
            int iSpacing = gXContainerConvert.spacing(str3);
            Rect rectEdgeInsets = gXContainerConvert.edgeInsets(str2);
            if (rectEdgeInsets == null) {
                rectEdgeInsets = new Rect(0, 0, 0, 0);
            }
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 48;
            }
            return new GXScrollConfig(data, iDirection, iSpacing, rectEdgeInsets, iIntValue);
        }
    }

    public GXScrollConfig(JSONObject data, int i, int i2, Rect edgeInsets, int i3) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(edgeInsets, "edgeInsets");
        this.data = data;
        this.direction = i;
        this.itemSpacing = i2;
        this.edgeInsets = edgeInsets;
        this.gravity = i3;
    }
}
