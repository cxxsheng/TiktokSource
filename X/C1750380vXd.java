package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.api.CreatorFansGroupApi;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.ImApi;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* renamed from: X.0vXd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1750380vXd {
    public static final ImApi LIZ = (ImApi) C1831510xeU.LIZIZ(ImApi.class, Constants.LIZ, new ArrayList());

    public static void LIZIZ(BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter, final boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is_x_installed: ");
        sb.append(z);
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (!C568800MCl.LJ() || PlatformAbility.LIZIZ.getSecurityCompliance().isTeenModeON() || Boolean.valueOf(z).equals(IMKevaConfig.get().isXInstalled())) {
            return;
        }
        IMKevaConfig.get().setXInstalled(z);
        Single.fromObservable(LIZ.reportXInstall((String) BDNetworkTagManager.getInstance().buildBDNetworkTag(bDNetworkTagContextProviderAdapter).second, z ? 1 : 0)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.08mU
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable disposable) {
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable th) {
                String message;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("reportXInstall ");
                sb2.append(z);
                sb2.append(" failed: ");
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = "";
                }
                sb2.append(message);
                CrashlyticsWrapper.log(StringBuilderCache.release(sb2));
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(BaseResponse baseResponse) {
                Object objValueOf;
                BaseResponse baseResponse2 = baseResponse;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("reportXInstall ");
                sb2.append(z);
                sb2.append(" success: ");
                if (baseResponse2 != null) {
                    objValueOf = Integer.valueOf(baseResponse2.status_code);
                } else {
                    objValueOf = "";
                }
                sb2.append(objValueOf);
                CrashlyticsWrapper.log(StringBuilderCache.release(sb2));
            }
        });
    }

    public static void LIZ(WeakHandler weakHandler, final long j, int i, final String str, final String str2) {
        final int fansCount = C0FQE.LIZIZ().getFansCount();
        C1008460cEz.LIZIZ().LIZ(weakHandler, new Callable() { // from class: X.0vXz
            @Override // java.util.concurrent.Callable
            public final Object call() {
                try {
                    CreatorFansGroupApi api = CreatorFansGroupApi.CC.getAPI();
                    Long lValueOf = Long.valueOf(j);
                    String str3 = str;
                    Integer numValueOf = Integer.valueOf(fansCount);
                    ImApi imApi = C1750380vXd.LIZ;
                    return api.getSelfFansGroup(lValueOf, str3, numValueOf, "[\"13\",\"18\"]", str2, null).get();
                } catch (ExecutionException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ImApiUtil$4", "cal", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                    throw C1292670jdO.LIZ(e);
                }
            }
        }, i);
    }
}
