package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* renamed from: X.0jM1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1281900jM1 {
    public InterfaceC967510bAw LIZ;
    public final String LIZIZ;
    public File LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseStatFile{mPath='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", mFile=");
        sb.append(this.LIZJ);
        sb.append(", mLastInfo=");
        sb.append(this.LIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public AbstractC1281900jM1(String str) {
        this.LIZIZ = str;
    }
}
