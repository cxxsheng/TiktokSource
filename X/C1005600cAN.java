package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.experiment.PoiCardCacheExp;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cAN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1005600cAN implements InterfaceC1005780cAf {
    public static final C1005600cAN LIZ = new C1005600cAN();
    public static final Keva LIZIZ;

    @Override // X.InterfaceC1005780cAf
    public final boolean LJ() {
        return PoiCardCacheExp.LIZIZ();
    }

    @Override // X.InterfaceC1005780cAf
    public final void LIZ() {
        LIZIZ.storeString("poi_cache_feed_shop", "");
    }

    @Override // X.InterfaceC1005780cAf
    public final boolean LIZJ() {
        if (PoiCardCacheExp.LIZ() == 1 || PoiCardCacheExp.LIZ() == 3) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1005780cAf
    public final void LJFF() {
        LIZIZ.storeString("poi_card_cache_mall", "");
    }

    static {
        Keva repo = Keva.getRepo("poi_card_cache_key");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZIZ = repo;
    }

    @Override // X.InterfaceC1005780cAf
    public final Pair<String, NearbySyncData> LIZIZ() {
        String string = LIZIZ.getString("poi_cache_feed_shop", "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFeedShopCardCache: json ");
        sb.append(string);
        CrashlyticsWrapper.log("CardCacheManager", StringBuilderCache.release(sb));
        if (string != null && string.length() != 0) {
            return LJIIIZ(string);
        }
        return null;
    }

    @Override // X.InterfaceC1005780cAf
    public final Pair<String, NearbySyncData> LJI() {
        String string = LIZIZ.getString("poi_card_cache_mall", "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getMallCardCache: ");
        sb.append(string);
        CrashlyticsWrapper.log("CardCacheManager", StringBuilderCache.release(sb));
        if (string != null && string.length() != 0) {
            return LJIIIZ(string);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e A[PHI: r2
      0x003e: PHI (r2v3 java.lang.String) = (r2v2 java.lang.String), (r2v5 java.lang.String), (r2v5 java.lang.String) binds: [B:14:0x003b, B:9:0x0022, B:11:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LJIIIZ(java.lang.String r6) {
        /*
            r5 = 0
            com.google.gson.JsonParser r0 = new com.google.gson.JsonParser     // Catch: java.lang.Exception -> L49
            r0.<init>()     // Catch: java.lang.Exception -> L49
            com.google.gson.JsonElement r0 = r0.parse(r6)     // Catch: java.lang.Exception -> L49
            com.google.gson.JsonObject r1 = r0.getAsJsonObject()     // Catch: java.lang.Exception -> L49
            if (r1 == 0) goto L5f
            java.lang.String r0 = "notice_struct"
            com.google.gson.JsonElement r0 = r1.get(r0)     // Catch: java.lang.Exception -> L49
            if (r0 == 0) goto L3a
            java.lang.String r2 = r0.toString()     // Catch: java.lang.Exception -> L49
        L1c:
            java.lang.String r0 = "sync_data"
            com.google.gson.JsonElement r0 = r1.get(r0)     // Catch: java.lang.Exception -> L49
            if (r0 == 0) goto L3e
            java.lang.String r1 = r0.toString()     // Catch: java.lang.Exception -> L49
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L49
            int r0 = r1.length()     // Catch: java.lang.Exception -> L49
            if (r0 == 0) goto L3e
            java.lang.Class<com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData> r0 = com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData.class
            java.lang.Object r1 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)     // Catch: java.lang.Exception -> L49
            goto L3f
        L3a:
            r2 = r5
            if (r1 == 0) goto L3e
            goto L1c
        L3e:
            r1 = r5
        L3f:
            if (r2 == 0) goto L5f
            if (r1 == 0) goto L5f
            kotlin.Pair r0 = new kotlin.Pair     // Catch: java.lang.Exception -> L49
            r0.<init>(r2, r1)     // Catch: java.lang.Exception -> L49
            return r0
        L49:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.bas2.byt3.ca.poi64"
            java.lang.String r2 = "paca"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r2 = r4.getMessage()
            r1 = 6
            java.lang.String r0 = "CardCacheManager"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r0, r2)
        L5f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1005600cAN.LJIIIZ(java.lang.String):kotlin.Pair");
    }

    @Override // X.InterfaceC1005780cAf
    public final void LIZLLL(LifeNoticeStruct noticeStruct, NearbySyncData syncData) {
        Intrinsics.checkNotNullParameter(noticeStruct, "noticeStruct");
        Intrinsics.checkNotNullParameter(syncData, "syncData");
        LJIIIIZZ(new C1005590cAM(noticeStruct, syncData), "poi_card_cache_mall");
    }

    @Override // X.InterfaceC1005780cAf
    public final void LJII(LifeNoticeStruct noticeStruct, NearbySyncData syncData) {
        Intrinsics.checkNotNullParameter(noticeStruct, "noticeStruct");
        Intrinsics.checkNotNullParameter(syncData, "syncData");
        LJIIIIZZ(new C1005590cAM(noticeStruct, syncData), "poi_cache_feed_shop");
    }

    public static void LJIIIIZZ(C1005590cAM c1005590cAM, String str) {
        boolean z;
        try {
            String json = GsonUtil.toJson(c1005590cAM);
            LIZIZ.storeString(str, json);
            StringBuilder sb = new StringBuilder("cache key: ");
            sb.append(str);
            sb.append(" json validate ");
            if (json != null && json.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            sb.append(!z);
            CrashlyticsWrapper.log("CardCacheManager", sb.toString());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.byt3.ca.poi64", "ca", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(6, "CardCacheManager", e.getMessage());
        }
    }
}
