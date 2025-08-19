package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0cvM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1034730cvM extends AbstractC1034720cvL {
    public final Keva LIZLLL;
    public final String LJ;

    public final void LIZIZ() {
        Keva keva = C1033120csl.LIZ;
        String str = this.LIZ;
        if (str != null && str.length() != 0) {
            C1033120csl.LIZ.erase(C1033120csl.LIZ(str));
        }
        this.LIZLLL.erase(this.LJ);
    }

    public C1034730cvM() {
        super("familiar_find_friend_count_badge_show", ABManager.getInstance().getIntValue(true, "homepage_familiar_find_friends_red_dot_show_days", 31744, -1) * 24 * 60 * 60 * 1000, ABManager.getInstance().getIntValue(true, "homepage_familiar_find_friends_red_dot_show_count", 31744, -1));
        this.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("keva_find_friend_show_without_click", 1);
        String secUid = AccountProxyService.userService().getCurUser().getSecUid();
        secUid = secUid == null ? "" : secUid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(secUid);
        sb.append('_');
        sb.append("exit_time_until");
        this.LJ = StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC1034720cvL
    public final boolean LIZ() {
        int size = 0;
        if (this.LIZJ <= 0 || this.LIZIZ <= 0) {
            return true;
        }
        boolean zLIZ = super.LIZ();
        Keva keva = C1033120csl.LIZ;
        String str = this.LIZ;
        if (str != null && str.length() != 0) {
            String strLIZ = C1033120csl.LIZ(str);
            Keva keva2 = C1033120csl.LIZ;
            if (keva2.contains(strLIZ)) {
                size = keva2.getStringSet(strLIZ, SetsKt__SetsKt.emptySet()).size();
            }
        }
        if (size >= this.LIZJ) {
            LIZIZ();
            this.LIZLLL.storeLong(this.LJ, System.currentTimeMillis() + this.LIZIZ);
        }
        return zLIZ;
    }
}
