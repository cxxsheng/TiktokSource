package com.alibaba.gaiax.template;

import android.graphics.Rect;
import com.alibaba.gaiax.GXRegisterCenter;
import com.alibaba.gaiax.context.GXTemplateContext;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class GXGridConfig {
    public static final Companion Companion = new Companion();
    public final int column;
    public final JSONObject data;
    public final int direction;
    public final Rect edgeInsets;
    public final int itemSpacing;
    public final int rowSpacing;
    public final boolean scrollEnable;

    public final GXGridConfig copy(JSONObject data, int i, int i2, int i3, int i4, Rect edgeInsets, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(edgeInsets, "edgeInsets");
        return new GXGridConfig(data, i, i2, i3, i4, edgeInsets, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GXGridConfig)) {
            return false;
        }
        GXGridConfig gXGridConfig = (GXGridConfig) obj;
        return Intrinsics.areEqual(this.data, gXGridConfig.data) && this.column == gXGridConfig.column && this.direction == gXGridConfig.direction && this.itemSpacing == gXGridConfig.itemSpacing && this.rowSpacing == gXGridConfig.rowSpacing && Intrinsics.areEqual(this.edgeInsets, gXGridConfig.edgeInsets) && this.scrollEnable == gXGridConfig.scrollEnable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        JSONObject jSONObject = this.data;
        int iHashCode = (((((((((jSONObject != null ? jSONObject.hashCode() : 0) * 31) + this.column) * 31) + this.direction) * 31) + this.itemSpacing) * 31) + this.rowSpacing) * 31;
        Rect rect = this.edgeInsets;
        int iHashCode2 = (iHashCode + (rect != null ? rect.hashCode() : 0)) * 31;
        boolean z = this.scrollEnable;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode2 + i;
    }

    public final int getColumn() {
        return this.column;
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

    public final int getItemSpacing() {
        return this.itemSpacing;
    }

    public final int getRowSpacing() {
        return this.rowSpacing;
    }

    public final boolean getScrollEnable() {
        return this.scrollEnable;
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
        sb.append("GXGridConfig(column=");
        sb.append(this.column);
        sb.append(", direction=");
        sb.append(this.direction);
        sb.append(", itemSpacing=");
        sb.append(this.itemSpacing);
        sb.append(", rowSpacing=");
        sb.append(this.rowSpacing);
        sb.append(", edgeInsets=");
        sb.append(this.edgeInsets);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int column(GXTemplateContext context) {
        Object objConvert;
        Intrinsics.checkNotNullParameter(context, "context");
        GXRegisterCenter.GXIExtensionGrid extensionGrid$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionGrid$GaiaX();
        if (extensionGrid$GaiaX != null && (objConvert = extensionGrid$GaiaX.convert("column", context, this)) != null) {
            return ((Integer) objConvert).intValue();
        }
        return this.column;
    }

    public static final class Companion {
        public final GXGridConfig create(GXGridConfig srcConfig, JSONObject data) {
            int itemSpacing;
            int rowSpacing;
            Rect edgeInsets;
            Intrinsics.checkNotNullParameter(srcConfig, "srcConfig");
            Intrinsics.checkNotNullParameter(data, "data");
            int iOptInt = data.optInt("column");
            boolean zOptBoolean = data.optBoolean("scroll-enable");
            String strOptString = data.optString("edge-insets", null);
            String strOptString2 = data.optString("item-spacing", null);
            if (strOptString2 == null) {
                strOptString2 = data.optString("line-spacing", null);
            }
            String strOptString3 = data.optString("row-spacing", null);
            if (strOptString3 == null) {
                strOptString3 = data.optString("interitem-spacing", null);
            }
            JSONObject data2 = srcConfig.getData();
            int iMax = Math.max(iOptInt, 1);
            int direction = srcConfig.getDirection();
            if (strOptString2 != null) {
                itemSpacing = GXContainerConvert.INSTANCE.spacing(strOptString2);
            } else {
                itemSpacing = srcConfig.getItemSpacing();
            }
            if (strOptString3 != null) {
                rowSpacing = GXContainerConvert.INSTANCE.spacing(strOptString3);
            } else {
                rowSpacing = srcConfig.getRowSpacing();
            }
            if (strOptString == null || (edgeInsets = GXContainerConvert.INSTANCE.edgeInsets(strOptString)) == null) {
                edgeInsets = srcConfig.getEdgeInsets();
            }
            return new GXGridConfig(data2, iMax, direction, itemSpacing, rowSpacing, edgeInsets, zOptBoolean);
        }

        public final GXGridConfig create(JSONObject data, String str, String str2, String str3, String str4, int i, boolean z) {
            Intrinsics.checkNotNullParameter(data, "data");
            int iMax = Math.max(i, 1);
            GXContainerConvert gXContainerConvert = GXContainerConvert.INSTANCE;
            if (str == null) {
                str = "vertical";
            }
            int iDirection = gXContainerConvert.direction(str);
            int iSpacing = gXContainerConvert.spacing(str3);
            int iSpacing2 = gXContainerConvert.spacing(str4);
            Rect rectEdgeInsets = gXContainerConvert.edgeInsets(str2);
            if (rectEdgeInsets == null) {
                rectEdgeInsets = new Rect(0, 0, 0, 0);
            }
            return new GXGridConfig(data, iMax, iDirection, iSpacing, iSpacing2, rectEdgeInsets, z);
        }
    }

    public GXGridConfig(JSONObject data, int i, int i2, int i3, int i4, Rect edgeInsets, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(edgeInsets, "edgeInsets");
        this.data = data;
        this.column = i;
        this.direction = i2;
        this.itemSpacing = i3;
        this.rowSpacing = i4;
        this.edgeInsets = edgeInsets;
        this.scrollEnable = z;
    }
}
