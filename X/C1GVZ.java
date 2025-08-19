package X;

import com.bytedance.ies.nleimage.jni.NLEImage;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1GVZ, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GVZ {
    public final NLEImage LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public C1GVZ() {
        this(null, null, null, 15);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NleImageTemplateModel(imageTemplate=");
        sb.append(this.LIZ);
        sb.append(", imageTemplateFilePath=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1GVZ(NLEImage nLEImage, String str, String str2, int i) {
        nLEImage = (i & 1) != 0 ? null : nLEImage;
        str = (i & 2) != 0 ? null : str;
        str2 = (i & 4) != 0 ? null : str2;
        this.LIZ = nLEImage;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = null;
    }
}
