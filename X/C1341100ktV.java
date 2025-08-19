package X;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseCollectView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ktV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1341100ktV extends BaseCollectView {
    public final View LIZ;
    public final Context LIZIZ;
    public final Function1<Function0<Unit>, Unit> LIZJ;
    public String LIZLLL;
    public boolean LJ;

    @Override // X.InterfaceC1340780ksz
    public final void setToUnCollect(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseCollectView
    public final TextView textView() {
        return null;
    }

    @Override // X.InterfaceC1340780ksz
    public final Context context() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1340780ksz
    public final View rootView() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1340780ksz
    public final void setToCollect(boolean z) {
        this.LIZ.setBackground(ResUtilKt.getDrawable(R.drawable.__res_0x7f081753));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1341100ktV(DmtButton rootView, Context context, Function1 function1) {
        super(function1, AFLambdaS365S0000000_12.get$arr$(685));
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = rootView;
        this.LIZIZ = context;
        this.LIZJ = function1;
        this.LIZLLL = "";
    }
}
