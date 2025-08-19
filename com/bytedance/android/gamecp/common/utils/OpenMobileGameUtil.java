package com.bytedance.android.gamecp.common.utils;

import X.C1753206n1;
import X.C19585911dG;
import X.C19596811f1;
import X.InterfaceC19530911Mq;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes35.dex */
public final class OpenMobileGameUtil {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class GameStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ GameStatus[] $VALUES;
        public static final GameStatus GAME_STATUS_CONSIDER_OPEN_FAIL;
        public static final GameStatus GAME_STATUS_INSTALLED;
        public static final GameStatus GAME_STATUS_INSTALLED_BUT_FAILED_TO_OPEN;
        public static final GameStatus GAME_STATUS_UNINSTALL;
        public final int value;

        public static EnumEntries<GameStatus> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static GameStatus[] values() {
            return (GameStatus[]) $VALUES.clone();
        }

        static {
            GameStatus gameStatus = new GameStatus("GAME_STATUS_INSTALLED", 0, 0);
            GAME_STATUS_INSTALLED = gameStatus;
            GameStatus gameStatus2 = new GameStatus("GAME_STATUS_INSTALLED_BUT_FAILED_TO_OPEN", 1, 1);
            GAME_STATUS_INSTALLED_BUT_FAILED_TO_OPEN = gameStatus2;
            GameStatus gameStatus3 = new GameStatus("GAME_STATUS_UNINSTALL", 2, 2);
            GAME_STATUS_UNINSTALL = gameStatus3;
            GameStatus gameStatus4 = new GameStatus("GAME_STATUS_CONSIDER_OPEN_FAIL", 3, 3);
            GAME_STATUS_CONSIDER_OPEN_FAIL = gameStatus4;
            GameStatus[] gameStatusArr = {gameStatus, gameStatus2, gameStatus3, gameStatus4};
            $VALUES = gameStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(gameStatusArr);
        }

        public static GameStatus valueOf(String str) {
            return (GameStatus) Enum.valueOf(GameStatus.class, str);
        }

