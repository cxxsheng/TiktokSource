package X;

import Y.ACListenerS58S0100000_21;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Y9i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C873750Y9i extends C0Y2V<InterfaceC863880Xnz> {
    public InterfaceC863880Xnz c;
    public Function1<? super View, Unit> d;
    public Function1<? super String, Unit> e;

    @Override // X.C0Y2V
    public final void U() {
        getQuery().find(R.id.ocl).clickListener(new ACListenerS58S0100000_21(this, 29));
    }

    @Override // X.C0Y2V
    public final void T(QModel qModel) {
        this.c = (InterfaceC863880Xnz) qModel;
    }
}
