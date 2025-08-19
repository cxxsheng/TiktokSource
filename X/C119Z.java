package X;

import android.content.Context;
import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.familiar.notice.service.NewFriendDotService$updateData$1;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.119Z, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C119Z implements InterfaceC987703mq {
    public static final C119Z LIZ = new C119Z();
    public static final MutableLiveData<Boolean> LIZIZ = new MutableLiveData<>(Boolean.FALSE);

    @Override // X.InterfaceC987703mq
    public final MutableLiveData<Boolean> LIZLLL() {
        return LIZIZ;
    }

    public static void LJIIJ() {
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            LIZIZ.setValue(Boolean.TRUE);
        } else {
            LIZIZ.postValue(Boolean.TRUE);
        }
    }

    @Override // X.InterfaceC987703mq
    public final void LJ() {
        if (C19391710n2.LIZIZ.LJIIIIZZ().LIZ()) {
            new C19381810lR().LIZ();
        }
    }

    static {
        C556160Lkp.LIZ.LIZJ(new Observer() { // from class: X.119b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C157S c157sLJJIJL;
                String string;
                C205105157k c205105157k;
                C2200651Axo c2200651AxoLJIIIIZZ;
                C1050920dLT c1050920dLT = (C1050920dLT) obj;
                if (c1050920dLT.LIZJ == 1) {
                    C119Z c119z = C119Z.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("拉黑时删除对应红点数据, uid = ");
                    sb.append(c1050920dLT.LIZ);
                    C119Z.LJIIIZ(StringBuilderCache.release(sb));
                    String str = c1050920dLT.LIZ;
                    if (str != null && str.length() != 0 && (c157sLJJIJL = C158Z.LIZIZ.LJJIJL(53)) != null && c157sLJJIJL.LJI.contains(str)) {
                        C119Z.LJIIIZ("红点数据包含该 uid, 清除对应数据");
                        c157sLJJIJL.LJI.remove(str);
                        c157sLJJIJL.LJIIIIZZ--;
                        if (str.length() > 0) {
                            C205105157k c205105157k2 = c157sLJJIJL.LJII;
                            if (c205105157k2 != null && (c2200651AxoLJIIIIZZ = c205105157k2.LJIIIIZZ()) != null) {
                                string = Long.valueOf(c2200651AxoLJIIIIZZ.LIZJ()).toString();
                            } else {
                                string = null;
                            }
                            if (Intrinsics.areEqual(string, str) && (c205105157k = c157sLJJIJL.LJII) != null) {
                                c205105157k.LJIIJJI();
                            }
                        }
                        C119Z.LJIIJ();
                        EventBusWrapper.post(new C1024410cei());
                        if (c157sLJJIJL.LJIIIIZZ == 0) {
                            C119Z.LJIIIZ("红点数据清零,请求新数据");
                            NoticeManager.LJIIIZ(new NewFriendDotService$updateData$1(), false, 17);
                        }
                    }
                }
            }
        });
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.119a
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "NewFriendDotService";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                C157S c157sLJJIJL;
                C119Z c119z = C119Z.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAccountResult, success=");
                sb.append(z);
                sb.append(", type=");
                sb.append(i);
                C119Z.LJIIIZ(StringBuilderCache.release(sb));
                if (z) {
                    if ((i == 2 || i == 3) && (c157sLJJIJL = C158Z.LIZIZ.LJJIJL(53)) != null) {
                        c157sLJJIJL.LJI.clear();
                        c157sLJJIJL.LJIIIIZZ = 0;
                    }
                }
            }
        });
    }

    public static boolean LJFF() {
        if (C119X.LIZ()) {
            LJIIIZ("命中优化实验，红点移至胶囊");
            return false;
        }
        if (!C19362310iI.LIZIZ.LJIIIIZZ()) {
            LJIIIZ("未命中实验");
            return false;
        }
        if (LJII() <= 0) {
            LJIIIZ("无新朋友");
            return false;
        }
        return true;
    }

    public static int LJII() {
        Integer numValueOf;
        C205105157k c205105157kLIZIZ = NoticeManager.LIZIZ(53);
        if (c205105157kLIZIZ != null) {
            numValueOf = Integer.valueOf(c205105157kLIZIZ.LJ());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && numValueOf.intValue() == 4) {
            return Math.min(NoticeManager.LIZJ().getFamiliarNewFriendCount(53), 99);
        }
        LJIIIZ("getNewFriendCount false: 红点类型不匹配");
        return 0;
    }

    @Override // X.InterfaceC987703mq
    public final void LIZ() {
        LJIIIZ("清空新朋友红点数据");
        C157S c157sLJJIJL = C158Z.LIZIZ.LJJIJL(53);
        if (c157sLJJIJL != null) {
            c157sLJJIJL.LJI.clear();
            c157sLJJIJL.LJIIIIZZ = 0;
        }
        LJIIJ();
        EventBusWrapper.post(new C1024410cei());
    }

    @Override // X.InterfaceC987703mq
    public final boolean LIZJ() {
        if (FamiliarTabService.INSTANCE.baseService().LLILZIL()) {
            int iLJII = LJII();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("更新底 tab 胶囊, newFriendCount = ");
            sb.append(iLJII);
            LJIIIZ(StringBuilderCache.release(sb));
            if (iLJII <= 0) {
                return false;
            }
            return true;
        }
        LJIIIZ("更新顶 tab 胶囊");
        return true;
    }

    public static UrlModel LJI() {
        Integer numValueOf;
        C2200651Axo c2200651AxoLJIIIIZZ;
        UrlStruct urlStructLIZ;
        C205105157k c205105157kLIZIZ = NoticeManager.LIZIZ(53);
        if (c205105157kLIZIZ != null && (numValueOf = Integer.valueOf(c205105157kLIZIZ.LJ())) != null && numValueOf.intValue() == 4) {
            C205105157k c205105157kLIZIZ2 = NoticeManager.LIZIZ(53);
            if (c205105157kLIZIZ2 != null && (c2200651AxoLJIIIIZZ = c205105157kLIZIZ2.LJIIIIZZ()) != null && (urlStructLIZ = c2200651AxoLJIIIIZZ.LIZ()) != null) {
                UrlModel urlModel = new UrlModel();
                urlModel.setUri(urlStructLIZ.getUriImpl());
                urlModel.setUrlList(urlStructLIZ.getUrlListImpl());
                return urlModel;
            }
            LJIIIZ("getNewFriendAvatar false: empty user return");
            return null;
        }
        LJIIIZ("getNewFriendAvatar false:红点类型不匹配");
        return null;
    }

    public static void LJIIIZ(String str) {
        C986103ma.LIZ("NewFriendDotService", str);
    }

    @Override // X.InterfaceC987703mq
    public final boolean LIZIZ(List<? extends FamiliarFeed> list) {
        String aid;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Aweme aweme = ((BaseFlowFeed) it.next()).getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(aid, "STORY_FLOW_NEW_FRIENDS_VIEW_HOLDER")) {
                return true;
            }
        }
        return false;
    }

    public final void LJIIIIZZ(Context context, int i, String enterMethod) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        LIZ();
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//mate/manage_page?tab_name=friend_application_list");
        smartRouteBuildRoute.withParam("enter_with_notice", i);
        smartRouteBuildRoute.withParam("enter_from", "homepage_familiar");
        smartRouteBuildRoute.withParam("enter_method", enterMethod);
        smartRouteBuildRoute.open();
    }
}
