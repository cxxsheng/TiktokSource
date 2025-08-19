package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.text.StringsKt__IndentKt;

/* renamed from: X.0W3n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C821280W3n {
    public static final /* synthetic */ int LJ = 0;
    public final int LIZ;
    public final String LIZIZ;
    public final InterfaceC821230W3i LIZJ;
    public final int LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadContactListRequest\n            scene=");
        sb.append(this.LIZ);
        sb.append("\n            enterFrom=");
        sb.append(this.LIZIZ);
        sb.append("\n        ");
        return StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb));
    }

    public C821280W3n(C821270W3m c821270W3m) {
        this.LIZ = c821270W3m.LIZIZ;
        this.LIZIZ = c821270W3m.LIZJ;
        this.LIZJ = c821270W3m.LIZ;
        this.LIZLLL = c821270W3m.LIZLLL;
    }
}
