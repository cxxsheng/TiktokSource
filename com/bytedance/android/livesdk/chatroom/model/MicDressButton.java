package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class MicDressButton {

    @SerializedName("switch")
    public final Integer LIZ;

    @SerializedName("button_info")
    public final List<ButtonInfo> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MicDressButton)) {
            return false;
        }
        MicDressButton micDressButton = (MicDressButton) obj;
        return Intrinsics.areEqual(this.LIZ, micDressButton.LIZ) && Intrinsics.areEqual(this.LIZIZ, micDressButton.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<ButtonInfo> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MicDressButton(switch=");
        sb.append(this.LIZ);
        sb.append(", buttonInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<ButtonInfo> getButtonInfo() {
        return this.LIZIZ;
    }

    public final Integer getSwitch() {
        return this.LIZ;
    }

    public MicDressButton() {
        this(3, new ArrayList());
    }

    public MicDressButton(Integer num, List<ButtonInfo> list) {
        this.LIZ = num;
        this.LIZIZ = list;
    }
}
