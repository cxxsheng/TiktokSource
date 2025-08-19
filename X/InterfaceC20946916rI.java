package X;

import com.bytedance.android.live.revlink.impl.pk.utils.AutoMatchSource;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkAutoMatchManager;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.16rI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC20946916rI {
    void LIZ(InterfaceC20863716ds interfaceC20863716ds);

    C20982116wy LIZIZ();

    void LIZJ(ILinkerMessage iLinkerMessage);

    void LIZLLL(C20982616x3 c20982616x3);

    boolean LJ();

    void LJFF(long j, InterfaceC20984416xL interfaceC20984416xL, PkAutoMatchManager.AutoMatchRequestSource autoMatchRequestSource, Function1 function1);

    NextLiveData<C210148175j> LJI();

    boolean LJII(ILinkerMessage iLinkerMessage);

    void LJIIIIZZ(AutoMatchSource autoMatchSource);

    void dismissDialog();

    List<InterfaceC20983216x9> getListeners();

    boolean isInviting();
}
