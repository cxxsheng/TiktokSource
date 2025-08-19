package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lbd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1368460lbd implements InterfaceC1368570lbo {
    public final String LIZ;

    @Override // X.InterfaceC1368570lbo
    public final String LJFF(int i) {
        return this.LIZ;
    }

    public C1368460lbd(String filterRootDir) {
        Intrinsics.checkNotNullParameter(filterRootDir, "filterRootDir");
        this.LIZ = filterRootDir;
    }

    @Override // X.InterfaceC1368570lbo
    public final String LIZIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C0G8E.LIZ(this.LIZ));
        sb.append(i);
        return C0G8E.LIZ(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1368570lbo
    public final String LIZLLL(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append(".zip");
        return StringBuilderCache.release(sb);
    }
}
