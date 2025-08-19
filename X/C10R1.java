package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.header.ProfileSignatureView;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10R1, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10R1 extends C10R0 {
    public final String j = "PandaSignatureUser";

    @Override // X.C10TV
    public final String LJJIJIL() {
        return this.j;
    }

    @Override // X.C10R0, X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.LJJJJZI(viewGroup, activity);
        ProfileSignatureView profileSignatureViewLJJZ = LJJZ();
        if (profileSignatureViewLJJZ == null) {
            return viewGroup;
        }
        profileSignatureViewLJJZ.setSignatureClickable(false);
        ViewCompat.setAccessibilityDelegate(profileSignatureViewLJJZ, new AccessibilityDelegateCompat() { // from class: X.0Ly9
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                host.setClickable(false);
                info.setClickable(false);
            }
        });
        return viewGroup;
    }

    @Override // X.C10R0
    public final void LJJLJ(int i, String str, List<? extends TextExtraStruct> list, User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        ProfileSignatureView profileSignatureViewLJJZ = LJJZ();
        if (profileSignatureViewLJJZ != null) {
            profileSignatureViewLJJZ.c = false;
            profileSignatureViewLJJZ.r = false;
            profileSignatureViewLJJZ.b = false;
            profileSignatureViewLJJZ.d = false;
            profileSignatureViewLJJZ.a = false;
            profileSignatureViewLJJZ.e = null;
            profileSignatureViewLJJZ.w = profileSignatureViewLJJZ.v;
        }
        if (list == null) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        super.LJJLJ(i, str, list, user);
    }
}
