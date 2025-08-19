package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.singlecreation.SCreationPageTag;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

/* renamed from: X.0Ttj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public interface InterfaceC765520Ttj {
    boolean LIZ(Activity activity, AbstractC2274651Dts abstractC2274651Dts);

    Class<? extends FragmentActivity> LIZIZ();

    boolean LIZJ(Activity activity);

    boolean LIZLLL(Activity activity);

    String LJ(Activity activity, String str);

    boolean LJFF(Activity activity, String str, String str2);

    Class<? extends AbstractC2274651Dts> LJI(SCreationPageTag sCreationPageTag);

    void LJII(Activity activity, SCreationPageTag sCreationPageTag);

    AbstractC2274071Dsw LJIIIIZZ(SCreationPageTag sCreationPageTag);

    boolean LJIIIZ(Activity activity, SCreationPageTag sCreationPageTag);

    void closePage(Activity activity, SCreationPageTag sCreationPageTag);

    boolean finishVideoRecordNewActivityCompat(Activity activity);

    LifecycleOwner getLifecycleOwnerCompat(LifecycleOwner lifecycleOwner);

    @Deprecated(message = "请使用getLifecycleOwnerCompat", replaceWith = @ReplaceWith(expression = "getLifecycleOwnerCompatV1(lifecycleOwner)", imports = {}))
    LifecycleOwner getLifecycleOwnerCompatV1(LifecycleOwner lifecycleOwner);

    ViewModelProvider getViewModelProviderCompat(FragmentActivity fragmentActivity);

    @Deprecated(message = "请使用getViewModelProviderCompat", replaceWith = @ReplaceWith(expression = "getViewModelProviderCompatV1(activity)", imports = {}))
    ViewModelProvider getViewModelProviderCompatV1(FragmentActivity fragmentActivity);

    boolean isRecordPageCompat(Activity activity);
}
