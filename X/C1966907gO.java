package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.mix2btn.Mix2BtnViewModel;

/* renamed from: X.07gO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1966907gO {
    public static Mix2BtnViewModel LIZ(Fragment fragment) {
        if (fragment != null && fragment.isAdded()) {
            return (Mix2BtnViewModel) ViewModelProviders.of(fragment).get(Mix2BtnViewModel.class);
        }
        return null;
    }
}
