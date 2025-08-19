package X;

import android.content.Context;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.user.GiftExhibitionHomeStats;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.WhiteCategoryCert;
import com.bytedance.android.live.profile.usecase.NewProfileTrackUseCase;
import java.util.HashMap;
import kotlin.Deprecated;

/* renamed from: X.0aoe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC953690aoe {
    void Bo(Context context);

    void Cb1(Context context);

    void EB0(Context context, WhiteCategoryCert.SubCertInfo subCertInfo);

    void K30(Context context, String str);

    void Le(FragmentActivity fragmentActivity, boolean z);

    boolean Ml0();

    @Deprecated(message = "直接使用NewProfileInfoViewModel的getLogUseCase或getLogUseCaseForUi")
    void N31(NewProfileTrackUseCase.LogProfileType logProfileType, HashMap<String, String> map);

    void OE(Context context);

    void Oh0(Context context);

    void PH0(Context context, String str);

    void Xa(FragmentActivity fragmentActivity, boolean z);

    void YH0(Context context, String str);

    void ai(FragmentActivity fragmentActivity);

    void ba1(Context context);

    void bh1(Context context, String str);

    void dismiss();

    void fH(FragmentActivity fragmentActivity);

    void jS0(DialogFragment dialogFragment);

    MutableLiveData k00();

    void lE(DialogFragment dialogFragment, NewProfileUser newProfileUser);

    void pF0(FragmentActivity fragmentActivity);

    void tS0(DialogFragment dialogFragment);

    void uH0(FragmentActivity fragmentActivity, int i, Class cls, String str);

    void ug1(FragmentActivity fragmentActivity);

    void w41(FragmentActivity fragmentActivity);

    void wi1(Context context);

    void x51(DialogFragment dialogFragment, NewProfileUser newProfileUser);

    MutableLiveData xP0();

    void xm0(Context context);

    void xq(Fragment fragment);

    void yU0(Context context, GiftExhibitionHomeStats giftExhibitionHomeStats);
}
