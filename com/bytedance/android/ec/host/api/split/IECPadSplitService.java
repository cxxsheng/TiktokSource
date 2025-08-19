package com.bytedance.android.ec.host.api.split;

import android.app.Activity;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.functions.Function0;

/* loaded from: classes53.dex */
public interface IECPadSplitService {
    int LIZ();

    void LIZIZ(FragmentActivity fragmentActivity, Function0 function0);

    boolean LIZJ(FragmentActivity fragmentActivity);

    void LIZLLL(Activity activity, DialogFragment dialogFragment, String str);

    boolean LJ(FragmentActivity fragmentActivity);

    boolean LJFF(Activity activity);

    boolean LJI();

    void addChangeOrientationListener(IECChangeOrientationListener iECChangeOrientationListener);

    int getScreenHeight();

    boolean isInPadLandscapeMode();

    void removeChangeOrientationListener(IECChangeOrientationListener iECChangeOrientationListener);
}
