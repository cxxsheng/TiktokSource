package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileTagContent;

/* renamed from: X.0apT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC954200apT {
    ViewGroup.LayoutParams LIZ();

    boolean LIZIZ(ProfileTagContent profileTagContent, InterfaceC954850aqW interfaceC954850aqW);

    View LIZJ(Context context);

    void LIZLLL(ProfileTagContent profileTagContent, NewProfileUser newProfileUser, InterfaceC954850aqW interfaceC954850aqW);

    void LJ(ProfileTagContent profileTagContent, NewProfileUser newProfileUser, InterfaceC954850aqW interfaceC954850aqW);

    void LJFF(Fragment fragment, View view, ProfileTagContent profileTagContent, InterfaceC954850aqW interfaceC954850aqW, NewProfileUser newProfileUser);

    boolean LJI(ProfileTagContent profileTagContent, NewProfileUser newProfileUser, InterfaceC954850aqW interfaceC954850aqW);

    void LJII(NewProfileUser newProfileUser, InterfaceC954850aqW interfaceC954850aqW);

    long getType();
}
