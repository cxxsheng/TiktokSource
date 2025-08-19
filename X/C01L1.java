package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01L1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01L1 {

    @SerializedName("prop_video_guide_compat_device_list")
    public final String[] LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01L1) && Intrinsics.areEqual(this.LIZ, ((C01L1) obj).LIZ);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.LIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CompatDeviceList(deviceList=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String[] LIZ() {
        return this.LIZ;
    }

    public C01L1() {
        this(new String[0]);
    }

    public C01L1(String[] deviceList) {
        Intrinsics.checkNotNullParameter(deviceList, "deviceList");
        this.LIZ = deviceList;
    }
}
