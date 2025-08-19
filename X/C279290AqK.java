package X;

import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.model.LiveLoadMoreOptConfig;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.feed.SOURCE;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;

/* renamed from: X.0AqK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C279290AqK implements WeakHandler.IHandler {
    public final InterfaceC273800AhT a;
    public int b;
    public boolean c;
    public Integer d;
    public final WeakHandler e;

    public static boolean LIZ() {
        C279330AqO c279330AqO = C279330AqO.LIZ;
        if (c279330AqO.getValue().getEnableRetry() && c279330AqO.getValue().getFeedRetryConfig() != null) {
            return true;
        }
        return false;
    }

    public final void LIZIZ() {
        LiveLoadMoreOptConfig feedRetryConfig;
        if (this.c || (feedRetryConfig = C279330AqO.LIZ.getValue().getFeedRetryConfig()) == null || !feedRetryConfig.codeIsValid(this.d)) {
            return;
        }
        this.c = true;
        QmiHandler.removeMessages2(this.e, 10086);
        Message messageObtain = Message.obtain(this.e, 10086);
        messageObtain.arg1 = 2;
        this.e.sendMessage(messageObtain);
    }

    public C279290AqK(InterfaceC273800AhT interfaceC273800AhT) {
        this.a = interfaceC273800AhT;
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "RetryLoadMoreManager_<init>_msgHandler");
        this.e = weakHandler;
    }

    @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        LiveLoadMoreOptConfig feedRetryConfig;
        int iIntValue;
        if (message == null || message.what != 10086 || (feedRetryConfig = C279330AqO.LIZ.getValue().getFeedRetryConfig()) == null || !feedRetryConfig.codeIsValid(this.d)) {
            return;
        }
        int iIntValue2 = 0;
        if (message.arg1 == 1) {
            this.b++;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/webcast/feed/ delay trigger retry ");
            sb.append(this.b);
            sb.append(". error_code is ");
            sb.append(this.d);
            C279320AqN.LIZ(StringBuilderCache.release(sb));
            InterfaceC273800AhT interfaceC273800AhT = this.a;
            if (interfaceC273800AhT != null) {
                SOURCE source = SOURCE.WATCH_DELAY;
                Integer num = this.d;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                interfaceC273800AhT.AJ(new C279300AqL(source, iIntValue));
            }
        }
        if (message.arg1 == 2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("/webcast/feed/ scroll trigger retry. error_code is ");
            sb2.append(this.d);
            C279320AqN.LIZ(StringBuilderCache.release(sb2));
            InterfaceC273800AhT interfaceC273800AhT2 = this.a;
            if (interfaceC273800AhT2 != null) {
                SOURCE source2 = SOURCE.LAST_SLIDE_UP;
                Integer num2 = this.d;
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                }
                interfaceC273800AhT2.AJ(new C279300AqL(source2, iIntValue2));
            }
        }
    }
}
