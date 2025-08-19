package X;

import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.16qv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC20944616qv {
    List<IAnchorLinkUser> LIZ();

    void LIZJ(int i, String str);

    Disposable LJ(Function2<? super List<? extends IAnchorLinkUser>, ? super Integer, Unit> function2);

    void LJII(InterfaceC20939616q7 interfaceC20939616q7);

    Map<String, String> LJIIL();

    void LJIJ(InterfaceC20939616q7 interfaceC20939616q7);

    IAnchorLinkUser getGuestInfo(String str, String str2);

    List<IAnchorLinkUser> getOnlineUserList();
}