        public GameStatus(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public static void LIZJ() {
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("jump_reason", "cg_play_jump");
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            Unit unit = null;
            HashMap map = (HashMap) GamecpTracker.LJIIJ(null, null);
            for (String str : map.keySet()) {
                String str2 = (String) map.get(str);
                if (str2 != null) {
                    linkedHashMap.put(str, str2);
                }
            }
            InterfaceC19530911Mq hostRouteOutCertDataService = HostProxy.getHostService().getHostRouteOutCertDataService();
            if (hostRouteOutCertDataService != null) {
                hostRouteOutCertDataService.LJIJ(linkedHashMap, null);
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.com.ut.ope55", "notifyRouteOutCertId", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.gamecp.common.utils.OpenMobileGameUtil.GameStatus LIZIZ(android.content.Context r13, java.lang.String r14, java.lang.String r15) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            if (r15 != 0) goto L9
            java.lang.String r15 = ""
        L9:
            android.net.Uri r1 = android.net.Uri.parse(r15)
            android.content.Intent r4 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.VIEW"
            r4.<init>(r0, r1)
            android.content.pm.PackageManager r9 = r13.getPackageManager()
            java.lang.String r0 = "getPackageManager(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r0)
            r1 = 101311(0x18bbf, float:1.41967E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r9)
            r3 = 0
            r2 = 1
            if (r0 != 0) goto L7d
            r0 = 2
            java.lang.Object[] r10 = new java.lang.Object[r0]
            r10[r3] = r4
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r10[r2] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r9, r10)
            if (r0 != 0) goto L7d
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/content/Intent;I)Ljava/util/List;"
            r12.<init>(r3, r0)
            r0 = -319642632(0xffffffffecf2a3f8, float:-2.346675E27)
            r12.setHashTokenValue(r0)
            r12.psm = r3
            r6 = 101311(0x18bbf, float:1.41967E-40)
            java.lang.String r7 = "android/content/pm/PackageManager"
            java.lang.String r8 = "queryIntentActivities"
            java.lang.String r11 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r1 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L7d
            java.lang.Object r0 = r1.getReturnValue()
            java.util.List r0 = (java.util.List) r0
        L66:
            java.lang.String r1 = "queryIntentActivities(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            int r0 = r0.size()
            if (r0 <= 0) goto L7b
            r6 = 1
        L72:
            if (r14 == 0) goto L98
            boolean r0 = kotlin.text.StringsKt.isBlank(r14)
            if (r0 != 0) goto L98
            goto L82
        L7b:
            r6 = 0
            goto L72
        L7d:
            java.util.List r0 = r9.queryIntentActivities(r4, r3)
            goto L66
        L82:
            android.content.pm.PackageManager r0 = r13.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L8b
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(r0, r14, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L8b
            r3 = 1
            goto L97
        L8b:
            r5 = move-exception
            java.lang.String r4 = "android/content/pm/PackageManager$NameNotFoundException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.g.com.ut.ope55"
            java.lang.String r0 = "hains3"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r1, r0, r4, r2)
        L97:
            r2 = r3
        L98:
            com.bytedance.android.gamecp.common.utils.OpenMobileGameUtil$GameStatus r0 = com.bytedance.android.gamecp.common.utils.OpenMobileGameUtil.GameStatus.GAME_STATUS_UNINSTALL
            if (r6 == 0) goto La1
            if (r2 == 0) goto La0
            com.bytedance.android.gamecp.common.utils.OpenMobileGameUtil$GameStatus r0 = com.bytedance.android.gamecp.common.utils.OpenMobileGameUtil.GameStatus.GAME_STATUS_INSTALLED
        La0:
            return r0
        La1:
            if (r2 == 0) goto La0
            com.bytedance.android.gamecp.common.utils.OpenMobileGameUtil$GameStatus r0 = com.bytedance.android.gamecp.common.utils.OpenMobileGameUtil.GameStatus.GAME_STATUS_INSTALLED_BUT_FAILED_TO_OPEN
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.common.utils.OpenMobileGameUtil.LIZIZ(android.content.Context, java.lang.String, java.lang.String):com.bytedance.android.gamecp.common.utils.OpenMobileGameUtil$GameStatus");
    }

    public static void LIZLLL(final String schema, final String packageName, final GameStatus handleResult, final int i, final Function0 function0, final Function1 openFail) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(handleResult, "handleResult");
        Intrinsics.checkNotNullParameter(openFail, "openFail");
        if (i <= 0) {
            Activity activityLIZLLL = C19596811f1.LIZLLL();
            if (!(activityLIZLLL instanceof Context)) {
                activityLIZLLL = null;
            }
            LIZ(activityLIZLLL, schema, packageName, handleResult, openFail, function0);
            return;
        }
        UtilityKotlinExtentionsKt.LJI(100L, false, false, new Function0<Unit>() { // from class: com.bytedance.android.gamecp.common.utils.OpenMobileGameUtil$tryOpenGame$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                Activity activityLIZIZ = C19596811f1.LIZIZ();
                if (activityLIZIZ != null && !activityLIZIZ.isDestroyed() && !activityLIZIZ.isFinishing()) {
                    OpenMobileGameUtil.LIZ(activityLIZIZ, schema, packageName, handleResult, openFail, function0);
                } else {
                    OpenMobileGameUtil.LIZLLL(schema, packageName, handleResult, i - 1, function0, openFail);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZ(Context context, String str, String str2, GameStatus gameStatus, Function1 function1, Function0 function0) {
        if (context == null) {
            return;
        }
        int i = C19585911dG.LIZ[gameStatus.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3 && i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            function1.invoke(context);
            return;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.addFlags(268435456);
        try {
            if (!StringsKt__StringsKt.isBlank(str2)) {
                intent.setPackage(str2);
            }
            LIZJ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LJJII("dygame_result_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("router", C1753206n1.LIZ(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("previous_page", "initiate_team_page")))), TuplesKt.to("product_type", "pull_game_success")));
            if (function0 != null) {
                function0.invoke();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.ut.ope55", "act1opga", "java/lang/Exception", ProfileManager.VERSION);
            function1.invoke(context);
        }
    }
}
