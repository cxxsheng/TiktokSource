package Y;

import X.C1729090uzI;
import X.InterfaceC1731420v33;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.realtimeupdate.handler.CompilationInfoCheckAndUpdateHandler;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.realtimeupdate.handler.PlayletInfoCheckAndUpdateHandler;
import io.reactivex.functions.Action;
import java.util.List;
import kotlin.jvm.internal.Ref;

/* loaded from: classes29.dex */
public class AActionS416S0200000_34 implements Action {
    public final int $t;
    public Object l0;
    public Object l1;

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

    public static final void run$2(AActionS416S0200000_34 aActionS416S0200000_34) {
        ((CompilationInfoCheckAndUpdateHandler) aActionS416S0200000_34.l0).LJFF((List) ((Ref.ObjectRef) aActionS416S0200000_34.l1).element);
    }

    public static final void run$3(AActionS416S0200000_34 aActionS416S0200000_34) {
        ((PlayletInfoCheckAndUpdateHandler) aActionS416S0200000_34.l0).LJFF((List) ((Ref.ObjectRef) aActionS416S0200000_34.l1).element);
    }

    public static final void run$0(AActionS416S0200000_34 aActionS416S0200000_34) {
        ((C1729090uzI) aActionS416S0200000_34.l0).LIZLLL.LIZLLL();
        ((C1729090uzI) aActionS416S0200000_34.l0).LJII = false;
        ((InterfaceC1731420v33) aActionS416S0200000_34.l1).onResult(Boolean.TRUE);
    }

    public static final void run$1(AActionS416S0200000_34 aActionS416S0200000_34) {
        ((C1729090uzI) aActionS416S0200000_34.l0).LJII = false;
        ((InterfaceC1731420v33) aActionS416S0200000_34.l1).onResult(Boolean.TRUE);
    }

    public AActionS416S0200000_34(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
