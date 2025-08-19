package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0daq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1060450daq {
    public final C1055690dTA LIZ;
    public TextView LIZIZ;
    public ViewGroup LIZJ;
    public StateViewModel<?> LIZLLL;

    public void LIZIZ(boolean z) {
    }

    public abstract void LIZJ(boolean z, boolean z2);

    public AbstractC1060450daq(C1055690dTA inputContext) {
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        this.LIZ = inputContext;
    }

    public void LIZ(View rootView, StateViewModel<?> viewModel) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZLLL = viewModel;
    }
}
