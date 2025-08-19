package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.UtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONObject;

/* renamed from: X.08DA, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08DA implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Map<String, String> a;
    public final /* synthetic */ Map<NearbyPageType, Set<String>> b;
    public final /* synthetic */ String c;
    public final /* synthetic */ NearbyPageType d;

    public C08DA(NearbyPageType nearbyPageType, String str, Map map, Map map2) {
        this.a = map;
        this.b = map2;
        this.c = str;
        this.d = nearbyPageType;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Map<String, String> map = this.a;
        Map<NearbyPageType, Set<String>> map2 = this.b;
        String str = this.c;
        NearbyPageType nearbyPageType = this.d;
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (map != null) {
                linkedHashMap.putAll(map);
            }
            synchronized (map2) {
                Set<String> set = map2.get(nearbyPageType);
                if (set != null) {
                    for (String str2 : set) {
                        Uri uri = Uri.parse(str2);
                        if (uri != null) {
                            linkedHashMap.put(uri.getQueryParameter("channel") + '_' + uri.getQueryParameter("bundle"), str2);
                        }
                    }
                }
            }
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                jSONObject2.put((String) entry.getKey(), entry.getValue());
            }
            jSONObject.put("loaded_lynx_config", jSONObject2);
            Lazy lazy = UtilsKt.LIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("keva_repo_nearby_preload_record", 1).storeString(str + '_' + nearbyPageType.getServerCode(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            StringBuilder sb = new StringBuilder();
            sb.append("保存的上次加载的lynx卡片：");
            sb.append(jSONObject);
            UtilsKt.LJFF(sb.toString());
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas2.pre1.LastLoadRecorder$storeLynxConfig2Keva$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
