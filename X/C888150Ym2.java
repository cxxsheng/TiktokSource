package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmPageInfo;
import com.bytedance.android.btm.api.model.PageFinder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ym2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C888150Ym2 {
    public static final String LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        BtmPageInfo btmPageInfo = BtmSDK.INSTANCE.getBtmPageInfo(PageFinder.via(fragment));
        if (btmPageInfo != null) {
            return btmPageInfo.getPageBtm();
        }
        return null;
    }

    public static final boolean LIZIZ(Fragment fragment) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        if (fragment.isDetached() || (activity = fragment.getActivity()) == null || activity.isFinishing()) {
            return false;
        }
        return true;
    }
}
