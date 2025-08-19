package X;

import Y.AConsumerS135S0100000_48;
import Y.AFunctionS479S0100000_48;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.jedi.aweme.AwemeListApi;
import com.ss.android.ugc.aweme.profile.viewmodel.MediaPlayletListViewModel;
import io.reactivex.Observable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dcg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2263991Dcg {
    public static Observable LIZIZ(String str, String str2, boolean z) {
        String str3 = str2;
        if (MediaPlayletListViewModel.c == null) {
            AwemeListApi.LIZ.getClass();
            MediaPlayletListViewModel.c = C2264011Dci.LIZ();
        }
        if (str3 == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sec_uid == null, uid = ");
            sb.append(str);
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        }
        AwemeListApi awemeListApi = MediaPlayletListViewModel.c;
        if (awemeListApi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAwemeListApi");
            awemeListApi = null;
        }
        if (str3 == null) {
            str3 = "";
        }
        Observable observableDoOnDispose = awemeListApi.getMediaPlayletList(str, str3, 15, 0L, C1233740i6L.LIZ(), z, true).subscribeOn(Schedulers.io()).flatMap(new AFunctionS479S0100000_48((Function1) AFLambdaS407S0000000_48.get$arr$(141), 30)).doOnError(new AConsumerS135S0100000_48((Function1) AFLambdaS405S0000000_46.get$arr$(263), 85)).doOnDispose(new Action() { // from class: X.1Dck
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableDoOnDispose, "doOnDispose(...)");
        return observableDoOnDispose;
    }

    public static Observable LIZ(String str, String str2, boolean z) {
        String str3 = str;
        if (MediaPlayletListViewModel.c == null) {
            AwemeListApi.LIZ.getClass();
            MediaPlayletListViewModel.c = C2264011Dci.LIZ();
        }
        MediaPlayletListViewModel.d = z;
        if (str3 == null) {
            CrashlyticsWrapper.log("uid == null");
        }
        if (str2 == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sec_uid == null, uid = ");
            sb.append(str3);
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        }
        MediaPlayletListViewModel.e = true;
        AwemeListApi awemeListApi = MediaPlayletListViewModel.c;
        if (awemeListApi == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAwemeListApi");
            awemeListApi = null;
        }
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        if (str2 != null) {
            str4 = str2;
        }
        Observable observableDoOnDispose = awemeListApi.getMediaPlayletList(str3, str4, 15, 0L, C1233740i6L.LIZ(), MediaPlayletListViewModel.d, false).subscribeOn(Schedulers.io()).flatMap(new AFunctionS479S0100000_48((Function1) AFLambdaS407S0000000_48.get$arr$(139), 30)).doOnError(new AConsumerS135S0100000_48((Function1) AFLambdaS407S0000000_48.get$arr$(140), 85)).doOnDispose(new Action() { // from class: X.1Dcj
            @Override // io.reactivex.functions.Action
            public final void run() {
                MediaPlayletListViewModel.e = false;
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableDoOnDispose, "doOnDispose(...)");
        return observableDoOnDispose;
    }
}
