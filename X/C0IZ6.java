package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0IZ6, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IZ6 {
    public String LIZ = "";
    public Long LIZIZ = 0L;
    public Long LIZJ = 0L;
    public Long LIZLLL = 0L;
    public Long LJ = 0L;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sceneName:");
        sb.append(this.LIZ);
        sb.append(";beforeSceneLoadingTs:");
        sb.append(this.LIZIZ);
        sb.append(";beforeSceneLaunchTs:");
        sb.append(this.LIZJ);
        sb.append(";afterSceneLaunchTs:");
        sb.append(this.LIZLLL);
        sb.append(";afterSceneDrawTs:");
        sb.append(this.LJ);
        return StringBuilderCache.release(sb);
    }
}
