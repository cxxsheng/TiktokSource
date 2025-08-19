package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ybm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1868270ybm extends C1783510wP4 {
    public static final C1868270ybm LIZJ = new C1868270ybm();

    public C1868270ybm() {
        super(C418110GKw.LIZIZ, "");
    }

    public final void LJIIL(String str, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append("AlbumSearch");
        sb.append(':');
        sb.append("onSearchEnd");
        sb.append("] ");
        sb.append(msg);
        LIZ(StringBuilderCache.release(sb));
    }
}
