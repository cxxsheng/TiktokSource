package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.portrait.api.PortraitSrcType;
import com.ss.android.portrait.api.PortraitType;
import com.ss.android.ugc.aweme.video.simkit.picker.portrait.IServerPortraitService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12sI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19933912sI extends C19930612rl implements InterfaceC19936012sd {
    public static final /* synthetic */ int i = 0;
    public boolean f;
    public boolean g;
    public boolean h;

    @Override // X.C19930612rl, X.AbstractC19909312oK
    public final void LIZIZ() {
        C1295350jhi.LIZ();
        LJII();
    }

    public final void LJII() {
        if (this.h) {
            return;
        }
        this.h = true;
        SmartServiceManager.Companion companion = SmartServiceManager.Companion;
        companion.instance().LIZ("solaria_portraits_updated", this);
        companion.instance().LIZ("app_cold_start", this);
    }

    @Override // X.AbstractC19909312oK
    public final ConcurrentHashMap<String, String> LJ() {
        String key;
        JsonElement value;
        String strLIZJ;
        JsonObject jsonObjectLJ = C1295350jhi.LJ();
        if (jsonObjectLJ != null && jsonObjectLJ.size() > 0) {
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
            for (Map.Entry<String, JsonElement> entry : jsonObjectLJ.entrySet()) {
                if (entry != null && (key = entry.getKey()) != null && (value = entry.getValue()) != null && !C1295350jhi.LIZIZ(key) && (strLIZJ = C1295350jhi.LIZJ(value)) != null) {
                    concurrentHashMap.put(key, strLIZJ);
                }
            }
            return concurrentHashMap;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0038, code lost:
    
        if (X.C19930912ro.LJII(r5, com.ss.android.portrait.api.PortraitSrcType.UserPortrait) != false) goto L17;
     */
    @Override // X.C19930612rl, X.AbstractC19909312oK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(java.lang.String r5, com.ss.android.portrait.api.PortraitType r6) {
        /*
            r4 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r3 = 0
            if (r5 != 0) goto L9
            return r3
        L9:
            com.ss.android.portrait.api.PortraitType r0 = com.ss.android.portrait.api.PortraitType.USER
            r2 = 1
            if (r6 == r0) goto L12
            com.ss.android.portrait.api.PortraitType r0 = com.ss.android.portrait.api.PortraitType.ALL
            if (r6 != r0) goto L48
        L12:
            com.ss.android.ugc.aweme.video.simkit.picker.portrait.IServerPortraitService r0 = X.C1295350jhi.LIZ
            boolean r0 = X.C1295350jhi.LIZIZ(r5)
            if (r0 != 0) goto L3a
            boolean r0 = X.C1295350jhi.LIZLLL()
            if (r0 == 0) goto L3b
            com.bytedance.keva.Keva r1 = X.C106X.LIZ
            java.lang.String r0 = "kvCache"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r1 = r1.contains(r5)
            com.ss.android.ugc.aweme.utils.ConcurrentHashSet<java.lang.String> r0 = X.C1295350jhi.LJFF
            r0.add(r5)
            if (r1 != 0) goto L3a
        L32:
            com.ss.android.portrait.api.PortraitSrcType r0 = com.ss.android.portrait.api.PortraitSrcType.UserPortrait
            boolean r0 = X.C19930912ro.LJII(r5, r0)
            if (r0 == 0) goto L48
        L3a:
            return r2
        L3b:
            com.google.gson.JsonObject r0 = X.C1295350jhi.LJ()
            if (r0 == 0) goto L32
            boolean r0 = r0.has(r5)
            if (r0 != r2) goto L32
            return r2
        L48:
            com.ss.android.portrait.api.PortraitType r0 = com.ss.android.portrait.api.PortraitType.VIDEO
            if (r6 == r0) goto L50
            com.ss.android.portrait.api.PortraitType r0 = com.ss.android.portrait.api.PortraitType.ALL
            if (r6 != r0) goto L59
        L50:
            com.ss.android.portrait.api.PortraitSrcType r0 = com.ss.android.portrait.api.PortraitSrcType.VideoPortrait
            boolean r0 = X.C19930912ro.LJII(r5, r0)
            if (r0 == 0) goto L59
            return r2
        L59:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19933912sI.LIZ(java.lang.String, com.ss.android.portrait.api.PortraitType):boolean");
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String event, C19948512ue c19948512ue) {
        int iPortraitsStatus;
        JsonObject jsonObjectLJ;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event, "solaria_portraits_updated") || Intrinsics.areEqual(event, "app_cold_start")) {
            IServerPortraitService iServerPortraitServiceLIZ = C1295350jhi.LIZ();
            if (iServerPortraitServiceLIZ != null) {
                iPortraitsStatus = iServerPortraitServiceLIZ.portraitsStatus();
            } else {
                iPortraitsStatus = 0;
            }
            if (!this.f && iPortraitsStatus >= 2) {
                this.f = true;
                if (C19930912ro.LJIIJJI) {
                    C19930912ro.LJIIJJI = false;
                    C19930912ro.LIZJ();
                }
                if (C19930912ro.LJIILIIL) {
                    C19930912ro.LJIILIIL = false;
                    C19930912ro.LJ();
                }
                if (C19930912ro.LJIIL) {
                    C19930912ro.LJIIL = false;
                    C19930912ro.LIZLLL();
                }
                if (C106Y.LIZ) {
                    C106Y.LIZ = false;
                    for (String str : C106X.LIZIZ.keySet()) {
                        C192219101u c192219101u = C106X.LIZIZ.get(str);
                        if (c192219101u != null && c192219101u.LIZIZ <= 0) {
                            C106X.LIZ(str);
                        }
                    }
                }
                if (C1295350jhi.LIZLLL && (jsonObjectLJ = C1295350jhi.LJ()) != null) {
                    Iterator<String> it = C1295350jhi.LJFF.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        String next = it.next();
                        JsonElement jsonElement = jsonObjectLJ.get(next);
                        if (jsonElement != null) {
                            String strLIZJ = C1295350jhi.LIZJ(jsonElement);
                            if (strLIZJ == null) {
                                Keva kvCache = C106X.LIZ;
                                Intrinsics.checkNotNullExpressionValue(kvCache, "kvCache");
                                kvCache.erase(next);
                            } else {
                                Keva kvCache2 = C106X.LIZ;
                                Intrinsics.checkNotNullExpressionValue(kvCache2, "kvCache");
                                kvCache2.storeString(next, strLIZJ);
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("SolariaPortraitCacheManager onNewPortraitsUpdated key:");
                            sb.append(next);
                            sb.append(" value:");
                            sb.append(strLIZJ);
                            StringBuilderCache.release(sb);
                        }
                    }
                }
            }
        }
    }

    @Override // X.C19930612rl, X.AbstractC19909312oK
    public final C1760580vo5 LIZJ(PortraitType type, String str, String str2, JSONObject jSONObject) {
        JsonElement jsonElement;
        String strLIZJ;
        Object objOpt;
        String string;
        AbstractC19939512tC abstractC19939512tCLIZJ;
        Object objLJIJJ;
        Intrinsics.checkNotNullParameter(type, "type");
        if (str == null) {
            return null;
        }
        if (type == PortraitType.USER || type == PortraitType.ALL) {
            IServerPortraitService iServerPortraitService = C1295350jhi.LIZ;
            if (C1295350jhi.LIZLLL()) {
                Keva kvCache = C106X.LIZ;
                Intrinsics.checkNotNullExpressionValue(kvCache, "kvCache");
                strLIZJ = kvCache.getString(str, null);
                C1295350jhi.LJFF.add(str);
            } else {
                JsonObject jsonObjectLJ = C1295350jhi.LJ();
                if (jsonObjectLJ != null && (jsonElement = jsonObjectLJ.get(str)) != null) {
                    strLIZJ = C1295350jhi.LIZJ(jsonElement);
                }
            }
            if (strLIZJ != null) {
                return new C1760580vo5(strLIZJ);
            }
        }
        if ((type != PortraitType.VIDEO && type != PortraitType.ALL) || !C19930912ro.LJII(str, PortraitSrcType.VideoPortrait) || jSONObject == null || (((objOpt = jSONObject.opt("item_id")) == null && (objOpt = jSONObject.opt("aweme_id")) == null && (jSONObject == null || ((objOpt = jSONObject.opt("group_id")) == null && (jSONObject == null || (objOpt = jSONObject.opt("awemeId")) == null)))) || (string = objOpt.toString()) == null || (abstractC19939512tCLIZJ = C19939612tD.LIZJ(string)) == null || (objLJIJJ = abstractC19939512tCLIZJ.LJIJJ(str)) == null)) {
            return null;
        }
        return new C1760580vo5(objLJIJJ);
    }
}
