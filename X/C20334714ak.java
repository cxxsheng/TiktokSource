package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sync.v4.protocal.Bucket;
import java.util.Arrays;

/* renamed from: X.14ak, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20334714ak {
    public long LIZ;
    public String LIZIZ;
    public long LIZJ;
    public String LIZLLL;
    public String LJ;
    public Bucket LJFF;
    public long LJI;
    public byte[] LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadItem{id=");
        sb.append(this.LIZ);
        sb.append(", syncId='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", business=");
        sb.append(this.LIZJ);
        sb.append(", did='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append(", uid='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append(", bucket=");
        sb.append(this.LJFF);
        sb.append(", cursor=");
        sb.append(this.LJI);
        sb.append(", data=");
        sb.append(Arrays.toString(this.LJII));
        sb.append(", md5='");
        sb.append(this.LJIIIIZZ);
        sb.append('\'');
        sb.append(", msg_id='");
        sb.append(this.LJIIIZ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
