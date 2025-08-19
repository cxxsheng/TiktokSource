package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.PrivacySettingManager;
import com.ss.android.ugc.aweme.setting.serverpush.model.ChatPermission;
import com.ss.android.ugc.aweme.setting.ui.PrivacySettingCommonDialogFragment;
import com.ss.android.ugc.aweme.setting.ui.PrivateAccountSettingDialog;
import com.ss.android.ugc.aweme.setting.ui.mention.MentionPrivacyManageFragment;
import io.reactivex.Observable;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0W5j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public interface InterfaceC821760W5j {
    Observable LIZIZ(ChatPermission chatPermission);

    void LIZJ(String str);

    PrivateAccountSettingDialog LIZLLL(FragmentActivity fragmentActivity, boolean z, String str, String str2, String str3, String str4, Function1 function1);

    Observable<BaseResponse> LJ(ChatPermission chatPermission);

    boolean LJFF();

    void LJI();

    Observable LJII(User user);

    PrivacySettingManager LJIIIIZZ();

    Class<? extends Activity> LJIIIZ();

    void LJIIJ();

    void LJIIJJI(int i);

    Observable LJIIL(int i, String str);

    PrivacySettingCommonDialogFragment LJIILIIL(C1464905hc c1464905hc);

    boolean LJIILJJIL();

    void LJIILL(String str);

    MentionPrivacyManageFragment LJIILLIIL();

    List<Object> LJIIZILJ();

    MutableLiveData<Integer> LJIJ();

    void LJIJI(Context context, String str);

    void LJIJJ(FragmentManager fragmentManager, User user, int i, String str);

    void openShareBackFlowSettingDialog(String str);
}
