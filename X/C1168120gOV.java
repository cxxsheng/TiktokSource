package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0gOV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1168120gOV {
    @JvmStatic
    public static boolean LIZ(Context context) {
        FragmentActivity fragmentActivity;
        SearchResultParam searchResultParam;
        Boolean hotspotWeakHideStyle;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity == null || (searchResultParam = ((C1168130gOW) ViewModelProviders.of(fragmentActivity).get(C1168130gOW.class)).a) == null || (hotspotWeakHideStyle = searchResultParam.getHotspotWeakHideStyle()) == null) {
            return false;
        }
        return hotspotWeakHideStyle.booleanValue();
    }
}
