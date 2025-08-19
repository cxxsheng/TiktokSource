package Y;

import X.C1849320y7D;
import X.C1866710yZG;
import X.C557600Ln9;
import X.C558170Lo4;
import X.InterfaceC559030LpS;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.scene.Scene;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class ACallableS51S0101000_13 implements Callable {
    public final int $t;
    public int i1;
    public Object l0;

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

    public static final Object call$0(ACallableS51S0101000_13 aCallableS51S0101000_13) {
        Long l;
        Long l2;
        Long l3;
        Long l4;
        C557600Ln9.LIZIZ = C557600Ln9.LJI;
        Conversation conversation = (Conversation) aCallableS51S0101000_13.l0;
        if (conversation != null && conversation.getConversationId() != null) {
            int i = aCallableS51S0101000_13.i1;
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJIL(0, "url_preload");
            c1849320y7D.LJIL(i, "result");
            c1849320y7D.LJIL(!C557600Ln9.LJ ? 1 : 0, "first_enter");
            c1849320y7D.LJIL(C557600Ln9.LIZLLL, "img_preload");
            c1849320y7D.LJIL(0, "url_fetch_duration");
            if (C557600Ln9.LIZ != null && (l4 = C557600Ln9.LIZIZ) != null) {
                Intrinsics.checkNotNull(l4);
                long jLongValue = l4.longValue();
                Long l5 = C557600Ln9.LIZ;
                Intrinsics.checkNotNull(l5);
                c1849320y7D.LJIJJLI(jLongValue - l5.longValue(), "img_duration");
            }
            if (C557600Ln9.LJFF != null && (l3 = C557600Ln9.LJI) != null) {
                Intrinsics.checkNotNull(l3);
                long jLongValue2 = l3.longValue();
                Long l6 = C557600Ln9.LJFF;
                Intrinsics.checkNotNull(l6);
                c1849320y7D.LJIJJLI(jLongValue2 - l6.longValue(), "img_parse_duration");
            }
            if (C557600Ln9.LIZ != null && (l2 = C557600Ln9.LJII) != null) {
                Intrinsics.checkNotNull(l2);
                long jLongValue3 = l2.longValue();
                Long l7 = C557600Ln9.LIZ;
                Intrinsics.checkNotNull(l7);
                c1849320y7D.LJIJJLI(jLongValue3 - l7.longValue(), "img_load_duration");
            }
            if (i == 0 && (l = C557600Ln9.LIZIZ) != null && C557600Ln9.LIZJ != null) {
                Intrinsics.checkNotNull(l);
                long jLongValue4 = l.longValue();
                Long l8 = C557600Ln9.LIZJ;
                Intrinsics.checkNotNull(l8);
                c1849320y7D.LJIJJLI(jLongValue4 - l8.longValue(), "duration");
            }
            C1866710yZG.LJFF("im_chat_wallpaper_load", c1849320y7D.builder());
            C557600Ln9.LJ = false;
        }
        C557600Ln9.LJIIIIZZ = false;
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS51S0101000_13 aCallableS51S0101000_13) {
        Long l;
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        C558170Lo4 c558170Lo4 = (C558170Lo4) aCallableS51S0101000_13.l0;
        int i = aCallableS51S0101000_13.i1;
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJIL(c558170Lo4.LIZ, Scene.SCENE_SERVICE);
        Long l2 = c558170Lo4.LIZIZ;
        if (l2 != null && c558170Lo4.LIZJ != null) {
            Intrinsics.checkNotNull(l2);
            Long l3 = c558170Lo4.LIZJ;
            Intrinsics.checkNotNull(l3);
            long jLongValue = l3.longValue();
            Long l4 = c558170Lo4.LIZIZ;
            Intrinsics.checkNotNull(l4);
            c1849320y7D.LJIJJLI(jLongValue - l4.longValue(), "upload_duration");
        } else {
            l2 = null;
        }
        Long l5 = c558170Lo4.LJ;
        if (l5 != null && c558170Lo4.LIZLLL != null) {
            Intrinsics.checkNotNull(l5);
            long jLongValue2 = l5.longValue();
            Long l6 = c558170Lo4.LIZLLL;
            Intrinsics.checkNotNull(l6);
            c1849320y7D.LJIJJLI(jLongValue2 - l6.longValue(), "interface_duration");
            if (l2 == null) {
                l2 = c558170Lo4.LIZLLL;
            }
            Long l7 = c558170Lo4.LJ;
            Intrinsics.checkNotNull(l7);
            long jLongValue3 = l7.longValue();
            Intrinsics.checkNotNull(l2);
            c1849320y7D.LJIJJLI(jLongValue3 - l2.longValue(), "duration");
        }
        if (i != 0 && (l = c558170Lo4.LJFF) != null) {
            c1849320y7D.LJI(l, "error_code");
        }
        c1849320y7D.LJIL(i, "result");
        C1866710yZG.LJFF("im_chat_wallpaper_setup", c1849320y7D.builder());
        return Unit.INSTANCE;
    }

    public ACallableS51S0101000_13(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
