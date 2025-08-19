package X;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.ss.android.ugc.luckybird.pendant.core.view.PendantStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0fYZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1135920fYZ {
    Integer getCurrentCountDownViewRemainTime();

    C1134720fWd getCurrentData();

    String getCurrentUIType();

    float getPendantOriginTopMargin();

    ConstraintLayout getPendantRootView();

    PendantStatus getPendantStatus();

    C1134720fWd getPermanentUIData();

    Context getViewContext();

    void r0(C1134720fWd c1134720fWd, boolean z, boolean z2, Function0<Unit> function0);

    void z1(boolean z, boolean z2);
}
