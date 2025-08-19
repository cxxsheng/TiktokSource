package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.coroutines.CoroutinesUitlsKt;
import com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase;
import com.bytedance.ies.ugc.aha.util.coroutines.ResultKt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.lvideo.filter.utils.RetorfitUtilsKt;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LVTBaseResponse;
import com.ss.android.ugc.aweme.lvideo.theater.guide.TheaterGuideApi;
import com.ss.android.ugc.aweme.lvideo.theater.guide.TheaterGuideComponent$sendAdd$2;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS13S2200000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* renamed from: X.09L7, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09L7 {
    public static final C09L7 LIZ = new C09L7();
    public static final Lazy LIZIZ;
    public static final C09L9 LIZJ;
    public static final C09L8 LIZLLL;
    public static boolean LJ;

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09L9] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.09L8] */
    static {
        Lazy lazyLIZ = RetorfitUtilsKt.LIZ(TheaterGuideApi.class);
        LIZIZ = lazyLIZ;
        final TheaterGuideApi theaterGuideApi = (TheaterGuideApi) lazyLIZ.getValue();
        LIZJ = new FlowUseCase<Unit, TheaterGuideApi.Response>(theaterGuideApi) { // from class: X.09L9
            public final TheaterGuideApi LIZIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
                Intrinsics.checkNotNullParameter(theaterGuideApi, "api");
                this.LIZIZ = theaterGuideApi;
            }

            @Override // com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase
            public final Flow<C09I5<TheaterGuideApi.Response>> LIZ(Unit parameters) {
                Intrinsics.checkNotNullParameter(parameters, "parameters");
                return ResultKt.LIZ(this.LIZIZ.getTheaterFunctionStatus());
            }
        };
        final TheaterGuideApi theaterGuideApi2 = (TheaterGuideApi) lazyLIZ.getValue();
        LIZLLL = new FlowUseCase<Boolean, LVTBaseResponse>(theaterGuideApi2) { // from class: X.09L8
            public final TheaterGuideApi LIZIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
                Intrinsics.checkNotNullParameter(theaterGuideApi2, "api");
                this.LIZIZ = theaterGuideApi2;
            }

            @Override // com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase
            public final Flow<C09I5<LVTBaseResponse>> LIZ(Boolean bool) {
                return ResultKt.LIZ(this.LIZIZ.addShowCenter(bool.booleanValue()));
            }
        };
    }

    public static Keva LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lvideo_theater_guide_");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    public static void LIZJ(FragmentActivity activity, String previousPage, boolean z, String enterFrom) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        LJ = true;
        CoroutinesUitlsKt.LIZIZ(FlowKt.onEach(ResultKt.LJI(LIZLLL.LIZIZ(Boolean.valueOf(z)), AFLambdaS356S0000000_4.get$arr$(429)), new TheaterGuideComponent$sendAdd$2(previousPage, enterFrom, null)), LifecycleOwnerKt.getLifecycleScope(activity));
    }

    public static void LIZIZ(C09LA callback, FragmentActivity activity, String previousPage, String enterFrom) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (AccountProxyService.userService().isLogin() && LIZ().getBoolean("theater_page_show_guide", true)) {
            CoroutinesUitlsKt.LIZIZ(ResultKt.LJFF(ResultKt.LJI(LIZJ.LIZIZ(Unit.INSTANCE), new ALambdaS13S2200000_2(callback, activity, previousPage, enterFrom, 2)), new ALambdaS886S0100000_2(callback, 289)), LifecycleOwnerKt.getLifecycleScope(activity));
        } else {
            callback.LIZIZ(false);
        }
    }
}
