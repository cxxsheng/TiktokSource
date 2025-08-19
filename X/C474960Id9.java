package X;

import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVService;
import com.bytedance.bdp.appbase.base.utils.SimpleLruCache;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Id9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C474960Id9 {
    public SimpleLruCache<String, C474980IdB> LIZ;

    public static SharedPreferences LIZ() {
        SharedPreferences processSafeSp = ((BdpAppKVService) BdpManager.getInst().getService(BdpAppKVService.class)).getProcessSafeSp(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), "mg_ad_video_cheat");
        Intrinsics.checkNotNullExpressionValue(processSafeSp, "getInst().getService(Bdp…plication, STRATEGY_NAME)");
        return processSafeSp;
    }

    public final void LIZIZ(int i, long j, String appId) {
        C474980IdB orPut;
        Intrinsics.checkNotNullParameter(appId, "appId");
        if (j <= 0) {
            j = 0;
        }
        if (i < 0) {
            i = 0;
        }
        SimpleLruCache<String, C474980IdB> simpleLruCache = this.LIZ;
        if (simpleLruCache != null && (orPut = simpleLruCache.getOrPut(appId, AFLambdaS307S0000000_11.get$arr$(372))) != null) {
            orPut.LIZ = j;
            orPut.LIZIZ = i;
        }
        SharedPreferences.Editor editorEdit = LIZ().edit();
        JSONObject jSONObject = new JSONObject();
        SimpleLruCache<String, C474980IdB> simpleLruCache2 = this.LIZ;
        if (simpleLruCache2 != null) {
            simpleLruCache2.forEach(new ALambdaS895S0100000_11(jSONObject, 82));
        }
        editorEdit.putString("mg_ad_cache_config", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("「小游戏广告反作弊」更新sp\n");
        sb.append(jSONObject);
        BdpLogger.i("SecurityMgAdCheatCheck", StringBuilderCache.release(sb));
        editorEdit.apply();
    }
}
