package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0yMI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1858670yMI {
    void LIZ();

    Long LIZIZ();

    void LIZJ();

    boolean LIZLLL(FragmentActivity fragmentActivity, InterfaceC1857400yKF interfaceC1857400yKF, Function0<String> function0);

    boolean LJ();

    C1290240jZT LJFF();

    int LJI();

    Object LJII(Object obj);

    String LJIIIIZZ();

    String LJIIIZ();

    boolean LJIIJ(FragmentActivity fragmentActivity, IMSessionInteract iMSessionInteract);

    void LJIIJJI(String str, DialogFragment dialogFragment);

    int LJIIL();

    String LJIILIIL();

    void LJIILJJIL(Context context);

    void LJIILL(FragmentActivity fragmentActivity, long j, Map<String, String> map);

    C2249311Cu6 LJIILLIIL(ViewGroup viewGroup, int i);

    String LJIIZILJ();

    String LJIJ();

    void LJIJI(Activity activity);

    boolean LJIJJ(FragmentActivity fragmentActivity, IMSessionInteract iMSessionInteract, Function0 function0);

    int LJIJJLI();

    String LJIL();

    void LJJ(DialogFragment dialogFragment, FrameLayout frameLayout);

    void LJJI(FragmentActivity fragmentActivity, Function1<? super Boolean, Unit> function1);

    void LJJIFFI(Activity activity, Function1<? super Boolean, Unit> function1);

    void LJJII(Context context, User user, Bundle bundle, String str, String str2, String str3, String str4, Object obj);

    void LJJIII();

    C1860180yOj LJJIIJ(FragmentActivity fragmentActivity, InterfaceC1857280yK3 interfaceC1857280yK3);

    void dismissFloatWindow(String str);

    boolean floatWindowIsShowing();

    Long getRoomId();

    boolean inLivingRoom();

    boolean isAudienceLinkEngineOn();

    boolean isFaceLiveSdkActivity(Activity activity);

    boolean isLiveAvailable();

    boolean isLiveTalkRoomFloatWindowShowing();

    boolean isStreaming();

    void matchRoomOnDismissDialog(String str);

    void openLiveBrowser(String str, Bundle bundle, Context context);

    void pauseLive();

    void showDefaultNotificationSettingDialog(Context context, String str);

    Boolean showUserCellularEnable();

    void stopShowFloat();
}
