package Y;

import X.C2216601BiR;
import android.util.Log;
import com.bytedance.android.live.broadcast.LiveCameraResManager;
import com.bytedance.android.livesdk.castscreen.pc.vm.PcPlayViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.datalevel.AbsBookProviderProxy;
import com.dragon.reader.lib.model.ReaderInitArgs;
import com.dragon.reader.lib.task.v2.LayoutTaskV2;
import com.dragon.reader.lib.util.ReaderLog;
import io.reactivex.functions.Action;
import kotlin.jvm.internal.ALambdaS48S2200000_47;

/* loaded from: classes43.dex */
public class AActionS605S0100000_47 implements Action {
    public final int $t;
    public Object l0;

    public static final void run$0(AActionS605S0100000_47 aActionS605S0100000_47) {
        ((LiveCameraResManager) aActionS605S0100000_47.l0).isLoadingRes = false;
    }

    @Override // io.reactivex.functions.Action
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
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
        }
    }

    public static final void run$1(AActionS605S0100000_47 aActionS605S0100000_47) {
        ((PcPlayViewModel) aActionS605S0100000_47.l0).Zk1(false);
    }

    public static final void run$3(AActionS605S0100000_47 aActionS605S0100000_47) {
        ALambdaS48S2200000_47 aLambdaS48S2200000_47 = (ALambdaS48S2200000_47) aActionS605S0100000_47.l0;
        ((C2216601BiR) aLambdaS48S2200000_47.l3).LIZ.remove(aLambdaS48S2200000_47.s1);
    }

    public static final void run$4(AActionS605S0100000_47 aActionS605S0100000_47) {
        LayoutTaskV2 layoutTaskV2 = (LayoutTaskV2) aActionS605S0100000_47.l0;
        layoutTaskV2.LJIILJJIL.LIZ(layoutTaskV2);
    }

    public static final void run$2(AActionS605S0100000_47 aActionS605S0100000_47) {
        try {
            ((AbsBookProviderProxy) aActionS605S0100000_47.l0).getReaderClient().getRawDataObservable().dispatch(new ReaderInitArgs(false, null, true));
            ((AbsBookProviderProxy) aActionS605S0100000_47.l0).getReaderClient().getFrameController().startLoadData();
        } catch (Throwable th) {
            ((AbsBookProviderProxy) aActionS605S0100000_47.l0).getReaderClient().getRawDataObservable().dispatch(new ReaderInitArgs(false, th, false));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parse book sync error = ");
            sb.append(Log.getStackTraceString(th));
            ReaderLog.error("AbsBookProvider", StringBuilderCache.release(sb), new Object[0]);
        }
    }

    public AActionS605S0100000_47(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
