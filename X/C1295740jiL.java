package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.jakewharton.disklrucache.DiskLruCache;
import java.io.File;

/* renamed from: X.0jiL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1295740jiL {
    public final String LIZ;
    public final long[] LIZIZ;
    public boolean LIZJ;
    public DiskLruCache.Editor LIZLLL;
    public final /* synthetic */ DiskLruCache LJ;

    public final String LIZJ() {
        StringBuilder sb = new StringBuilder();
        for (long j : this.LIZIZ) {
            sb.append(' ');
            sb.append(j);
        }
        return sb.toString();
    }

    public final File LIZ(int i) {
        File file = this.LJ.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(".");
        sb.append(i);
        return new File(file, StringBuilderCache.release(sb));
    }

    public final File LIZIZ(int i) {
        File file = this.LJ.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(".");
        sb.append(i);
        sb.append(".tmp");
        return new File(file, StringBuilderCache.release(sb));
    }

    public C1295740jiL(DiskLruCache diskLruCache, String str) {
        this.LJ = diskLruCache;
        this.LIZ = str;
        this.LIZIZ = new long[diskLruCache.g];
    }
}
