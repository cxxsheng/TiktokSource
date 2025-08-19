package X;

import com.ss.android.ugc.aweme.profile.api.CollectionType;
import com.ss.android.ugc.aweme.profile.dot.DotAction;
import com.ss.android.ugc.aweme.profile.tab.ui.CollectTabParentFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Oa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19279710Oa implements InterfaceC854850XYq {
    public C853780XUn LIZ;
    public final /* synthetic */ CollectTabParentFragment LIZIZ;

    @Override // X.InterfaceC854850XYq
    public final boolean LJ() {
        return this.LIZIZ.PV(CollectionType.MixCollectionType);
    }

    public C19279710Oa(CollectTabParentFragment collectTabParentFragment) {
        this.LIZIZ = collectTabParentFragment;
    }

    @Override // X.InterfaceC854850XYq
    public final void LIZJ(C0XTT result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.LIZ == DotAction.Show) {
            C415230G9u.LIZ("二级tab：compilationTabDotView#DotAction.Show");
            this.LIZ = result.LIZIZ;
        } else {
            C415230G9u.LIZ("二级tab：compilationTabDotView#DotAction.Hide");
            this.LIZ = null;
            this.LIZIZ.NV(CollectionType.MixCollectionType);
        }
    }
}
