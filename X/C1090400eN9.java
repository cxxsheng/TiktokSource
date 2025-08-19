package X;

import X.C1090380eN7;
import X.C1090400eN9;
import X.C2253531D2e;
import X.C2253641D2p;
import Y.AConsumerS111S0100000_24;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.SocialLog;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS22S2200000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eN9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1090400eN9 {
    public static final /* synthetic */ int LIZ = 0;

    public static C2253531D2e LIZJ(Aweme aweme, String type, String enterFrom, String tabName, Map map) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        boolean zLJJLIIIJ = C2253641D2p.LIZIZ.LJJLIIIJ(aweme, enterFrom);
        C2253531D2e c2253531D2e = new C2253531D2e();
        c2253531D2e.LIZ = aweme;
        c2253531D2e.LIZIZ = enterFrom;
        c2253531D2e.LIZJ = type;
        c2253531D2e.LIZLLL = "click_share_button";
        c2253531D2e.LJ = zLJJLIIIJ ? 1 : 0;
        c2253531D2e.LJFF = tabName;
        c2253531D2e.LJIIIZ = map;
        return c2253531D2e;
    }

    public static void LIZ(final Function1 onSuccess, final boolean z, final Aweme aweme, final String enterFrom, final String tabName, final Map map) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Observable.timer(200L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS111S0100000_24(new Function1<Long, Unit>() { // from class: com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendChannelUtils$doRecommend$d$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                onSuccess.invoke(Boolean.valueOf(z));
                C2253531D2e c2253531D2eLIZJ = C1090400eN9.LIZJ(aweme, "click", enterFrom, tabName, map);
                if (z) {
                    C2253641D2p.LIZIZ.LJJLIL(c2253531D2eLIZJ);
                } else {
                    C2253641D2p.LIZIZ.LJJIIZ(c2253531D2eLIZJ, "click_share_button");
                }
                return Unit.INSTANCE;
            }
        }, 41));
    }

    public static void LIZIZ(final Context context, final Aweme aweme, final String enterFrom, final String tabName, final Map map, final boolean z) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        SocialLog socialLog = SocialLog.LIZ;
        socialLog.LIZLLL("FamiliarRecommendPresenter", "doRecommendWithLoginCheck exp group");
        if (AccountProxyService.userService().isLogin()) {
            LIZ(new ALambdaS22S2200000_24(aweme, (Aweme) enterFrom, tabName, (String) map, (Map<String, String>) 1), z, aweme, enterFrom, tabName, map);
            return;
        }
        socialLog.LIZLLL("FamiliarRecommendPresenter", "doForward2StoryWithLoginCheck unLogin");
        C2253641D2p.LIZIZ.LJJJJIZL(LIZJ(aweme, "unlogin_click", enterFrom, tabName, map));
        AccountProxyService.showLogin(context, enterFrom, "click_recommend", null, new AccountProxyService.OnLoginCallback() { // from class: com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendChannelUtils$doRecommendWithLoginCheck$2
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                boolean zLIZ = C1090380eN7.LIZ(aweme, enterFrom);
                SocialLog socialLog2 = SocialLog.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("doForward2StoryWithLoginCheck afterLogin shouldShow = ");
                sb.append(zLIZ);
                socialLog2.LIZLLL("FamiliarRecommendPresenter", StringBuilderCache.release(sb));
                if (zLIZ) {
                    Aweme aweme2 = aweme;
                    String str = enterFrom;
                    String str2 = tabName;
                    Map<String, String> map2 = map;
                    C1090400eN9.LIZ(new ALambdaS22S2200000_24(aweme2, (Aweme) str, str2, (String) map2, (Map<String, String>) 2), z, aweme2, str, str2, map2);
                    return;
                }
                Context context2 = context;
                if (context2 == null) {
                    return;
                }
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context2, "暂不支持推荐", null, null, 0, false, null, false, 252, null);
            }
        });
    }
}
