package X;

import X.C10LV;
import Y.AConsumerS125S0100000_38;
import Y.AFunctionS470S0100000_38;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feedliveshare.screen.api.IFeedLiveShareProfileApi;
import com.ss.android.ugc.aweme.feedliveshare.screen.bean.FlsMediaMixList;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10LV, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10LV {
    public static Observable LIZ(final String userId, final String secUserId, final Long l, long j, int i) {
        int i2;
        long j2 = j;
        if ((i & 8) != 0) {
            i2 = 15;
        } else {
            i2 = 0;
        }
        if ((i & 16) != 0) {
            j2 = 0;
        }
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        IFeedLiveShareProfileApi iFeedLiveShareProfileApi = C414110G5m.LIZ;
        Observable observableDoOnError = C414110G5m.LIZ.getMediaMixList(userId, secUserId, i2, j2, l, 1).subscribeOn(Schedulers.io()).flatMap(new AFunctionS470S0100000_38(new Function1<FlsMediaMixList, ObservableSource<? extends FlsMediaMixList>>() { // from class: com.ss.android.ugc.aweme.feedliveshare.screen.viewmodel.MediaMixListViewModel$Companion$mixListOfFirstPage$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ ObservableSource<? extends FlsMediaMixList> invoke(FlsMediaMixList flsMediaMixList) {
                FlsMediaMixList it = flsMediaMixList;
                Intrinsics.checkNotNullParameter(it, "it");
                List<MixStruct> listLJJLIIIJLJLI = it.LJJLIIIJLJLI();
                if ((listLJJLIIIJLJLI == null || listLJJLIIIJLJLI.isEmpty()) && it.getHasMore() == 1) {
                    return C10LV.LIZ(userId, secUserId, l, it.getCursor(), 8);
                }
                Observable observableJust = Observable.just(it);
                Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                return observableJust;
            }
        }, 13)).doOnError(new AConsumerS125S0100000_38((Function1) AFLambdaS383S0000000_25.get$arr$(346), 67));
        Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
        return observableDoOnError;
    }
}
