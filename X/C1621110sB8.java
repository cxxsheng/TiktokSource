package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0sB8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1621110sB8 implements InterfaceC1621060sB3 {
    public static final /* synthetic */ int LIZLLL = 0;
    public final AbstractC1621150sBC LIZ;
    public Integer LIZIZ;
    public boolean LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BasicPerfSource(perfType=");
        sb.append(this.LIZ);
        sb.append(", level=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1621110sB8(AbstractC1621150sBC abstractC1621150sBC) {
        this.LIZ = abstractC1621150sBC;
    }
}
