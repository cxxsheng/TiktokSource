package X;

import com.bytedance.android.livesdk.message.model.KtvMVInfo;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0PXa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public interface InterfaceC650590PXa {
    NextLiveData<List<KtvMVInfo>> LIZ();

    long LIZIZ();

    void LIZJ(KtvMVInfo ktvMVInfo);

    void LIZLLL();

    void LJ(Function1 function1, boolean z);

    void LJFF(C0PWQ c0pwq);

    void LJI(Function0<Unit> function0);

    NextLiveData<KtvMVInfo> LJII();

    void LJIIIIZZ(int i, String str, boolean z);

    void LJIIIZ(Function1 function1, boolean z);

    C0PWQ LJIIJ();

    NextLiveData<ArrayList<KtvMVInfo>> LJIIJJI();

    String getSingerId();

    void release();
}
