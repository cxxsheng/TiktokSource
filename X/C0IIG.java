package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.OpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IIG, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IIG {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:55:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ() {
        /*
            Method dump skipped, instructions count: 624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0IIG.LIZ():boolean");
    }

    public static void LIZIZ(final String sceneName, final String moduleName, String str, SmartRoute smartRoute, final OpenResultCallback openResultCallback) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(smartRoute, "smartRoute");
        if (!SmartRouter.canOpen(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SmartRouter check can not open this schema");
            sb.append(": ");
            sb.append(str);
            C109X.LIZIZ("PadUtils", StringBuilderCache.release(sb));
            if (openResultCallback != null) {
                openResultCallback.onFail(str, "SmartRouter check can not open this schema");
            }
            C21561619Jr.LIZ(sceneName, moduleName, str, "schema_can_not_open", "SmartRouter check can not open this schema");
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("smartRouteJump, schema: ");
        sb2.append(str);
        C109X.LIZLLL("PadUtils", StringBuilderCache.release(sb2));
        smartRoute.withCallback(new OpenResultCallback(openResultCallback, sceneName, moduleName) { // from class: X.1CwF
            public final String LIZ;
            public final String LIZIZ;
            public final OpenResultCallback LIZJ;

            @Override // com.bytedance.router.OpenResultCallback
            public final void onSuccess() {
                OpenResultCallback openResultCallback2 = this.LIZJ;
                if (openResultCallback2 != null) {
                    openResultCallback2.onSuccess();
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("OpenResultCallback, onSuccess, moduleName: ");
                sb3.append(this.LIZIZ);
                C109X.LIZLLL("PadUtils", StringBuilderCache.release(sb3));
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onActionResult(Object obj) {
                OpenResultCallback openResultCallback2 = this.LIZJ;
                if (openResultCallback2 != null) {
                    openResultCallback2.onActionResult(obj);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("OpenResultCallback, onActionResult, moduleName: ");
                sb3.append(this.LIZIZ);
                sb3.append(", result: ");
                sb3.append(obj);
                C109X.LIZLLL("PadUtils", StringBuilderCache.release(sb3));
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onIntercept(String str2) {
                OpenResultCallback openResultCallback2 = this.LIZJ;
                if (openResultCallback2 != null) {
                    openResultCallback2.onIntercept(str2);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("OpenResultCallback, onIntercept, moduleName: ");
                sb3.append(this.LIZIZ);
                sb3.append(", url: ");
                sb3.append(str2);
                C109X.LIZLLL("PadUtils", StringBuilderCache.release(sb3));
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onMatched(String str2) {
                OpenResultCallback openResultCallback2 = this.LIZJ;
                if (openResultCallback2 != null) {
                    openResultCallback2.onMatched(str2);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("OpenResultCallback, onMatched, moduleName: ");
                sb3.append(this.LIZIZ);
                sb3.append(", url: ");
                sb3.append(str2);
                C109X.LIZLLL("PadUtils", StringBuilderCache.release(sb3));
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onMissed(String str2) {
                OpenResultCallback openResultCallback2 = this.LIZJ;
                if (openResultCallback2 != null) {
                    openResultCallback2.onMissed(str2);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("OpenResultCallback, onMissed, moduleName: ");
                sb3.append(this.LIZIZ);
                sb3.append(", url: ");
                sb3.append(str2);
                C109X.LJ("PadUtils", StringBuilderCache.release(sb3));
            }

            @Override // com.bytedance.router.OpenResultCallback
            public final void onFail(String str2, String str3) {
                OpenResultCallback openResultCallback2 = this.LIZJ;
                if (openResultCallback2 != null) {
                    openResultCallback2.onFail(str2, str3);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("OpenResultCallback, onFail, moduleName: ");
                sb3.append(this.LIZIZ);
                sb3.append(", url: ");
                sb3.append(str2);
                sb3.append(", error: ");
                sb3.append(str3);
                C109X.LIZIZ("PadUtils", StringBuilderCache.release(sb3));
                String str4 = this.LIZ;
                String str5 = this.LIZIZ;
                if (str2 == null) {
                    str2 = "";
                }
                C21561619Jr.LIZ(str4, str5, str2, "route_fail", str3);
            }

            {
                Intrinsics.checkNotNullParameter(sceneName, "sceneName");
                Intrinsics.checkNotNullParameter(moduleName, "moduleName");
                this.LIZ = sceneName;
                this.LIZIZ = moduleName;
                this.LIZJ = openResultCallback;
            }
        });
        smartRoute.open();
    }
}
