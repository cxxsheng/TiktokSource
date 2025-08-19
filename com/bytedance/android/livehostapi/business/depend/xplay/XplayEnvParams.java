package com.bytedance.android.livehostapi.business.depend.xplay;

import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class XplayEnvParams {
    public FragmentActivity LIZ;
    public String LIZIZ = "";
    public String LIZJ = "";

    public final void setFragmentActivity(FragmentActivity fragmentActivity) {
        this.LIZ = fragmentActivity;
    }

    public final void setDeviceId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZJ = str;
    }

    public final void setUserId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }
}
