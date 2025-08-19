package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.ChooseType;
import java.util.List;

/* renamed from: X.0KzH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC539640KzH {
    void LJIIJ(int i);

    void LJIIJJI(int i);

    String LJIIL();

    void LJIILIIL(int i, Activity activity, View view, User user, String str, ChooseType chooseType);

    void LJIILJJIL(String str, List<C2376871HuM> list);

    void LJIILL(int i);

    void LJIILLIIL();

    void LJIIZILJ(int i, FragmentActivity fragmentActivity, View view, User user, String str, ChooseType chooseType);

    void LJIJ(Bundle bundle, int i, short... sArr);

    void LJIJI();

    String LJIJJ();

    void LJIJJLI(int i);

    void LJIL(String str);

    void LJJIJ();

    void dismissProgressDialog();

    boolean onActivityResult(int i, int i2, Intent intent);

    void onClickUploadAvatarImage(int i);
}
