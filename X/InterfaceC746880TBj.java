package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.services.publish.PublishOutput;
import com.ss.android.ugc.aweme.utils.AnchorUpdater;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0TBj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public interface InterfaceC746880TBj extends C0TA2 {
    void Ib();

    MutableLiveData<Integer> LIZ();

    MutableLiveData LIZLLL();

    Function1<Integer, Boolean> LJ();

    AnchorUpdater LJFF();

    <T> void LJII(Class<T> cls, Function1<? super T, Unit> function1);

    void LJIIIZ();

    void LJIIL(C0TAQ c0taq);

    MutableLiveData LJIILJJIL();

    MutableLiveData<Boolean> Sa();

    MutableLiveData<Boolean> isPoiAdd();

    void onSaveDraft(PublishOutput publishOutput);
}
