package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import kotlin.Lazy;

/* renamed from: X.0gSx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1170880gSx {
    public static C1170890gSy LIZ() {
        Lazy lazy = SearchTools.LIZ;
        FragmentActivity fragmentActivityLJIILL = SearchTools.LJIILL();
        if (fragmentActivityLJIILL == null) {
            return null;
        }
        return (C1170890gSy) ViewModelProviders.of(fragmentActivityLJIILL).get(C1170890gSy.class);
    }
}
