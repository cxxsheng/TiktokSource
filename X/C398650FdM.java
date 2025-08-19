package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.business.group.viewmodel.RecommendGroupInviteViewModel;

/* renamed from: X.0FdM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C398650FdM {
    public static RecommendGroupInviteViewModel LIZ(Activity activity) {
        FragmentActivity fragmentActivity;
        if (!(activity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activity) == null) {
            return null;
        }
        return (RecommendGroupInviteViewModel) C1727890uxM.LIZ(fragmentActivity).get(RecommendGroupInviteViewModel.class);
    }
}
