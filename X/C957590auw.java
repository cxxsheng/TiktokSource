package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.WhiteCategoryCert;
import com.bytedance.android.live.profile.whitetag.WhiteCertSubDialogFragment;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0auw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957590auw {
    public static void LIZ(Context context, WhiteCategoryCert.SubCertInfo subCertInfo, boolean z, UserProfileEvent userProfileEvent, DataCenter dataCenter, NewProfileUser newProfileUser) {
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context);
        if (fragmentActivityLIZIZ != null) {
            WhiteCertSubDialogFragment whiteCertSubDialogFragment = new WhiteCertSubDialogFragment();
            whiteCertSubDialogFragment.pageInfo = subCertInfo;
            whiteCertSubDialogFragment.selfIsAnchor = z;
            whiteCertSubDialogFragment.originUserProfileEvent = userProfileEvent;
            whiteCertSubDialogFragment.dataCenter = dataCenter;
            whiteCertSubDialogFragment.targetUser = newProfileUser;
            FragmentManager supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            whiteCertSubDialogFragment.show(supportFragmentManager, "WhiteCertSubDialogFragment");
        }
    }
}
