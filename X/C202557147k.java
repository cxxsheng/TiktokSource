package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.147k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202557147k extends C202556147j {
    public int LIZLLL = 2;
    public Integer LJ = 0;
    public boolean LJFF;

    @Override // X.C202556147j
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append(",insertAwemeInfo:");
        sb.append((Object) null);
        sb.append(",roomProvider:");
        sb.append(this.LIZLLL);
        sb.append(",roomMode:");
        sb.append((String) null);
        sb.append(",scene:");
        sb.append(this.LJ);
        sb.append(",isMatch:");
        sb.append(this.LJFF);
        return StringBuilderCache.release(sb);
    }
}
