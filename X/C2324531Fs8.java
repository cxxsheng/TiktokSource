package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fs8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324531Fs8 {

    @SerializedName("radius")
    public final float[] LIZ;

    @SerializedName("bg_img")
    public final String LIZIZ;

    @SerializedName("bg_color")
    public final List<String> LIZJ;

    @SerializedName("font_color")
    public final String LIZLLL;

    @SerializedName("border_color")
    public final String LJ;

    @SerializedName("selected_status")
    public final C205047155e LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UIConfig(radius=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(", bgImg=");
        sb.append(this.LIZIZ);
        sb.append(", bgColor=");
        sb.append(this.LIZJ);
        sb.append(", fontColor=");
        sb.append(this.LIZLLL);
        sb.append(", borderColor=");
        sb.append(this.LJ);
        sb.append(", selectedStatus=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final float[] LIZLLL() {
        return this.LIZ;
    }

    public final C205047155e LJ() {
        return this.LJFF;
    }

    public C2324531Fs8() {
        this(null, null, null, null, null, null);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        float[] fArr = this.LIZ;
        int iHashCode6 = 0;
        if (fArr != null) {
            iHashCode = Arrays.hashCode(fArr);
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str = this.LIZIZ;
        if (str != null) {
            iHashCode2 = str.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        List<String> list = this.LIZJ;
        if (list != null) {
            iHashCode3 = list.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        String str2 = this.LIZLLL;
        if (str2 != null) {
            iHashCode4 = str2.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (i3 + iHashCode4) * 31;
        String str3 = this.LJ;
        if (str3 != null) {
            iHashCode5 = str3.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i5 = (i4 + iHashCode5) * 31;
        C205047155e c205047155e = this.LJFF;
        if (c205047155e != null) {
            iHashCode6 = c205047155e.hashCode();
        }
        return i5 + iHashCode6;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C2324531Fs8.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commerce.sdk.assistant.list.data.UIConfig");
        C2324531Fs8 c2324531Fs8 = (C2324531Fs8) obj;
        float[] fArr = this.LIZ;
        if (fArr != null) {
            float[] fArr2 = c2324531Fs8.LIZ;
            if (fArr2 == null || !Arrays.equals(fArr, fArr2)) {
                return false;
            }
        } else if (c2324531Fs8.LIZ != null) {
            return false;
        }
        if (Intrinsics.areEqual(this.LIZIZ, c2324531Fs8.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2324531Fs8.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2324531Fs8.LIZLLL) && Intrinsics.areEqual(this.LJ, c2324531Fs8.LJ) && Intrinsics.areEqual(this.LJFF, c2324531Fs8.LJFF)) {
            return true;
        }
        return false;
    }

    public C2324531Fs8(float[] fArr, String str, List<String> list, String str2, String str3, C205047155e c205047155e) {
        this.LIZ = fArr;
        this.LIZIZ = str;
        this.LIZJ = list;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = c205047155e;
    }
}
