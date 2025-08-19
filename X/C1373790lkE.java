package X;

import android.widget.ImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.aienhance.panel.AiEnhancePanelScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lkE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1373790lkE implements InterfaceC2236031CWw {
    public final /* synthetic */ AiEnhancePanelScene LIZ;

    @Override // X.InterfaceC2236031CWw
    public final void LIZ() {
    }

    public C1373790lkE(AiEnhancePanelScene aiEnhancePanelScene) {
        this.LIZ = aiEnhancePanelScene;
    }

    @Override // X.InterfaceC2236031CWw
    public final void LIZLLL(int i) {
        this.LIZ.getUiActions().LIZIZ.invoke(Integer.valueOf(i));
        ImageView imageView = this.LIZ.b;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnClear");
            imageView = null;
        }
        imageView.setImageResource(R.drawable.__res_0x7f082714);
    }

    @Override // X.InterfaceC2236031CWw
    public final void LIZIZ(int i, int i2) {
        this.LIZ.getUiActions().LIZJ.invoke(Integer.valueOf(i), Integer.valueOf(i2));
    }
}
