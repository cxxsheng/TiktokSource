package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.account.business.ui.AccountCountDownView;
import com.ss.android.ugc.aweme.account.utils.PhoneNumberUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V6G, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V6G {
    public static Boolean LIZIZ(FragmentActivity fragmentActivity, PhoneNumberUtil.PhoneNumber phoneNumber) {
        if (fragmentActivity == null) {
            return Boolean.FALSE;
        }
        Map<String, Boolean> value = ((C0V6H) ViewModelProviders.of(fragmentActivity).get(C0V6H.class)).b.getValue();
        String strLIZIZ = PhoneNumberUtil.LIZIZ(phoneNumber);
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
        if (value != null) {
            return value.get(strLIZIZ);
        }
        return null;
    }

    public static AccountCountDownView LIZ(FragmentActivity fragmentActivity, PhoneNumberUtil.PhoneNumber phoneNumber, boolean z) {
        if (fragmentActivity == null) {
            return null;
        }
        Map<String, AccountCountDownView> value = ((C0V6H) ViewModelProviders.of(fragmentActivity).get(C0V6H.class)).a.getValue();
        String strLIZIZ = PhoneNumberUtil.LIZIZ(phoneNumber);
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
        if (value == null) {
            return null;
        }
        AccountCountDownView accountCountDownView = value.get(strLIZIZ);
        if (accountCountDownView != null && accountCountDownView.LIZIZ() && !z) {
            value.remove(strLIZIZ);
            return null;
        }
        return accountCountDownView;
    }

    public static void LIZJ(FragmentActivity fragmentActivity, PhoneNumberUtil.PhoneNumber phoneNumber, AccountCountDownView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (fragmentActivity == null || phoneNumber == null) {
            return;
        }
        MutableLiveData<Map<String, AccountCountDownView>> mutableLiveData = ((C0V6H) ViewModelProviders.of(fragmentActivity).get(C0V6H.class)).a;
        String strLIZIZ = PhoneNumberUtil.LIZIZ(phoneNumber);
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
        Map<String, AccountCountDownView> value = mutableLiveData.getValue();
        if (value == null) {
            value = new LinkedHashMap<>();
        }
        if (value.get(strLIZIZ) == null) {
            value.put(strLIZIZ, view);
        }
        mutableLiveData.setValue(value);
    }

    public static void LIZLLL(FragmentActivity fragmentActivity, PhoneNumberUtil.PhoneNumber phoneNumber, Boolean bool) {
        if (fragmentActivity == null || phoneNumber == null) {
            return;
        }
        MutableLiveData<Map<String, Boolean>> mutableLiveData = ((C0V6H) ViewModelProviders.of(fragmentActivity).get(C0V6H.class)).b;
        String strLIZIZ = PhoneNumberUtil.LIZIZ(phoneNumber);
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "formatNumber(...)");
        Map<String, Boolean> value = mutableLiveData.getValue();
        if (value == null) {
            value = new LinkedHashMap<>();
        }
        if (bool == null) {
            value.remove(strLIZIZ);
        } else {
            value.put(strLIZIZ, bool);
        }
        mutableLiveData.setValue(value);
    }
}
