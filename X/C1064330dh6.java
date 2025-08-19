package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.log.SceneViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dh6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1064330dh6 {
    public static final /* synthetic */ int LIZ = 0;

    public static C1064340dh7 LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(activity);
        String name = activity.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return (C1064340dh7) ((SceneViewModel) viewModelProviderOf.get(name, SceneViewModel.class)).a.getValue();
    }
}
