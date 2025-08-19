package X;

import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;

/* renamed from: X.153A, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C153A implements WeakHandler.IHandler {
    public static volatile C153A c;
    public final WeakHandler a;
    public String b;

    public C153A() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "H5DialogRequestManager_<init>_mHandler");
        this.a = weakHandler;
    }

    public final void LIZ() {
        LuckyDogLogger.i("H5DialogRequestManager", "onDialogResume");
        QmiHandler.removeMessages2(this.a, 1000);
        if (!TextUtils.isEmpty(C204989152y.LJFF) && C204989152y.LJFF.equals("h5")) {
            C204989152y.LJFF = null;
        }
        C204989152y.LJII();
        C204989152y.LJIILJJIL();
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message != null && message.what == 1000) {
            LIZ();
        }
    }
}
