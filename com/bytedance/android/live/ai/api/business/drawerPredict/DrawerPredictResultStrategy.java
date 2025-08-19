package com.bytedance.android.live.ai.api.business.drawerPredict;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class DrawerPredictResultStrategy {

    @SerializedName("predict_action")
    public final Integer predictAction;

    @SerializedName("range_sec")
    public final ArrayList<Float> rangeSec;

    @SerializedName("type")
    public final int type;

    @SerializedName("value")
    public final Boolean value;

    public final DrawerPredictResultStrategy copy(int i, Boolean bool, ArrayList<Float> arrayList, Integer num) {
        return new DrawerPredictResultStrategy(i, bool, arrayList, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DrawerPredictResultStrategy)) {
            return false;
        }
        DrawerPredictResultStrategy drawerPredictResultStrategy = (DrawerPredictResultStrategy) obj;
        return this.type == drawerPredictResultStrategy.type && Intrinsics.areEqual(this.value, drawerPredictResultStrategy.value) && Intrinsics.areEqual(this.rangeSec, drawerPredictResultStrategy.rangeSec) && Intrinsics.areEqual(this.predictAction, drawerPredictResultStrategy.predictAction);
    }

    public int hashCode() {
        int i = this.type * 31;
        Boolean bool = this.value;
        int iHashCode = (i + (bool == null ? 0 : bool.hashCode())) * 31;
        ArrayList<Float> arrayList = this.rangeSec;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        Integer num = this.predictAction;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DrawerPredictResultStrategy(type=");
        sb.append(this.type);
        sb.append(", value=");
        sb.append(this.value);
        sb.append(", rangeSec=");
        sb.append(this.rangeSec);
        sb.append(", predictAction=");
        sb.append(this.predictAction);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getPredictAction() {
        return this.predictAction;
    }

    public final ArrayList<Float> getRangeSec() {
        return this.rangeSec;
    }

    public final int getType() {
        return this.type;
    }

    public final Boolean getValue() {
        return this.value;
    }

    public DrawerPredictResultStrategy() {
        this(0, Boolean.FALSE, null, null);
    }

    public DrawerPredictResultStrategy(int i, Boolean bool, ArrayList<Float> arrayList, Integer num) {
        this.type = i;
        this.value = bool;
        this.rangeSec = arrayList;
        this.predictAction = num;
    }
}
