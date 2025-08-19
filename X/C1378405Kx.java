package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.openplatform.ui.AuthShowInfoFragment;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Kx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1378405Kx {
    public static AuthShowInfoFragment LIZ(int i, boolean z, Function1 animationStart) {
        Intrinsics.checkNotNullParameter(animationStart, "animationStart");
        AuthShowInfoFragment authShowInfoFragment = new AuthShowInfoFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        bundle.putBoolean("isHorizontal", z);
        bundle.putInt("res", R.layout.__res_0x7f0d2726);
        authShowInfoFragment.setArguments(bundle);
        authShowInfoFragment.c = animationStart;
        return authShowInfoFragment;
    }
}
