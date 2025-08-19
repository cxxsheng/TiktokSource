package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0goG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1184090goG extends LifecycleObserver {
    public static final C1184110goI B1 = C1184110goI.LIZ;

    void PM0();

    boolean closeKiwiMode(Function1<? super C1212300hXl, Boolean> function1, Function1<? super C1212300hXl, Boolean> function12);

    void hideKiwiSheetWindow();

    boolean lx0(C1212270hXi c1212270hXi);

    boolean ne1(C1212270hXi c1212270hXi, boolean z, C881690Ybc c881690Ybc);

    View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, Function2<? super C1182310glO, ? super ViewGroup, Unit> function2);
}
