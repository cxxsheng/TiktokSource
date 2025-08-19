package X;

import com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nEZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1431040nEZ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(PluginContext pluginContext, int i, OpenApiErrorInfo openApiErrorInfo, Throwable th, int i2) {
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        LIZ(pluginContext, ProfileManager.VERSION, i, openApiErrorInfo, th, i2);
    }

    public static void LIZLLL(PluginContext pluginContext, int i, OpenApiErrorInfo openApiErrorInfo, Throwable th, int i2) {
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        LIZ(pluginContext, "3", i, openApiErrorInfo, th, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext r10, java.lang.String r11, int r12, com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo r13, java.lang.Throwable r14, int r15) {
        /*
            r9 = 0
            if (r13 == 0) goto Ldc
            int r8 = r13.getErrorCode()
        L7:
            java.lang.String r4 = ""
            if (r14 == 0) goto Ld1
            boolean r0 = r14 instanceof com.bytedance.android.live.core.network.CustomApiServerException
            if (r0 == 0) goto Lc1
            java.lang.String r5 = "custom api error"
        L11:
            X.0o6g r0 = r10.getPluginInfo()
            long r0 = r0.LIZ
            java.lang.Long r7 = java.lang.Long.valueOf(r0)
            X.0o6g r1 = r10.getPluginInfo()
            boolean r0 = r10.isAnchor()
            java.lang.String r6 = r1.LIZIZ(r0)
            java.lang.Class<com.bytedance.android.live.broadcastgame.opengame.runtime.BootInfoService> r0 = com.bytedance.android.live.broadcastgame.opengame.runtime.BootInfoService.class
            X.0oA4 r0 = r10.getService(r0)
            com.bytedance.android.live.broadcastgame.opengame.runtime.BootInfoService r0 = (com.bytedance.android.live.broadcastgame.opengame.runtime.BootInfoService) r0
            java.lang.String r1 = r0.LJ()
            com.bytedance.android.livesdk.log.ILiveLogger r3 = X.C2359291HGy.LIZLLL()
            r0 = 9
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            if (r7 == 0) goto L44
            java.lang.String r0 = r7.toString()
            if (r0 == 0) goto L44
            r4 = r0
        L44:
            java.lang.String r0 = "game_id"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r4)
            r2[r9] = r0
            java.lang.String r0 = "game_name"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r6)
            r4 = 1
            r2[r4] = r0
            java.lang.String r0 = "game_category"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 2
            r2[r0] = r1
            java.lang.Class<com.bytedance.android.live.user.IUserService> r0 = com.bytedance.android.live.user.IUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.user.IUserService r0 = (com.bytedance.android.live.user.IUserService) r0
            X.0oe3 r0 = r0.user()
            java.lang.String r1 = r0.getCurrentUserIdStr()
            java.lang.String r0 = "user_id"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 3
            r2[r0] = r1
            java.lang.String r0 = "pay_version"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r11)
            r0 = 4
            r2[r0] = r1
            java.lang.String r1 = "phase"
            java.lang.String r0 = java.lang.String.valueOf(r12)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 5
            r2[r0] = r1
            java.lang.String r1 = "error_code"
            java.lang.String r0 = java.lang.String.valueOf(r8)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 6
            r2[r0] = r1
            java.lang.String r0 = "error_msg"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r5)
            r0 = 7
            r2[r0] = r1
            java.lang.String r1 = "server_error_code"
            java.lang.String r0 = java.lang.String.valueOf(r15)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 8
            r2[r0] = r1
            java.util.Map r2 = kotlin.collections.MapsKt.mapOf(r2)
            java.lang.Object[] r1 = new java.lang.Object[r4]
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.Room> r0 = com.bytedance.android.livesdkapi.depend.model.live.Room.class
            r1[r9] = r0
            java.lang.String r0 = "livesdk_game_pay_diamonds"
            r3.sendLog(r0, r2, r1)
            return
        Lc1:
            boolean r0 = r14 instanceof java.net.SocketTimeoutException
            if (r0 != 0) goto Lcd
            boolean r0 = r14 instanceof com.bytedance.android.live.base.model.exception.NetworkErrorException
            if (r0 != 0) goto Lcd
            boolean r0 = r14 instanceof java.io.IOException
            if (r0 == 0) goto Ld1
        Lcd:
            java.lang.String r5 = "network error"
            goto L11
        Ld1:
            if (r13 == 0) goto Ld9
            java.lang.String r5 = r13.getErrorMsg()
            if (r5 != 0) goto L11
        Ld9:
            r5 = r4
            goto L11
        Ldc:
            r8 = 0
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1431040nEZ.LIZ(com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext, java.lang.String, int, com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo, java.lang.Throwable, int):void");
    }
}
