package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.notice.api.utils.NoticeApiCacheManager;
import com.ss.android.ugc.aweme.notice.api.utils.NoticeApiUseCache;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.socialnotice.api.NoticeApi;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.158T, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C158T implements IAccountService.ILoginOrLogoutListener {
    public volatile NoticeApiCacheManager a;
    public static final C158T c = new C158T();
    public static final List<String> d = new ArrayList();
    public static final NoticeApi b = (NoticeApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit("https://aweme.snssdk.com").create(NoticeApi.class);

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final String getListenerTag() {
        return "NoticeApiManager";
    }

    public C158T() {
        NoticeApiCacheManager noticeApiCacheManager;
        if (((C14GA) NoticeApiUseCache.LIZIZ.getValue()).LIZIZ()) {
            noticeApiCacheManager = new NoticeApiCacheManager(AccountProxyService.userService().getCurUserId());
        } else {
            noticeApiCacheManager = null;
        }
        this.a = noticeApiCacheManager;
        AccountService.LIZLLL().addLoginOrLogoutListener(this);
    }

    public static void LIZIZ(List<BaseNotice> list, boolean z) {
        C2242301Cin c2242301Cin;
        if (list == null) {
            return;
        }
        if (z) {
            ((ArrayList) d).clear();
        }
        int i = 0;
        while (i < list.size()) {
            BaseNotice baseNotice = list.get(i);
            String nid = baseNotice.getNid();
            if (C2240661Cg9.LJ(baseNotice) || (baseNotice.getType() == 9065 && (c2242301Cin = baseNotice.interactiveGeneralNoticeStruct) != null && c2242301Cin.LJJIIZ() == 1000)) {
                List<String> list2 = d;
                if (((ArrayList) list2).contains(nid)) {
                    list.remove(i);
                    i--;
                } else {
                    ((ArrayList) list2).add(nid);
                }
            }
            i++;
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final void onAccountResult(int i, boolean z, int i2, User user) {
        NoticeApiCacheManager noticeApiCacheManager;
        if (!z) {
            return;
        }
        if (i != 1 && i != 2) {
            return;
        }
        if (((C14GA) NoticeApiUseCache.LIZIZ.getValue()).LIZIZ()) {
            noticeApiCacheManager = new NoticeApiCacheManager(AccountProxyService.userService().getCurUserId());
        } else {
            noticeApiCacheManager = null;
        }
        this.a = noticeApiCacheManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0160  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse LIZ(long r36, long r38, int r40, java.lang.Integer r41, int r42, int r43, boolean r44, int r45, java.lang.String r46, int r47, java.lang.String r48, int r49) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C158T.LIZ(long, long, int, java.lang.Integer, int, int, boolean, int, java.lang.String, int, java.lang.String, int):com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse");
    }
}
