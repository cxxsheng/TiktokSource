package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.livesdk.gift.effect.model.EffectMessage;
import com.bytedance.android.livesdk.gift.model.GiftMsgBoard;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.gift.model.IProp;
import com.bytedance.android.livesdk.gift.model.PluginInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.PropListService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.SendGiftRelationService;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.MapKt;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: X.0soi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1645650soi {
    public static String LIZ = "icon";
    public static final int[] LIZIZ = {0, 1, 5, 2, 6, 3, 7, 4, 8};

    public static String LJFF(long j, long j2, long j3) {
        return j != 1 ? (j3 <= 1 || j2 <= 1) ? j2 > 1 ? "bunching_gift" : j3 > 1 ? "running_gift" : "single_gift" : "bunchrunning_gift" : "single_gift";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x07e6  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x083d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:413:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJIZ(X.C1645340soD r44, java.lang.String r45, com.bytedance.android.livesdkapi.depend.model.live.IRoom r46, long r47, long r49, com.bytedance.android.livesdk.gift.model.ISendGiftResult r51, java.lang.String r52, java.util.Map r53, com.bytedance.ies.sdk.widgets.DataCenter r54, int r55, boolean r56, int r57, long r58, boolean r60, com.bytedance.android.livesdk.gift.model.SeriesGift r61, com.bytedance.android.livesdk.gift.platform.core.model.SeriesSendType r62, java.lang.String r63, java.lang.String r64, boolean r65, java.lang.String r66, java.lang.String r67, X.C1645720sop r68, java.util.Map r69, int r70) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1645650soi.LJJIZ(X.0soD, java.lang.String, com.bytedance.android.livesdkapi.depend.model.live.IRoom, long, long, com.bytedance.android.livesdk.gift.model.ISendGiftResult, java.lang.String, java.util.Map, com.bytedance.ies.sdk.widgets.DataCenter, int, boolean, int, long, boolean, com.bytedance.android.livesdk.gift.model.SeriesGift, com.bytedance.android.livesdk.gift.platform.core.model.SeriesSendType, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, X.0sop, java.util.Map, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0636  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0747  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0773  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0798  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x07a7  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x07c3  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x07fd  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0812  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x081f  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0854  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0880  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0883  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0887  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0899  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x08a0  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x08a3  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x08f6  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x08ff  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0935 A[LOOP:3: B:394:0x092f->B:396:0x0935, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0943  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x095c  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x0966  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0979  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0992  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x09c1  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x09ca  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x09ce  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x09db  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x09df  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x09e8  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x09ec  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x09f5  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x09f9  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x0a02  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0a06  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0a0f  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x0a13  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x0a20  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x0a2f  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0a33  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x0a3b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LJJJJZI(X.C1645340soD r39, java.lang.String r40, com.bytedance.android.livesdkapi.depend.model.live.IRoom r41, java.lang.String r42, com.bytedance.ies.sdk.widgets.DataCenter r43, long r44, long r46, long r48, int r50, boolean r51, int r52, long r53, int r55, com.bytedance.android.livesdk.gift.model.SeriesGift r56, com.bytedance.android.livesdk.gift.platform.core.model.SeriesSendType r57, java.lang.String r58, java.lang.String r59, java.lang.String r60, java.lang.String r61, X.C1645720sop r62) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1645650soi.LJJJJZI(X.0soD, java.lang.String, com.bytedance.android.livesdkapi.depend.model.live.IRoom, java.lang.String, com.bytedance.ies.sdk.widgets.DataCenter, long, long, long, int, boolean, int, long, int, com.bytedance.android.livesdk.gift.model.SeriesGift, com.bytedance.android.livesdk.gift.platform.core.model.SeriesSendType, java.lang.String, java.lang.String, java.lang.String, java.lang.String, X.0sop):java.util.Map");
    }

    @JvmStatic
    public static final String LJ() {
        String connectionType = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getConnectionType();
        if (connectionType == null) {
            return "";
        }
        return connectionType;
    }

    public static InterfaceC1642330sjM LJI() {
        InterfaceC15980067j.LJJLIL.getClass();
        return (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
    }

    public static boolean LJIIIZ() {
        C21201417rF.LIZ.getClass();
        if (((Boolean) C21201417rF.LJIILL.getValue()).booleanValue()) {
            return false;
        }
        InterfaceC1645750sos interfaceC1645750sos = (InterfaceC1645750sos) C658270Pl8.LIZ(InterfaceC1645750sos.class);
        if (!interfaceC1645750sos.isEnable() || !interfaceC1645750sos.Hb() || interfaceC1645750sos.ca() != 2) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void LJJJJL() {
        InterfaceC1605870rmY interfaceC1605870rmYLIZ;
        InterfaceC1640640sgd interfaceC1640640sgd;
        if (GiftUtilsKt.LJIILLIIL() && (interfaceC1605870rmYLIZ = C1640490sgO.LIZ()) != null && (interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LIZLLL(interfaceC1605870rmYLIZ, InterfaceC1640640sgd.class)) != null) {
            interfaceC1640640sgd.z7().sendLog("dou_coin_click", new LinkedHashMap());
        }
    }

    @JvmStatic
    public static final void LJJJJLI() {
        InterfaceC1605870rmY interfaceC1605870rmYLIZ;
        InterfaceC1640640sgd interfaceC1640640sgd;
        if (GiftUtilsKt.LJIILLIIL() && (interfaceC1605870rmYLIZ = C1640490sgO.LIZ()) != null && (interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LIZLLL(interfaceC1605870rmYLIZ, InterfaceC1640640sgd.class)) != null) {
            interfaceC1640640sgd.z7().sendLog("send_gift_icon_show", new LinkedHashMap());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0065 A[PHI: r6
      0x0065: PHI (r6v1 X.0snH) = (r6v0 X.0snH), (r6v0 X.0snH), (r6v4 X.0snH), (r6v4 X.0snH) binds: [B:3:0x0005, B:5:0x000b, B:7:0x0015, B:21:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static double LJJJLL() {
        /*
            com.bytedance.android.livesdk.gift.platform.core.GiftContext r0 = X.C1644670sn8.LIZIZ()
            r6 = 0
            if (r0 == 0) goto L65
            X.04Zt r0 = r0.vl1()
            if (r0 == 0) goto L65
            java.lang.Object r6 = r0.getValue()
            X.0snH r6 = (X.C1644760snH) r6
            r4 = 0
            if (r6 == 0) goto L65
            long r0 = r6.LIZIZ
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            long r1 = r3.longValue()
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 == 0) goto L52
            long r2 = r3.longValue()
        L29:
            long r7 = java.lang.System.currentTimeMillis()
            if (r6 == 0) goto L48
            r9 = 0
            r15 = 29
            r11 = r9
            r13 = r9
            X.0snH r1 = X.C1644760snH.LIZ(r6, r7, r9, r11, r13, r15)
            com.bytedance.android.livesdk.gift.platform.core.GiftContext r0 = X.C1644670sn8.LIZIZ()
            if (r0 == 0) goto L48
            X.04Zt r0 = r0.vl1()
            if (r0 == 0) goto L48
            r0.setValue(r1)
        L48:
            long r7 = r7 - r2
            double r2 = (double) r7
            r0 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r2 = r2 * r0
            r0 = 1000(0x3e8, float:1.401E-42)
            double r0 = (double) r0
            double r2 = r2 / r0
            return r2
        L52:
            long r0 = r6.LIZ
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            long r1 = r3.longValue()
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 == 0) goto L65
            long r2 = r3.longValue()
            goto L29
        L65:
            long r2 = java.lang.System.currentTimeMillis()
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1645650soi.LJJJLL():double");
    }

    @JvmStatic
    public static final void LJIIJ() {
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("position", "live"), TuplesKt.to("position_page", "live_gift"), TuplesKt.to("resource_scene", "logo"));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapMutableMapOf);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("noLivePrefixactivity_ad_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @JvmStatic
    public static final void LJIIJJI() {
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("position", "live"), TuplesKt.to("position_page", "live_gift"), TuplesKt.to("resource_scene", "logo"));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapMutableMapOf);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("noLivePrefixactivity_ad_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void LJIL() {
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("cache_miss_count", String.valueOf(1)), TuplesKt.to("source", "click_icon"), TuplesKt.to("type", "cache"));
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null) {
            mapMutableMapOf.put("panel_open_times", String.valueOf(giftContextLIZIZ.L1));
            mapMutableMapOf.put("stay_room_duration", String.valueOf((System.currentTimeMillis() - giftContextLIZIZ.T1) / 1000));
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapMutableMapOf);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_icon_load_monitor", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static int LIZLLL(Integer num) {
        int iIntValue;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl1;
        Integer value;
        if (num == null) {
            GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ != null && (interfaceC1162704ZyDl1 = giftContextLIZIZ.dl1()) != null && (value = interfaceC1162704ZyDl1.getValue()) != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 0;
            }
            num = Integer.valueOf(iIntValue + 1);
        }
        int iIntValue2 = ((num.intValue() - 1) % 4) + 1;
        if (LJIIIZ()) {
            return 5 - iIntValue2;
        }
        return iIntValue2;
    }

    public static int LJII(Integer num) {
        int iIntValue;
        int iIntValue2;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl1;
        Integer value;
        if (num == null) {
            GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ != null && (interfaceC1162704ZyDl1 = giftContextLIZIZ.dl1()) != null && (value = interfaceC1162704ZyDl1.getValue()) != null) {
                iIntValue2 = value.intValue();
            } else {
                iIntValue2 = 0;
            }
            num = Integer.valueOf(iIntValue2 + 1);
        }
        if (C1645680sol.LIZIZ()) {
            iIntValue = (num.intValue() - 1) / 4;
        } else {
            iIntValue = ((num.intValue() - 1) % 8) / 4;
        }
        return iIntValue + 1;
    }

    public static void LJIIIIZZ(Map map) {
        String strLIZIZ;
        C17N9 c17n9LJLJJLL = ((InterfaceC20878216gD) C1486800ogV.LIZ(InterfaceC20878216gD.class)).LJLJJLL(LogCommon.PAGE_SOURCE_LOG);
        if (c17n9LJLJJLL == null) {
            return;
        }
        map.put("action_type", C1646240spf.LIZIZ("action_type", c17n9LJLJJLL));
        map.put("enter_method", C1646240spf.LIZIZ("enter_method", c17n9LJLJJLL));
        if (!TextUtils.isEmpty(C1646240spf.LIZIZ("enter_from_ad_type", c17n9LJLJJLL))) {
            strLIZIZ = C1646240spf.LIZIZ("enter_from_ad_type", c17n9LJLJJLL);
        } else {
            strLIZIZ = C1646240spf.LIZIZ("enter_from_merge", c17n9LJLJJLL);
        }
        map.put("enter_from_merge", strLIZIZ);
    }

    @JvmStatic
    public static final void LJJJIL(Map<String, String> param) {
        Intrinsics.checkNotNullParameter(param, "param");
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(param);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.LIVE_SHARE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_face_gift_send_intercept", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @JvmStatic
    public static final void LJJJJ(Map<String, String> param) {
        Intrinsics.checkNotNullParameter(param, "param");
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(param);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.LIVE_SHARE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_face_gift_render_result", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static String LJJJJLL(HashMap giftInfo) {
        Intrinsics.checkNotNullParameter(giftInfo, "giftInfo");
        Iterator it = giftInfo.entrySet().iterator();
        if (!it.hasNext()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        while (true) {
            Map.Entry entry = (Map.Entry) it.next();
            long jLongValue = ((Number) entry.getKey()).longValue();
            long jLongValue2 = ((Number) entry.getValue()).longValue();
            sb.append('\"');
            sb.append(jLongValue);
            sb.append("\":");
            sb.append(jLongValue2);
            if (!it.hasNext()) {
                sb.append('}');
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }
            sb.append(", ");
        }
    }

    public static void LJIILIIL(String roomLiveScene, Map eventTrack) {
        Intrinsics.checkNotNullParameter(roomLiveScene, "roomLiveScene");
        Intrinsics.checkNotNullParameter(eventTrack, "eventTrack");
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        c1148680ft9.LIZ("room_live_scene", roomLiveScene);
        String str = (String) eventTrack.get("slice_id");
        if (str == null) {
            str = "";
        }
        c1148680ft9.LIZ("strategy_slice_id", str);
        C20936016pX c20936016pX = new C20936016pX();
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_room_live_scene_change", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @JvmStatic
    public static final void LJJIJL(Map<String, String> metrics, EffectMessage effectMessage) {
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(metrics);
        LIZ(linkedHashMap, effectMessage);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_rd_lynx_effect_play_metrics", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @JvmStatic
    public static final void LJJJLIIL(String eventName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(map, "map");
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL(eventName, c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void LIZ(Map map, EffectMessage effectMessage) {
        String idString;
        String str;
        List<String> list;
        map.put("consume_level", String.valueOf(C1649330sue.LJIL()));
        map.put("audience_cnt", String.valueOf(((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getCurrentAudienceCount()));
        if (effectMessage != null) {
            map.put("gift_id", String.valueOf(effectMessage.l));
            map.put("effect_id", String.valueOf(effectMessage.b));
            map.put("gift_type", String.valueOf(effectMessage.u));
            map.put("gift_effect_type", String.valueOf(effectMessage.f));
            String idString2 = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getIdString();
            IBaseUser iBaseUser = effectMessage.i;
            String idString3 = null;
            if (iBaseUser != null) {
                idString = iBaseUser.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(idString2, idString)) {
                str = "0";
            } else {
                IBaseUser iBaseUser2 = effectMessage.h;
                if (iBaseUser2 != null) {
                    idString3 = iBaseUser2.getIdString();
                }
                if (Intrinsics.areEqual(idString3, idString2) || ((list = effectMessage.A) != null && list.contains(idString2))) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "2";
                }
            }
            map.put("gift_role", str);
        }
        InterfaceC1640900sh3 interfaceC1640900sh3 = (InterfaceC1640900sh3) C658270Pl8.LIZ(InterfaceC1640900sh3.class);
        map.put("cpu_rate", String.valueOf(interfaceC1640900sh3.getCpuRate()));
        map.put("gpu_used", String.valueOf(interfaceC1640900sh3.getGpuUsed()));
        map.put("temperature", String.valueOf(interfaceC1640900sh3.getTemperature()));
        map.put("ui_fps", String.valueOf(interfaceC1640900sh3.getFps()));
        map.put("ui_stall_rate", String.valueOf(interfaceC1640900sh3.or0()));
        map.put("battery_current", String.valueOf(interfaceC1640900sh3.db1()));
    }

    @JvmStatic
    public static final void LJIILJJIL(float f, boolean z) {
        Pair[] pairArr = {TuplesKt.to("device_score", String.valueOf(f))};
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MapsKt__MapsKt.putAll(linkedHashMap, pairArr);
        if (z) {
            linkedHashMap.put("isAnchor", ProfileManager.VERSION);
        } else {
            linkedHashMap.put("isAnchor", "0");
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_big_effect_skip_rd", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @JvmStatic
    public static final void LJIILLIIL(long j, boolean z) {
        String str;
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("gift_id", String.valueOf(j));
        if (z) {
            str = "open";
        } else {
            str = "close";
        }
        linkedHashMap.put("click_type", str);
        if (C1641370sho.LJ()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        linkedHashMap.put("is_anchor", str2);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_voice_setting_switch_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @JvmStatic
    public static final void LJIIZILJ(long j, boolean z) {
        String str;
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("gift_id", String.valueOf(j));
        if (z) {
            str = "open";
        } else {
            str = "close";
        }
        linkedHashMap.put("switch_status", str);
        if (C1641370sho.LJ()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        linkedHashMap.put("is_anchor", str2);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_voice_setting_switch_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @JvmStatic
    public static final Map<String, String> LJJIJIIJI(IBaseUser iBaseUser, NormalGiftMessage normalGiftMessage) {
        IGiftMessage iGiftMessageLJIILLIIL;
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (normalGiftMessage != null) {
            iGiftMessageLJIILLIIL = normalGiftMessage.LJIILLIIL();
        } else {
            iGiftMessageLJIILLIIL = null;
        }
        if (iBaseUser != null) {
            linkedHashMap.put("anchor_id", iBaseUser.getIdString());
        }
        String str2 = ProfileManager.VERSION;
        if (iGiftMessageLJIILLIIL != null) {
            GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ != null) {
                giftContextLIZIZ.zl1().getValue().getClass();
                linkedHashMap.put("gift_id", String.valueOf(C1638800sdf.LIZIZ(iGiftMessageLJIILLIIL).getId()));
            }
            long totalMoney = normalGiftMessage.getTotalMoney();
            linkedHashMap.put("gift_cnt", String.valueOf(normalGiftMessage.getTotalCount()));
            linkedHashMap.put("gift_price", String.valueOf(totalMoney));
            if (iGiftMessageLJIILLIIL.isLocal()) {
                str = ProfileManager.VERSION;
            } else {
                str = "2";
            }
            linkedHashMap.put("own_send", str);
        }
        InterfaceC1642330sjM interfaceC1642330sjMLJI = LJI();
        if (interfaceC1642330sjMLJI != null) {
            String requestId = interfaceC1642330sjMLJI.k6().getRequestId();
            if (requestId == null) {
                requestId = "";
            }
            linkedHashMap.put("request_id", requestId);
        }
        InterfaceC1642330sjM interfaceC1642330sjMLJI2 = LJI();
        if (interfaceC1642330sjMLJI2 == null || !interfaceC1642330sjMLJI2.isAnchor()) {
            str2 = "0";
        }
        linkedHashMap.put("is_anchor", str2);
        return linkedHashMap;
    }

    @JvmStatic
    public static final void LJJIJIL(long j, boolean z) {
        IRoom room;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC1642330sjM interfaceC1642330sjMLJI = LJI();
        if (interfaceC1642330sjMLJI != null && (room = interfaceC1642330sjMLJI.k6()) != null) {
            linkedHashMap.put("anchor_id", room.getAnchorId());
            linkedHashMap.put("room_id", String.valueOf(room.getId()));
        }
        LJJJJZ(z, j, linkedHashMap);
        linkedHashMap.put("user_id", ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId());
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.LIVE_SHARE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.RECOMMEND_SOURCE_LOG);
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_combo_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @JvmStatic
    public static final void LJJJJJL(int i, long j) {
        String value;
        int i2;
        InterfaceC1162204Zt<String> interfaceC1162204ZtMl1;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("gift_id", String.valueOf(j));
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ == null || (interfaceC1162204ZtMl1 = giftContextLIZIZ.ml1()) == null || (value = interfaceC1162204ZtMl1.getValue()) == null) {
            value = "";
        }
        linkedHashMap.put("gift_dialog_request_id", value);
        linkedHashMap.put("tab_location", String.valueOf(C1648290ssy.LJII() + 1));
        int i3 = i + 1;
        int i4 = i3 % 8;
        if (i4 == 0) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        linkedHashMap.put("page_location", String.valueOf((i3 / 8) + i2));
        int[] iArr = LIZIZ;
        if (i2 == 0) {
            i4 = 8;
        }
        linkedHashMap.put("gift_location", String.valueOf(iArr[i4]));
        linkedHashMap.put("gift_row_location", String.valueOf((i / 4) + 1));
        linkedHashMap.put("gift_column_location", String.valueOf((i % 4) + 1));
        linkedHashMap.put("tab_name", ((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).A1(C1648290ssy.LJFF()));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_giftgroup_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @JvmStatic
    public static final void LJJ(String desc, String str, String str2) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(desc)) {
            map.put("desc", desc);
        }
        if (!TextUtils.isEmpty(str)) {
            map.put("gift_id", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            map.put("msg_id", str2);
        }
        String string = map.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C21223317um.LIZLLL("ttlive_gift", string);
    }

    public static void LJJII(int i, long j, String clickType) {
        String str;
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        c1148680ft9.LIZ("gift_id", String.valueOf(j));
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    str = "";
                } else {
                    str = "dual_mode";
                }
            } else {
                str = "vibration";
            }
        } else {
            str = "sound";
        }
        c1148680ft9.LIZ("mode_type", str);
        c1148680ft9.LIZ("click_type", clickType);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.LIVE_SHARE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_mode_button_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void LJJJJZ(boolean z, long j, Map map) {
        String string;
        IProp iPropLIZJ;
        IGift gift;
        if (z) {
            map.put("is_prop", "2");
            map.put("gift_id", String.valueOf(j));
            return;
        }
        map.put("is_prop", ProfileManager.VERSION);
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        Object objLJFF = null;
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, PropListService.class);
        }
        PropListService propListService = (PropListService) objLJFF;
        if (propListService == null || (iPropLIZJ = propListService.LIZJ(Long.valueOf(j))) == null || (gift = iPropLIZJ.getGift()) == null || (string = Long.valueOf(gift.getId()).toString()) == null) {
            string = "0";
        }
        map.put("gift_id", string);
        map.put("prop_id", String.valueOf(j));
    }

    @JvmStatic
    public static final void LJJJ(int i, int i2, long j) {
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("intercept_code", String.valueOf(i));
        pairArr[1] = TuplesKt.to("gift_id", String.valueOf(j));
        pairArr[2] = TuplesKt.to("remote_code", String.valueOf(i2));
        String currentUserId = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId();
        if (currentUserId == null) {
            currentUserId = "UNKNOWN";
        }
        pairArr[3] = TuplesKt.to("rev_user_id", currentUserId);
        Map<String, String> mapKmpMapOf = MapKt.kmpMapOf(pairArr);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapKmpMapOf);
        C20936016pX c20936016pX = new C20936016pX();
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_send_intercept", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJIFFI(long r5, com.bytedance.ies.sdk.widgets.DataCenter r7, java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1645650soi.LJJIFFI(long, com.bytedance.ies.sdk.widgets.DataCenter, java.lang.String):void");
    }

    public static int LIZJ(int i, long j, boolean z, boolean z2) {
        Map<Integer, Long> forceInsertMap;
        if (z) {
            return 1;
        }
        if (z2) {
            return 3;
        }
        IGiftPage iGiftPageLLZL = ((InterfaceC1643320skx) C1486800ogV.LIZ(InterfaceC1643320skx.class)).LLZL(i);
        if (iGiftPageLLZL != null && (forceInsertMap = iGiftPageLLZL.getForceInsertMap()) != null && forceInsertMap.get(Integer.valueOf((int) j)) != null) {
            return 2;
        }
        return 0;
    }

    @JvmStatic
    public static final void LJIJ(long j, int i, String giftIds, Throwable th) {
        String str;
        Intrinsics.checkNotNullParameter(giftIds, "giftIds");
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("gift_ids", giftIds);
        if (th == null) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        pairArr[1] = TuplesKt.to("error_code", str);
        pairArr[2] = TuplesKt.to("room_id", String.valueOf(j));
        pairArr[3] = TuplesKt.to("fetch_from", String.valueOf(i));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MapsKt__MapsKt.putAll(linkedHashMap, pairArr);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_fetch_gift_detail", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void LJJI(int i, int i2, int i3, String checkType) {
        Intrinsics.checkNotNullParameter(checkType, "checkType");
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("page_size", String.valueOf(i)), TuplesKt.to("gift_count", String.valueOf(i2)), TuplesKt.to("request_source", String.valueOf(i3)), TuplesKt.to("check_type", checkType));
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null) {
            mapMutableMapOf.put("panel_open_times", String.valueOf(giftContextLIZIZ.L1));
            mapMutableMapOf.put("stay_room_duration", String.valueOf((System.currentTimeMillis() - giftContextLIZIZ.T1) / 1000));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gift list empty: ");
        sb.append(mapMutableMapOf);
        C21223317um.LIZJ(4, "ttlive_gift_list", StringBuilderCache.release(sb), null);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapMutableMapOf);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_list_empty", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void LIZIZ(int i, int i2, C1645690som c1645690som, int i3, Map logMap) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (c1645690som == null) {
            if (LJII(Integer.valueOf(i2)) < 3) {
                logMap.put("first_screen", ProfileManager.VERSION);
                return;
            } else {
                logMap.put("first_screen", "0");
                return;
            }
        }
        int i4 = c1645690som.LIZIZ;
        int i5 = c1645690som.LIZ;
        if (i == i4) {
            if (i5 == i2) {
                logMap.put("default", ProfileManager.VERSION);
            } else {
                logMap.put("default", "0");
            }
            int iLJII = LJII(Integer.valueOf(i5));
            int iLJII2 = LJII(Integer.valueOf(i2));
            int iLJII3 = LJII(Integer.valueOf(i3));
            if (iLJII2 == iLJII) {
                logMap.put("first_screen", ProfileManager.VERSION);
                return;
            }
            if (iLJII2 - iLJII == 1) {
                logMap.put("first_screen", ProfileManager.VERSION);
                return;
            } else if (iLJII3 > 0 && iLJII == iLJII3 && iLJII - iLJII2 == 1) {
                logMap.put("first_screen", ProfileManager.VERSION);
                return;
            } else {
                logMap.put("first_screen", "0");
                return;
            }
        }
        logMap.put("default", "0");
        logMap.put("first_screen", "0");
    }

    @JvmStatic
    public static final void LJIJJLI(String str, String str2, String str3, String str4, String str5) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!TextUtils.isEmpty(str)) {
            linkedHashMap.put("desc", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            linkedHashMap.put("gift_id", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            linkedHashMap.put("msg_id", str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            linkedHashMap.put("asset_id", str4);
        }
        if (!TextUtils.isEmpty(str5)) {
            linkedHashMap.put("log_id", str5);
        }
        C21223317um.LIZJ(4, "ttlive_gift", linkedHashMap.toString(), null);
    }

    @JvmStatic
    public static final void LJIIL(int i, Integer num, Long l, String str, String str2) {
        String string;
        String string2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (l == null || (string = l.toString()) == null) {
            string = "";
        }
        linkedHashMap.put("gift_id", string);
        linkedHashMap.put("gift_cnt", String.valueOf(i));
        if (num == null || (string2 = num.toString()) == null) {
            string2 = ProfileManager.VERSION;
        }
        linkedHashMap.put(Scene.SCENE_SERVICE, string2);
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("together_time", str);
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("show_time", str2);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("continue_send_gift_feedback_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @JvmStatic
    public static final void LJIILL(int i, Integer num, Long l, String showTime, String str) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(showTime, "showTime");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (l == null || (string = l.toString()) == null) {
            string = "";
        }
        linkedHashMap.put("gift_id", string);
        linkedHashMap.put("gift_cnt", String.valueOf(i));
        linkedHashMap.put("show_time", showTime);
        if (num == null || (string2 = num.toString()) == null) {
            string2 = ProfileManager.VERSION;
        }
        linkedHashMap.put(Scene.SCENE_SERVICE, string2);
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("together_time", str);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("continue_send_gift_feedback_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static void LJJIII(int i, IntRange rowLocation, int i2, long j, int i3, String vsSeasonID) {
        String strValueOf;
        String str;
        Long lValueOf;
        String str2;
        String value;
        InterfaceC1162204Zt<String> interfaceC1162204ZtMl1;
        Intrinsics.checkNotNullParameter(rowLocation, "rowLocation");
        Intrinsics.checkNotNullParameter(vsSeasonID, "vsSeasonID");
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("tab_name", ((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).A1(i));
        pairArr[1] = TuplesKt.to("tab_location", String.valueOf(C1648290ssy.LJII() + 1));
        pairArr[2] = TuplesKt.to("start_row_location", String.valueOf(rowLocation.getFirst()));
        pairArr[3] = TuplesKt.to("end_row_location", String.valueOf(rowLocation.getLast()));
        pairArr[4] = TuplesKt.to("scroll_rows", String.valueOf((rowLocation.getLast() - rowLocation.getFirst()) + 1));
        pairArr[5] = TuplesKt.to("scroll_gift_num", String.valueOf(i2));
        if (0 <= j && j < 10001) {
            strValueOf = String.valueOf(j);
        } else {
            strValueOf = "0";
        }
        pairArr[6] = TuplesKt.to("scroll_duration", strValueOf);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MapsKt__MapsKt.putAll(linkedHashMap, pairArr);
        if (C1644670sn8.LIZIZ() != null) {
            GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ == null || (interfaceC1162204ZtMl1 = giftContextLIZIZ.ml1()) == null || (value = interfaceC1162204ZtMl1.getValue()) == null) {
                value = "";
            }
            linkedHashMap.put("gift_dialog_request_id", value);
        }
        linkedHashMap.put("is_vs", String.valueOf(i3));
        linkedHashMap.put("vs_season_id", vsSeasonID);
        if (C1648290ssy.LIZLLL() instanceof AbstractC1648400st9) {
            str = "gift_id";
        } else {
            str = "prop_id";
        }
        AbsPanel<?> absPanelLIZLLL = C1648290ssy.LIZLLL();
        if (absPanelLIZLLL != null) {
            lValueOf = Long.valueOf(absPanelLIZLLL.LIZJ());
        } else {
            lValueOf = null;
        }
        linkedHashMap.put(str, String.valueOf(lValueOf));
        if (i == 5) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "2";
        }
        linkedHashMap.put("is_prop", str2);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_panel_scroll", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @JvmStatic
    public static final void LJJJJJ(int i, int i2, String showType, DataCenter dataCenter, String toUserId, IRoom iRoom) {
        String anchorId;
        String str;
        String str2;
        Integer numValueOf;
        String str3;
        String value;
        InterfaceC1162204Zt<String> interfaceC1162204ZtMl1;
        InterfaceC1162204Zt<C1642540sjh> interfaceC1162204ZtGl1;
        C1642540sjh value2;
        InterfaceC1162204Zt<C1642540sjh> interfaceC1162204ZtGl12;
        C1642540sjh value3;
        Intrinsics.checkNotNullParameter(showType, "showType");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("gift_tab_from", String.valueOf(i));
        linkedHashMap.put("tab_name", ((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).A1(i));
        linkedHashMap.put("tab_show_type", showType);
        InterfaceC1644660sn7 interfaceC1644660sn7DO0 = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).dO0();
        int iIntValue = 0;
        if (dataCenter != null) {
            interfaceC1644660sn7DO0.LJI();
            Integer num = (Integer) dataCenter.get("data_link_state", (String) 0);
            if (num != null) {
                iIntValue = num.intValue();
            }
        }
        linkedHashMap.put("send_gift_scene", ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).changeMode2String(iIntValue));
        Integer numValueOf2 = null;
        if (iRoom != null) {
            anchorId = iRoom.getAnchorId();
        } else {
            anchorId = null;
        }
        if (!toUserId.equals(anchorId)) {
            str = "guest";
        } else {
            str = "anchor";
        }
        linkedHashMap.put("to_user_type", str);
        linkedHashMap.put("connection_type", LJ());
        linkedHashMap.put("anchor_cnt", ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getLinkAnchorCount());
        if (C1648290ssy.LJFF() == 5 && (!C1648290ssy.LIZJ().isEmpty())) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        linkedHashMap.put("is_prop_show", str2);
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1162204ZtGl12 = giftContextLIZIZ.Gl1()) != null && (value3 = interfaceC1162204ZtGl12.getValue()) != null) {
            numValueOf = Integer.valueOf(value3.LIZ);
        } else {
            numValueOf = null;
        }
        linkedHashMap.put("start_row_location", String.valueOf(numValueOf));
        GiftContext giftContextLIZIZ2 = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ2 != null && (interfaceC1162204ZtGl1 = giftContextLIZIZ2.Gl1()) != null && (value2 = interfaceC1162204ZtGl1.getValue()) != null) {
            numValueOf2 = Integer.valueOf(value2.LIZIZ);
        }
        linkedHashMap.put("end_row_location", String.valueOf(numValueOf2));
        if (i == i2) {
            str3 = "stay";
        } else {
            str3 = "change";
        }
        linkedHashMap.put("click_type", str3);
        if (C1644670sn8.LIZIZ() != null) {
            GiftContext giftContextLIZIZ3 = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ3 == null || (interfaceC1162204ZtMl1 = giftContextLIZIZ3.ml1()) == null || (value = interfaceC1162204ZtMl1.getValue()) == null) {
                value = "";
            }
            linkedHashMap.put("gift_dialog_request_id", value);
        }
        Map<String, String> mapLJIILIIL = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getRevLinkControlService().LJIILIIL();
        if (mapLJIILIIL == null) {
            mapLJIILIIL = new LinkedHashMap<>();
        }
        linkedHashMap.putAll(mapLJIILIIL);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_tab_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01c8 A[PHI: r3 r4
      0x01c8: PHI (r3v2 boolean) = (r3v1 boolean), (r3v7 boolean), (r3v7 boolean), (r3v7 boolean) binds: [B:88:0x01c4, B:53:0x0102, B:55:0x0108, B:57:0x010e] A[DONT_GENERATE, DONT_INLINE]
      0x01c8: PHI (r4v3 com.bytedance.android.livesdk.gift.model.GiftTrayInfo) = 
      (r4v2 com.bytedance.android.livesdk.gift.model.GiftTrayInfo)
      (r4v6 com.bytedance.android.livesdk.gift.model.GiftTrayInfo)
      (r4v6 com.bytedance.android.livesdk.gift.model.GiftTrayInfo)
      (r4v6 com.bytedance.android.livesdk.gift.model.GiftTrayInfo)
     binds: [B:88:0x01c4, B:53:0x0102, B:55:0x0108, B:57:0x010e] A[DONT_GENERATE, DONT_INLINE]] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJJIJ(com.bytedance.android.live.base.model.user.IBaseUser r16, com.bytedance.android.livesdk.message.model.IGiftMessage r17, java.lang.String r18, long r19, long r21, com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r23) {
        /*
            Method dump skipped, instructions count: 551
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1645650soi.LJJIJ(com.bytedance.android.live.base.model.user.IBaseUser, com.bytedance.android.livesdk.message.model.IGiftMessage, java.lang.String, long, long, com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x018f  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJJIJIIJIL(com.bytedance.android.livesdk.message.model.IGiftMessage r16, long r17, long r19, long r21, com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r23, boolean r24) {
        /*
            Method dump skipped, instructions count: 573
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1645650soi.LJJIJIIJIL(com.bytedance.android.livesdk.message.model.IGiftMessage, long, long, long, com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage, boolean):void");
    }

    @JvmStatic
    public static final void LJJJI(String transactionId, C1645340soD giftParams, int i, String str, String isProp, int i2) {
        String str2;
        int i3;
        int i4;
        Bundle value;
        boolean z;
        String string;
        String secUid;
        IBaseUser owner;
        InterfaceC1162704Zy<C1640330sg8> interfaceC1162704ZyCl1;
        C1640330sg8 value2;
        String string2;
        InterfaceC1162704Zy<Bundle> interfaceC1162704ZyNl1;
        Intrinsics.checkNotNullParameter(transactionId, "transactionId");
        Intrinsics.checkNotNullParameter(giftParams, "giftParams");
        Intrinsics.checkNotNullParameter(isProp, "isProp");
        Pair[] pairArr = new Pair[15];
        pairArr[0] = TuplesKt.to("traceId", transactionId);
        pairArr[1] = TuplesKt.to("room_id", String.valueOf(giftParams.LIZLLL()));
        pairArr[2] = TuplesKt.to("gift_id", String.valueOf(giftParams.LIZ));
        pairArr[3] = TuplesKt.to("count", String.valueOf(i));
        pairArr[4] = TuplesKt.to("buff_level", String.valueOf(giftParams.LJIIJ));
        pairArr[5] = TuplesKt.to("send_type", String.valueOf(giftParams.LJ));
        pairArr[6] = TuplesKt.to("send_scene", String.valueOf(giftParams.LJJIJIIJI));
        pairArr[7] = TuplesKt.to("to_room_id", String.valueOf(giftParams.LJ()));
        pairArr[8] = TuplesKt.to("is_prop", isProp);
        pairArr[9] = TuplesKt.to("group_cnt", String.valueOf(giftParams.LJIILL));
        pairArr[10] = TuplesKt.to("quick_code", String.valueOf(i2));
        String str3 = "0";
        if (!giftParams.LJJJJIZL) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        pairArr[11] = TuplesKt.to("is_search_result", str2);
        pairArr[12] = TuplesKt.to("search_word", giftParams.LJJJJJ);
        pairArr[13] = TuplesKt.to("gift_panel_search_id", giftParams.LJJJJJL);
        String str4 = giftParams.LJJJI;
        if (str4 != null) {
            str3 = str4;
        }
        pairArr[14] = TuplesKt.to("cluster_name", str3);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MapsKt__MapsKt.putAll(linkedHashMap, pairArr);
        C1645690som c1645690som = giftParams.LJJJ;
        if (c1645690som != null) {
            i3 = c1645690som.LIZ;
            i4 = c1645690som.LIZIZ;
        } else {
            i3 = -1;
            i4 = 0;
        }
        linkedHashMap.put("gift_tab_from", String.valueOf(i4));
        linkedHashMap.put("gift_position", String.valueOf(i3));
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        Object objLJFF = null;
        if (giftContextLIZIZ != null && (interfaceC1162704ZyNl1 = giftContextLIZIZ.nl1()) != null) {
            value = interfaceC1162704ZyNl1.getValue();
        } else {
            value = null;
        }
        String string3 = giftParams.LJI;
        if (string3.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && (value == null || (string3 = value.getString("gift_source")) == null)) {
            string3 = "";
        }
        if (string3.length() == 0) {
            string3 = "gift_tab";
        }
        linkedHashMap.put("gift_source", string3);
        if (value == null || (string = value.getString("gift_show_from")) == null) {
            string = "";
        } else if (Intrinsics.areEqual(string, "bottom_tab")) {
            string = "icon";
        }
        linkedHashMap.put("gift_show_from", string);
        linkedHashMap.put("send_gift_scene", ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).changeMode2String(C20866216eH.LIZ()));
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, SendGiftRelationService.class);
        }
        SendGiftRelationService sendGiftRelationService = (SendGiftRelationService) objLJFF;
        if (sendGiftRelationService != null) {
            linkedHashMap.put("send_gift_relation", String.valueOf(sendGiftRelationService.LIZ(giftParams.LJI())));
        }
        linkedHashMap.put("consume_level", String.valueOf(C1649330sue.LJIL()));
        IBaseUser iBaseUser = giftParams.LIZJ;
        if (iBaseUser == null || (secUid = iBaseUser.getSecUid()) == null) {
            IRoom iRoom = giftParams.LJJIIZI;
            if (iRoom == null || (owner = iRoom.getOwner()) == null) {
                secUid = "";
            } else {
                secUid = owner.getSecUid();
            }
        }
        linkedHashMap.put("sec_to_user_id", secUid);
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("to_user_ids", str);
        linkedHashMap.put("device_volume", String.valueOf(GiftUtilsKt.LJII()));
        linkedHashMap.put("audience_cnt", String.valueOf(((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getCurrentAudienceCount()));
        GiftContext giftContextLIZIZ2 = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ2 != null && (interfaceC1162704ZyCl1 = giftContextLIZIZ2.cl1()) != null && (value2 = interfaceC1162704ZyCl1.getValue()) != null) {
            String str5 = value2.LIZ;
            str5.toString();
            linkedHashMap.put("effect_type", str5);
            ILiteGiftProtocol iLiteGiftProtocol = value2.LIZIZ;
            if (iLiteGiftProtocol == null || (string2 = Long.valueOf(iLiteGiftProtocol.getId()).toString()) == null) {
                string2 = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            linkedHashMap.put("effect_gift_id", string2);
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF2 = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF2 != null) {
            ((InterfaceC20867216eR) objLJFF2).LLIZLLLIL("livesdk_send_gift_request", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @JvmStatic
    public static final void LJJJJIZL(String source, long j, String giftIds, long j2, long j3, Throwable th, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(giftIds, "giftIds");
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("request_source", source);
        pairArr[1] = TuplesKt.to("giftIds", giftIds);
        pairArr[2] = TuplesKt.to("duration", String.valueOf(j));
        if (th == null) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        pairArr[3] = TuplesKt.to("error_code", str);
        pairArr[4] = TuplesKt.to("to_room", String.valueOf(j2));
        pairArr[5] = TuplesKt.to("from_room", String.valueOf(j3));
        pairArr[6] = TuplesKt.to("use_uplink", String.valueOf(z));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MapsKt__MapsKt.putAll(linkedHashMap, pairArr);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_fetch_gift_extra", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0291 A[PHI: r15
      0x0291: PHI (r15v1 X.0snH) = (r15v0 X.0snH), (r15v0 X.0snH), (r15v4 X.0snH), (r15v4 X.0snH) binds: [B:33:0x0134, B:35:0x013a, B:37:0x0144, B:78:0x0289] A[DONT_GENERATE, DONT_INLINE]] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJJIIJZLJL(long r25, boolean r27, boolean r28, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel.GiftPanelIconSource r29, java.lang.String r30, java.util.List r31, com.bytedance.android.live.base.model.user.IBaseUser r32) {
        /*
            Method dump skipped, instructions count: 682
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1645650soi.LJJIIJZLJL(long, boolean, boolean, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel$GiftPanelIconSource, java.lang.String, java.util.List, com.bytedance.android.live.base.model.user.IBaseUser):void");
    }

    @JvmStatic
    public static final void LJJIIZI(int i, int i2, long j, long j2, long j3, boolean z, boolean z2) {
        int i3;
        int i4;
        String value;
        String str;
        String str2;
        Map mapLJIIJJI;
        InterfaceC1162204Zt<String> interfaceC1162204ZtMl1;
        if (j <= 0) {
            return;
        }
        String idString = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getIdString();
        int i5 = i2 + 1;
        int i6 = i5 % 8;
        int i7 = 0;
        if (i6 == 0) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        if (C1645680sol.LIZIZ()) {
            i4 = i2 / 4;
        } else {
            i4 = (i2 % 8) / 4;
        }
        int i8 = i4 + 1;
        int i9 = (i2 % 4) + 1;
        if (LJIIIZ()) {
            i9 = 5 - i9;
        }
        String str3 = C1649330sue.LJIIJJI().get(String.valueOf(j));
        int iLIZ = C20866216eH.LIZ();
        Pair[] pairArr = new Pair[13];
        idString.toString();
        pairArr[0] = TuplesKt.to("user_id", idString);
        pairArr[1] = TuplesKt.to("tab_name", ((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).A1(i));
        ArrayList arrayList = (ArrayList) C1648290ssy.LJIIJ();
        int size = arrayList.size();
        while (true) {
            if (i7 < size) {
                if (((IGiftPage) arrayList.get(i7)).getPageType() == i) {
                    break;
                } else {
                    i7++;
                }
            } else {
                i7 = 0;
                break;
            }
        }
        pairArr[2] = TuplesKt.to("tab_location", String.valueOf(i7 + 1));
        pairArr[3] = TuplesKt.to("page_location", String.valueOf((i5 / 8) + i3));
        int[] iArr = LIZIZ;
        if (i3 == 0) {
            i6 = 8;
        }
        pairArr[4] = TuplesKt.to("gift_location", String.valueOf(iArr[i6]));
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ == null || (interfaceC1162204ZtMl1 = giftContextLIZIZ.ml1()) == null || (value = interfaceC1162204ZtMl1.getValue()) == null) {
            value = "";
        }
        pairArr[5] = TuplesKt.to("gift_dialog_request_id", value);
        if (z2) {
            str = "light_sweep";
        } else {
            str = LiveAudienceAvatarConfig.DEFAULT;
        }
        pairArr[6] = TuplesKt.to("show_mode", str);
        pairArr[7] = TuplesKt.to("gift_row_location", String.valueOf(i8));
        pairArr[8] = TuplesKt.to("gift_column_location", String.valueOf(i9));
        pairArr[9] = TuplesKt.to("show_gift_scene", ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).changeMode2String(iLIZ));
        pairArr[10] = TuplesKt.to("appear_time", String.valueOf(j2));
        pairArr[11] = TuplesKt.to("disappear_time", String.valueOf(j3));
        pairArr[12] = TuplesKt.to("time_interval", String.valueOf(j3 - j2));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MapsKt__MapsKt.putAll(linkedHashMap, pairArr);
        Map<Integer, Integer> map = C1646480sq3.LIZ;
        if (C1646480sq3.LIZLLL(C1648290ssy.LJFF())) {
            linkedHashMap.put("order_type", C1646480sq3.LIZIZ());
        }
        GiftManagerKt.LIZ.getClass();
        Map mapLJIIJJI2 = GiftManagerKt.LJIIJJI();
        if (mapLJIIJJI2 != null && !mapLJIIJJI2.isEmpty() && (mapLJIIJJI = GiftManagerKt.LJIIJJI()) != null) {
            linkedHashMap.putAll(mapLJIIJJI);
        }
        if (((InterfaceC1647860ssH) C1644670sn8.LIZ().LIZLLL(InterfaceC1647860ssH.class)).LIZIZ() == 0) {
            str2 = "slide";
        } else {
            str2 = "scroll";
        }
        linkedHashMap.put("gift_show_type", str2);
        if (str3 != null) {
            linkedHashMap.put("light_sweep_cnt", str3);
        }
        LJJJJZ(z, j, linkedHashMap);
        linkedHashMap.put("connection_type", LJ());
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_distinct_gift_show_for_strategy", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0191 A[PHI: r7
      0x0191: PHI (r7v1 X.0snH) = (r7v0 X.0snH), (r7v0 X.0snH), (r7v4 X.0snH), (r7v4 X.0snH) binds: [B:16:0x00a5, B:18:0x00ab, B:20:0x00b5, B:39:0x0189] A[DONT_GENERATE, DONT_INLINE]] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJJIJLIJ(com.bytedance.android.livesdkapi.depend.model.live.IRoom r11, int r12, int r13, java.lang.String r14, int r15, int r16, int r17, int r18) {
        /*
            Method dump skipped, instructions count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1645650soi.LJJIJLIJ(com.bytedance.android.livesdkapi.depend.model.live.IRoom, int, int, java.lang.String, int, int, int, int):void");
    }

    @JvmStatic
    public static final void LJJIL(String transactionId, C1645340soD giftParams, int i, String isProp, String status, int i2, long j, long j2) {
        Bundle value;
        boolean z;
        String string;
        InterfaceC1162704Zy<Bundle> interfaceC1162704ZyNl1;
        Intrinsics.checkNotNullParameter(transactionId, "transactionId");
        Intrinsics.checkNotNullParameter(giftParams, "giftParams");
        Intrinsics.checkNotNullParameter(isProp, "isProp");
        Intrinsics.checkNotNullParameter(status, "status");
        long jLIZIZ = C946800adX.LIZIZ();
        Pair[] pairArr = {TuplesKt.to("traceId", transactionId), TuplesKt.to("room_id", String.valueOf(giftParams.LIZLLL())), TuplesKt.to("gift_id", String.valueOf(giftParams.LIZ)), TuplesKt.to("count", String.valueOf(i)), TuplesKt.to("buff_level", String.valueOf(giftParams.LJIIJ)), TuplesKt.to("send_type", String.valueOf(giftParams.LJ)), TuplesKt.to("send_scene", String.valueOf(giftParams.LJJIJIIJI)), TuplesKt.to("to_room_id", String.valueOf(giftParams.LJ())), TuplesKt.to("group_cnt", String.valueOf(giftParams.LJIILL)), TuplesKt.to("is_prop", isProp), TuplesKt.to("status", status), TuplesKt.to("error_code", String.valueOf(i2)), TuplesKt.to("api_duration", String.valueOf(j2 - j)), TuplesKt.to("handle_resp_duration", String.valueOf(jLIZIZ - j2)), TuplesKt.to("total_duration", String.valueOf(jLIZIZ - j))};
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MapsKt__MapsKt.putAll(linkedHashMap, pairArr);
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        Object objLJFF = null;
        if (giftContextLIZIZ != null && (interfaceC1162704ZyNl1 = giftContextLIZIZ.nl1()) != null) {
            value = interfaceC1162704ZyNl1.getValue();
        } else {
            value = null;
        }
        String string2 = giftParams.LJI;
        if (string2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (z && (value == null || (string2 = value.getString("gift_source")) == null)) {
            string2 = "";
        }
        if (string2.length() == 0) {
            string2 = "gift_tab";
        }
        linkedHashMap.put("gift_source", string2);
        if (value != null && (string = value.getString("gift_show_from")) != null) {
            if (Intrinsics.areEqual(string, "bottom_tab")) {
                string = "icon";
            }
            str = string;
        }
        linkedHashMap.put("gift_show_from", str);
        linkedHashMap.put("send_gift_scene", ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).changeMode2String(C20866216eH.LIZ()));
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, SendGiftRelationService.class);
        }
        SendGiftRelationService sendGiftRelationService = (SendGiftRelationService) objLJFF;
        if (sendGiftRelationService != null) {
            linkedHashMap.put("send_gift_relation", String.valueOf(sendGiftRelationService.LIZ(giftParams.LJI())));
        }
        linkedHashMap.put("consume_level", String.valueOf(C1649330sue.LJIL()));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF2 = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF2 != null) {
            ((InterfaceC20867216eR) objLJFF2).LLIZLLLIL("livesdk_finish_gift_request", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0236  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIJI(java.lang.Object r17, int r18, int r19, com.bytedance.ies.sdk.widgets.DataCenter r20, com.bytedance.android.live.base.model.user.IBaseUser r21, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel.GiftPanelIconSource r22, java.lang.String r23, java.util.List<java.lang.Integer> r24) {
        /*
            Method dump skipped, instructions count: 727
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1645650soi.LJIJI(java.lang.Object, int, int, com.bytedance.ies.sdk.widgets.DataCenter, com.bytedance.android.live.base.model.user.IBaseUser, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel$GiftPanelIconSource, java.lang.String, java.util.List):void");
    }

    @JvmStatic
    public static final void LJJJJI(int i, long j, long j2, int i2, int i3, int i4, int i5, String traceFlag, C1645710soo c1645710soo) {
        int i6;
        int i7;
        int i8;
        int i9;
        long jG2;
        Intrinsics.checkNotNullParameter(traceFlag, "traceFlag");
        Pair[] pairArr = new Pair[13];
        int i10 = 0;
        pairArr[0] = TuplesKt.to("source", String.valueOf(i));
        pairArr[1] = TuplesKt.to("assets_size", String.valueOf(i4));
        pairArr[2] = TuplesKt.to("handle_resp_duration", String.valueOf(System.currentTimeMillis() - j2));
        pairArr[3] = TuplesKt.to("sync_duration", String.valueOf(System.currentTimeMillis() - j));
        pairArr[4] = TuplesKt.to("template", String.valueOf(i2));
        pairArr[5] = TuplesKt.to("is_full", String.valueOf(i3));
        pairArr[6] = TuplesKt.to("special_rq", String.valueOf(i5));
        pairArr[7] = TuplesKt.to("trace", traceFlag);
        if (c1645710soo != null) {
            i6 = c1645710soo.LIZ;
        } else {
            i6 = 0;
        }
        pairArr[8] = TuplesKt.to("type_yes", String.valueOf(i6));
        if (c1645710soo != null) {
            i7 = c1645710soo.LIZIZ;
        } else {
            i7 = 0;
        }
        pairArr[9] = TuplesKt.to("type_no", String.valueOf(i7));
        if (c1645710soo != null) {
            i8 = c1645710soo.LIZJ;
        } else {
            i8 = 0;
        }
        pairArr[10] = TuplesKt.to("type_lazy", String.valueOf(i8));
        if (c1645710soo != null) {
            i9 = c1645710soo.LIZLLL;
        } else {
            i9 = 0;
        }
        pairArr[11] = TuplesKt.to("type_reco", String.valueOf(i9));
        if (c1645710soo != null) {
            i10 = c1645710soo.LJ;
        }
        pairArr[12] = TuplesKt.to("type_unknown", String.valueOf(i10));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MapsKt__MapsKt.putAll(linkedHashMap, pairArr);
        InterfaceC1642330sjM interfaceC1642330sjMLJI = LJI();
        if (interfaceC1642330sjMLJI != null) {
            jG2 = interfaceC1642330sjMLJI.G2();
        } else {
            jG2 = 0;
        }
        linkedHashMap.put("enter_time", String.valueOf(j - jG2));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_fetch_gift_assets_list", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x02bf  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJJIIJ(com.bytedance.android.livesdkapi.depend.model.live.IRoom r20, java.lang.Object r21, int r22, com.bytedance.ies.sdk.widgets.DataCenter r23, com.bytedance.android.live.base.model.user.IBaseUser r24, boolean r25, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel.GiftPanelIconSource r26, java.lang.String r27, java.util.List<java.lang.Integer> r28) {
        /*
            Method dump skipped, instructions count: 873
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1645650soi.LJJIIJ(com.bytedance.android.livesdkapi.depend.model.live.IRoom, java.lang.Object, int, com.bytedance.ies.sdk.widgets.DataCenter, com.bytedance.android.live.base.model.user.IBaseUser, boolean, com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel$GiftPanelIconSource, java.lang.String, java.util.List):void");
    }

    @JvmStatic
    public static final void LJJIIZ(long j, boolean z, int i, boolean z2, AbsPanel.GiftPanelIconSource iconSource, String str, List<? extends PluginInfo> list, boolean z3, IBaseUser toUser, boolean z4) {
        int i2;
        int i3;
        String value;
        String str2;
        Bundle value2;
        String str3;
        String string;
        IGift iGiftLJIIIIZZ;
        Map mapLJIIJJI;
        Object obj;
        InterfaceC1162704Zy<Bundle> interfaceC1162704ZyNl1;
        InterfaceC1162204Zt<String> interfaceC1162204ZtMl1;
        String str4 = str;
        Intrinsics.checkNotNullParameter(iconSource, "iconSource");
        Intrinsics.checkNotNullParameter(toUser, "toUser");
        if (j <= 0) {
            return;
        }
        String idString = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getIdString();
        int i4 = i + 1;
        int i5 = i4 % 8;
        if (i5 == 0) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        if (C1645680sol.LIZIZ()) {
            i3 = i / 4;
        } else {
            i3 = (i % 8) / 4;
        }
        int i6 = i3 + 1;
        int i7 = (i % 4) + 1;
        if (LJIIIZ()) {
            i7 = 5 - i7;
        }
        String str5 = C1649330sue.LJIIJJI().get(String.valueOf(j));
        int iLIZ = C20866216eH.LIZ();
        Pair[] pairArr = new Pair[10];
        idString.toString();
        pairArr[0] = TuplesKt.to("user_id", idString);
        pairArr[1] = TuplesKt.to("tab_name", ((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).A1(C1648290ssy.LJFF()));
        pairArr[2] = TuplesKt.to("tab_location", String.valueOf(C1648290ssy.LJII() + 1));
        pairArr[3] = TuplesKt.to("page_location", String.valueOf((i4 / 8) + i2));
        int[] iArr = LIZIZ;
        if (i2 == 0) {
            i5 = 8;
        }
        pairArr[4] = TuplesKt.to("gift_location", String.valueOf(iArr[i5]));
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ == null || (interfaceC1162204ZtMl1 = giftContextLIZIZ.ml1()) == null || (value = interfaceC1162204ZtMl1.getValue()) == null) {
            value = "";
        }
        pairArr[5] = TuplesKt.to("gift_dialog_request_id", value);
        if (z2) {
            str2 = "light_sweep";
        } else {
            str2 = LiveAudienceAvatarConfig.DEFAULT;
        }
        pairArr[6] = TuplesKt.to("show_mode", str2);
        pairArr[7] = TuplesKt.to("gift_row_location", String.valueOf(i6));
        pairArr[8] = TuplesKt.to("gift_column_location", String.valueOf(i7));
        pairArr[9] = TuplesKt.to("show_gift_scene", ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).changeMode2String(iLIZ));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MapsKt__MapsKt.putAll(linkedHashMap, pairArr);
        GiftContext giftContextLIZIZ2 = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ2 != null && (interfaceC1162704ZyNl1 = giftContextLIZIZ2.nl1()) != null) {
            value2 = interfaceC1162704ZyNl1.getValue();
        } else {
            value2 = null;
        }
        HashMap<String, String> mapFz = ((C17CZ) C658270Pl8.LIZ(C17CZ.class)).fz();
        if (mapFz != null) {
            for (Map.Entry<String, String> entry : mapFz.entrySet()) {
                if (!linkedHashMap.containsKey(entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        }
        String str6 = "0";
        if (z) {
            if (!z3) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            linkedHashMap.put("gift_unlock_status", obj);
        }
        if (value2 != null) {
            for (String str7 : value2.keySet()) {
                Object obj2 = value2.get(str7);
                if ((obj2 instanceof Boolean) || (obj2 instanceof Byte) || (obj2 instanceof Character) || (obj2 instanceof Double) || (obj2 instanceof Float) || (obj2 instanceof Integer) || (obj2 instanceof Long) || (obj2 instanceof Short) || (obj2 instanceof String)) {
                    linkedHashMap.put(str7, obj2.toString());
                }
            }
        }
        Map<Integer, Integer> map = C1646480sq3.LIZ;
        if (C1646480sq3.LIZLLL(C1648290ssy.LJFF())) {
            linkedHashMap.put("order_type", C1646480sq3.LIZIZ());
        }
        GiftManagerKt.LIZ.getClass();
        Map mapLJIIJJI2 = GiftManagerKt.LJIIJJI();
        if (mapLJIIJJI2 != null && !mapLJIIJJI2.isEmpty() && (mapLJIIJJI = GiftManagerKt.LJIIJJI()) != null) {
            linkedHashMap.putAll(mapLJIIJJI);
        }
        if (((InterfaceC1647860ssH) C1644670sn8.LIZ().LIZLLL(InterfaceC1647860ssH.class)).LIZIZ() == 0) {
            str3 = "slide";
        } else {
            str3 = "scroll";
        }
        linkedHashMap.put("gift_show_type", str3);
        if (str5 != null) {
            linkedHashMap.put("light_sweep_cnt", str5);
        }
        LJJJJZ(z, j, linkedHashMap);
        if (z && (iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(j, null)) != null) {
            GiftMsgBoard giftMsgBoardLIZIZ = C1645240so3.LIZIZ(iGiftLJIIIIZZ);
            if (giftMsgBoardLIZIZ != null && giftMsgBoardLIZIZ.forMsgBoard) {
                linkedHashMap.put("is_message", ProfileManager.VERSION);
            }
            if (C1645240so3.LJ(iGiftLJIIIIZZ)) {
                linkedHashMap.put("free_display", ProfileManager.VERSION);
            } else {
                linkedHashMap.put("free_display", "0");
            }
        }
        linkedHashMap.put("connection_type", LJ());
        linkedHashMap.put("to_user_status", C1645430soM.LIZJ(toUser.getIdString()));
        if (iconSource == AbsPanel.GiftPanelIconSource.DIY_CARD) {
            str6 = ProfileManager.VERSION;
        }
        linkedHashMap.put("operation_icon", str6);
        String str8 = "null";
        if (str4 == null) {
            str4 = "null";
        }
        linkedHashMap.put("card_name", str4);
        List<Integer> listLIZIZ = C1645430soM.LIZIZ(list);
        if (listLIZIZ != null && (string = listLIZIZ.toString()) != null) {
            str8 = string;
        }
        linkedHashMap.put("plugins", str8);
        if (z4) {
            linkedHashMap.put("business_type", "2");
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
        new C20924216nd(c1611370rvQYP0);
        ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_distinct_gift_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x02ff  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIJJ(android.content.Context r13, com.bytedance.ies.sdk.widgets.DataCenter r14, com.bytedance.android.livesdkapi.depend.model.live.IRoom r15, org.json.JSONObject r16, java.lang.String r17, java.lang.Integer r18, java.lang.String r19, boolean r20, long r21, com.bytedance.android.live.base.model.user.IBaseUser r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1063
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1645650soi.LJIJJ(android.content.Context, com.bytedance.ies.sdk.widgets.DataCenter, com.bytedance.android.livesdkapi.depend.model.live.IRoom, org.json.JSONObject, java.lang.String, java.lang.Integer, java.lang.String, boolean, long, com.bytedance.android.live.base.model.user.IBaseUser):void");
    }
}
