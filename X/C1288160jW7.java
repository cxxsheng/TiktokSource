package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0jW7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1288160jW7 extends AbstractC1288080jVz {
    public final String LIZIZ = C1288110jW2.LIZJ("ro.vivo.os.build.display.id");
    public final String LIZJ = C1288110jW2.LIZJ("ro.vivo.product.version");

    @Override // X.AbstractC1288080jVz
    public final String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append("_");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }
}
