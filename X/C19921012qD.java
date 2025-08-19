package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12qD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19921012qD {
    public static final /* synthetic */ int LIZ = 0;

    public static Keva LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dylite_feed_share_wechat_coin_repo_");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    public static void LIZIZ(String str, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        LIZ().storeString("need_award_invite_code", str);
        LIZ().storeString("need_award_invite_aweme_id", str2);
        Keva kevaLIZ = LIZ();
        if (str3 == null) {
            str3 = "";
        }
        kevaLIZ.storeString("need_award_video_author_uid", str3);
        LIZ().storeString("need_award_video_share_position", str4);
    }
}
