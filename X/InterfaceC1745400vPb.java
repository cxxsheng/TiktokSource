package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0vPb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public interface InterfaceC1745400vPb {
    @Deprecated(message = "use curUserId instead")
    String LIZ();

    boolean LIZIZ(String str);

    void LIZJ(InterfaceC19389010mb interfaceC19389010mb);

    void LIZLLL(InterfaceC19388710mY interfaceC19388710mY);

    void LJ(Context context, String str, String str2);

    void LJFF();

    boolean LJI();

    void LJII(UserCertInfo userCertInfo, String str);

    void LJIIIIZZ(Context context, String str, String str2, Bundle bundle, Function0<Unit> function0, Function1<? super Bundle, Unit> function1);

    boolean LJIIIZ(User user);

    void LJIIJ();

    void LJIIJJI(Activity activity, String str, Bundle bundle);

    boolean LJIIL();

    void LJIILIIL(FragmentActivity fragmentActivity, int i, String str, Function2 function2);

    void LJIILJJIL(InterfaceC19388810mZ interfaceC19388810mZ);

    void LJIILL(InterfaceC19388810mZ interfaceC19388810mZ);

    void LJIILLIIL();

    Map LJIIZILJ(int i, String str, Map map);

    void LJIJ();

    void LJIJI();

    void LJIJJ(InterfaceC19389010mb interfaceC19389010mb);

    C1730410v1Q getAccountVerifyInfoFromUser(User user, Function1<? super C1843710xyA, Unit> function1);

    String getCurSecUserId();

    User getCurUser();

    String getCurUserId();

    @Deprecated(message = "use curUser instead")
    User getCurrentUser();

    boolean hasInitialized();

    boolean isChildrenMode();

    boolean isLogin();

    boolean isNewUser();
}
