package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Wl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C898803Wl {

    @SerializedName("unique_id")
    public final String LIZ;

    @SerializedName("task_id")
    public final String LIZIZ;

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C812802zj LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C898803Wl)) {
            return false;
        }
        C898803Wl c898803Wl = (C898803Wl) obj;
        return Intrinsics.areEqual(this.LIZ, c898803Wl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c898803Wl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c898803Wl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c898803Wl.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C812802zj c812802zj = this.LIZLLL;
        return iHashCode3 + (c812802zj != null ? c812802zj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WelfareSunlightRequest(uniqueId=");
        sb.append(this.LIZ);
        sb.append(", taskId=");
        sb.append(this.LIZIZ);
        sb.append(", scene=");
        sb.append(this.LIZJ);
        sb.append(", extraInfo=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C898803Wl() {
        this("", "", "", new C812802zj(0));
    }

    public C898803Wl(String str, String str2, String str3, C812802zj c812802zj) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = c812802zj;
    }
}
