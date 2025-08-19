package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BRv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C292520BRv {
    public final String LIZ;
    public final IImageModel LIZIZ;
    public boolean LIZJ;
    public final long LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("name:");
        sb.append(this.LIZ);
        sb.append(", id:");
        sb.append(this.LIZLLL);
        sb.append(", icon:");
        sb.append(this.LIZIZ.getUrls().get(0));
        return StringBuilderCache.release(sb);
    }

    public C292520BRv(long j, IImageModel icon, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.LIZ = name;
        this.LIZIZ = icon;
        this.LIZJ = false;
        this.LIZLLL = j;
    }
}
