package X;

import android.content.Context;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.123u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197367123u {
    public static final /* synthetic */ int LIZ = 0;

    public static Boolean LIZIZ(Context context, String gameId, String gameName) {
        boolean z;
        IXPlayApiForLive iXPlayApiForLiveLJJIII;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(gameName, "gameName");
        if (gameId.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z || gameName.length() == 0 || (iXPlayApiForLiveLJJIII = HostProxy.getHostService().getCloudGameService().LJJIII()) == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gcp_sisc_");
        sb.append(gameId);
        if (iXPlayApiForLiveLJJIII.isShortcutExist(context, StringBuilderCache.release(sb), gameName)) {
            C1EWE.LIZIZ(4, "DesktopUtil", "isExistGameIconEntrance, single icon shortcut exist");
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x012f A[PHI: r13
      0x012f: PHI (r13v1 java.lang.String) = (r13v0 java.lang.String), (r13v3 java.lang.String) binds: [B:11:0x005d, B:31:0x012d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.content.Context r17, android.graphics.Bitmap r18, X.AnonymousClass1258 r19, final kotlin.jvm.functions.Function0 r20, final kotlin.jvm.functions.Function0 r21) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C197367123u.LIZ(android.content.Context, android.graphics.Bitmap, X.1258, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0):void");
    }
}
