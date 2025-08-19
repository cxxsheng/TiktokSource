package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06K8, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06K8 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("screen_shot_forbid_config")
    public final List<String> LIZIZ;

    @SerializedName("normal_room_forbid_config")
    public final List<String> LIZJ;

    @SerializedName("delay_load_config")
    public final List<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C06K8)) {
            return false;
        }
        C06K8 c06k8 = (C06K8) obj;
        return this.LIZ == c06k8.LIZ && Intrinsics.areEqual(this.LIZIZ, c06k8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c06k8.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c06k8.LIZLLL);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LIZLLL;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public final List<String> LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZJ;
    }

    public final List<String> LIZLLL() {
        return this.LIZIZ;
    }

    public C06K8() {
        this(false, new ArrayList(), new ArrayList(), new ArrayList());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameEnterRoomWidgetOptConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", screenShotRoomConfig=");
        sb.append(this.LIZIZ);
        sb.append(", normalGameRoomConfig=");
        sb.append(this.LIZJ);
        sb.append(", delayLoadConfig=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C06K8(boolean z, List<String> list, List<String> list2, List<String> list3) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = list3;
    }
}
