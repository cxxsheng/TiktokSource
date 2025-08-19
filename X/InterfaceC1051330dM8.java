package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.bravo.input.InputControllerImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0dM8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1051330dM8 {
    C1051520dMR LIZ();

    C1050110dKA LIZIZ();

    InputControllerImpl LIZJ(BravoConfig bravoConfig, BravoInputConfig bravoInputConfig, FragmentActivity fragmentActivity);

    C1056150dTu LIZLLL();

    InputControllerImpl LJ(Fragment fragment, BravoConfig bravoConfig, BravoInputConfig bravoInputConfig, User user, FragmentActivity fragmentActivity, InterfaceC1051350dMA interfaceC1051350dMA, Function1 function1);

    void hideKeyboard();
}
