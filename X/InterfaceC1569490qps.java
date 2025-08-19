package X;

import Y.AObjectS13S0000000_3;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0qps, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1569490qps {
    void LIZ(String str, String str2);

    ViewGroup LIZIZ();

    void LIZLLL(FragmentActivity fragmentActivity, String str, Bundle bundle, C1554480qRf c1554480qRf, boolean z, C1569500qpt c1569500qpt, Runnable runnable, Function1 function1, AObjectS13S0000000_3 aObjectS13S0000000_3, C1569520qpv c1569520qpv, FragmentManager fragmentManager, C1569690qqC c1569690qqC);

    void LJ(BaseProfilePageDelegate baseProfilePageDelegate);

    void LJFF(User user);

    boolean LJI();

    ViewGroup getRootView();

    boolean isViewValid();

    void onHide();

    void onShow();
}
