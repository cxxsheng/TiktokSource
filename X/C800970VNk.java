package X;

import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import androidx.appcompat.app.AppCompatActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.util.UrlBuilder;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.event.AccountEventCode;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import java.net.URLEncoder;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VNk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C800970VNk extends C0VNG implements AmeSSActivity.IOnActivityResultListener {
    public String h;

    @Override // X.C0VNG
    public final void LIZLLL() {
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    @Override // X.C0VNG
    public final View LIZJ() throws JSONException {
        JSONObject jSONObject;
        String string;
        JSONObject jSONObject2 = this.f;
        if (jSONObject2 != null) {
            jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "data");
        } else {
            jSONObject = null;
        }
        if (jSONObject != null && jSONObject.has("not_login_ticket")) {
            string = JSONObjectProtectorUtils.getString(jSONObject, "not_login_ticket");
        } else {
            string = "";
        }
        String str = "https://api.amemv.com/ucenter_web/app/aweme/douyin_second_verify_qa";
        try {
            String stringValue = SettingsManager.getInstance().getStringValue("qa_verify_url", "https://api.amemv.com/ucenter_web/app/aweme/douyin_second_verify_qa");
            Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
            str = stringValue;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.set1.que6", "g", "java/lang/Throwable", ProfileManager.VERSION);
        }
        UrlBuilder urlBuilder = new UrlBuilder(str);
        urlBuilder.addParam("append_common_params", ProfileManager.VERSION);
        urlBuilder.addParam("hide_nav_bar", ProfileManager.VERSION);
        urlBuilder.addParam("source", "account_snd_verify");
        urlBuilder.addParam("not_login_ticket", string);
        String strEncode = URLEncoder.encode(urlBuilder.build());
        AppCompatActivity appCompatActivityLIZIZ = LIZIZ();
        if (appCompatActivityLIZIZ instanceof AmeSSActivity) {
            ((AmeSSActivity) appCompatActivityLIZIZ).setOnActivityResultListener(this);
        }
        C2249061Cth.LIZLLL();
        C2249061Cth c2249061Cth = C2249061Cth.LJFF;
        AppCompatActivity appCompatActivityLIZIZ2 = LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://webview/?url=");
        sb.append(strEncode);
        c2249061Cth.LJIIJ(appCompatActivityLIZIZ2, 234, StringBuilderCache.release(sb));
        C800130VKe.LIZIZ(this);
        return null;
    }

    @Subscribe
    public final void onEvent(C800980VNl event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == AccountEventCode.GENERAL_NOTIFY_FINISH_QA_VERIFY) {
            this.h = event.LIZIZ;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C800970VNk(AppCompatActivity activity, ViewStub viewStub, InterfaceC800920VNf authCallback) {
        super(activity, viewStub, authCallback);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        Intrinsics.checkNotNullParameter(authCallback, "authCallback");
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity.IOnActivityResultListener
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (i == 234) {
            if (TextUtils.isEmpty(this.h)) {
                InterfaceC800920VNf interfaceC800920VNf = this.b;
                if (interfaceC800920VNf != null) {
                    interfaceC800920VNf.onTerminate();
                    return;
                }
                return;
            }
            DmtToast.makeNeutralToast(LIZIZ(), R.string.__res_0x7f11070d).show();
            String str = this.h;
            InterfaceC800920VNf interfaceC800920VNf2 = this.b;
            if (interfaceC800920VNf2 == null) {
                return;
            }
            interfaceC800920VNf2.onSuccess(str);
        }
    }
}
