package Y;

import X.C17RU;
import X.C17ZX;
import X.InterfaceC1628180sMX;
import X.InterfaceC1628400sMt;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.functions.Action;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;

/* loaded from: classes27.dex */
public class AActionS73S1200000_32 implements Action {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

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
        }
    }

    public static final void run$0(AActionS73S1200000_32 aActionS73S1200000_32) {
        ((InterfaceC1628180sMX) aActionS73S1200000_32.l1).removeMessageListener(aActionS73S1200000_32.s0, (OnMessageListener) aActionS73S1200000_32.l2);
    }

    public static final void run$1(AActionS73S1200000_32 aActionS73S1200000_32) {
        ((InterfaceC1628400sMt) aActionS73S1200000_32.l1).EH(new AObjectS63S1100000_32(aActionS73S1200000_32.s0, (OnMessageListener) aActionS73S1200000_32.l2, 3));
    }

    public static final void run$2(AActionS73S1200000_32 aActionS73S1200000_32) {
        ((InterfaceC1628400sMt) aActionS73S1200000_32.l1).EH(new AObjectS63S1100000_32(aActionS73S1200000_32.s0, (OnMessageListener) aActionS73S1200000_32.l2, 4));
    }

    public static final void run$3(AActionS73S1200000_32 aActionS73S1200000_32) {
        String str = aActionS73S1200000_32.s0;
        C17RU c17ru = (C17RU) aActionS73S1200000_32.l1;
        C17ZX c17zx = (C17ZX) aActionS73S1200000_32.l2;
        c17ru.LIZ("share-view-unload", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("id", str)));
        c17zx.b.remove(str);
    }

    public AActionS73S1200000_32(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.s0 = str;
        this.l1 = obj;
        this.l2 = obj2;
    }
}
