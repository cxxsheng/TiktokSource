package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cmg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C327990Cmg {
    public static final C327990Cmg LIZ = new C327990Cmg();

    /* JADX WARN: Removed duplicated region for block: B:49:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(android.net.Uri r14, X.C327960Cmd r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C327990Cmg.LIZ(android.net.Uri, X.0Cmd):java.lang.String");
    }

    public static void LIZLLL(Context context, C327960Cmd c327960Cmd, C327540Clx c327540Clx, String btmId, View view) {
        String str;
        String strRelease;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(btmId, "btmId");
        if (c327540Clx != null && (str = c327540Clx.LJIIIIZZ) != null && str.length() > 0) {
            try {
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                strRelease = LIZ(uri, c327960Cmd);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.ut.SearchJumpHelper", "openSearchPageInSaas", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("&append_search_error=1");
                strRelease = StringBuilderCache.release(sb);
            }
            ECRouterService.INSTANCE.openSchema(context, C0D0O.LIZJ(strRelease, view, btmId, new Pair[0]));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(android.content.Context r12, X.C327960Cmd r13, X.C327540Clx r14, java.lang.String r15, java.lang.String r16, boolean r17, java.lang.String r18, android.view.View r19) {
        /*
            Method dump skipped, instructions count: 485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C327990Cmg.LIZIZ(android.content.Context, X.0Cmd, X.0Clx, java.lang.String, java.lang.String, boolean, java.lang.String, android.view.View):void");
    }
}
