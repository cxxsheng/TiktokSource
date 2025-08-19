package X;

import com.bytedance.android.blender.base.core.util.NavigationBarType;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1EnK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2296071EnK {
    public boolean LIZ;
    public boolean LIZIZ;
    public NavigationBarType LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GestureBean{isGesture=");
        sb.append(this.LIZ);
        sb.append(", checkNavigation=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
