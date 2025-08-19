package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0edC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1100350edC {
    public static final /* synthetic */ int LJ = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    static {
        new C1100360edD();
    }

    public final String toString() {
        return LIZ();
    }

    public final String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(':');
        sb.append(this.LIZIZ);
        sb.append(':');
        sb.append(this.LIZJ);
        sb.append(':');
        sb.append(this.LIZLLL);
        sb.append(":1:pigeon");
        return StringBuilderCache.release(sb);
    }

    public C1100350edC(String uid, String shopId, String conGroupId, String bizType) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(shopId, "shopId");
        Intrinsics.checkNotNullParameter(conGroupId, "conGroupId");
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        this.LIZ = uid;
        this.LIZIZ = shopId;
        this.LIZJ = conGroupId;
        this.LIZLLL = bizType;
    }
}
