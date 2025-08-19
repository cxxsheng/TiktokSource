package X;

import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11MO, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11MO {
    public static final ConcurrentHashMap<String, String> LIZ = new ConcurrentHashMap<>();

    public static void LIZ(long j) {
        ConcurrentHashMap<String, String> concurrentHashMap = LIZ;
        if (!concurrentHashMap.containsKey(String.valueOf(j))) {
            C11W1.LJ("MarketDownloadRetainHelper", "saveMarketDownloadRecordPerRecord", "执行添加操作");
            concurrentHashMap.remove(String.valueOf(j));
            final String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(concurrentHashMap));
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("进行添加未安装完成商店直投任务后的整体记录为:");
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            C11W1.LJ("MarketDownloadRetainHelper", "saveMarketDownloadRecordPerRecord", StringBuilderCache.release(sb));
            C11L7.LIZ.LIZLLL(new Runnable() { // from class: X.11LC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SharedPreferences sharedPreferencesLIZIZ = C11L3.LIZIZ("sp_game_market_install_retain");
                    if (sharedPreferencesLIZIZ == null) {
                        return;
                    }
                    SharedPreferences.Editor editorEdit = sharedPreferencesLIZIZ.edit();
                    editorEdit.putString("field_market_uninstalled_download_models_timestamp", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    editorEdit.apply();
                }
            }, false);
        }
    }
}
