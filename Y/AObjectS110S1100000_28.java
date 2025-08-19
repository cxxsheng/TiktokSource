package Y;

import X.C1341410ku0;
import X.C1347950l4Y;
import X.C2243891ClM;
import X.C2243901ClN;
import X.InterfaceC1340790kt0;
import X.InterfaceC1341310ktq;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Collection;
import java.util.Iterator;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class AObjectS110S1100000_28 implements Observer {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
        }
    }

    public static final void onChanged$1(AObjectS110S1100000_28 aObjectS110S1100000_28, Object obj) {
        Object next;
        C1341410ku0 c1341410ku0 = (C1341410ku0) obj;
        Collection collection = c1341410ku0.LIZ;
        String str = aObjectS110S1100000_28.s0;
        Iterator it = collection.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((InterfaceC1340790kt0) next).id(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC1340790kt0 interfaceC1340790kt0 = (InterfaceC1340790kt0) next;
        if (interfaceC1340790kt0 != null) {
            ((InterfaceC1341310ktq) aObjectS110S1100000_28.l1).LIZ(interfaceC1340790kt0, c1341410ku0.LIZIZ, c1341410ku0.LIZJ);
        }
    }

    public static final void onChanged$2(AObjectS110S1100000_28 aObjectS110S1100000_28, Object obj) {
        if (!(obj instanceof Unit)) {
            C2243891ClM.LIZ((C2243891ClM) aObjectS110S1100000_28.l1, "live_life_listen_data", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("data", obj), TuplesKt.to(MiPushMessage.KEY_EXTRA, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("data_name", aObjectS110S1100000_28.s0)))));
        }
    }

    public static final void onChanged$3(AObjectS110S1100000_28 aObjectS110S1100000_28, Object obj) {
        if (!(obj instanceof Unit)) {
            C2243901ClN.LIZ((C2243901ClN) aObjectS110S1100000_28.l1, "live_life_listen_data", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("data", obj), TuplesKt.to(MiPushMessage.KEY_EXTRA, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("data_name", aObjectS110S1100000_28.s0)))));
        }
    }

    public static final void onChanged$0(AObjectS110S1100000_28 aObjectS110S1100000_28, Object obj) {
        CleanModeCommand cleanModeCommand = (CleanModeCommand) obj;
        C1347950l4Y c1347950l4Y = (C1347950l4Y) aObjectS110S1100000_28.l1;
        if (c1347950l4Y.LJI && c1347950l4Y.LJIILL != cleanModeCommand.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("observeHolderClean, aweme=");
            sb.append(((C1347950l4Y) aObjectS110S1100000_28.l1).LJFF);
            sb.append(", observeHolderClean: ");
            sb.append(cleanModeCommand.LIZ);
            sb.append(",  mEventType = ");
            sb.append(aObjectS110S1100000_28.s0);
            sb.append(", isCurrentPlateInAnimation = ");
            sb.append(((C1347950l4Y) aObjectS110S1100000_28.l1).LJFF());
            C1347950l4Y.LJI(StringBuilderCache.release(sb));
            if (cleanModeCommand.LIZ) {
                if (((C1347950l4Y) aObjectS110S1100000_28.l1).LJFF() || ((C1347950l4Y) aObjectS110S1100000_28.l1).LJII) {
                    ((C1347950l4Y) aObjectS110S1100000_28.l1).LJIIIZ(false, false, false);
                }
                ((C1347950l4Y) aObjectS110S1100000_28.l1).LJIILL = true;
                return;
            }
            C1347950l4Y c1347950l4Y2 = (C1347950l4Y) aObjectS110S1100000_28.l1;
            if (c1347950l4Y2.LJIIZILJ) {
                c1347950l4Y2.LJIIZILJ = false;
                c1347950l4Y2.LIZIZ(c1347950l4Y2.LJIJ);
            } else if (c1347950l4Y2.LJFF()) {
                ((C1347950l4Y) aObjectS110S1100000_28.l1).LIZIZ(null);
            }
            ((C1347950l4Y) aObjectS110S1100000_28.l1).LJIILL = false;
        }
    }

    public AObjectS110S1100000_28(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
