package X;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.scene.Scene;
import com.bytedance.scene.State;
import com.bytedance.scene.navigation.Record;
import java.util.List;

/* renamed from: X.1Dtw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public interface InterfaceC2274691Dtw {
    String LJIIJJI(String str);

    void LJIILIIL(String str);

    void LJIILJJIL(LifecycleOwner lifecycleOwner, InterfaceC2276231DwQ interfaceC2276231DwQ);

    void LJIILL(Bundle bundle);

    void LJIILLIIL(InterfaceC2276231DwQ interfaceC2276231DwQ);

    void LJIIZILJ();

    void LJIJ(State state);

    void LJIJI();

    boolean LJIJJ();

    Record LJIJJLI(Scene scene);

    void LJIL(Context context, Bundle bundle, InterfaceC709770Rm0 interfaceC709770Rm0, State state);

    void LJJ(State state);

    void LJJI(C673800QOh c673800QOh);

    void LJJIFFI(Scene scene);

    void LJJII();

    void LJJIII(Scene scene, boolean z);

    boolean LJJIIJ();

    void LJJIIJZLJL();

    List<Scene> LJJIIZ();

    void LJJIIZI(Class cls, C2275051DuW c2275051DuW);

    void LJJIJ(Scene scene, C2274001Dsp c2274001Dsp);

    void LJJIJIIJI(Scene scene, C2268891Dka c2268891Dka);

    Scene getCurrentScene();

    void onWindowFocusChanged(boolean z);

    void pop();
}
