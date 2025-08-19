package Y;

import X.C678570Qcm;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.shortvideo.util.performance.EffectIconPrefetchTask;
import com.ss.android.ugc.aweme.sticker.entrance.RecordStickerEntrancePresenter;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarEffectSlotItem;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public class ACallableS0S1310100_16 implements Callable {
    public final int $t;
    public long j5;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;
    public boolean z4;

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

    public static final Object call$0(ACallableS0S1310100_16 aCallableS0S1310100_16) {
        ((RecordStickerEntrancePresenter) aCallableS0S1310100_16.l1).LJFF((Effect) aCallableS0S1310100_16.l2, true, aCallableS0S1310100_16.j5, aCallableS0S1310100_16.z4, ((Ref.IntRef) aCallableS0S1310100_16.l3).element, false, -1L);
        Lazy<Keva> lazy = EffectIconPrefetchTask.LIZJ;
        C678570Qcm.LIZLLL(aCallableS0S1310100_16.s0, ((Effect) aCallableS0S1310100_16.l2).getName(), ((Effect) aCallableS0S1310100_16.l2).getId());
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS0S1310100_16 aCallableS0S1310100_16) {
        ((RecordDockBarEffectSlotItem) aCallableS0S1310100_16.l1).LJIJI((Effect) aCallableS0S1310100_16.l2, true, aCallableS0S1310100_16.j5, aCallableS0S1310100_16.z4, ((Ref.IntRef) aCallableS0S1310100_16.l3).element, false, -1L);
        Lazy<Keva> lazy = EffectIconPrefetchTask.LIZJ;
        C678570Qcm.LIZLLL(aCallableS0S1310100_16.s0, ((Effect) aCallableS0S1310100_16.l2).getName(), ((Effect) aCallableS0S1310100_16.l2).getId());
        return Unit.INSTANCE;
    }

    public ACallableS0S1310100_16(Object obj, Object obj2, long j, boolean z, Object obj3, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.j5 = j;
        this.z4 = z;
        this.l3 = obj3;
        this.s0 = str;
    }
}
