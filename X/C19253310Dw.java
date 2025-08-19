package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;

/* renamed from: X.10Dw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19253310Dw {
    public static C10GE LIZ;
    public static volatile List<FavoritesFolderInfo> LIZIZ;
    public static volatile List<FavoritesFolderInfo> LIZJ;
    public static volatile int LIZLLL;

    static {
        AccountService.LIZLLL().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.10Dv
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "FavoritesFolderGlobalRepo";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (i != 3 && i != 5) {
                    return;
                }
                CrashlyticsWrapper.log("QuickPopupWindow", "#FavoritesFolderGlobalRepo, clear folders");
                C19253310Dw.LIZ(null, null);
                C19253310Dw.LIZLLL = 0;
            }
        });
        LIZ = C10GF.LIZ();
    }

    public static List LIZ(Integer num, List list) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#setFolders, folder size = ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        CrashlyticsWrapper.log("QuickPopupWindow", StringBuilderCache.release(sb));
        LIZIZ = list;
        if (num == null || num.intValue() != 1) {
            LIZJ = list;
        }
        return LIZIZ;
    }
}
