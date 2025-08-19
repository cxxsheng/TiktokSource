package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0vih, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1757240vih {
    public final String LIZ;
    public String LIZIZ;
    public List<String> LIZJ = new ArrayList();
    public List<String> LIZLLL = new ArrayList();
    public String LJ;
    public String LJFF;

    public abstract String LJ();

    public String LIZJ() {
        return this.LJFF;
    }

    public String LIZLLL() {
        return this.LJ;
    }

    public final void LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1101260eef.LIZIZ(this.LIZ, "concat"));
        sb.append(File.separator);
        sb.append("concat");
        sb.append(".wav");
        this.LJFF = StringBuilderCache.release(sb);
    }

    public final void LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1101260eef.LIZIZ(this.LIZ, "concat"));
        sb.append(File.separator);
        sb.append("concat");
        sb.append(".mp4");
        this.LJ = StringBuilderCache.release(sb);
    }

    public AbstractC1757240vih(String str) {
        this.LIZ = str;
    }
}
