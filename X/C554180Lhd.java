package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lhd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C554180Lhd extends C554280Lhn<FlowAwemeSet> {
    public boolean g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C554180Lhd(CompilationFlow flowVM) {
        super(flowVM);
        Intrinsics.checkNotNullParameter(flowVM, "flowVM");
    }

    @Override // X.C554280Lhn
    public final boolean LIZ(List<? extends Aweme> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.g) {
            InterfaceC2264641Ddj interfaceC2264641Ddj = this.e;
            if (interfaceC2264641Ddj != null) {
                interfaceC2264641Ddj.onRefreshResult(data, BaseDataFlowViewModel.this.q);
            }
            FragmentActivity fragmentActivity = this.b;
            if (fragmentActivity != null) {
                C554890Lim.LIZ(fragmentActivity).a.setValue(Boolean.valueOf(BaseDataFlowViewModel.this.r));
            }
        }
        return this.g;
    }
}
