package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.helper.ambient.PropertyManagerViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03OF, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03OF {
    public static final PropertyManagerViewModel LIZ(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (PropertyManagerViewModel) ViewModelProviders.of(context).get(PropertyManagerViewModel.class);
    }
}
