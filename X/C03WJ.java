package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.03WJ, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03WJ implements Runnable {
    public static final C03WJ a = new C03WJ();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        final HashSet hashSet = new HashSet();
        try {
            HashMap<AwemeRawAd, HashMap<String, C929280aBH>> map = ComponentTraceHelper.LIZJ;
            final ArrayList arrayList = new ArrayList(map.size());
            for (Map.Entry<AwemeRawAd, HashMap<String, C929280aBH>> entry : map.entrySet()) {
                arrayList.add(new Pair(entry.getKey(), entry.getValue()));
            }
            Lazy lazy = ComponentTraceHelper.LIZ;
            ((ExecutorService) ComponentTraceHelper.LJFF.getValue()).execute(new Runnable() { // from class: X.0aBD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    String string;
                    String string2;
                    Long adId;
                    Long groupId;
                    List<Pair<AwemeRawAd, HashMap<String, C929280aBH>>> list = arrayList;
                    HashSet<String> hashSet2 = hashSet;
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        Pair pair = (Pair) it.next();
                        Lazy lazy2 = ComponentTraceHelper.LIZ;
                        AwemeRawAd awemeRawAd = (AwemeRawAd) pair.getFirst();
                        HashMap map2 = (HashMap) pair.getSecond();
                        JSONObject jSONObject = new JSONObject();
                        String creativeIdStr = null;
                        if (awemeRawAd == null || (groupId = awemeRawAd.getGroupId()) == null || (string = groupId.toString()) == null) {
                            string = null;
                        }
                        jSONObject.put("group_id", string);
                        if (awemeRawAd == null || (adId = awemeRawAd.getAdId()) == null || (string2 = adId.toString()) == null) {
                            string2 = null;
                        }
                        jSONObject.put("ad_id", string2);
                        if (awemeRawAd != null) {
                            creativeIdStr = awemeRawAd.getCreativeIdStr();
                        }
                        jSONObject.put("creative_id", creativeIdStr);
                        JSONObject jSONObject2 = new JSONObject();
                        for (Map.Entry entry2 : map2.entrySet()) {
                            jSONObject2.put((String) entry2.getKey(), ((C929280aBH) entry2.getValue()).LJII());
                        }
                        jSONObject.put("component_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        hashSet2.add(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    }
                    Lazy lazy3 = ComponentTraceHelper.LIZ;
                    Keva kevaLIZJ = ComponentTraceHelper.LIZJ();
                    String string3 = ComponentTraceHelper.LIZJ().getString("ad_component_array_key", ProfileManager.VERSION);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    kevaLIZJ.storeStringSet(string3, hashSet);
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.ba.tra2.ComponentTraceHelper$updateRunnable$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ComponentTraceHelper: ");
            sb.append(th.getMessage());
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
        }
    }
}
