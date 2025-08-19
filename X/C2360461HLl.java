package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HLl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2360461HLl {
    public static final /* synthetic */ int LIZLLL = 0;
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final void LIZ() {
        new C1389305Pc(this.LIZ, this.LIZIZ);
        if (this.LIZJ) {
            C2360451HLk.LIZIZ.LIZ(this.LIZ);
        }
    }

    public C2360461HLl(C2360491HLo builder) {
        String strRelease;
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (builder.LIZ.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(builder.LIZ);
            sb.append(", ");
            sb.append(builder.LIZIZ);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = builder.LIZIZ;
        }
        this.LIZ = strRelease;
        this.LIZIZ = builder.LIZJ;
        this.LIZJ = builder.LIZLLL;
    }
}
