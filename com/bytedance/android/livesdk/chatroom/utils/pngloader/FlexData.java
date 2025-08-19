package com.bytedance.android.livesdk.chatroom.utils.pngloader;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class FlexData {

    @SerializedName("flex_setting")
    public final float[] flexSetting;

    @SerializedName("height")
    public final int height;

    @SerializedName("text_setting")
    public final float[] textSetting;

    @SerializedName("width")
    public final int width;

    public final float[] component1() {
        return this.flexSetting;
    }

    public final float[] component2() {
        return this.textSetting;
    }

    public final int component3() {
        return this.width;
    }

    public final int component4() {
        return this.height;
    }

    public final FlexData copy(float[] flexSetting, float[] textSetting, int i, int i2) {
        Intrinsics.checkNotNullParameter(flexSetting, "flexSetting");
        Intrinsics.checkNotNullParameter(textSetting, "textSetting");
        return new FlexData(flexSetting, textSetting, i, i2);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlexData(flexSetting=");
        sb.append(Arrays.toString(this.flexSetting));
        sb.append(", textSetting=");
        sb.append(Arrays.toString(this.textSetting));
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public FlexData() {
        this(new float[4], new float[4], 0, 0);
    }

    public int hashCode() {
        return (((((Arrays.hashCode(this.flexSetting) * 31) + Arrays.hashCode(this.textSetting)) * 31) + this.width) * 31) + this.height;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(FlexData.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.utils.pngloader.FlexData");
        FlexData flexData = (FlexData) obj;
        if (Arrays.equals(this.flexSetting, flexData.flexSetting) && Arrays.equals(this.textSetting, flexData.textSetting) && this.width == flexData.width && this.height == flexData.height) {
            return true;
        }
        return false;
    }

    public FlexData(float[] flexSetting, float[] textSetting, int i, int i2) {
        Intrinsics.checkNotNullParameter(flexSetting, "flexSetting");
        Intrinsics.checkNotNullParameter(textSetting, "textSetting");
        this.flexSetting = flexSetting;
        this.textSetting = textSetting;
        this.width = i;
        this.height = i2;
    }
}
