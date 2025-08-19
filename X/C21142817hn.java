package X;

import Y.AObjectS521S0100000_43;
import android.content.DialogInterface;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.annie.api.container.HybridDialog;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17hn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21142817hn extends AbstractC1564450qhk<HybridDialog> implements C17MJ {
    public final C21143017hp e;

    @Override // X.C17MJ
    public final void wo() {
    }

    public final void LIZIZ() {
        ((ArrayList) this.d).clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C17MJ
    public final DialogFragment j60() {
        return (DialogFragment) this.b;
    }

    @Override // X.AbstractC1546330qEW
    public final void LIZ() {
        ((ArrayList) this.d).clear();
        ((HybridDialog) this.b).close();
    }

    @Override // X.C17MJ
    public final void CQ(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.e.LJI.LIZ(action);
    }

    @Override // X.C17MJ
    public final void Z41(Function1<? super DialogInterface, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.e.LJFF.LIZ(action);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21142817hn(C21143017hp model, HybridDialog originalDialog) {
        super(originalDialog, model);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(originalDialog, "originalDialog");
        this.e = model;
        ((HybridDialog) this.b).registerActionListener(new HybridDialog.IDialogActionListener() { // from class: X.17ho
            @Override // com.bytedance.android.annie.api.container.HybridDialog.IDialogActionListener
            public final /* synthetic */ void onScroll(int i) {
                HybridDialog.IDialogActionListener.CC.$default$onScroll(this, i);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.android.annie.api.container.HybridDialog.IDialogActionListener
            public final void onShow() {
                C21142817hn c21142817hn = this.LIZ;
                c21142817hn.e.LJ.LIZJ(((DialogFragment) c21142817hn.b).getDialog());
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.bytedance.android.annie.api.container.HybridDialog.IDialogActionListener
            public final void onDismiss() {
                C21142817hn c21142817hn = this.LIZ;
                c21142817hn.e.LJFF.LIZJ(((DialogFragment) c21142817hn.b).getDialog());
                if (((Boolean) C0Q69.LIZIZ.getValue(null, C0Q69.LIZ[0])).booleanValue()) {
                    this.LIZ.LIZIZ();
                }
            }
        });
        ((HybridDialog) this.b).setOnDestroyCallback(new AObjectS521S0100000_43(this, 218));
    }
}
