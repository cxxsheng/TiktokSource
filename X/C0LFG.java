package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0LFG, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LFG {
    public static final /* synthetic */ int LIZJ = 0;
    public String LIZ = "";
    public int LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicParamObject{musicId='");
        sb.append(this.LIZ);
        sb.append("'start=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
