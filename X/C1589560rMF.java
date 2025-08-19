package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rMF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1589560rMF implements InterfaceC1589480rM7 {
    public final String LIZ;
    public final C1595890rWS LIZIZ;
    public final InterfaceC1586960rI3 LIZJ;

    public InterfaceC1586960rI3 LIZ() {
        return this.LIZJ;
    }

    public String LIZIZ() {
        return this.LIZ;
    }

    public C1595890rWS LIZJ() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextContent[");
        sb.append(LIZIZ());
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public C1589560rMF(String payload, C1595890rWS c1595890rWS, InterfaceC1586960rI3 interfaceC1586960rI3) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.LIZ = payload;
        this.LIZIZ = c1595890rWS;
        this.LIZJ = interfaceC1586960rI3;
    }
}
