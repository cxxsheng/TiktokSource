package X;

import Y.ACallableS425S0100000_38;
import android.content.Context;
import android.os.Handler;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.ies.popviewmanager.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.update.RequestListenerWrapper;
import com.ss.android.ugc.aweme.update.UpdateCheckApi;
import com.ss.android.ugc.aweme.update.UpdateInfoModel;
import com.ss.android.ugc.aweme.update.UpdateLogKt;
import com.ss.android.ugc.aweme.update.UpdateManager;
import com.ss.android.ugc.aweme.update.ab.UpdateCheckApiDownloadingExp;
import com.ss.android.ugc.aweme.update.storage.UpdateApkInfoManager;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS115S1000000_20;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12GW, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12GW {
    public static final ConcurrentHashMap<String, Boolean> LIZ = new ConcurrentHashMap<>();
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    public static RequestListenerWrapper LIZ(IBDNetworkTagContextProvider provider, final C12F1 requestScene, boolean z, String str, String str2, String str3, InterfaceC19765812Ez interfaceC19765812Ez) {
        Observable<UpdateInfoModel> observableSubscribeOn;
        Observable<UpdateInfoModel> observableObserveOn;
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(requestScene, "requestScene");
        if (!NetworkUtils.isNetworkAvailableFast(AppContextManager.INSTANCE.getApplicationContext())) {
            if (interfaceC19765812Ez != null) {
                interfaceC19765812Ez.LIZ(new Throwable("net work error."));
            }
            CommonUtilsKt.LIZ(new ALambdaS115S1000000_20(str, 4));
            return null;
        }
        if (LIZIZ.get() && ((Boolean) UpdateCheckApiDownloadingExp.LIZ.getValue()).booleanValue()) {
            if (interfaceC19765812Ez != null) {
                interfaceC19765812Ez.LIZ(new Throwable("apk is downloading."));
            }
            final int i = R.string.__res_0x7f11b53e;
            CommonUtilsKt.LIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.update.CommonUpdateCheckRequestKt$showToast$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    IDuxToastOperation iDuxToastOperationMakeShowSystemToast$default = DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, applicationContext, applicationContext.getString(i), null, null, 0, false, null, false, 252, null);
                    if (iDuxToastOperationMakeShowSystemToast$default != null) {
                        iDuxToastOperationMakeShowSystemToast$default.makeShow(3000, 17);
                    }
                    return Unit.INSTANCE;
                }
            });
            return null;
        }
        ConcurrentHashMap<String, Boolean> concurrentHashMap = LIZ;
        if (concurrentHashMap.containsKey(requestScene.getSceneId())) {
            if (interfaceC19765812Ez != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(requestScene.getSceneId());
                sb.append(" is request ing.");
                interfaceC19765812Ez.LIZ(new Throwable(StringBuilderCache.release(sb)));
            }
            return null;
        }
        concurrentHashMap.put(requestScene.getSceneId(), Boolean.TRUE);
        final RequestListenerWrapper requestListenerWrapper = new RequestListenerWrapper(interfaceC19765812Ez, requestScene, z, str2, str3, AFLambdaS337S0000000_39.get$arr$(CameraPositionConfigMaxFrameSize.DEFAULT), AFLambdaS337S0000000_39.get$arr$(769), new ALambdaS870S0100000_39(requestScene, 527));
        if (requestListenerWrapper.LIZJ) {
            CommonUtilsKt.LIZ(new ALambdaS870S0100000_39(requestListenerWrapper, 529));
        }
        if (requestListenerWrapper.LJFF > 0) {
            ((Handler) requestListenerWrapper.LJIIJJI.getValue()).postDelayed((Runnable) requestListenerWrapper.LJIIL.getValue(), requestListenerWrapper.LJFF);
        }
        UpdateCheckApi.LIZ.getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(requestScene.getSceneId());
        sb2.append(" check update");
        UpdateLogKt.LJI(StringBuilderCache.release(sb2), null);
        UpdateManager updateManager = UpdateManager.LIZ;
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(new Pair("enter_from", requestScene.getSceneId()));
        updateManager.getClass();
        UpdateManager.LJIILLIIL(1, "precheck", mapHashMapOf);
        Observable<UpdateInfoModel> observableLIZ = C19770712Gw.LIZ(C103K.LIZ(), UpdateManager.LIZJ(), provider, 1);
        if (observableLIZ != null && (observableSubscribeOn = observableLIZ.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            observableObserveOn.subscribe(new Observer<UpdateInfoModel>() { // from class: X.12Ey
                public final /* synthetic */ int b = 1;

                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    int iLIZ = C819590Vyk.LIZ(AppContextManager.INSTANCE.getApplicationContext(), e);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(requestScene.getSceneId());
                    sb3.append(" update info fetch error:");
                    sb3.append(iLIZ);
                    sb3.append(" msg:");
                    sb3.append(e.getMessage());
                    UpdateLogKt.LJI(StringBuilderCache.release(sb3), null);
                    HashMap map = new HashMap();
                    map.put("errorCode", String.valueOf(iLIZ));
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    map.put("errorMsg", message);
                    map.put("enter_from", requestScene.getSceneId());
                    UpdateManager updateManager2 = UpdateManager.LIZ;
                    int i2 = this.b;
                    updateManager2.getClass();
                    UpdateManager.LJIILLIIL(i2, "check", map);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    requestListenerWrapper.LIZ(e);
                }

                @Override // io.reactivex.Observer
                public final void onNext(UpdateInfoModel updateInfoModel) {
                    UpdateInfoModel t2 = updateInfoModel;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(requestScene.getSceneId());
                    sb3.append(" update info reach ");
                    UpdateLogKt.LJI(StringBuilderCache.release(sb3), t2.LJJLIIIJLJLI());
                    C19765312Eu c19765312EuLJJLIIIJLJLI = t2.LJJLIIIJLJLI();
                    UpdateManager updateManager2 = UpdateManager.LIZ;
                    int i2 = this.b;
                    HashMap mapHashMapOf2 = MapsKt__MapsKt.hashMapOf(new Pair("enter_from", requestScene.getSceneId()));
                    updateManager2.getClass();
                    UpdateManager.LJIILLIIL(i2, "check", mapHashMapOf2);
                    UpdateApkInfoManager.LIZ.getClass();
                    if (c19765312EuLJJLIIIJLJLI != null) {
                        UpdateApkInfoManager.LIZJ = c19765312EuLJJLIIIJLJLI;
                        Task.callInBackground(new ACallableS425S0100000_38(c19765312EuLJJLIIIJLJLI, 9));
                    }
                    requestListenerWrapper.LIZIZ(c19765312EuLJJLIIIJLJLI);
                }
            });
        }
        return requestListenerWrapper;
    }
}
