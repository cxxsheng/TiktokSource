package X;

import android.net.Uri;
import com.bytedance.pia.core.setting.Config;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GAn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2332141GAn {
    public static final C2332141GAn LIZ = new C2332141GAn();
    public static final Config LIZIZ = new Config(SetsKt__SetsKt.emptySet(), "", "", false);
    public static Pair<String, Config> LIZJ;

    public final synchronized Config LIZIZ(Uri uri) {
        Config config;
        if (uri == null) {
            return null;
        }
        String strLIZ = LIZ(uri);
        if (strLIZ == null || strLIZ.length() == 0) {
            return null;
        }
        Pair<String, Config> pair = LIZJ;
        if (pair != null && Intrinsics.areEqual(pair.getFirst(), strLIZ)) {
            LIZJ(pair.getSecond(), uri);
            return pair.getSecond();
        }
        InterfaceC19854112fQ interfaceC19854112fQ = C1GBB.LIZJ;
        if (interfaceC19854112fQ == null || (config = (Config) interfaceC19854112fQ.getValue(strLIZ, Config.class, LIZIZ)) == null || Intrinsics.areEqual(config, LIZIZ)) {
            return null;
        }
        if (((Set) config.LJ.getValue()).isEmpty()) {
            return null;
        }
        LIZJ = TuplesKt.to(strLIZ, config);
        LIZJ(config, uri);
        return config;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(android.net.Uri r15) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2332141GAn.LIZ(android.net.Uri):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(com.bytedance.pia.core.setting.Config r3, android.net.Uri r4) {
        /*
            if (r3 == 0) goto L38
            if (r4 == 0) goto L38
            X.12fQ r0 = X.C1GBB.LIZJ
            if (r0 == 0) goto L39
            X.12fR r0 = r0.getPIAConfig()
            if (r0 == 0) goto L39
            java.util.Map r2 = r0.LIZ()
            if (r2 == 0) goto L39
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r4.getHost()
            r1.append(r0)
            java.lang.String r0 = r4.getPath()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.Object r0 = r2.get(r0)
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            if (r0 == 0) goto L39
            java.util.Set r0 = kotlin.collections.ArraysKt.toSet(r0)
        L36:
            r3.LJFF = r0
        L38:
            return
        L39:
            r0 = 0
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2332141GAn.LIZJ(com.bytedance.pia.core.setting.Config, android.net.Uri):void");
    }
}
