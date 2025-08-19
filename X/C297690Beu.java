package X;

import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.concurrent.ExecutorService;

/* renamed from: X.0Beu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C297690Beu {
    public static final ExecutorService LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();

    public static SharedPreferences.Editor LIZ(CallContext callContext) {
        return KevaSpAopHook.getSharedPreferences(callContext.getContext(), "js_kv_methods_20191113", 0).edit();
    }
}
