package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.constants.AtomicTaskProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bS8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C978170bS8 extends AbstractC977890bRg {
    public final C978160bS7 LIZLLL;

    @Override // X.InterfaceC979120bTf
    public final String getId() {
        return AtomicTaskProvider.feedCommonDialogShowTask.getTaskId();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C978170bS8(C978160bS7 dialogBuilder) {
        super(dialogBuilder);
        Intrinsics.checkNotNullParameter(dialogBuilder, "dialogBuilder");
        this.LIZLLL = dialogBuilder;
    }

    @Override // X.AbstractC978980bTR, X.InterfaceC979120bTf
    public final void LJIIJ(C979040bTX context) {
        C977960bRn c977960bRnLIZ;
        MutableLiveData<C978520bSh> mutableLiveData;
        Intrinsics.checkNotNullParameter(context, "context");
        Fragment fragment = context.LIZIZ;
        if (fragment != null && fragment.getActivity() != null && (c977960bRnLIZ = C976230bP0.LIZ(context.LIZIZ)) != null && (mutableLiveData = c977960bRnLIZ.e) != null) {
            mutableLiveData.setValue(this.LIZLLL.LJIIJJI);
        }
    }
}
