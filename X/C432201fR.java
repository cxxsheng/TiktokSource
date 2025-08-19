package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01fR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C432201fR {

    @SerializedName(Scene.SCENE_SERVICE)
    public String LIZ;

    @SerializedName("suspend_duration")
    public Integer LIZIZ;

    @SerializedName("suspend_thread_array")
    public String[] LIZJ;

    @SerializedName("enable_suspend_heavy_thread")
    public Boolean LIZLLL;

    @SerializedName("suspend_heavy_thread_count")
    public Integer LJ;

    @SerializedName("ignored_suspend_thread_array")
    public String[] LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C432201fR)) {
            return false;
        }
        C432201fR c432201fR = (C432201fR) obj;
        return Intrinsics.areEqual(this.LIZ, c432201fR.LIZ) && Intrinsics.areEqual(this.LIZIZ, c432201fR.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c432201fR.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c432201fR.LIZLLL) && Intrinsics.areEqual(this.LJ, c432201fR.LJ) && Intrinsics.areEqual(this.LJFF, c432201fR.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String[] strArr = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31;
        Boolean bool = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String[] strArr2 = this.LJFF;
        return iHashCode5 + (strArr2 != null ? Arrays.hashCode(strArr2) : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThreadSuspensionConfig(scene=");
        sb.append(this.LIZ);
        sb.append(", suspendDuration=");
        sb.append(this.LIZIZ);
        sb.append(", suspendThreadNameArray=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(", enableSuspendHeavyThread=");
        sb.append(this.LIZLLL);
        sb.append(", suspendHeavyThreadCount=");
        sb.append(this.LJ);
        sb.append(", ignoredThreadNameArray=");
        sb.append(Arrays.toString(this.LJFF));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZLLL;
    }

    public final String[] LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZIZ;
    }

    public final Integer LJ() {
        return this.LJ;
    }

    public final String[] LJFF() {
        return this.LIZJ;
    }

    public C432201fR() {
        this("", -1, null, Boolean.FALSE, -1, null);
    }

    public C432201fR(String str, Integer num, String[] strArr, Boolean bool, Integer num2, String[] strArr2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = strArr;
        this.LIZLLL = bool;
        this.LJ = num2;
        this.LJFF = strArr2;
    }
}
