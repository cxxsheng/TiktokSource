package X;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.dsl.card.LiveLocalLifeCardDSLEngine;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.1FAP, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FAP {
    public final LiveLocalLifeCardDSLEngine LIZ;
    public final Map<String, Object> LIZIZ;
    public final Map<String, Object> LIZJ;
    public volatile Map<String, Object> LIZLLL;
    public final Map<String, String> LJ;
    public final Map<String, String> LJFF;
    public volatile String LJI;
    public long LJII;

    public static Map LIZ(String str) {
        if (str.length() == 0) {
            return new LinkedHashMap();
        }
        Gson gsonLIZJ = LiveLifeSaaSUtil.LIZJ();
        Type typeToken = new TypeToken<Map<String, Object>>() { // from class: X.01lt
        }.getType();
        Intrinsics.checkNotNullExpressionValue(typeToken, "typeToken");
        Map map = (Map) C2322031Fo6.LIZ(gsonLIZJ, str, typeToken, new LinkedHashMap(), "LiveExpoundCardLynxResponse");
        if (map == null) {
            return new LinkedHashMap();
        }
        return map;
    }

    public C1FAP(String liveExpoundCardRawData, String liveExpoundCardControlData, LiveLocalLifeCardDSLEngine dslCardEngine) {
        Intrinsics.checkNotNullParameter(liveExpoundCardRawData, "liveExpoundCardRawData");
        Intrinsics.checkNotNullParameter(liveExpoundCardControlData, "liveExpoundCardControlData");
        Intrinsics.checkNotNullParameter(dslCardEngine, "dslCardEngine");
        this.LIZ = dslCardEngine;
        this.LJ = new LinkedHashMap();
        this.LJFF = new LinkedHashMap();
        this.LJI = "";
        this.LIZIZ = LIZ(liveExpoundCardRawData);
        this.LIZJ = LIZ(liveExpoundCardControlData);
        InterfaceC1511510pKM interfaceC1511510pKM = new InterfaceC1511510pKM() { // from class: X.1FAL
            @Override // X.InterfaceC1511510pKM
            public final void LIZ(Object obj) {
                Map<String, Object> map;
                if (!TypeIntrinsics.isMutableMap(obj)) {
                    return;
                }
                try {
                    Object obj2 = ((Map) obj).get("display_data");
                    if (TypeIntrinsics.isMutableMap(obj2)) {
                        map = (Map) obj2;
                    } else {
                        map = null;
                    }
                    C2340411Gce.LIZ("live_life_dsl_process", MapsKt__MapsKt.mapOf(TuplesKt.to("duration", String.valueOf(SystemClock.elapsedRealtime() - this.LIZ.LJII)), TuplesKt.to("count", ProfileManager.VERSION), TuplesKt.to("location", "live_card")), true);
                    if (map == null) {
                        InterfaceC1912620zlJ interfaceC1912620zlJLJ = LiveLifeSaaSUtil.LJ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("从 lynxModule 返回结果为空 ");
                        sb.append(obj);
                        interfaceC1912620zlJLJ.i("LiveExpoundCardLynxResponse", StringBuilderCache.release(sb));
                        return;
                    }
                    C1FAP c1fap = this.LIZ;
                    c1fap.getClass();
                    c1fap.LIZLLL = map;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.l.goo1.be.LiveExpoundCardLynxResponse$1", "onDataReceived", "java/lang/Exception", ProfileManager.VERSION);
                    InterfaceC1912620zlJ interfaceC1912620zlJLJ2 = LiveLifeSaaSUtil.LJ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("从 lynxModule 解析数据错误 ");
                    sb2.append(obj);
                    interfaceC1912620zlJLJ2.e("LiveExpoundCardLynxResponse", StringBuilderCache.release(sb2), e);
                    C2340411Gce.LIZ("live_life_dsl_expound_card_error", MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", "-85"), TuplesKt.to("error_msg", String.valueOf(e.getMessage()))), true);
                }
            }
        };
        dslCardEngine.getClass();
        if (C5830028z.LIZ()) {
            dslCardEngine.LJIIIZ = interfaceC1511510pKM;
        }
    }
}
