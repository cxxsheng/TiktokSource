package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.socialnotice.quick.presenter.BaseNoticePresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lW5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1365020lW5 {
    public static void LIZ(BaseNoticePresenter baseNoticePresenter, Class clazz, IAbility ability) {
        Intrinsics.checkNotNullParameter(baseNoticePresenter, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(ability, "ability");
        String strLIZ = "";
        Fragment fragment = QPresenterKt.getFragment(baseNoticePresenter);
        if (fragment == null) {
            C0H5C.LIZ("registerAbility lifecycleOwner is null");
            return;
        }
        if ("".length() == 0) {
            strLIZ = C775550UNq.LIZ(fragment);
        }
        C788130Up6.LIZ.getClass();
        C788130Up6.LIZJ(clazz, ability, strLIZ, fragment);
    }
}
