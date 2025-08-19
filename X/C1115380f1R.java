package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f1R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1115380f1R implements InterfaceC2239108jC<String> {
    public static final C1115380f1R LIZ = new C1115380f1R();
    public static Keva LIZIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("follow_feed_cache_");
        sb.append(AccountProxyService.userService().getCurUserId());
        LIZIZ = Keva.getRepo(StringBuilderCache.release(sb));
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.0f1Q
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "SpecialFollowBottomButtonFreqManager";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if ((i == 1 || i == 3 || i == 2) && z) {
                    C1115380f1R c1115380f1R = C1115380f1R.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("follow_feed_cache_");
                    sb2.append(AccountProxyService.userService().getCurUserId());
                    C1115380f1R.LIZIZ = Keva.getRepo(StringBuilderCache.release(sb2));
                }
            }
        });
    }

    @Override // X.InterfaceC2239108jC
    public final void LIZ(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        LIZIZ.storeStringArray("special_follow_guide_show_time", new String[0]);
    }

    @Override // X.InterfaceC2239108jC
    public final void onShow(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Set<String> stringSet = LIZIZ.getStringSet("special_follow_guide_user", SetsKt__SetsKt.emptySet());
        stringSet.add(data);
        LIZIZ.storeStringSet("special_follow_guide_user", stringSet);
        String[] stringArray = LIZIZ.getStringArray("special_follow_guide_show_time", new String[0]);
        Intrinsics.checkNotNull(stringArray);
        LIZIZ.storeStringArray("special_follow_guide_show_time", (String[]) ArraysKt___ArraysJvmKt.plus(stringArray, String.valueOf(System.currentTimeMillis())));
    }

    @Override // X.InterfaceC2239108jC
    public final boolean LIZIZ(String data) {
        int iLIZIZ;
        int iLIZJ;
        Intrinsics.checkNotNullParameter(data, "data");
        if (!LIZIZ.getStringSet("special_follow_guide_user", SetsKt__SetsKt.emptySet()).contains(data)) {
            String[] stringArray = LIZIZ.getStringArray("special_follow_guide_show_time", new String[0]);
            int length = stringArray.length;
            C1115390f1S c1115390f1S = C1115400f1T.LIZ;
            if (c1115390f1S != null) {
                iLIZIZ = c1115390f1S.LIZIZ();
            } else {
                iLIZIZ = 6;
            }
            if (length < iLIZIZ) {
                int length2 = stringArray.length;
                if (c1115390f1S != null) {
                    iLIZJ = c1115390f1S.LIZJ();
                } else {
                    iLIZJ = 3;
                }
                if (length2 >= iLIZJ) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String str = stringArray[stringArray.length - 3];
                    Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                    if (jCurrentTimeMillis - Long.parseLong(str) > 86400000) {
                        return true;
                    }
                } else {
                    return true;
                }
            }
        }
        return false;
    }
}
