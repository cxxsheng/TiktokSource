package X;

import androidx.fragment.app.FragmentManager;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.setting.serverpush.model.ChatPermission;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0yIQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1856270yIQ {
    PushSettings LIZ();

    Observable<BaseResponse> LIZIZ(ChatPermission chatPermission);

    void LIZJ(FragmentManager fragmentManager, Function1<? super Boolean, Unit> function1);

    C0W5I LIZLLL();

    void LJ(C1856280yIR c1856280yIR);

    int LJFF(String str);

    void LJI();

    void LJII();

    void LJIIIIZZ();

    boolean LJIIIZ();

    void LJIIJ();

    void LJIIJJI();

    void LJIIL(String str, InterfaceC20634415hz interfaceC20634415hz);

    void LJIILIIL(PushSettings pushSettings, String str);

    boolean LJIILJJIL();

    int getCurrentUserFollowDisableIronFansStatus();

    BottomSheetDialogFragment getEnableImGuideBottomSheet(ChatPermission chatPermission);

    String getHasHelpDeskEntranceSettingsUrl();

    BaseResponse setPushSettingItem(String str, int i);
}
