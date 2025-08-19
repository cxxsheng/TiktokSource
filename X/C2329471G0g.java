package X;

import android.view.View;
import android.widget.ImageView;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G0g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2329471G0g extends C2329481G0h {
    @Override // com.bytedance.android.livehostapi.business.IHostProfile
    public final void LL(View targetView, int i, int i2) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        if (targetView instanceof ImageView) {
            ProfileServiceImpl.LIZ().getProfileLargeFontModeUtil().LIZ(i, i2, (ImageView) targetView);
        }
        targetView.requestLayout();
    }
}
