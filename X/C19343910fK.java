package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.contact.ContactBigCardComponent;
import com.ss.android.ugc.aweme.contact.experiment.HotFeedContactCardInsertConfigSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.10fK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19343910fK extends AbstractC19351210gV implements InterfaceC1021050cZI {
    public static int LIZIZ;
    public static final C19343910fK LIZ = new C19343910fK();
    public static int LIZJ = 1;

    static {
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.10fL
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "RecFeedInsertContactPermissionCardManager";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (i != 2 && i != 3) {
                    return;
                }
                C19343910fK.LIZIZ = 0;
                C19343910fK.LIZJ = 1;
            }
        });
    }

    @Override // X.InterfaceC1021050cZI
    public final boolean LIZIZ(int i, List list) {
        if (list == null || list.isEmpty()) {
            return false;
        }
        if (i == 0) {
            LIZIZ = 0;
            LIZJ = 1;
        }
        int iLIZ = ((((C959070axK) HotFeedContactCardInsertConfigSettings.LIZJ.getValue()).LIZ() * LIZJ) - 1) + LIZIZ;
        if (i != iLIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("未到目标 batch，当前：第");
            sb.append(i);
            sb.append("刷，预期：第");
            sb.append(iLIZ);
            sb.append("刷, return");
            C19351410gX.LIZ(StringBuilderCache.release(sb));
            return false;
        }
        if (!isEnable()) {
            return false;
        }
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Aweme aweme = (Aweme) it.next();
                if (aweme.isAd() || aweme.getIsForcePlaced()) {
                    LIZIZ++;
                    C19351410gX.LIZ("当前一刷有 广告/运营强插视频，return");
                    return false;
                }
            }
        }
        int iMin = Math.min(((C959070axK) HotFeedContactCardInsertConfigSettings.LIZJ.getValue()).LIZIZ() - 1, list.size());
        if (iMin < 0) {
            C1212670hYM.LIZIZ("insertIndex=" + iMin);
            return false;
        }
        if (!ContactBigCardComponent.h.isEmpty()) {
            return true;
        }
        C19351410gX.LIZ("cardTickets is empty, return");
        return false;
    }
}
