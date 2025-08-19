package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.shopping.searchsimilar.api.SimilarProductApi;
import com.bytedance.android.shopping.searchsimilar.view.SearchSimilarAuthorizationDialog;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D2i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C336850D2i {
    public static final C336850D2i LIZ = new C336850D2i();
    public static boolean LIZIZ;

    public static void LIZ(Context context, boolean z) {
        Observable<CommerceBaseResponse> observableUpdateShowSimilarProductGuide;
        Observable<CommerceBaseResponse> observableSubscribeOn;
        Observable<CommerceBaseResponse> observableObserveOn;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SimilarProductAuthorizationManager_showAuthorizationDialog_handler");
        final SearchSimilarAuthorizationDialog searchSimilarAuthorizationDialog = new SearchSimilarAuthorizationDialog(context, z);
        transmitHandler.postDelayed(new Runnable() { // from class: X.0D2l
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(searchSimilarAuthorizationDialog);
            }
        }, 100L);
        SimilarProductApi.LIZ.getClass();
        SimilarProductApi similarProductApi = C336840D2h.LIZIZ;
        if (similarProductApi != null && (observableUpdateShowSimilarProductGuide = similarProductApi.updateShowSimilarProductGuide()) != null && (observableSubscribeOn = observableUpdateShowSimilarProductGuide.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            observableObserveOn.subscribe(new Observer<CommerceBaseResponse>() { // from class: X.0D2j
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
                public final void onNext(CommerceBaseResponse t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                }
            });
        }
        LIZIZ = false;
    }
}
