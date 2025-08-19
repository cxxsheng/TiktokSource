package Y;

import X.C1830820xdN;
import X.C1831040xdj;
import X.C196600iX;
import android.text.SpannableStringBuilder;
import com.ss.android.ugc.aweme.framework.services.IRetrofitService;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lab.api.DouLabApi;
import com.ss.android.ugc.aweme.lab.model.DouLabType;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class ACallableS31S1200000_36 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$2(ACallableS31S1200000_36 aCallableS31S1200000_36) {
        IRetrofitService iRetrofitService = DouLabApi.LIZ;
        return C1831040xdj.LIZIZ((DouLabType) aCallableS31S1200000_36.l1, aCallableS31S1200000_36.s0, ((C1830820xdN) aCallableS31S1200000_36.l2).a);
    }

    public static final Object call$1(ACallableS31S1200000_36 aCallableS31S1200000_36) {
        if (!C196600iX.LIZ || Intrinsics.areEqual(aCallableS31S1200000_36.s0, ((BaseSessionViewHolder) aCallableS31S1200000_36.l1).n)) {
            ((BaseSessionViewHolder) aCallableS31S1200000_36.l1).f.setText((SpannableStringBuilder) aCallableS31S1200000_36.l2);
        } else {
            IMLog.LIZJ("hint reuse 2!");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$0(Y.ACallableS31S1200000_36 r11) {
        /*
            Method dump skipped, instructions count: 705
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS31S1200000_36.call$0(Y.ACallableS31S1200000_36):java.lang.Object");
    }

    public ACallableS31S1200000_36(Object obj, String str, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.l2 = obj2;
    }
}
