package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0yDw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853490yDw {
    public static final /* synthetic */ int LIZ = 0;

    public static LifecycleOwner LIZ(Context context) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        List<Fragment> fragments;
        Fragment fragment;
        if (context == null) {
            return null;
        }
        IIMInternalService.Companion.getClass();
        Object objLIZJ = C1844710xzm.LIZ().getUtilService().LIZJ(context);
        if ((objLIZJ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) objLIZJ) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && (fragments = supportFragmentManager.getFragments()) != null && (fragment = (Fragment) CollectionsKt___CollectionsKt.lastOrNull((List) fragments)) != null) {
            return fragment;
        }
        if (!(objLIZJ instanceof LifecycleOwner)) {
            return null;
        }
        return (LifecycleOwner) objLIZJ;
    }
}
