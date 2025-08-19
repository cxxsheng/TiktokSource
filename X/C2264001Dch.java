package X;

import X.C2178271A6s;
import X.C2264001Dch;
import Y.AConsumerS135S0100000_48;
import Y.AFunctionS479S0100000_48;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.jedi.aweme.AwemeListApi;
import com.ss.android.ugc.aweme.profile.model.MediaMixList;
import com.ss.android.ugc.aweme.profile.viewmodel.MediaMixListViewModel;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dch, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2264001Dch {
    public static Observable LIZ(final String uid, final String str, String str2, long j, int i) {
        int i2;
        String str3;
        long j2 = j;
        final String str4 = str2;
        if ((i & 4) != 0) {
            str4 = null;
        }
        if ((i & 8) != 0) {
            i2 = 15;
        } else {
            i2 = 0;
        }
        if ((i & 16) != 0) {
            j2 = 0;
        }
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (MediaMixListViewModel.b == null) {
            AwemeListApi.LIZ.getClass();
            MediaMixListViewModel.b = C2264011Dci.LIZ();
        }
        if (str == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sec_uid == null, uid = ");
            sb.append(uid);
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        }
        boolean zAreEqual = Intrinsics.areEqual(uid, AccountProxyService.userService().getCurUserId());
        AwemeListApi awemeListApi = MediaMixListViewModel.b;
        if (awemeListApi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAwemeListApi");
            awemeListApi = null;
        }
        if (str == null) {
            str3 = "";
        } else {
            str3 = str;
        }
        Observable observableDoOnError = awemeListApi.getMediaMixList(uid, str3, i2, j2, str4, C1233740i6L.LIZ(), zAreEqual, "app").subscribeOn(Schedulers.io()).flatMap(new AFunctionS479S0100000_48((Function1) new Function1<MediaMixList, ObservableSource<? extends MediaMixList>>() { // from class: com.ss.android.ugc.aweme.profile.viewmodel.MediaMixListViewModel$Companion$mixListOfFirstPage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ ObservableSource<? extends MediaMixList> invoke(MediaMixList mediaMixList) {
                MediaMixList it = mediaMixList;
                Intrinsics.checkNotNullParameter(it, "it");
                int i3 = it.status_code;
                if (i3 != 0) {
                    C2178271A6s.LIZIZ("enter_compilation_list_monitor", null, null, Integer.valueOf(i3), it.status_msg, it.getLogPb(), 70);
                } else {
                    C2178271A6s.LIZIZ("enter_compilation_list_monitor", null, null, null, null, null, 126);
                }
                List<MixStruct> listLJJLIIIJLJLI = it.LJJLIIIJLJLI();
                if ((listLJJLIIIJLJLI == null || listLJJLIIIJLJLI.isEmpty()) && it.getHasMore() == 1) {
                    return C2264001Dch.LIZ(uid, str, str4, it.getCursor(), 8);
                }
                Observable observableJust = Observable.just(it);
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                return observableJust;
            }
        }, 29)).doOnError(new AConsumerS135S0100000_48((Function1) AFLambdaS405S0000000_46.get$arr$(262), 84));
        Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
        return observableDoOnError;
    }
}
