package X;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.shopping.api.IECVisualSearchService;
import com.bytedance.android.shopping.model.VisualSearchParam;
import com.bytedance.android.shopping.visualsearch.VisualSearchResultFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15h3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20628615h3 implements IECVisualSearchService {
    public static final C20628615h3 LIZ = new C20628615h3();

    @Override // com.bytedance.android.shopping.api.IECVisualSearchService
    public final void openVisualSearchResultFragment(Activity activity, VisualSearchParam param) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(param, "param");
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            VisualSearchResultFragment.Companion.getClass();
            VisualSearchResultFragment visualSearchResultFragment = new VisualSearchResultFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("argument_param", param);
            visualSearchResultFragment.setArguments(bundle);
            visualSearchResultFragment.show(fragmentActivity.getSupportFragmentManager(), "VisualSearchResultFragment");
        }
    }
}
