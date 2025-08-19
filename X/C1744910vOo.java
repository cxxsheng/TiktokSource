package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0vOo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744910vOo {
    public String LIZ;
    public String LIZIZ;
    public Long LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadMsg(uploadFilePath=");
        sb.append(this.LIZ);
        sb.append(", errorMsg=");
        sb.append(this.LIZIZ);
        sb.append(", errorCode=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
