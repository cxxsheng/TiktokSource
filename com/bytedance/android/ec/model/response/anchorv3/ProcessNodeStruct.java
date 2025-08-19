package com.bytedance.android.ec.model.response.anchorv3;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class ProcessNodeStruct implements Serializable {

    @SerializedName("arrow_color")
    public final String arrowColor;

    @SerializedName("icon")
    public final ECUrlModel icon;

    @SerializedName("text")
    public final String text;

    public final ProcessNodeStruct copy(ECUrlModel eCUrlModel, String str, String str2) {
        return new ProcessNodeStruct(eCUrlModel, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProcessNodeStruct)) {
            return false;
        }
        ProcessNodeStruct processNodeStruct = (ProcessNodeStruct) obj;
        return Intrinsics.areEqual(this.icon, processNodeStruct.icon) && Intrinsics.areEqual(this.text, processNodeStruct.text) && Intrinsics.areEqual(this.arrowColor, processNodeStruct.arrowColor);
    }

    public int hashCode() {
        ECUrlModel eCUrlModel = this.icon;
        int iHashCode = (eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31;
        String str = this.text;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.arrowColor;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProcessNodeStruct(icon=");
        sb.append(this.icon);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", arrowColor=");
        sb.append(this.arrowColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getArrowColor() {
        return this.arrowColor;
    }

    public final ECUrlModel getIcon() {
        return this.icon;
    }

    public final String getText() {
        return this.text;
    }

    public ProcessNodeStruct(ECUrlModel eCUrlModel, String str, String str2) {
        this.icon = eCUrlModel;
        this.text = str;
        this.arrowColor = str2;
    }
}
