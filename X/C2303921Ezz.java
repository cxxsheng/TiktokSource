package X;

import android.os.Looper;
import android.os.MessageQueue;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1Ezz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2303921Ezz {
    public static MessageQueue LIZ;

    public static void LIZ(final Function0 function0) {
        MessageQueue queue;
        if (BtmSetting.LIZLLL.LIZIZ().LIZLLL().LJIILL() == 1) {
            if (LIZ == null) {
                Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                if (looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper != null) {
                    queue = looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper.getQueue();
                } else {
                    queue = null;
                }
                LIZ = queue;
            }
            MessageQueue messageQueue = LIZ;
            if (messageQueue != null) {
                messageQueue.addIdleHandler(new MessageQueue.IdleHandler() { // from class: X.1F0M
                    @Override // android.os.MessageQueue.IdleHandler
                    public final boolean queueIdle() {
                        function0.invoke();
                        return false;
                    }
                });
                return;
            } else {
                function0.invoke();
                return;
            }
        }
        function0.invoke();
    }
}
