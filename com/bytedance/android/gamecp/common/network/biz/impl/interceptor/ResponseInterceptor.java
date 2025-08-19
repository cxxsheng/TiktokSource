package com.bytedance.android.gamecp.common.network.biz.impl.interceptor;

import X.C12J5;
import X.C1890007Lr;
import X.C19552811Vb;
import X.C19759312Cm;
import X.C826900WPd;
import android.app.Activity;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.network.response.RequestError;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public class ResponseInterceptor implements Interceptor {
    public static final Pattern b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(".*/webcast/wallet_api/diamond_buy.*");
    public static final Pattern c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(".*/webcast/wallet/recharge/.*");
    public static ResponseInterceptor d;
    public final List<C12J5> a = new ArrayList();

    public static ResponseInterceptor LIZ() {
        if (d == null) {
            synchronized (ResponseInterceptor.class) {
                if (d == null) {
                    d = new ResponseInterceptor();
                }
            }
        }
        return d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0531 A[Catch: Exception -> 0x053f, LOOP:2: B:197:0x052b->B:199:0x0531, LOOP_END, TRY_LEAVE, TryCatch #0 {Exception -> 0x053f, blocks: (B:191:0x04e1, B:193:0x04f9, B:195:0x0501, B:196:0x0523, B:197:0x052b, B:199:0x0531), top: B:206:0x04e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f1 A[PHI: r17 r29
      0x00f1: PHI (r17v4 int) = (r17v2 int), (r17v5 int) binds: [B:31:0x0114, B:23:0x00ef] A[DONT_GENERATE, DONT_INLINE]
      0x00f1: PHI (r29v5 java.lang.String) = (r29v2 java.lang.String), (r29v8 java.lang.String) binds: [B:31:0x0114, B:23:0x00ef] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01c0 A[Catch: Exception -> 0x01ce, LOOP:1: B:58:0x01ba->B:60:0x01c0, LOOP_END, TRY_LEAVE, TryCatch #2 {Exception -> 0x01ce, blocks: (B:52:0x016a, B:54:0x0186, B:56:0x018e, B:57:0x01b2, B:58:0x01ba, B:60:0x01c0), top: B:210:0x016a }] */
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.retrofit2.SsResponse intercept(com.bytedance.retrofit2.intercept.Interceptor.Chain r31) throws java.lang.IllegalAccessException, com.bytedance.android.gamecp.base.network.exception.CustomApiServerException, com.bytedance.android.gamecp.common.network.api.exceptions.local.EmptyResponseException, com.bytedance.android.gamecp.base.network.exception.NetworkErrorException, java.lang.IllegalArgumentException, com.bytedance.android.gamecp.common.network.api.exceptions.local.ResponseNoDataException {
        /*
            Method dump skipped, instructions count: 1428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.common.network.biz.impl.interceptor.ResponseInterceptor.intercept(com.bytedance.retrofit2.intercept.Interceptor$Chain):com.bytedance.retrofit2.SsResponse");
    }

    public static void LIZIZ(final int i, RequestError requestError, String str) {
        if ((i != 42201 && i != 42202 && i != 42200) || b.matcher(str).matches() || c.matcher(str).matches()) {
            return;
        }
        switch (i) {
            case 42200:
                if (requestError != null) {
                    requestError.alert = C826900WPd.LJIIJ(R.string.__res_0x7f1135a6);
                    break;
                }
                break;
            case 42201:
                final Activity currentActivity = HostProxy.getHostService().getHostAppService().getCurrentActivity();
                if (currentActivity != null) {
                    if (requestError != null) {
                        requestError.setBlockNotice(true);
                    }
                    C19552811Vb.LJI("livesdk_name_verification_popup_show", new String[]{"PageSourceLog", "Room"}, null);
                    if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                        if (C1890007Lr.LIZ == null) {
                            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            QmiHandler.setName2(transmitHandler, "MinorInterceptor_getHandler_mHandler");
                            C1890007Lr.LIZ = transmitHandler;
                        }
                        TransmitHandler transmitHandler2 = C1890007Lr.LIZ;
                        if (transmitHandler2 != null) {
                            transmitHandler2.post(new Runnable() { // from class: X.07Lv
                                public CallbackRunnable _d_p;
                                public final /* synthetic */ int b = 3;
                                public final /* synthetic */ String d = "live_detail";
                                public final /* synthetic */ InterfaceC1890707Ly e = null;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Activity activity = currentActivity;
                                    C1890007Lr.LIZ(this.b, i, activity, this.e, this.d);
                                }
                            });
                            break;
                        }
                    } else {
                        C1890007Lr.LIZ(3, i, currentActivity, null, "live_detail");
                        break;
                    }
                }
                break;
            default:
                final Activity currentActivity2 = HostProxy.getHostService().getHostAppService().getCurrentActivity();
                if (currentActivity2 != null) {
                    if (requestError != null) {
                        requestError.setBlockNotice(true);
                    }
                    HashMap map = new HashMap();
                    map.put("request_page", "live_detail");
                    map.put("popup_source", "consume");
                    C19552811Vb.LJI("livesdk_popup_for_identification_show", new String[]{"PageSourceLog", "Room"}, map);
                    if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                        if (C1890007Lr.LIZ == null) {
                            TransmitHandler transmitHandler3 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            QmiHandler.setName2(transmitHandler3, "MinorInterceptor_getHandler_mHandler");
                            C1890007Lr.LIZ = transmitHandler3;
                        }
                        TransmitHandler transmitHandler4 = C1890007Lr.LIZ;
                        if (transmitHandler4 != null) {
                            transmitHandler4.post(new Runnable() { // from class: X.07Lw
                                public CallbackRunnable _d_p;
                                public final /* synthetic */ String c = "live_detail";
                                public final /* synthetic */ InterfaceC1890707Ly d = null;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Activity activity = currentActivity2;
                                    C1890007Lr.LIZ(2, i, activity, this.d, this.c);
                                }
                            });
                            break;
                        }
                    } else {
                        C1890007Lr.LIZ(2, i, currentActivity2, null, "live_detail");
                        break;
                    }
                }
                break;
        }
    }

    public final void LIZJ(String str, C19759312Cm c19759312Cm, int i, RequestError requestError) {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext() && !((C12J5) it.next()).intercept()) {
        }
    }
}
