package X;

import com.ss.android.ugc.aweme.api.smooth.AbsHomePageStrategy;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11JD, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11JD {
    public static final Map<String, InterfaceC1233950i6g<?>> LIZ = new LinkedHashMap();

    public static boolean LIZ() {
        AbsHomePageStrategy absHomePageStrategy;
        InterfaceC1233950i6g interfaceC1233950i6gLIZIZ = LIZIZ("top_tab_dark_mode_optimize");
        if ((interfaceC1233950i6gLIZIZ instanceof C11JB) && (absHomePageStrategy = (AbsHomePageStrategy) interfaceC1233950i6gLIZIZ) != null) {
            return Intrinsics.areEqual(absHomePageStrategy.LIZIZ(), Boolean.TRUE);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.InterfaceC1233950i6g LIZIZ(java.lang.String r3) {
        /*
            java.lang.String r0 = "scene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.util.Map<java.lang.String, X.0i6g<?>> r2 = X.C11JD.LIZ
            boolean r0 = r2.containsKey(r3)
            if (r0 == 0) goto L16
            java.util.LinkedHashMap r2 = (java.util.LinkedHashMap) r2
            java.lang.Object r0 = r2.get(r3)
            X.0i6g r0 = (X.InterfaceC1233950i6g) r0
            return r0
        L16:
            int r1 = r3.hashCode()
            r0 = 392479590(0x1764c366, float:7.39174E-25)
            if (r1 == r0) goto L45
            r0 = 777221154(0x2e537422, float:4.8078992E-11)
            if (r1 == r0) goto L3a
            r0 = 1146963972(0x445d4804, float:885.12524)
            if (r1 != r0) goto L53
            java.lang.String r0 = "top_tab_dark_mode_optimize"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L53
            X.11JB r0 = new X.11JB
            r0.<init>()
        L36:
            r2.put(r3, r0)
            return r0
        L3a:
            java.lang.String r0 = "cache_feed_drawable"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L53
            X.11JC r0 = X.C11JC.LIZIZ
            goto L36
        L45:
            java.lang.String r0 = "prelaod_tab_layout"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L53
            com.ss.android.ugc.aweme.homepage.smooth.preload.HomeTabPreloadStrategy r0 = new com.ss.android.ugc.aweme.homepage.smooth.preload.HomeTabPreloadStrategy
            r0.<init>()
            goto L36
        L53:
            r0 = 0
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C11JD.LIZIZ(java.lang.String):X.0i6g");
    }
}
