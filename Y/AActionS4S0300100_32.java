package Y;

import X.C1615950s2o;
import X.C1615970s2q;
import com.bytedance.android.live.browser.jsbridge.base.GetMessageBoardDataResultModel;
import io.reactivex.functions.Action;
import java.util.List;

/* loaded from: classes27.dex */
public class AActionS4S0300100_32 implements Action {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public static final void run$0(AActionS4S0300100_32 aActionS4S0300100_32) {
        ((C1615950s2o) aActionS4S0300100_32.l0).finishWithResult((GetMessageBoardDataResultModel) aActionS4S0300100_32.l1);
        C1615950s2o c1615950s2o = (C1615950s2o) aActionS4S0300100_32.l0;
        long j = aActionS4S0300100_32.j3;
        String strLIZIZ = ((C1615970s2q) aActionS4S0300100_32.l2).LIZIZ();
        List<String> list = ((C1615950s2o) aActionS4S0300100_32.l0).a;
        c1615950s2o.getClass();
        C1615950s2o.LJIIIZ(j, strLIZIZ, list);
    }

    public static final void run$1(AActionS4S0300100_32 aActionS4S0300100_32) {
        ((C1615950s2o) aActionS4S0300100_32.l0).finishWithResult((GetMessageBoardDataResultModel) aActionS4S0300100_32.l1);
        C1615950s2o c1615950s2o = (C1615950s2o) aActionS4S0300100_32.l0;
        long j = aActionS4S0300100_32.j3;
        String strLIZIZ = ((C1615970s2q) aActionS4S0300100_32.l2).LIZIZ();
        List<String> list = ((C1615950s2o) aActionS4S0300100_32.l0).a;
        c1615950s2o.getClass();
        C1615950s2o.LJIIIZ(j, strLIZIZ, list);
    }

    public AActionS4S0300100_32(C1615950s2o c1615950s2o, GetMessageBoardDataResultModel getMessageBoardDataResultModel, long j, C1615970s2q c1615970s2q, int i) {
        this.$t = i;
        this.l0 = c1615950s2o;
        this.l1 = getMessageBoardDataResultModel;
        this.j3 = j;
        this.l2 = c1615970s2q;
    }
}
