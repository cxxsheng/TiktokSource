package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;

/* renamed from: X.0HRN, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0HRN {
    public final String LIZJ;
    public final HashMap<String, String> LJI;
    public int LIZLLL = 2;
    public String LJ = "no error";
    public final long LIZ = 0;
    public final boolean LIZIZ = false;
    public final long LJFF = System.currentTimeMillis();

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadInfo{lastUploadTime=");
        sb.append(this.LIZ);
        sb.append(", isUploading=");
        sb.append(this.LIZIZ);
        sb.append(", commandId='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", cloudMsgResponseCode=");
        sb.append(this.LIZLLL);
        sb.append(", errorMsg='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append(", operateTime=");
        sb.append(this.LJFF);
        sb.append(", specificParams=");
        sb.append(this.LJI);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C0HRN(String str, HashMap map) {
        this.LIZJ = str;
        this.LJI = map;
    }
}
