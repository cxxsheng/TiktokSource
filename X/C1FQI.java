package X;

import android.os.Message;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.1FQI, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FQI implements C1FQT, WeakHandler.IHandler {
    public static volatile C1FQI c;
    public final WeakHandler a;
    public final C15FN b = new C15FN();

    @Override // X.C1FQT
    public final void LIZIZ() {
    }

    @Override // X.C1FQT
    public final void LIZJ() {
    }

    @Override // X.C1FQT
    public final void LIZLLL(Aweme aweme) {
    }

    @Override // X.C1FQT
    public final void onFinish() {
    }

    @Override // X.C1FQT
    public final void onTick(long j) {
    }

    public C1FQI() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "PendantBusinessHandler_<init>_mHandler");
        this.a = weakHandler;
    }

    @Override // X.C1FQT
    public final void LIZ() {
        if (AccountProxyService.userService().isLogin()) {
            C1FQF c1fqfLJFF = C1FQF.LJFF();
            c1fqfLJFF.LJIIJJI();
            c1fqfLJFF.a = -1L;
            c1fqfLJFF.b = -1L;
            C1FQF.LJFF().LJIILIIL();
            long jRandom = (long) (Math.random() * SettingsManager.getInstance().getIntValue("across_day_request_delay_time", 1) * 60.0d * 1000.0d);
            WeakHandler weakHandler = this.a;
            weakHandler.sendMessageDelayed(weakHandler.obtainMessage(122), jRandom);
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message.what == 122) {
            this.b.run();
        }
    }
}
