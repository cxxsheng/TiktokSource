package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.api.response.CommonRequestResponse;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.openplatform.entity.CheckUserTicket;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0VcW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C805810VcW<T> implements SingleOnSubscribe {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ String LIZJ;

    public C805810VcW(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }

    @Override // io.reactivex.SingleOnSubscribe
    public final void subscribe(final SingleEmitter<CheckUserTicket> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        HashMap map = new HashMap();
        String str = this.LIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        map.put("user_ticket", str);
        String str3 = this.LIZIZ;
        if (str3 != null) {
            str2 = str3;
        }
        map.put("openid", str2);
        map.put("client_key", this.LIZJ);
        BDAccountDelegate.getCommonRequestProxy().LJI("/passport/auth/check_bind_user_ticket/", map, new AbsApiCall<CommonRequestResponse>() { // from class: X.0VcV
            @Override // com.bytedance.sdk.account.api.call.AbsApiCall
            public final void onResponse(BaseApiResponse baseApiResponse) {
                JSONObject jSONObject = null;
                if (baseApiResponse != null) {
                    try {
                        jSONObject = baseApiResponse.result;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.n.PassportAuthApi$checkUserTicket$1$1", "ores1", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
                CheckUserTicket checkUserTicket = (CheckUserTicket) GsonUtil.fromJson(String.valueOf(jSONObject), CheckUserTicket.class);
                if (checkUserTicket != null) {
                    emitter.onSuccess(checkUserTicket);
                    return;
                }
                emitter.onError(new Exception("parse response error"));
            }
        });
    }
}
