package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F5q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2305391F5q {
    public final C2305401F5r LIZ = new C2305401F5r();
    public final C1355010lFw LIZIZ = new C1355010lFw();
    public final C1F69 LIZJ = new C1F69();

    public final void LIZ(int i, String errMsg) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        if (!(!Intrinsics.areEqual(this.LIZ.LIZIZ, "sslocal://annie_redirect?entry=initialize"))) {
            return;
        }
        C2305401F5r c2305401F5r = this.LIZ;
        c2305401F5r.LIZ = 0;
        c2305401F5r.LJIIIZ = i;
        c2305401F5r.LJIIJJI = errMsg;
        String strLIZ = this.LIZ.LIZ();
        C1F69 c1f69 = this.LIZJ;
        c1f69.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"duration\": ");
        sb.append(c1f69.LIZ);
        sb.append('}');
        String strRelease = StringBuilderCache.release(sb);
        String strLIZ2 = this.LIZIZ.LIZ();
        C1F6G c1f6g = C1F6A.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("report Error: \n category: ");
        sb2.append(strLIZ);
        sb2.append(";\n metric: ");
        sb2.append(strRelease);
        sb2.append(";\n extras: ");
        sb2.append(strLIZ2);
        sb2.append(";\n");
        c1f6g.LIZIZ("AnnieXRedirectTag", StringBuilderCache.release(sb2));
        C1F6F.LIZ(new C1F6E("annie_schema_redirect_status", C1F6D.LJ(strLIZ), C1F6D.LJ(strRelease), C1F6D.LJ(strLIZ2), 1));
        C1F6F.LIZ(new C1F6E("annie_schema_redirect_error", C1F6D.LJ(strLIZ), C1F6D.LJ(strRelease), C1F6D.LJ(strLIZ2), 0));
    }
}
