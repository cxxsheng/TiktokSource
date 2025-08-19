package X;

import android.os.Build;
import java.io.File;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0M0e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C565610M0e {
    public static File LIZ;

    @JvmStatic
    public static final boolean LIZ() {
        String[] strArr = Build.SUPPORTED_ABIS;
        Intrinsics.checkNotNull(strArr);
        for (String str : strArr) {
            Intrinsics.checkNotNull(str);
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "64", false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZIZ() {
        /*
            java.io.File r0 = X.C565610M0e.LIZ     // Catch: java.lang.Throwable -> L25
            if (r0 == 0) goto Lc
            boolean r1 = r0.exists()     // Catch: java.lang.Throwable -> L25
            r0 = 1
            if (r1 != r0) goto Lc
            goto Ld
        Lc:
            r0 = 0
        Ld:
            if (r0 == 0) goto L20
            java.io.File r0 = X.C565610M0e.LIZ     // Catch: java.lang.Throwable -> L25
            if (r0 == 0) goto L1e
            java.io.File[] r0 = r0.listFiles()     // Catch: java.lang.Throwable -> L25
            if (r0 == 0) goto L1e
            java.util.List r0 = kotlin.collections.ArraysKt.toList(r0)     // Catch: java.lang.Throwable -> L25
            return r0
        L1e:
            r0 = 0
            return r0
        L20:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()     // Catch: java.lang.Throwable -> L25
            return r0
        L25:
            r4 = move-exception
            java.lang.String r3 = "c.b.scx.eng.sc.res28.SCXSandboxAdapter"
            java.lang.String r2 = "listLibsFiles"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C565610M0e.LIZIZ():java.util.List");
    }
}
