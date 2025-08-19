package X;

import com.bytedance.android.horizon.HorizonView;
import com.bytedance.android.horizon.progress.IHorizonProgressEnable;
import com.bytedance.android.horizon.viewmodel.HorizonItemViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0tDO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public interface InterfaceC1660950tDO {
    C1662030tF8 LJ();

    C1660630tCs LJFF();

    InterfaceC1660400tCV LJIIIIZZ();

    HorizonItemViewModel getHorizonItemViewModel();

    IHorizonProgressEnable getHorizonProgressEnable();

    Function0<Unit> getLoopListener();

    HorizonView getProgressCallback();

    Function0<Unit> getRealLoopListener();
}
