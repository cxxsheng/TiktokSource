package X;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.live.dsl.card.LiveLocalLifeCardDSLEngine;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.1FAQ, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FAQ {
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
        Gson gson = GsonProvider.CC.get().getGson();
        Type type = new TypeToken<Map<String, Object>>() { // from class: X.01ny
        }.getType();
        Intrinsics.checkNotNull(gson);
        Intrinsics.checkNotNull(type);
        Map map = (Map) C2322041Fo7.LIZ(gson, str, type, new LinkedHashMap(), "LiveExpoundCardLynxResponse");
        if (map == null) {
            return new LinkedHashMap();
        }
        return map;
    }

    public C1FAQ(String liveExpoundCardRawData, String liveExpoundCardControlData, LiveLocalLifeCardDSLEngine dslCardEngine) {
        Intrinsics.checkNotNullParameter(liveExpoundCardRawData, "liveExpoundCardRawData");
        Intrinsics.checkNotNullParameter(liveExpoundCardControlData, "liveExpoundCardControlData");
        Intrinsics.checkNotNullParameter(dslCardEngine, "dslCardEngine");
        this.LIZ = dslCardEngine;
        this.LJ = new LinkedHashMap();
        this.LJFF = new LinkedHashMap();
        this.LJI = "";
        this.LIZIZ = LIZ(liveExpoundCardRawData);
        this.LIZJ = LIZ(liveExpoundCardControlData);
        InterfaceC1511520pKN interfaceC1511520pKN = new InterfaceC1511520pKN() { // from class: X.1FAM
            @Override // X.InterfaceC1511520pKN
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
                    C2340401Gcd.LIZ("live_life_dsl_process", MapsKt__MapsKt.mapOf(TuplesKt.to("duration", String.valueOf(SystemClock.elapsedRealtime() - this.LIZ.LJII)), TuplesKt.to("count", ProfileManager.VERSION), TuplesKt.to("location", "live_card")), true);
                    if (map == null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("从 lynxModule 返回结果为空 ");
                        sb.append(obj);
                        ALog.i("LiveExpoundCardLynxResponse", StringBuilderCache.release(sb));
                        return;
                    }
                    C1FAQ c1faq = this.LIZ;
                    c1faq.getClass();
                    c1faq.LIZLLL = map;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.goo1.be.LiveExpoundCardLynxResponse$1", "onDataReceived", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("从 lynxModule 解析数据错误 ");
                    sb2.append(obj);
                    ALog.e("LiveExpoundCardLynxResponse", StringBuilderCache.release(sb2), e);
                    C2340401Gcd.LIZ("live_life_dsl_expound_card_error", MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", "-85"), TuplesKt.to("error_msg", String.valueOf(e.getMessage()))), true);
                }
            }
        };
        dslCardEngine.getClass();
        if (C01JS.LIZ()) {
            dslCardEngine.LJIIIZ = interfaceC1511520pKN;
        }
    }
}
