package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0ZQb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C903580ZQb {
    public String LIZ = "";
    public String LIZIZ = "";
    public String LIZJ = "";
    public String LIZLLL = "";
    public String LJ = "";

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderDescInfo(ownerId='");
        sb.append(this.LIZ);
        sb.append("', avatar='");
        sb.append(this.LIZIZ);
        sb.append("', nickName='");
        sb.append(this.LIZJ);
        sb.append("', roomId='");
        sb.append(this.LIZLLL);
        sb.append("', title='");
        sb.append(this.LJ);
        sb.append("', width=");
        sb.append(0);
        sb.append(", isGame=");
        sb.append(false);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
