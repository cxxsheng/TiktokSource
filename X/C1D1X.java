package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.familiar.tab.framework.compat.profile.SocialTabProfileFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D1X, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D1X {
    public static SocialTabProfileFragment LIZ(String configKey, C1D11 config) {
        Intrinsics.checkNotNullParameter(configKey, "configKey");
        Intrinsics.checkNotNullParameter(config, "config");
        SocialTabProfileFragment socialTabProfileFragment = new SocialTabProfileFragment();
        Bundle bundle = new Bundle();
        C2253211D0y.LIZ(bundle, configKey, config);
        socialTabProfileFragment.setArguments(bundle);
        return socialTabProfileFragment;
    }
}
