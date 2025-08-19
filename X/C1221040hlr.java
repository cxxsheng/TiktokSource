package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.local.JSONParseException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.net.MusicTypeAdapterFactory;
import com.ss.android.ugc.aweme.net.UserTypeAdapterFactory;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;

/* renamed from: X.0hlr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1221040hlr<T> implements InterfaceC535700Ksv<T> {
    public static final Gson LIZJ;
    public final Class<T> LIZ;
    public final boolean LIZIZ;

    static {
        GsonBuilder gsonBuilderCreateAdapterGsonBuilder = JsonParseUtils.createAdapterGsonBuilder();
        gsonBuilderCreateAdapterGsonBuilder.registerTypeAdapterFactory(new MusicTypeAdapterFactory());
        gsonBuilderCreateAdapterGsonBuilder.registerTypeAdapterFactory(new UserTypeAdapterFactory());
        LIZJ = gsonBuilderCreateAdapterGsonBuilder.create();
    }

    public C1221040hlr(Class<T> cls) {
        this.LIZ = cls;
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [T, com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.base.api.ModelChecker] */
    @Override // X.InterfaceC535700Ksv
    public final T LIZ(Object obj) {
        T t2;
        BaseResponse.class.isAssignableFrom(this.LIZ);
        try {
            if (this.LIZIZ) {
                t2 = (T) GsonProvider.CC.get().getGson().fromJson(obj.toString(), (Class) this.LIZ);
            } else {
                t2 = (T) LIZJ.fromJson(obj.toString(), (Class) this.LIZ);
            }
            if (!(t2 instanceof BaseResponse)) {
                return t2;
            }
            try {
                ?? r1 = (T) ((BaseResponse) t2);
                r1.checkValid();
                return r1;
            } catch (ApiServerException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.api.api13", "pa", "com/ss/android/ugc/aweme/base/api/exceptions/server/ApiServerException", ProfileManager.VERSION);
                throw e;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ap.api.api13", "pa", "java/lang/Throwable", ProfileManager.VERSION);
                throw new ApiException(-1, th);
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ap.api.api13", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            throw new JSONParseException(th2);
        }
    }

    public C1221040hlr(Class cls, int i) {
        this.LIZ = cls;
        this.LIZIZ = true;
    }
}
