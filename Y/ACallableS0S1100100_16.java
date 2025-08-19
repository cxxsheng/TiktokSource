package Y;

import X.C0QNE;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.entrance.RecordStickerEntrancePresenter;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarEffectSlotItem;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS0S2120100_16;

/* loaded from: classes9.dex */
public class ACallableS0S1100100_16 implements Callable {
    public final int $t;
    public long j2;
    public Object l1;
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

    public static final Object call$0(ACallableS0S1100100_16 aCallableS0S1100100_16) {
        RecordStickerEntrancePresenter recordStickerEntrancePresenter = (RecordStickerEntrancePresenter) aCallableS0S1100100_16.l1;
        String str = aCallableS0S1100100_16.s0;
        long j = aCallableS0S1100100_16.j2;
        recordStickerEntrancePresenter.getClass();
        CreativeMonitorExperiment.LJII("tool_performance_prop_icon_show_default", new ALambdaS0S2120100_16(str, true, recordStickerEntrancePresenter, true, j, "", 0));
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS0S1100100_16 aCallableS0S1100100_16) {
        RecordDockBarEffectSlotItem recordDockBarEffectSlotItem = (RecordDockBarEffectSlotItem) aCallableS0S1100100_16.l1;
        String str = aCallableS0S1100100_16.s0;
        long j = aCallableS0S1100100_16.j2;
        C0QNE c0qne = RecordDockBarEffectSlotItem.n;
        recordDockBarEffectSlotItem.getClass();
        CreativeMonitorExperiment.LJII("tool_performance_prop_icon_show_default", new ALambdaS0S2120100_16(str, true, recordDockBarEffectSlotItem, true, j, "", 1));
        return Unit.INSTANCE;
    }

    public ACallableS0S1100100_16(Object obj, String str, long j, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.j2 = j;
    }
}
