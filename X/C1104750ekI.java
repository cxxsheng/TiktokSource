package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ekI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104750ekI {

    @SerializedName("provide_task_list")
    public final List<C1104920ekZ> LIZ;

    @SerializedName("refresh_duration")
    public final int LIZIZ;

    @SerializedName("caption")
    public final C0XV2 LIZJ;

    @SerializedName("guide_config")
    public final String LIZLLL;

    @SerializedName("desktop_app_list")
    public final String LJ;

    @SerializedName("shortcut_info_list")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1104750ekI)) {
            return false;
        }
        C1104750ekI c1104750ekI = (C1104750ekI) obj;
        return Intrinsics.areEqual(this.LIZ, c1104750ekI.LIZ) && this.LIZIZ == c1104750ekI.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1104750ekI.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1104750ekI.LIZLLL) && Intrinsics.areEqual(this.LJ, c1104750ekI.LJ) && Intrinsics.areEqual(this.LJFF, c1104750ekI.LJFF);
    }

    public final int hashCode() {
        List<C1104920ekZ> list = this.LIZ;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + this.LIZIZ) * 31;
        C0XV2 c0xv2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (c0xv2 == null ? 0 : c0xv2.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProvideTaskList(provideTask=");
        sb.append(this.LIZ);
        sb.append(", pollingInterval=");
        sb.append(this.LIZIZ);
        sb.append(", caption=");
        sb.append(this.LIZJ);
        sb.append(", guideConfig=");
        sb.append(this.LIZLLL);
        sb.append(", desktopAppList=");
        sb.append(this.LJ);
        sb.append(", shortcutInfoList=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0XV2 LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final List<C1104920ekZ> LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public C1104750ekI() {
        this(new ArrayList(), 60, null, "", "{}", "[]");
    }

    public C1104750ekI(List<C1104920ekZ> list, int i, C0XV2 c0xv2, String str, String str2, String str3) {
        this.LIZ = list;
        this.LIZIZ = i;
        this.LIZJ = c0xv2;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = str3;
    }
}
