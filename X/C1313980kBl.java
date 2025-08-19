package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kBl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1313980kBl {
    public boolean LIZ;
    public long LIZIZ;
    public long LIZJ;
    public final String LIZLLL;
    public final Set<String> LJ;
    public final Map<String, String> LJFF;

    public final void LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZJ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        LIZIZ("click_enter_button", mapBuilder);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1313980kBl(com.ss.android.ugc.aweme.feed.model.Aweme r8) {
        /*
            r7 = this;
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r7.<init>()
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r7.LJ = r0
            java.lang.String r0 = r8.getAid()
            java.lang.String r1 = ""
            if (r0 != 0) goto L18
            r0 = r1
        L18:
            r7.LIZLLL = r0
            com.ss.android.ugc.aweme.feed.model.cloudgame.CloudGameStruct r0 = r8.getCloudGame()
            r5 = 0
            if (r0 == 0) goto Le4
            java.lang.String r0 = r0.getRealGameId()
        L25:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r0)
            if (r0 == 0) goto Lbd
            com.ss.android.ugc.aweme.feed.model.cloudgame.CloudGameStruct r0 = r8.getCloudGame()
            if (r0 == 0) goto L37
            java.lang.String r5 = r0.getRealGameId()
            if (r5 != 0) goto L38
        L37:
            r5 = r1
        L38:
            com.ss.android.ugc.aweme.feed.model.cloudgame.CloudGameStruct r0 = r8.getCloudGame()
            if (r0 == 0) goto L4c
            org.json.JSONObject r2 = r0.getExtraJson()
            if (r2 == 0) goto L4c
            java.lang.String r0 = "game_name"
            java.lang.String r4 = r2.optString(r0, r1)
            if (r4 != 0) goto L4d
        L4c:
            r4 = r1
        L4d:
            r6 = 0
            com.bytedance.ies.ugc.aweme.plugin.service.IPluginService r2 = com.ss.android.ugc.aweme.plugin.OldPluginService.createIPluginServicebyMonsterPlugin(r6)
            if (r2 == 0) goto Lbb
            java.lang.String r0 = "com.ss.android.ugc.aweme.plugin.xground.player"
            int r0 = r2.getInstalledVersion(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r3 = r0.toString()
            if (r3 == 0) goto Lbb
        L64:
            r0 = 7
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r0 = "cl_g_id"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r5)
            r2[r6] = r0
            java.lang.String r0 = r8.getAid()
            if (r0 == 0) goto L76
            r1 = r0
        L76:
            java.lang.String r0 = "group_id"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 1
            r2[r0] = r1
            java.lang.String r1 = "author_id"
            java.lang.String r0 = r8.getAuthorUid()
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 2
            r2[r0] = r1
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = "video"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 3
            r2[r0] = r1
            java.lang.String r1 = "enter_type"
            java.lang.String r0 = "user_init"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 4
            r2[r0] = r1
            java.lang.String r0 = "cl_g_name"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r4)
            r0 = 5
            r2[r0] = r1
            java.lang.String r0 = "plugin_ver"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r3)
            r0 = 6
            r2[r0] = r1
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r2)
            r7.LJFF = r0
            return
        Lbb:
            r3 = r1
            goto L64
        Lbd:
            boolean r0 = r8.isAd()
            if (r0 == 0) goto L37
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r8)
            if (r0 == 0) goto Le2
            java.lang.String r0 = r0.getCloudGameId()
        Lcd:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r0)
            if (r0 == 0) goto L37
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r8)
            if (r0 == 0) goto Ldd
            java.lang.String r5 = r0.getCloudGameId()
        Ldd:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            goto L38
        Le2:
            r0 = r5
            goto Lcd
        Le4:
            r0 = r5
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1313980kBl.<init>(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public final void LIZIZ(String str, Map<String, String> map) {
        String str2;
        map.putAll(this.LJFF);
        if (this.LIZ) {
            str2 = "general";
        } else {
            str2 = "customize";
        }
        map.put("button_pattern", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cl_g_".concat(str), map, "com.ss.android.ugc.aweme.plugin.xground.ground.utils.XGroundMobHelper", "com.ss.android.ugc.aweme.plugin.xground.ground.utils.XGroundMobHelper", "reportEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }
}
