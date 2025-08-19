package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.11HT, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11HT {
    public String LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SplashCanvasInfo{mSiteId='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
