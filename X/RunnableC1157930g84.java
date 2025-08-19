package X;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0g84, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class RunnableC1157930g84 implements Runnable {
    public CallbackRunnable _d_p;
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final InterfaceC1157980g89 g;

    @Override // java.lang.Runnable
    public final void run() {
        Map map;
        final String strExecutePost;
        JSONObject jSONObject;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SafeHttpRequest_run_handler");
        try {
            String str = this.b;
            String str2 = this.a;
            String str3 = this.c;
            if (!C1155470g46.LJIIIZ(str2)) {
                transmitHandler.post(new Runnable() { // from class: X.0g87
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1157980g89 interfaceC1157980g89 = this.a.g;
                        if (interfaceC1157980g89 != null) {
                            interfaceC1157980g89.onFailed(90004, "request_not_http");
                        }
                    }
                });
                return;
            }
            if (C1155470g46.LJIIIZ(str2)) {
                Uri uri = Uri.parse(str2);
                if (!TextUtils.isEmpty(str3)) {
                    JSONObject jSONObject2 = new JSONObject(str3);
                    new HashMap();
                    map = C451001iT.LIZLLL(jSONObject2);
                } else {
                    map = new HashMap();
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(new Header("x-security-argus", C1161520gDr.LJ(this.e, "h5", this.f)));
                if (str.toLowerCase().equals(FetchV3Method.METHOD_GET)) {
                    Uri.Builder builderBuildUpon = uri.buildUpon();
                    if (!map.isEmpty()) {
                        for (String str4 : map.keySet()) {
                            if (!TextUtils.isEmpty(str4)) {
                                builderBuildUpon.appendQueryParameter(str4, (String) map.get(str4));
                            }
                        }
                    }
                    strExecutePost = LuckyCatConfigManager.getInstance().executeGet(20480, LuckyCatConfigManager.getInstance().addCommonParams(builderBuildUpon.build().toString(), true), arrayList);
                } else if (str.toLowerCase().equals("post") && "json".equals(this.d)) {
                    if (TextUtils.isEmpty(str3)) {
                        jSONObject = new JSONObject();
                    } else {
                        jSONObject = new JSONObject(str3);
                    }
                    strExecutePost = LuckyCatConfigManager.getInstance().executePost(20480, LuckyCatConfigManager.getInstance().addCommonParams(str2, true), jSONObject, arrayList);
                } else {
                    strExecutePost = null;
                }
                if (!TextUtils.isEmpty(strExecutePost)) {
                    transmitHandler.post(new Runnable() { // from class: X.0g88
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceC1157980g89 interfaceC1157980g89 = this.b.g;
                            if (interfaceC1157980g89 != null) {
                                interfaceC1157980g89.onSuccess(strExecutePost);
                            }
                        }
                    });
                } else {
                    transmitHandler.post(new Runnable() { // from class: X.0g86
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceC1157980g89 interfaceC1157980g89 = this.a.g;
                            if (interfaceC1157980g89 != null) {
                                interfaceC1157980g89.onFailed(90001, "response_empty");
                            }
                        }
                    });
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.n.req1.SafeHttpRequest", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            transmitHandler.post(new Runnable() { // from class: X.0g85
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1157980g89 interfaceC1157980g89 = this.b.g;
                    if (interfaceC1157980g89 != null) {
                        interfaceC1157980g89.onFailed(90003, th.toString());
                    }
                }
            });
        }
    }

    public RunnableC1157930g84(String str, String str2, String str3, String str4, String str5, String str6, InterfaceC1157980g89 interfaceC1157980g89) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = interfaceC1157980g89;
    }
}
