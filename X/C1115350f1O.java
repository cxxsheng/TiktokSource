package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.profile.model.User;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f1O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1115350f1O implements InterfaceC2239108jC<String> {
    public static final C1115350f1O LIZ = new C1115350f1O();
    public static Keva LIZIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("follow_feed_cache_");
        sb.append(AccountProxyService.userService().getCurUserId());
        LIZIZ = Keva.getRepo(StringBuilderCache.release(sb));
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.0f1P
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "SpecialFollowBottomButtonFreqManagerForDetailFeed";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if ((i == 1 || i == 3 || i == 2) && z) {
                    C1115350f1O c1115350f1O = C1115350f1O.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("follow_feed_cache_");
                    sb2.append(AccountProxyService.userService().getCurUserId());
                    C1115350f1O.LIZIZ = Keva.getRepo(StringBuilderCache.release(sb2));
                }
            }
        });
    }

    @Override // X.InterfaceC2239108jC
    public final void LIZ(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC2239108jC
    public final boolean LIZIZ(String str) {
        String data = str;
        Intrinsics.checkNotNullParameter(data, "data");
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("special_follow_guide_count_");
        sb.append(data);
        if (keva.getInt(StringBuilderCache.release(sb), 0) >= 3) {
            return false;
        }
        Keva keva2 = LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("special_follow_guide_date_");
        sb2.append(new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(Calendar.getInstance().getTime()));
        if (keva2.getStringSet(StringBuilderCache.release(sb2), SetsKt__SetsKt.emptySet()).contains(data)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2239108jC
    public final void onShow(String str) {
        String data = str;
        Intrinsics.checkNotNullParameter(data, "data");
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("special_follow_guide_count_");
        sb.append(data);
        String strRelease = StringBuilderCache.release(sb);
        Keva keva2 = LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("special_follow_guide_count_");
        sb2.append(data);
        keva.storeInt(strRelease, keva2.getInt(StringBuilderCache.release(sb2), 0) + 1);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("special_follow_guide_date_");
        sb3.append(new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(Calendar.getInstance().getTime()));
        String strRelease2 = StringBuilderCache.release(sb3);
        Set<String> stringSet = LIZIZ.getStringSet(strRelease2, SetsKt__SetsKt.emptySet());
        stringSet.add(data);
        LIZIZ.storeStringSet(strRelease2, stringSet);
    }
}
