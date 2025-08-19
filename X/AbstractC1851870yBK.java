package X;

import X.InterfaceC1852260yBx;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent;
import com.ss.android.ugc.aweme.vh.UpdateStateFrom;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yBK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1851870yBK<S extends InterfaceC1852260yBx> extends SkylightVHComponent<S> {
    public DuxTextView LJIIJJI;

    @Override // X.AbstractC1852350yC6
    public final void LJJLIIIJJIZ() {
        this.LJIIJJI = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIIJ(), R.id.ehv);
    }

    @Override // com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent
    public final void LJJZZI(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    IMViewExtKt.setTopMargin(this.LJIIJJI, DuxUnitExtensionKt.dp2px(2));
                    return;
                }
                return;
            }
            IMViewExtKt.setTopMargin(this.LJIIJJI, 2);
            return;
        }
        IMViewExtKt.setTopMargin(this.LJIIJJI, C194200i9.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent
    public void LJJZZIII(S state, UpdateStateFrom from) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(from, "from");
        super.LJJZZIII(state, from);
        DuxTextView duxTextView = this.LJIIJJI;
        if (duxTextView != null) {
            duxTextView.setVisibility(0);
        }
    }
}
