package Y;

import X.C1042140d7J;
import X.C1059600dZT;
import X.C1074300dxB;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.TranslateStatus;
import io.reactivex.functions.Action;
import kotlin.jvm.internal.Ref;

/* loaded from: classes18.dex */
public class AActionS587S0100000_24 implements Action {
    public final int $t;
    public Object l0;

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

    public static final void run$0(AActionS587S0100000_24 aActionS587S0100000_24) {
        C1059600dZT c1059600dZT = (C1059600dZT) aActionS587S0100000_24.l0;
        c1059600dZT.LIZIZ--;
    }

    public static final void run$1(AActionS587S0100000_24 aActionS587S0100000_24) {
        if (C1042140d7J.LJIL((CommentItemViewState) aActionS587S0100000_24.l0, TranslateStatus.TRANSLATING)) {
            C1042140d7J.LJJI((CommentItemViewState) aActionS587S0100000_24.l0, TranslateStatus.NOT_TRANSLATE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void run$2(AActionS587S0100000_24 aActionS587S0100000_24) {
        C1074300dxB c1074300dxB = (C1074300dxB) ((Ref.ObjectRef) aActionS587S0100000_24.l0).element;
        if (c1074300dxB != null) {
            ThreadUtils.runOnUiThread(new ARunnableS360S0100000_24(c1074300dxB, 10));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void run$3(AActionS587S0100000_24 aActionS587S0100000_24) {
        C1074300dxB c1074300dxB = (C1074300dxB) ((Ref.ObjectRef) aActionS587S0100000_24.l0).element;
        if (c1074300dxB != null) {
            ThreadUtils.runOnUiThread(new ARunnableS360S0100000_24(c1074300dxB, 10));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AActionS587S0100000_24(Object obj, C1059600dZT<T> c1059600dZT) {
        this.$t = c1059600dZT;
        this.l0 = obj;
    }
}
