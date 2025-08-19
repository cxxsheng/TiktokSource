package X;

import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Ko, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20289914Ko implements InterfaceC20290214Kr {
    public final Set<InterfaceC20290214Kr> LIZ = new LinkedHashSet();

    @Override // X.InterfaceC20290214Kr
    public final void LIZLLL(QModel qModel, C14C6 commentParam) {
        Intrinsics.checkNotNullParameter(commentParam, "commentParam");
        Iterator<InterfaceC20290214Kr> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL(qModel, commentParam);
        }
    }

    @Override // X.InterfaceC20290214Kr
    public final boolean LIZJ(QModel qModel, C14C6 commentParam) {
        Intrinsics.checkNotNullParameter(commentParam, "commentParam");
        Iterator<InterfaceC20290214Kr> it = this.LIZ.iterator();
        while (it.hasNext()) {
            if (it.next().LIZJ(qModel, commentParam)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC20290214Kr
    public final void LIZ(QModel qModel, C14C6 commentParam, InterfaceC1056080dTn interfaceC1056080dTn) {
        Intrinsics.checkNotNullParameter(commentParam, "commentParam");
        Iterator<InterfaceC20290214Kr> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(qModel, commentParam, interfaceC1056080dTn);
        }
    }

    @Override // X.InterfaceC20290214Kr
    public final void LIZIZ(QModel qModel, C14C6 commentParam, VideoCommentPageParam commentDialogParam) {
        Intrinsics.checkNotNullParameter(commentParam, "commentParam");
        Intrinsics.checkNotNullParameter(commentDialogParam, "commentDialogParam");
        Iterator<InterfaceC20290214Kr> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(qModel, commentParam, commentDialogParam);
        }
    }
}
