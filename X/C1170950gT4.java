package X;

import android.R;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseFragment;
import com.ss.android.ugc.aweme.search.swipeback.SwipeBackLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gT4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1170950gT4 {
    public FragmentActivity LIZ;
    public final Fragment LIZIZ;
    public SwipeBackLayout LIZJ;

    public C1170950gT4(SearchSwipeBaseFragment swipeBackFragment) {
        Intrinsics.checkNotNullParameter(swipeBackFragment, "swipeBackFragment");
        this.LIZIZ = swipeBackFragment instanceof Fragment ? swipeBackFragment : null;
    }

    public final void LIZ(View view) {
        FragmentActivity fragmentActivity;
        Resources.Theme theme;
        TypedArray typedArrayObtainStyledAttributes;
        if (view.getBackground() == null && (fragmentActivity = this.LIZ) != null && (theme = fragmentActivity.getTheme()) != null && (typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(new int[]{R.attr.windowBackground})) != null) {
            Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(0, 0));
            typedArrayObtainStyledAttributes.recycle();
            if (numValueOf != null) {
                view.setBackgroundResource(numValueOf.intValue());
            }
        }
    }
}
