package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.interaction.browserecord.model.BrowseRecordViewModel;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1147, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1147 {
    @JvmStatic
    public static BrowseRecordViewModel LIZ(FragmentActivity activity, C114B view) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        BrowseRecordViewModel browseRecordViewModel = (BrowseRecordViewModel) ViewModelProviders.of(activity).get(BrowseRecordViewModel.class);
        if (!((ArrayList) browseRecordViewModel.l).contains(view)) {
            ((ArrayList) browseRecordViewModel.l).add(view);
        }
        return browseRecordViewModel;
    }
}
