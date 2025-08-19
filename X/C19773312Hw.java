package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.Objects;
import org.json.JSONObject;

/* renamed from: X.12Hw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19773312Hw {
    public int LIZ;
    public int LIZIZ;
    public C0HGE LIZJ;
    public C0HGE LIZLLL;
    public int LJ;
    public JSONObject LJFF;
    public C778590UZi LJI;
    public File LJII;

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, Integer.valueOf(this.LJ), this.LJI, this.LJII);
    }

    public final String toString() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiffFile{mVersion=");
        sb.append(this.LIZ);
        sb.append(", mMinSdkVersion=");
        sb.append(this.LIZIZ);
        sb.append(", mOldPkgVerifyInfo=");
        sb.append(this.LIZJ);
        sb.append(", mNewPkgVerifyInfo=");
        sb.append(this.LIZLLL);
        sb.append(", mAlgorithm=");
        if (this.LJ != 65536) {
            str = "Unknown";
        } else {
            str = "WP0000";
        }
        sb.append(str);
        sb.append(", mExtraInfo=");
        sb.append(this.LJFF);
        sb.append(", mBinaryDiffData=");
        sb.append(this.LJI);
        sb.append(", mFile=");
        sb.append(this.LJII);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C19773312Hw.class != obj.getClass()) {
            return false;
        }
        C19773312Hw c19773312Hw = (C19773312Hw) obj;
        if (this.LIZ == c19773312Hw.LIZ && this.LIZIZ == c19773312Hw.LIZIZ && this.LJ == c19773312Hw.LJ && Objects.equals(this.LIZJ, c19773312Hw.LIZJ) && Objects.equals(this.LIZLLL, c19773312Hw.LIZLLL) && Objects.equals(this.LJI, c19773312Hw.LJI) && Objects.equals(this.LJII, c19773312Hw.LJII)) {
            return true;
        }
        return false;
    }
}
