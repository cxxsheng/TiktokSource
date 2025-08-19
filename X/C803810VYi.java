package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0VYi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C803810VYi {
    public final Map<String, String> LIZ() {
        String str;
        AccountProxyService.get().vcdService().getClass();
        if (C400101aG.LIZIZ()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        return MapsKt__MapsKt.mutableMapOf(new Pair("is_vcd", str));
    }
}
