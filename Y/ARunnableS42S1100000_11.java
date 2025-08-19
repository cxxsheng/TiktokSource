package Y;

import X.C471350ITq;
import X.InterfaceC494530JKu;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.minigame.merge.miniapp.business.aweme.AwemeMainIpcProviderImpl;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.CloseModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.GameRecorderModule;
import com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules.MiscModule;
import java.util.Set;

/* loaded from: classes4.dex */
public class ARunnableS42S1100000_11 implements Runnable {
    public final int $t;
    public Object l1;
    public String s0;

    public static final void run$1(ARunnableS42S1100000_11 aRunnableS42S1100000_11) {
        AwemeMainIpcProviderImpl.lambda$getTeenMode$0((IpcBaseCallback) aRunnableS42S1100000_11.l1, aRunnableS42S1100000_11.s0);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$2(ARunnableS42S1100000_11 aRunnableS42S1100000_11) {
        C471350ITq.LIZIZ.storeStringSet(aRunnableS42S1100000_11.s0, (Set) aRunnableS42S1100000_11.l1);
    }

    public static final void run$0(ARunnableS42S1100000_11 aRunnableS42S1100000_11) {
        MiscModule miscModule = (MiscModule) aRunnableS42S1100000_11.l1;
        String str = aRunnableS42S1100000_11.s0;
        InterfaceC494530JKu interfaceC494530JKu = miscModule.LJ;
        if (interfaceC494530JKu != null) {
            interfaceC494530JKu.firstFrame(str);
        }
        CloseModule closeModule = miscModule.LIZJ;
        if (closeModule != null) {
            closeModule.setGameInitFlag(true);
        }
        GameRecorderModule gameRecorderModule = miscModule.LIZLLL;
        if (gameRecorderModule != null) {
            gameRecorderModule.onStarkUnitySDKInitFinishEvent(str);
        }
    }

    public ARunnableS42S1100000_11(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
