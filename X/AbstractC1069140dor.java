package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.sharer.model.VisualMode;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dor, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1069140dor implements QModel, InterfaceC1064730dhk {
    public FragmentActivity a;
    public Fragment b;
    public boolean c;
    public C0CZB d;
    public boolean e;
    public int g;
    public int i;
    public final boolean f = true;
    public VisualMode h = VisualMode.initial;

    public boolean LJI() {
        return true;
    }

    public abstract InterfaceC1081140e8D LJIIJ();

    public abstract Class<? extends ChannelItem> LJIILIIL();

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public int modelType() {
        return 0;
    }

    public int LJIIIIZZ() {
        return this.i;
    }

    public int LJIIJJI() {
        return this.g;
    }

    public VisualMode LJIIL() {
        return this.h;
    }

    public final C0CZB LJII() {
        C0CZB c0czb = this.d;
        if (c0czb != null) {
            return c0czb;
        }
        Intrinsics.throwUninitializedPropertyAccessException("desc");
        return null;
    }

    public final FragmentActivity getActivity() {
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity != null) {
            return fragmentActivity;
        }
        Intrinsics.throwUninitializedPropertyAccessException("activity");
        return null;
    }

    @Override // X.InterfaceC1064730dhk
    public void LJ(int i) {
        this.i = i;
    }

    @Override // X.InterfaceC1064730dhk
    public void setPos(int i) {
        this.g = i;
    }

    @Override // X.InterfaceC1064730dhk
    public void LIZ(VisualMode visualMode) {
        Intrinsics.checkNotNullParameter(visualMode, "<set-?>");
        this.h = visualMode;
    }

    public final void LJIILJJIL(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "<set-?>");
        this.a = fragmentActivity;
    }
}
