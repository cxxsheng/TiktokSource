package X;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fso, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1148470fso {
    public static void LIZ(FragmentActivity activity, FrameLayout videoContainer, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoContainer, "videoContainer");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388659;
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.cse);
        int iIndexOfChild = viewGroup.indexOfChild(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.xif));
        if (iIndexOfChild != -1 && z) {
            viewGroup.addView(videoContainer, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(videoContainer, layoutParams);
        }
    }
}
