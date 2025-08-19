package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.search.visualsearch.VisualSearchActivity;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Yyw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C896150Yyw {
    @JvmStatic
    public static C896130Yyu LIZ(FragmentActivity fragmentActivity) {
        if (!(fragmentActivity instanceof VisualSearchActivity)) {
            return null;
        }
        return (C896130Yyu) ViewModelProviders.of(fragmentActivity).get(C896130Yyu.class);
    }
}
