package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.feature.statistic.StatisticConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.feed.feature.statistic.StatisticConfigData;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.SequenceWorkThread;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.03Pb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C879603Pb {
    public static JSONObject LIZ = new JSONObject();
    public static JSONObject LIZIZ = new JSONObject();
    public static final Set<String> LIZJ;
    public static final Keva LIZLLL;

    static {
        Set<String> sessionTabFilter = ((StatisticConfigData) StatisticConfig.LIZIZ.getValue()).getSessionTabFilter();
        if (sessionTabFilter == null) {
            sessionTabFilter = SetsKt__SetsKt.emptySet();
        }
        LIZJ = sessionTabFilter;
        LIZLLL = Keva.getRepo("fanta_session_ua_statistic");
        try {
            try {
                for (String str : sessionTabFilter) {
                    if (!StringsKt__StringsKt.isBlank(str)) {
                        LIZIZ.put(str, new JSONObject(LIZLLL.getString(str, "")));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.exp2.v2s.bu.f.fea.sta4.SessionUAStatistic", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            }
        } finally {
            LIZLLL.clear();
        }
    }

    public static void LIZ(String eventName, final String tab, String aid) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (!LIZJ.contains(tab)) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = LIZ.optJSONObject(tab);
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
            LIZ.put(tab, jSONObjectOptJSONObject);
        }
        String str = C03PZ.LIZIZ.get(eventName);
        if (str != null) {
            eventName = str;
        }
        jSONObjectOptJSONObject.put(eventName, jSONObjectOptJSONObject.optInt(eventName) + 1);
        final String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        SequenceWorkThread.LIZ(new Runnable() { // from class: X.03Pd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C879603Pb.LIZLLL.storeString(tab, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        });
    }
}
