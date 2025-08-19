package X;

import Y.AConsumerS109S0100000_22;
import android.content.SharedPreferences;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.performance.hprof.api.ILiveCrashApi;
import com.bytedance.apm.ApmContext;
import com.bytedance.services.apm.api.IFileUploadCallback;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS250S0300000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0aDQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930610aDQ implements InterfaceC445590HSo {
    public volatile SharedPreferences LIZIZ;
    public final CompositeDisposable LIZ = new CompositeDisposable();
    public final C930620aDR LIZJ = new Object() { // from class: X.0aDR
    };

    @Override // X.InterfaceC445590HSo
    public final void LIZ(File file, IFileUploadCallback callback) throws JSONException {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JSONObject jSONObject = new JSONObject();
        Map<String, String> queryParamsMap = ApmContext.getQueryParamsMap();
        if (queryParamsMap != null) {
            for (Map.Entry<String, String> entry : queryParamsMap.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        RxUtilKt.LIZIZ(((ILiveCrashApi) LiveClient.get().getService(ILiveCrashApi.class)).getUploadInfo(1).timeout(C1820006xn.LIZ.getValue().intValue(), TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS250S0300000_27(this, file, callback, 0), 113), new AConsumerS109S0100000_22((Function1) AFLambdaS356S0000000_4.get$arr$(115), 113)), this.LIZ);
    }
}
