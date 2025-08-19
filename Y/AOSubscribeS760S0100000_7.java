package Y;

import X.C327800CmN;
import X.C328040Cml;
import X.C329050CoO;
import X.C329070CoQ;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.shopping.slice.action.AsyncFetchDataApi;
import com.bytedance.android.shopping.slice.action.PDPFetchDataApi;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class AOSubscribeS760S0100000_7 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<JSONObject> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public AOSubscribeS760S0100000_7(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void subscribe$0(AOSubscribeS760S0100000_7 aOSubscribeS760S0100000_7, ObservableEmitter emitter) {
        Object objCreateFailure;
        Call<String> callFetchGet;
        SsResponse<String> ssResponseExecute;
        String strBody;
        JSONObject jSONObjectOrNull;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C329050CoO c329050CoO = (C329050CoO) aOSubscribeS760S0100000_7.l0;
        try {
            if (Intrinsics.areEqual(c329050CoO.LJI(), Boolean.TRUE)) {
                String strLJ = c329050CoO.LJ();
                if (strLJ != null) {
                    AsyncFetchDataApi.LIZ.getClass();
                    AsyncFetchDataApi asyncFetchDataApi = C329070CoQ.LIZIZ;
                    if (asyncFetchDataApi != null) {
                        callFetchGet = asyncFetchDataApi.fetchPost(strLJ, c329050CoO.LIZLLL());
                        if (callFetchGet == null && (ssResponseExecute = callFetchGet.execute()) != null && (strBody = ssResponseExecute.body()) != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(strBody)) != null) {
                            emitter.onNext(jSONObjectOrNull);
                            objCreateFailure = Unit.INSTANCE;
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                }
                objCreateFailure = Boolean.valueOf(emitter.tryOnError(new Throwable("empty response error !")));
                Result.m1866constructorimpl(objCreateFailure);
            } else {
                String strLJ2 = c329050CoO.LJ();
                if (strLJ2 != null) {
                    AsyncFetchDataApi.LIZ.getClass();
                    AsyncFetchDataApi asyncFetchDataApi2 = C329070CoQ.LIZIZ;
                    if (asyncFetchDataApi2 != null) {
                        callFetchGet = asyncFetchDataApi2.fetchGet(strLJ2, c329050CoO.LIZLLL());
                        if (callFetchGet == null) {
                        }
                    }
                }
                objCreateFailure = Boolean.valueOf(emitter.tryOnError(new Throwable("empty response error !")));
                Result.m1866constructorimpl(objCreateFailure);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sl.act1.AsyncFetchDataActionHandler$onHandle$1$1$1$3$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            emitter.tryOnError(thM1869exceptionOrNullimpl);
        }
    }

    public static final void subscribe$1(AOSubscribeS760S0100000_7 aOSubscribeS760S0100000_7, ObservableEmitter emitter) {
        Object objCreateFailure;
        Call<String> callFetchGet;
        SsResponse<String> ssResponseExecute;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C327800CmN c327800CmN = (C327800CmN) aOSubscribeS760S0100000_7.l0;
        try {
            if (Intrinsics.areEqual(c327800CmN.LIZJ(), Boolean.TRUE)) {
                String strLIZIZ = c327800CmN.LIZIZ();
                if (strLIZIZ != null) {
                    PDPFetchDataApi.LIZ.getClass();
                    PDPFetchDataApi pDPFetchDataApi = C328040Cml.LIZIZ;
                    if (pDPFetchDataApi != null) {
                        callFetchGet = pDPFetchDataApi.fetchPost(strLIZIZ, c327800CmN.LIZ());
                        if (callFetchGet == null && (ssResponseExecute = callFetchGet.execute()) != null) {
                            emitter.onNext(ssResponseExecute);
                            objCreateFailure = Unit.INSTANCE;
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                }
                objCreateFailure = Boolean.valueOf(emitter.tryOnError(new Throwable("empty response error !")));
                Result.m1866constructorimpl(objCreateFailure);
            } else {
                String strLIZIZ2 = c327800CmN.LIZIZ();
                if (strLIZIZ2 != null) {
                    PDPFetchDataApi.LIZ.getClass();
                    PDPFetchDataApi pDPFetchDataApi2 = C328040Cml.LIZIZ;
                    if (pDPFetchDataApi2 != null) {
                        callFetchGet = pDPFetchDataApi2.fetchGet(strLIZIZ2, c327800CmN.LIZ());
                        if (callFetchGet == null) {
                        }
                    }
                }
                objCreateFailure = Boolean.valueOf(emitter.tryOnError(new Throwable("empty response error !")));
                Result.m1866constructorimpl(objCreateFailure);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sl.act1.PDPFetchActionHandler$onHandle$1$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            emitter.tryOnError(thM1869exceptionOrNullimpl);
        }
    }
}
