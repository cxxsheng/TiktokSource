package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.pre.VerticalNitaInflate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PtE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC663290PtE<T> implements InterfaceC663840Pu7<T> {
    public final MicSeatScene a;
    public final InterfaceC664060PuT b;
    public ViewGroup c;

    @Override // X.InterfaceC663840Pu7
    public void LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public int LJIILIIL() {
        return 0;
    }

    @Override // X.InterfaceC663840Pu7
    public void onDetach() {
    }

    public final InterfaceC664060PuT LJIILJJIL() {
        return this.b;
    }

    public final MicSeatScene LJIIZILJ() {
        return this.a;
    }

    @Override // X.InterfaceC663840Pu7
    public View LJJJJJL() {
        return LJIILLIIL();
    }

    public final int LJIIL() {
        InterfaceC664060PuT interfaceC664060PuT = this.b;
        if (interfaceC664060PuT != null) {
            return interfaceC664060PuT.getFeedType();
        }
        return 0;
    }

    public String LJIILL() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public final ViewGroup LJIILLIIL() {
        ViewGroup viewGroup = this.c;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("root");
        return null;
    }

    public final void LJIJ(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.c = viewGroup;
    }

    public View LJIIJJI(int i) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), i);
    }

    @Override // X.InterfaceC663840Pu7
    public void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLIZ = VerticalNitaInflate.LIZ(LJIILIIL(), context, null, LJIILL(), false);
        Intrinsics.checkNotNull(viewLIZ, "null cannot be cast to non-null type android.view.ViewGroup");
        LJIJ((ViewGroup) viewLIZ);
    }

    public AbstractC663290PtE(MicSeatScene scene, InterfaceC664060PuT interfaceC664060PuT) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a = scene;
        this.b = interfaceC664060PuT;
    }
}
