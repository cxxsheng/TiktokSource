package X;

import Y.AConsumerS182S0000000_19;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceApi;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;

/* renamed from: X.0W5m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C821790W5m {
    public static void LIZ(final String str, final int i, final C821810W5o c821810W5o) {
        ((Face2FaceApi.RealApi) Face2FaceApi.LIZ.create(Face2FaceApi.RealApi.class)).setSetting(str, i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnNext(new Consumer() { // from class: X.0Fy2
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                String str2;
                String str3 = str;
                int i2 = i;
                BaseResponse baseResponse = (BaseResponse) obj;
                if (baseResponse != null && baseResponse.status_code == 0) {
                    BaseResponse.ServerTimeExtra serverTimeExtra = baseResponse.extra;
                    if (serverTimeExtra != null) {
                        str2 = serverTimeExtra.logid;
                    } else {
                        str2 = "";
                    }
                    C2397761Imx.LIZIZ.setSettingChecker().LIZ(new C411480Fy3(str3, String.valueOf(i2), str2));
                }
            }
        }).subscribe(new Consumer() { // from class: X.0W5n
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                boolean z;
                String str2 = str;
                int i2 = i;
                InterfaceC821820W5p interfaceC821820W5p = c821810W5o;
                boolean z2 = false;
                if (str2.equals("shake_status")) {
                    if (i2 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("shake_settings, Face2FaceSettingDialogFragment switch, update kv=");
                    sb.append(z);
                    ALog.i("f2f_shake", StringBuilderCache.release(sb));
                    C1465205hf.LIZLLL.LIZLLL(Integer.valueOf(i2), AccountProxyService.userService().getCurUserId());
                    if (i2 == 0) {
                        z2 = true;
                    }
                    EventBusWrapper.post(new C1465305hg(z2));
                    return;
                }
                if (!str2.equals("shake_24h_status")) {
                    return;
                }
                C1465205hf c1465205hf = C1465205hf.LIZLLL;
                String curUserId = AccountProxyService.userService().getCurUserId();
                if (i2 == 1) {
                    z2 = true;
                }
                c1465205hf.LIZJ(curUserId, z2);
                if (interfaceC821820W5p == null) {
                    return;
                }
                ((InterfaceC821830W5q) ((C821810W5o) interfaceC821820W5p).LIZ.l0).LIZ();
            }
        }, new AConsumerS182S0000000_19(10));
    }
}
