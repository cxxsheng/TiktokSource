package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.im.sdk.detail.historymedia.viewmodel.NewHistoryMediaViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v3O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1731630v3O {
    public static final /* synthetic */ int LIZ = 0;

    public static NewHistoryMediaViewModel LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        NewHistoryMediaViewModel newHistoryMediaViewModel = (NewHistoryMediaViewModel) ViewModelProviders.of(fragment).get(NewHistoryMediaViewModel.class);
        newHistoryMediaViewModel.b = fragment.getContext();
        return newHistoryMediaViewModel;
    }
}
