package Y;

import X.C1292670jdO;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiKt;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* loaded from: classes29.dex */
public class ACallableS2S1001000_34 implements Callable {
    public final int $t;
    public int i1 = 1;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS2S1001000_34 aCallableS2S1001000_34) {
        try {
            return ChatRoomApiKt.CC.getApi().getCardItemStatus(aCallableS2S1001000_34.i1, aCallableS2S1001000_34.s0, false).get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.roo.roomapi.ChatRoomApiUtil$1", "cal", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw C1292670jdO.LIZ(e);
        }
    }

    public static final Object call$1(ACallableS2S1001000_34 aCallableS2S1001000_34) {
        try {
            return ChatRoomApiKt.CC.getApi().getCardItemStatus(aCallableS2S1001000_34.i1, aCallableS2S1001000_34.s0, false).get();
        } catch (InterruptedException | ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.roo.roomapi.ChatRoomApiUtil$7", "cal", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public ACallableS2S1001000_34(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }
}
