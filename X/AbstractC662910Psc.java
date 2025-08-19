package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.liveinteract.pre.VerticalNitaInflate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Psc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC662910Psc<T> implements InterfaceC662920Psd<T> {
    public final InterfaceC664060PuT a;
    public ViewGroup b;
    public final int c;

    @Override // X.InterfaceC663840Pu7
    public final void LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public int LJ() {
        return 0;
    }

    @Override // X.InterfaceC662920Psd
    public void LJIIJ(int i, C0CAT action, Object obj) {
        Intrinsics.checkNotNullParameter(action, "action");
    }

    public String LJII() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    @Override // X.InterfaceC663840Pu7
    public final View LJJJJJL() {
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            return null;
        }
        return viewGroup;
    }

    public AbstractC662910Psc(InterfaceC664060PuT interfaceC664060PuT) {
        int feedType;
        this.a = interfaceC664060PuT;
        if (interfaceC664060PuT != null) {
            feedType = interfaceC664060PuT.getFeedType();
        } else {
            feedType = 0;
        }
        this.c = feedType;
    }

    @Override // X.InterfaceC663840Pu7
    public void LIZ(Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLIZ = VerticalNitaInflate.LIZ(LJ(), context, null, LJII(), false);
        Intrinsics.checkNotNull(viewLIZ, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewLIZ;
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.b = viewGroup;
        viewGroup.setClipChildren(false);
    }
}
