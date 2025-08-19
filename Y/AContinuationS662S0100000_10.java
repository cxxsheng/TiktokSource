package Y;

import X.C0I8Q;
import X.C1552080qNn;
import X.C1CGQ;
import X.C459680Htb;
import X.C465310I6k;
import X.C465650I7s;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.aweme.storage.CompatJobService;
import com.aweme.storage.EnlargeJobService;
import com.aweme.storage.JobService;
import com.aweme.storage.autoclean.BackgroundCleanProgressOpt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.prefetchv2.INetworkExecutor;
import com.bytedance.ies.bullet.prefetchv2.PrefetchConfigKt;
import com.bytedance.ies.tools.prefetch.INetworkExecutor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.net.NetWorkStateReceiver;
import com.ss.android.ugc.aweme.experiment.BrowseHistoryOpt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class AContinuationS662S0100000_10 implements Continuation {
    public final int $t;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            case 5:
                return then$5(this, task);
            case 6:
                return then$6(this, task);
            case 7:
                return then$7(this, task);
            case 8:
                return then$8(this, task);
            case 9:
                return then$9(this, task);
            case 10:
                return then$10(this, task);
            case 11:
                return then$11(this, task);
            default:
                return null;
        }
    }

    public AContinuationS662S0100000_10(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$2(AContinuationS662S0100000_10 aContinuationS662S0100000_10, Task task) {
        if (!BackgroundCleanProgressOpt.LIZ()) {
            C1CGQ.LJIILLIIL((CompatJobService) aContinuationS662S0100000_10.l0);
            return null;
        }
        return null;
    }

    public static final Object then$3(AContinuationS662S0100000_10 aContinuationS662S0100000_10, Task task) {
        ((EnlargeJobService) aContinuationS662S0100000_10.l0).stopSelf();
        return null;
    }

    public static final Object then$4(AContinuationS662S0100000_10 aContinuationS662S0100000_10, Task task) {
        ((JobService) aContinuationS662S0100000_10.l0).stopSelf();
        return null;
    }

    public static final Object then$5(AContinuationS662S0100000_10 aContinuationS662S0100000_10, Task task) {
        if (!BackgroundCleanProgressOpt.LIZ()) {
            C1CGQ.LJIILLIIL((JobService) aContinuationS662S0100000_10.l0);
            return null;
        }
        return null;
    }

    public static final Object then$0(AContinuationS662S0100000_10 aContinuationS662S0100000_10, Task task) {
        if (((NetWorkStateReceiver) aContinuationS662S0100000_10.l0).LIZIZ && NetWorkStateReceiver.LIZJ) {
            EventBusWrapper.post(new C459680Htb());
            return null;
        }
        EventBusWrapper.post(new C459680Htb());
        return null;
    }

    public static final Object then$1(AContinuationS662S0100000_10 aContinuationS662S0100000_10, Task task) {
        if (Intrinsics.areEqual(task.getResult(), Boolean.TRUE)) {
            ((Runnable) aContinuationS662S0100000_10.l0).run();
        }
        return Unit.INSTANCE;
    }

    public static final Object then$11(AContinuationS662S0100000_10 aContinuationS662S0100000_10, Task task) {
        INetworkExecutor.Callback callback = (INetworkExecutor.Callback) aContinuationS662S0100000_10.l0;
        INetworkExecutor.HttpResponse httpResponse = new INetworkExecutor.HttpResponse();
        httpResponse.LIZ = (byte[]) ((Pair) task.getResult()).getFirst();
        httpResponse.setHeaderMap((Map) ((Pair) task.getResult()).getSecond());
        callback.onRequestSucceed(httpResponse);
        return Unit.INSTANCE;
    }

    public static final Object then$10(AContinuationS662S0100000_10 aContinuationS662S0100000_10, Task task) {
        C1552080qNn c1552080qNn;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        C465310I6k c465310I6k = (C465310I6k) task.getResult();
        if (c465310I6k != null && (c1552080qNn = c465310I6k.LIZIZ) != null && (jSONObject = c1552080qNn.LIZ) != null) {
            INetworkExecutor.Callback callback = (INetworkExecutor.Callback) aContinuationS662S0100000_10.l0;
            Object objOpt = jSONObject.opt("code");
            if ((objOpt instanceof Integer) && 1 == ((Number) objOpt).intValue()) {
                INetworkExecutor.HttpResponse httpResponse = new INetworkExecutor.HttpResponse();
                byte[] bytes = jSONObject.opt("response").toString().getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                httpResponse.LIZ = bytes;
                Object objOpt2 = jSONObject.opt("headers");
                if (objOpt2 != null) {
                    jSONObject2 = FormatExtensionKtKt.toJSONObject(objOpt2);
                } else {
                    jSONObject2 = null;
                }
                httpResponse.setHeaderMap(PrefetchConfigKt.toStringMap(jSONObject2));
                callback.onRequestSucceed(httpResponse);
            } else {
                callback.onRequestFailed(new Exception(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
                return null;
            }
        }
        return null;
    }

    public static final Object then$6(AContinuationS662S0100000_10 aContinuationS662S0100000_10, Task task) {
        C0I8Q c0i8q = (C0I8Q) aContinuationS662S0100000_10.l0;
        if (!task.isFaulted() && !task.isCancelled()) {
            try {
                JSONObject jSONObject = new JSONObject((String) task.getResult());
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                if (jSONObject.optInt("code") == 0) {
                    c0i8q.u0(jSONObjectOptJSONObject.optString("file_id"), jSONObjectOptJSONObject.optString("ticket_url"));
                } else {
                    c0i8q.t0();
                }
                return null;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sen44.sen45", "lam17sen2fil10", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                c0i8q.t0();
                return null;
            }
        }
        c0i8q.t0();
        return null;
    }

    public static final Object then$7(AContinuationS662S0100000_10 aContinuationS662S0100000_10, Task task) {
        C1552080qNn c1552080qNn;
        JSONObject jSONObject;
        C465650I7s.LIZ.getClass();
        C465310I6k c465310I6k = (C465310I6k) task.getResult();
        if (c465310I6k != null && (c1552080qNn = c465310I6k.LIZIZ) != null && (jSONObject = c1552080qNn.LIZ) != null) {
            INetworkExecutor.Callback callback = (INetworkExecutor.Callback) aContinuationS662S0100000_10.l0;
            Object objOpt = jSONObject.opt("code");
            if ((objOpt instanceof Integer) && 1 == ((Number) objOpt).intValue()) {
                INetworkExecutor.HttpResponse httpResponse = new INetworkExecutor.HttpResponse();
                byte[] bytes = jSONObject.opt("response").toString().getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                httpResponse.setBody(bytes);
                httpResponse.setHeaderMap(new HashMap());
                callback.onRequestSucceed(httpResponse);
            }
        }
        return null;
    }

    public static final Object then$8(AContinuationS662S0100000_10 aContinuationS662S0100000_10, Task task) {
        C1552080qNn c1552080qNn;
        JSONObject jSONObject;
        C465650I7s.LIZ.getClass();
        C465310I6k c465310I6k = (C465310I6k) task.getResult();
        if (c465310I6k != null && (c1552080qNn = c465310I6k.LIZIZ) != null && (jSONObject = c1552080qNn.LIZ) != null) {
            INetworkExecutor.Callback callback = (INetworkExecutor.Callback) aContinuationS662S0100000_10.l0;
            Object objOpt = jSONObject.opt("code");
            if ((objOpt instanceof Integer) && 1 == ((Number) objOpt).intValue()) {
                INetworkExecutor.HttpResponse httpResponse = new INetworkExecutor.HttpResponse();
                byte[] bytes = jSONObject.opt("response").toString().getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                httpResponse.setBody(bytes);
                httpResponse.setHeaderMap(new HashMap());
                callback.onRequestSucceed(httpResponse);
            }
        }
        return null;
    }

    public static final Object then$9(AContinuationS662S0100000_10 aContinuationS662S0100000_10, Task task) {
        C1552080qNn c1552080qNn;
        final JSONObject jSONObject;
        JSONObject jSONObject2;
        C465310I6k c465310I6k = (C465310I6k) task.getResult();
        if (c465310I6k != null && (c1552080qNn = c465310I6k.LIZIZ) != null && (jSONObject = c1552080qNn.LIZ) != null) {
            INetworkExecutor.Callback callback = (INetworkExecutor.Callback) aContinuationS662S0100000_10.l0;
            Object objOpt = jSONObject.opt("code");
            if ((objOpt instanceof Integer) && 1 == ((Number) objOpt).intValue()) {
                if (((Boolean) BrowseHistoryOpt.LIZ.getValue()).booleanValue()) {
                    Task.callInBackground(new Callable() { // from class: X.02S9
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            JSONObject jSONObject3;
                            byte[] bytes = jSONObject.opt("response").toString().getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            Object objOpt2 = jSONObject.opt("headers");
                            if (objOpt2 != null) {
                                jSONObject3 = FormatExtensionKtKt.toJSONObject(objOpt2);
                            } else {
                                jSONObject3 = null;
                            }
                            return new Pair(bytes, PrefetchConfigKt.toStringMap(jSONObject3));
                        }
                    }).continueWith(new AContinuationS662S0100000_10(callback, 11), Task.UI_THREAD_EXECUTOR);
                } else {
                    INetworkExecutor.HttpResponse httpResponse = new INetworkExecutor.HttpResponse();
                    byte[] bytes = jSONObject.opt("response").toString().getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    httpResponse.LIZ = bytes;
                    Object objOpt2 = jSONObject.opt("headers");
                    if (objOpt2 != null) {
                        jSONObject2 = FormatExtensionKtKt.toJSONObject(objOpt2);
                    } else {
                        jSONObject2 = null;
                    }
                    httpResponse.setHeaderMap(PrefetchConfigKt.toStringMap(jSONObject2));
                    callback.onRequestSucceed(httpResponse);
                    return null;
                }
            } else {
                callback.onRequestFailed(new Exception(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
                return null;
            }
        }
        return null;
    }
}
