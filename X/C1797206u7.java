package X;

import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.WebDialogRecorder;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.vipim.VipIMManager;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;

/* renamed from: X.06u7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1797206u7 extends ViewModel implements OnMessageListener {
    public Disposable a;
    public final IMessageManager b;
    public final boolean c;
    public String d;
    public final Integer e = new SSettingKey<Integer>() { // from class: X.04U6
    }.getValue();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
        IMessageManager iMessageManager = this.b;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
    }

    public C1797206u7(DataCenter dataCenter) {
        boolean zBooleanValue;
        Boolean bool;
        IMessageManager iMessageManager = dataCenter != null ? (IMessageManager) dataCenter.get("data_message_manager", (String) null) : null;
        this.b = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.NABOB_IM_MESSAGE.getIntType(), this);
        }
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.c = zBooleanValue;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        String strYk1;
        if (!this.c && (iMessage instanceof C07MC) && (strYk1 = Yk1(this.d)) != null) {
            WebDialogRecorder value = WebDialogRecorder.LIZJ.getValue();
            value.getClass();
            if (value.LIZ.isEmpty() || !TextUtils.equals(strYk1, value.LIZ.peek())) {
                Lazy<VipIMManager> lazy = VipIMManager.LJFF;
                C1783106rq.LIZ().LIZ(true);
            }
        }
    }

    public final String Yk1(String str) {
        Uri uri;
        String queryParameter = "c.b.a.li.vip2.vip3";
        if (str != null) {
            try {
                uri = Uri.parse(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.vip2.vip3", "gur", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            uri = null;
        }
        if (uri == null) {
            return null;
        }
        try {
            queryParameter = uri.getQueryParameter("url");
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, queryParameter, "gur", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            queryParameter = null;
        }
        if (StringUtils.isEmpty(queryParameter)) {
            return null;
        }
        Uri uriBuild = Uri.parse(queryParameter);
        String queryParameter2 = uri.getQueryParameter("status_bar_height");
        if (!StringUtils.isEmpty(queryParameter2)) {
            uriBuild = uriBuild.buildUpon().appendQueryParameter("status_bar_height", queryParameter2).build();
        }
        String queryParameter3 = uri.getQueryParameter("web_bg_color");
        if (StringUtils.isEmpty(uriBuild.getQueryParameter("web_bg_color")) && !StringUtils.isEmpty(queryParameter3)) {
            uriBuild = uriBuild.buildUpon().appendQueryParameter("web_bg_color", queryParameter3).build();
        }
        return uriBuild.toString();
    }
}
