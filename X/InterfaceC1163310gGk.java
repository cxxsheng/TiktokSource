package X;

import Y.AObjectS157S0100000_19;
import Y.AObjectS164S0100000_26;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.search.component.keyboard.KeyboardState;

/* renamed from: X.0gGk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1163310gGk extends IAbility {
    void Ak1(String str);

    String BQ0();

    void E60(String str);

    void Jm(FragmentActivity fragmentActivity, AObjectS157S0100000_19 aObjectS157S0100000_19);

    void KI0(Fragment fragment, AObjectS164S0100000_26 aObjectS164S0100000_26);

    void KT(View view, String str);

    void N41(LifecycleOwner lifecycleOwner, Observer<KeyboardState> observer);

    void RH0(View view, String str);

    void RL(String str);

    void Xf0(LifecycleOwner lifecycleOwner, Observer<C1163320gGl> observer);

    int getSoftInputMode();

    View iA0();

    int iJ0();

    boolean isKeyboardShowing();

    boolean jI0();

    void ot0(String str);
}
