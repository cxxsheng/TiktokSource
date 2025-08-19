package X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.inputpanel.InputEditPanel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0y5I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1848130y5I {
    void LIZ(View view);

    void LIZIZ();

    void LIZJ(String str);

    void LIZLLL(InputEditPanel inputEditPanel, Function0<Unit> function0);

    boolean LJ();

    void LJFF(InputEditPanel inputEditPanel);

    void LJI(View view);

    String LJII();

    void LJIIIIZZ(Function0<Unit> function0);

    void LJIIIZ(InputEditPanel inputEditPanel, Function0<Unit> function0);

    Task<Boolean> LJIIJ(String str, Map<String, String> map);

    void LJIIJJI(FragmentActivity fragmentActivity);

    boolean LJIIL();

    IMContact LJIILIIL();

    void LJIILJJIL(C1848160y5L c1848160y5L);

    boolean LJIILL();

    void LJIILLIIL();

    void LJIIZILJ();

    void LJIJ(FragmentActivity fragmentActivity);

    Task<Boolean> LJIJI(String str);

    void LJIJJ();

    boolean canReply();

    Bundle getBundle();

    String getEnterFrom();

    int getLayoutId();

    void onCreate();

    void onPause();

    void onResume();
}
