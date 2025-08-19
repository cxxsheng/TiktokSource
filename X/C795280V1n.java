package X;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V1n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C795280V1n {
    public static void LIZ(BaseAccountFlowFragment fragment, C795270V1m errorParams) {
        Fragment fragmentFindFragmentByTag;
        BaseAccountFlowFragment baseAccountFlowFragment;
        String string;
        Bundle arguments;
        Parcelable parcelable;
        Bundle arguments2;
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(errorParams, "errorParams");
        String strValueOf = String.valueOf(((Step) fragment.k.getValue()).getValue());
        FragmentActivity activity = fragment.getActivity();
        if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
            fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(strValueOf);
        } else {
            fragmentFindFragmentByTag = null;
        }
        if (fragmentFindFragmentByTag instanceof BaseAccountFlowFragment) {
            baseAccountFlowFragment = (BaseAccountFlowFragment) fragmentFindFragmentByTag;
            Bundle arguments3 = fragment.getArguments();
            if (arguments3 != null && (parcelable = arguments3.getParcelable("third_auth_info")) != null && (arguments2 = baseAccountFlowFragment.getArguments()) != null) {
                arguments2.putParcelable("third_auth_info", parcelable);
            }
            Bundle arguments4 = fragment.getArguments();
            if (arguments4 != null && (string = arguments4.getString("platform")) != null && (arguments = baseAccountFlowFragment.getArguments()) != null) {
                arguments.putString("platform", string);
            }
        } else {
            baseAccountFlowFragment = fragment;
        }
        C0V6R.LIZLLL(baseAccountFlowFragment, errorParams.LIZ, errorParams.LIZIZ, errorParams.LIZJ, errorParams.LIZLLL, errorParams.LJ, errorParams.LJFF);
    }
}
