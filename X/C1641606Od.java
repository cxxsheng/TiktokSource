package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideActivityViewModel;

/* renamed from: X.06Od, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1641606Od {
    public static ShoppingGuideActivityViewModel LIZ(Context context) {
        FragmentActivity fragmentActivity;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        return (ShoppingGuideActivityViewModel) ViewModelProviders.of(fragmentActivity).get(ShoppingGuideActivityViewModel.class);
    }
}
