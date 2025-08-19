package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.util.FeedRestoreManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import org.json.JSONObject;

/* renamed from: X.03Tl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C891003Tl implements ActivityStack.OnAppBackGroundListener, InterfaceC21672819l5 {
    public static Aweme c;
    public static final C891003Tl a = new C891003Tl();
    public static boolean b = true;
    public static boolean d = true;
    public static int e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).getInt("key_session_index_feature", 0);
    public static int f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).getInt("key_session_index_feature_in_strict_mode", 0);
    public static int g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).getInt("key_session_save_day", 0);

    @Override // X.InterfaceC21672819l5
    public final void LIZLLL(long j, String str, JSONObject jSONObject) {
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppBackground() {
        b = false;
    }

    @Override // X.InterfaceC21672819l5
    public void onSessionBatchEvent(long j, String str, JSONObject jSONObject) {
    }

    @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
    public final void onAppForeground() {
        b = true;
        FeedRestoreManager feedRestoreManager = FeedRestoreManager.a;
        c = FeedRestoreManager.b;
    }

    public static void LIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).storeInt("key_session_index_feature", e);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).storeInt("key_session_index_feature_in_strict_mode", f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1).storeInt("key_session_save_day", g);
    }

    @Override // X.InterfaceC21672819l5
    public final void LJ(long j, String str) {
        if (d) {
            d = false;
        } else if (b) {
            e++;
            LIZ();
        }
    }
}
