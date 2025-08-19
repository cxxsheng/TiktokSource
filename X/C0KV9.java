package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0KV9, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KV9 {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public boolean LJFF;
    public String LJI;
    public String LJII;
    public C0KV3 LJIIIIZZ;

    public C0KV9() {
        String str = C0KV4.LIZ;
        this.LJI = C0KV4.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadContext(downloadFilePath=");
        sb.append(this.LIZ);
        sb.append(", secretKey=");
        sb.append(this.LIZIZ);
        sb.append(", url=");
        sb.append(this.LIZJ);
        sb.append(", md5=");
        sb.append(this.LJ);
        sb.append(", useEncrypt=");
        sb.append(this.LJFF);
        sb.append(", savePath=");
        sb.append(this.LJI);
        sb.append(", fileName=");
        sb.append(this.LJII);
        sb.append(", iDecryptAdapter=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
