package X;

import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.main.privacydialog.PrivacyPolicyApi;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0elC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1105310elC {
    public static final PrivacyPolicyApi LIZ;
    public static final CopyOnWriteArrayList<InterfaceC1105320elD> LIZIZ;

    static {
        PrivacyPolicyApi.LIZ.getClass();
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(PrivacyPolicyApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (PrivacyPolicyApi) objCreate;
        LIZIZ = new CopyOnWriteArrayList<>();
    }

    @JvmStatic
    public static final void LIZ(int i, BDNetworkTagContextProviderAdapter provider, String enterFrom) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        LIZIZ(provider, i, enterFrom, CollectionsKt__CollectionsJVMKt.listOf(1));
    }

    @JvmStatic
    public static final void LIZIZ(BDNetworkTagContextProviderAdapter provider, int i, String enterFrom, List vids) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(vids, "vids");
        String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(provider).second;
        Iterator<InterfaceC1105320elD> it = LIZIZ.iterator();
        while (it.hasNext()) {
            InterfaceC1105320elD next = it.next();
            Intrinsics.checkNotNull(str);
            next.onReport();
        }
        PrivacyPolicyApi privacyPolicyApi = LIZ;
        Intrinsics.checkNotNull(str);
        privacyPolicyApi.reportPrivacyPolicyStatistics(str, i, enterFrom, CollectionsKt___CollectionsKt.joinToString$default(vids, null, null, null, 0, null, null, 63, null)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<BaseResponse>() { // from class: X.02Lg
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onNext(BaseResponse t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
            }
        });
    }
}
