package X;

import android.widget.ImageView;
import com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseIconCollectView;
import com.ss.android.ugc.aweme.platform.collect.base.defaults.ICollectIconAnimator;
import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kuU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public /* synthetic */ class C1341710kuU implements InterfaceC1341740kuX, FunctionAdapter {
    public final /* synthetic */ BaseIconCollectView a;

    public C1341710kuU(BaseIconCollectView baseIconCollectView) {
        this.a = baseIconCollectView;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof InterfaceC1341740kuX) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return new FunctionReferenceImpl(1, this.a, BaseIconCollectView.class, "onAnimStateChange", "onAnimStateChange(Lcom/ss/android/ugc/aweme/platform/collect/base/defaults/ICollectIconAnimator$State;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // X.InterfaceC1341740kuX
    public final void LIZ(ICollectIconAnimator.State p0) {
        int i;
        Intrinsics.checkNotNullParameter(p0, "p0");
        BaseIconCollectView baseIconCollectView = this.a;
        baseIconCollectView.getClass();
        if (p0 == ICollectIconAnimator.State.MIDDLE) {
            ImageView imageViewLIZ = baseIconCollectView.LIZ();
            if (Intrinsics.areEqual(baseIconCollectView.LIZJ, Boolean.TRUE)) {
                i = baseIconCollectView.LIZ;
            } else {
                i = baseIconCollectView.LIZIZ;
            }
            imageViewLIZ.setImageResource(i);
        }
    }
}
