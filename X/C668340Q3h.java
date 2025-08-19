package X;

import com.bytedance.android.live.liveinteract.plantform.dynamic.DynamicUpdateType;
import com.bytedance.android.livesdk.config.LiveLinkmicDynamicRootWidgetConfig;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.gecko.ILiveGeckoClient;
import com.bytedance.android.livesdk.gecko.LiveResourcesDistribution;
import com.bytedance.android.livesdk.gecko.LiveResourcesDistributionImpl;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q3h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C668340Q3h {
    public static final boolean LIZ;

    public static boolean LJIIL() {
        return C0Q6W.LJJLIIIJJIZ().LIZIZ();
    }

    static {
        boolean z = true;
        if (!C0Q6W.LJJLIIIJJIZ().getOpenDynamic()) {
            z = false;
        }
        LIZ = z;
    }

    public static String LIZLLL() {
        String strLIZ;
        LiveLinkmicDynamicRootWidgetConfig liveLinkmicDynamicRootWidgetConfigLIZLLL = C0Q6W.LJJLIIIJJIZ().LIZLLL();
        if (liveLinkmicDynamicRootWidgetConfigLIZLLL == null || (strLIZ = liveLinkmicDynamicRootWidgetConfigLIZLLL.LIZ()) == null || strLIZ.length() == 0) {
            return "sslocal://webcast_lynxview";
        }
        return strLIZ;
    }

    public static boolean LJIIJJI() {
        return ((Boolean) C0Q6W.M3.getValue(null, C0Q6W.LIZ[477])).booleanValue();
    }

    public static String LJ() {
        String url;
        LiveLinkmicDynamicRootWidgetConfig liveLinkmicDynamicRootWidgetConfigLIZLLL = C0Q6W.LJJLIIIJJIZ().LIZLLL();
        if (liveLinkmicDynamicRootWidgetConfigLIZLLL == null || (url = liveLinkmicDynamicRootWidgetConfigLIZLLL.getUrl()) == null || url.length() == 0) {
            url = "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/social_linkmic_dynamic_lynx_douyin/pages/render_widget/template.js?business_type=livelinkmic&business_group=livelinkmic&initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D";
        }
        String debugHost = C0Q6W.LJJLIIIJJIZ().getDebugHost();
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(debugHost)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("http://");
            sb.append(debugHost);
            sb.append(":60001/pages/render_widget/template.js?business_type=livelinkmic&business_group=livelinkmic&initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D");
            return StringBuilderCache.release(sb);
        }
        return url;
    }

    public static String LJFF() {
        String strLIZ;
        List<LiveLinkmicDynamicRootWidgetConfig> rootWidget = C0Q6W.LJJLIIIJJIZ().getRootWidget();
        if (rootWidget != null && (!rootWidget.isEmpty())) {
            strLIZ = rootWidget.get(0).LIZ();
            if (strLIZ != null) {
            }
            return "sslocal://webcast_lynxview";
        }
        strLIZ = "";
        if (strLIZ.length() == 0) {
            return "sslocal://webcast_lynxview";
        }
        return strLIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ() {
        /*
            com.bytedance.android.livesdk.config.LiveLinkmicDynamicConfig r0 = X.C0Q6W.LJJLIIIJJIZ()
            java.util.List r2 = r0.getFeedRootWidget()
            r1 = 0
            if (r2 == 0) goto L66
            boolean r0 = r2.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L66
            java.lang.Object r0 = r2.get(r1)
            com.bytedance.android.livesdk.config.LiveLinkmicDynamicRootWidgetConfig r0 = (com.bytedance.android.livesdk.config.LiveLinkmicDynamicRootWidgetConfig) r0
            java.lang.String r1 = r0.getUrl()
            if (r1 == 0) goto L25
        L1f:
            int r0 = r1.length()
            if (r0 != 0) goto L27
        L25:
            java.lang.String r1 = "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/social_linkmic_dynamic_lynx_douyin/pages/feed_root_widget/template.js?business_type=livelinkmic&business_group=livelinkmic_feed&initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D"
        L27:
            com.bytedance.android.livesdk.config.LiveLinkmicDynamicConfig r0 = X.C0Q6W.LJJLIIIJJIZ()
            java.lang.String r3 = r0.getDebugHost()
            boolean r0 = com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt.isNotNullOrEmpty(r3)
            if (r0 == 0) goto L62
            X.0C7J r0 = X.C0C7J.LIZ
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdk.config.MultiLinkRevenueEnterRoomOptConfig r0 = (com.bytedance.android.livesdk.config.MultiLinkRevenueEnterRoomOptConfig) r0
            boolean r0 = r0.logicWidgetEnable()
            if (r0 == 0) goto L63
            java.lang.String r2 = "logic_widget"
        L45:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "http://"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ":60001/pages/"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = "/template.js?business_type=livelinkmic&business_group=livelinkmic_feed&initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D"
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L62:
            return r1
        L63:
            java.lang.String r2 = "feed_root_widget"
            goto L45
        L66:
            java.lang.String r1 = ""
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C668340Q3h.LIZIZ():java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJI() {
        /*
            com.bytedance.android.livesdk.config.LiveLinkmicDynamicConfig r0 = X.C0Q6W.LJJLIIIJJIZ()
            java.util.List r2 = r0.getRootWidget()
            r1 = 0
            if (r2 == 0) goto L66
            boolean r0 = r2.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L66
            java.lang.Object r0 = r2.get(r1)
            com.bytedance.android.livesdk.config.LiveLinkmicDynamicRootWidgetConfig r0 = (com.bytedance.android.livesdk.config.LiveLinkmicDynamicRootWidgetConfig) r0
            java.lang.String r1 = r0.getUrl()
            if (r1 == 0) goto L25
        L1f:
            int r0 = r1.length()
            if (r0 != 0) goto L27
        L25:
            java.lang.String r1 = "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/social_linkmic_dynamic_lynx_douyin/pages/root_widget/template.js?business_type=livelinkmic&business_group=livelinkmic&initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D"
        L27:
            com.bytedance.android.livesdk.config.LiveLinkmicDynamicConfig r0 = X.C0Q6W.LJJLIIIJJIZ()
            java.lang.String r3 = r0.getDebugHost()
            boolean r0 = com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt.isNotNullOrEmpty(r3)
            if (r0 == 0) goto L62
            X.0C7J r0 = X.C0C7J.LIZ
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdk.config.MultiLinkRevenueEnterRoomOptConfig r0 = (com.bytedance.android.livesdk.config.MultiLinkRevenueEnterRoomOptConfig) r0
            boolean r0 = r0.logicWidgetEnable()
            if (r0 == 0) goto L63
            java.lang.String r2 = "logic_widget"
        L45:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "http://"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = ":60001/pages/"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = "/template.js?business_type=livelinkmic&business_group=livelinkmic&initialProps=%5B%22current_user%22%2C%22current_room%22%2C%22linkmic%22%5D"
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L62:
            return r1
        L63:
            java.lang.String r2 = "root_widget"
            goto L45
        L66:
            java.lang.String r1 = ""
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C668340Q3h.LJI():java.lang.String");
    }

    public static boolean LJIIJ() {
        Long lLIZ;
        LiveResourcesDistribution liveResourcesDistribution = LiveResourcesDistribution.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("social_linkmic_dynamic_lynx_");
        sb.append("douyin");
        String channel = StringBuilderCache.release(sb);
        liveResourcesDistribution.getClass();
        Intrinsics.checkNotNullParameter(channel, "channel");
        LiveResourcesDistributionImpl liveResourcesDistributionImpl = liveResourcesDistribution.LIZ;
        liveResourcesDistributionImpl.getClass();
        ILiveGeckoClient iLiveGeckoClient = liveResourcesDistributionImpl.LIZ;
        if (iLiveGeckoClient != null && (lLIZ = iLiveGeckoClient.LIZ(channel)) != null) {
            long jLongValue = lLIZ.longValue();
            if (jLongValue > 0 && jLongValue < C0Q6W.LJJLIIIJJIZ().LIZJ()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean LIZ(Integer num, int i) {
        if ((i & 1) != 0) {
            num = C309430Bxq.LJI();
        }
        IRoom value = null;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        }
        if (LJIIIIZZ(num, 0, value) && new SSettingKey<Boolean>() { // from class: X.0OmH
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    public static List LIZJ(int i, IRoom iRoom) {
        String str;
        Map<String, String> anchorABMap;
        if (iRoom != null && (anchorABMap = iRoom.getAnchorABMap()) != null) {
            str = anchorABMap.get("bigevent_disable_lynx_micseat");
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "2") || !LJIIJ() || (i != 0 && !C670250QAq.LJ(i))) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return C0Q6W.LJJLIIIJJIZ().LIZ();
    }

    public static boolean LJII(String bizId, DynamicUpdateType type) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(type, "type");
        if (type != DynamicUpdateType.TEAM_FIGHT && type != DynamicUpdateType.ROOM_BATTLE && !Intrinsics.areEqual(bizId, "guest_battle") && Intrinsics.areEqual(bizId, "party_ktv")) {
            return false;
        }
        return true;
    }

    public static boolean LJIIIIZZ(Integer num, int i, IRoom iRoom) {
        String str;
        Map<String, String> anchorABMap;
        if (iRoom != null && (anchorABMap = iRoom.getAnchorABMap()) != null) {
            str = anchorABMap.get("bigevent_disable_lynx_micseat");
        } else {
            str = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(str, "2");
        List<String> listLIZ = C0Q6W.LJJLIIIJJIZ().LIZ();
        if (listLIZ == null) {
            listLIZ = CollectionsKt__CollectionsKt.emptyList();
        }
        if (!zAreEqual && listLIZ.contains(String.valueOf(num))) {
            if ((i == 0 || C670250QAq.LJ(i)) && LJIIJ()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
