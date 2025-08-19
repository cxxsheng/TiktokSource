package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.search.common.ECSearchDialogFragment;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gaO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1175490gaO {
    public static ECSearchDialogFragment LIZ(ECSearchParam param, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(param, "param");
        ECSearchDialogFragment eCSearchDialogFragment = new ECSearchDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("param", param);
        if (z) {
            str = "stub";
        } else {
            str = LiveAudienceAvatarConfig.DEFAULT;
        }
        bundle.putString("host_type", str);
        eCSearchDialogFragment.setArguments(bundle);
        return eCSearchDialogFragment;
    }
}
