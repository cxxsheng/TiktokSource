package com.bytedance.android.ec.model.live;

import X.C0A3C;
import X.C0A42;
import X.C0A45;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ECPromotionInterationData implements Serializable {

    @SerializedName("action")
    public final C0A42 action;

    @SerializedName("bg_colors")
    public final List<String> bgColors;

    @SerializedName("check")
    public final ECInteractionCheckParam checkParam;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final List<ECCustomizedElement> content;

    @SerializedName("loop_count")
    public final int loopCount;

    @SerializedName("priority")
    public final int priority;

    @SerializedName("product")
    public final C0A45 product;

    @SerializedName("rows")
    public final List<C0A3C> rows;

    @SerializedName("event_param")
    public final Map<String, String> trackParams;

    public final ECPromotionInterationData copy(int i, int i2, List<ECCustomizedElement> list, ECInteractionCheckParam eCInteractionCheckParam, Map<String, String> map, C0A45 c0a45, List<C0A3C> list2, C0A42 c0a42, List<String> list3) {
        return new ECPromotionInterationData(i, i2, list, eCInteractionCheckParam, map, c0a45, list2, c0a42, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECPromotionInterationData)) {
            return false;
        }
        ECPromotionInterationData eCPromotionInterationData = (ECPromotionInterationData) obj;
        return this.priority == eCPromotionInterationData.priority && this.loopCount == eCPromotionInterationData.loopCount && Intrinsics.areEqual(this.content, eCPromotionInterationData.content) && Intrinsics.areEqual(this.checkParam, eCPromotionInterationData.checkParam) && Intrinsics.areEqual(this.trackParams, eCPromotionInterationData.trackParams) && Intrinsics.areEqual(this.product, eCPromotionInterationData.product) && Intrinsics.areEqual(this.rows, eCPromotionInterationData.rows) && Intrinsics.areEqual(this.action, eCPromotionInterationData.action) && Intrinsics.areEqual(this.bgColors, eCPromotionInterationData.bgColors);
    }

    public int hashCode() {
        int i = ((this.priority * 31) + this.loopCount) * 31;
        List<ECCustomizedElement> list = this.content;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        ECInteractionCheckParam eCInteractionCheckParam = this.checkParam;
        int iHashCode2 = (iHashCode + (eCInteractionCheckParam == null ? 0 : eCInteractionCheckParam.hashCode())) * 31;
        Map<String, String> map = this.trackParams;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        C0A45 c0a45 = this.product;
        int iHashCode4 = (iHashCode3 + (c0a45 == null ? 0 : c0a45.hashCode())) * 31;
        List<C0A3C> list2 = this.rows;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        C0A42 c0a42 = this.action;
        int iHashCode6 = (iHashCode5 + (c0a42 == null ? 0 : c0a42.hashCode())) * 31;
        List<String> list3 = this.bgColors;
        return iHashCode6 + (list3 != null ? list3.hashCode() : 0);
    }

    public final C0A42 getAction() {
        return this.action;
    }

    public final List<String> getBgColors() {
        return this.bgColors;
    }

    public final ECInteractionCheckParam getCheckParam() {
        return this.checkParam;
    }

    public final List<ECCustomizedElement> getContent() {
        return this.content;
    }

    public final int getLoopCount() {
        return this.loopCount;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final C0A45 getProduct() {
        return this.product;
    }

    public final List<C0A3C> getRows() {
        return this.rows;
    }

    public final Map<String, String> getTrackParams() {
        return this.trackParams;
    }

    public ECPromotionInterationData() {
        this(0, 1, null, null, null, null, null, null, null);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        List<ECCustomizedElement> list = this.content;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((ECCustomizedElement) obj).getElementType() == 2) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sb.append(((ECCustomizedElement) it.next()).getText());
            }
        }
        sb.append(']');
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public ECPromotionInterationData(int i, int i2, List<ECCustomizedElement> list, ECInteractionCheckParam eCInteractionCheckParam, Map<String, String> map, C0A45 c0a45, List<C0A3C> list2, C0A42 c0a42, List<String> list3) {
        this.priority = i;
        this.loopCount = i2;
        this.content = list;
        this.checkParam = eCInteractionCheckParam;
        this.trackParams = map;
        this.product = c0a45;
        this.rows = list2;
        this.action = c0a42;
        this.bgColors = list3;
    }
}
