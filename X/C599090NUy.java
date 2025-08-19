package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.shopping.store.tabkit.container.TabKitActivity;

/* renamed from: X.0NUy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C599090NUy {
    /* JADX WARN: Multi-variable type inference failed */
    public static AbstractC603220NeX LIZ(InterfaceC599080NUx interfaceC599080NUx) {
        Context context;
        Fragment fragmentFindFragmentByTag;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        Fragment fragmentFindFragmentByTag2;
        FragmentManager childFragmentManager;
        View view;
        if ((interfaceC599080NUx instanceof View) && (view = (View) interfaceC599080NUx) != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        if (context instanceof TabKitActivity) {
            Fragment fragmentFindFragmentByTag3 = ((FragmentActivity) context).getSupportFragmentManager().findFragmentByTag("tabkit_fragment");
            if (!(fragmentFindFragmentByTag3 instanceof AbstractC603220NeX)) {
                return null;
            }
            return (AbstractC603220NeX) fragmentFindFragmentByTag3;
        }
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && (fragmentFindFragmentByTag2 = supportFragmentManager.findFragmentByTag("tabkit_bottom_sheet_fragment")) != null && (childFragmentManager = fragmentFindFragmentByTag2.getChildFragmentManager()) != null) {
            fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag("tabkit_fragment");
        } else {
            fragmentFindFragmentByTag = null;
        }
        if (!(fragmentFindFragmentByTag instanceof AbstractC603220NeX)) {
            return null;
        }
        return (AbstractC603220NeX) fragmentFindFragmentByTag;
    }
}
