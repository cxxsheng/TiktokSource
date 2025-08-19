package X;

import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.0jY6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289390jY6 {
    public String LIZ;
    public String LIZIZ;
    public int LIZJ;
    public long LJ;
    public long LJI;
    public JSONObject LJIIIZ;
    public JSONObject LJIIJ;
    public int LIZLLL = -1;
    public int LJFF = -1;
    public int LJII = -1;
    public int LJIIIIZZ = -1;

    public final String toString() {
        String strRelease;
        String strRelease2;
        String strRelease3;
        String strRelease4;
        String strRelease5;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Record{scene='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", subScene='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", isFirst=");
        sb.append(this.LIZJ);
        String strRelease6 = "";
        if (this.LIZLLL < 0) {
            strRelease = "";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(", type=");
            sb2.append(this.LIZLLL);
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        if (this.LJFF < 0) {
            strRelease2 = "";
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(", status=");
            sb3.append(this.LJFF);
            strRelease2 = StringBuilderCache.release(sb3);
        }
        sb.append(strRelease2);
        sb.append(", duration=");
        sb.append(this.LJI);
        if (this.LJII < 0) {
            strRelease3 = "";
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(", reason=");
            sb4.append(this.LJII);
            strRelease3 = StringBuilderCache.release(sb4);
        }
        sb.append(strRelease3);
        if (this.LJIIIIZZ < 0) {
            strRelease4 = "";
        } else {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(", code=");
            sb5.append(this.LJIIIIZZ);
            strRelease4 = StringBuilderCache.release(sb5);
        }
        sb.append(strRelease4);
        if (this.LJIIIZ == null) {
            strRelease5 = "";
        } else {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(", net_info=");
            sb6.append(this.LJIIIZ);
            strRelease5 = StringBuilderCache.release(sb6);
        }
        sb.append(strRelease5);
        if (this.LJIIJ != null) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(", scene_info=");
            sb7.append(this.LJIIJ);
            strRelease6 = StringBuilderCache.release(sb7);
        }
        sb.append(strRelease6);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
