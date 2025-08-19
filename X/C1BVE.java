package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.homepage.tab.ui.HomeBottomTabViewCreator;
import com.ss.android.ugc.aweme.homepage.tab.ui.bottom.MainBottomTabViewNew;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BVE, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BVE implements C1BXD {
    public final Fragment LIZ;
    public final MainBottomTabViewNew LIZIZ;
    public final View LIZJ;
    public final ViewGroup LIZLLL;
    public final HomeBottomTabViewCreator LJ;
    public final HashMap<String, WeakReference<View>> LJFF;

    @Override // X.C1BXD
    public final View getTabView(String str) {
        WeakReference<View> weakReference = this.LJFF.get(str);
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public C1BVE(Fragment fragment, MainBottomTabViewNew parentView, View container, ViewGroup mRootView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(mRootView, "mRootView");
        this.LIZ = fragment;
        this.LIZIZ = parentView;
        this.LIZJ = container;
        this.LIZLLL = mRootView;
        this.LJ = HomeBottomTabViewCreator.LIZ;
        this.LJFF = new HashMap<>();
    }
}
