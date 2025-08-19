package X;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.profile.util.ProfileSchemaKey;
import com.ss.android.ugc.aweme.profile.widget.MyCollectionWidgetAction;
import com.ss.android.ugc.aweme.profile.widget.ProfileCollectWidgetManager;
import kotlin.jvm.internal.ALambdaS51S0001000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Rk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19288510Rk {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(BasePandaFragment profileFragment, C19290610Sf pandaFragmentData) {
        int i;
        Intent intent;
        Intrinsics.checkNotNullParameter(profileFragment, "profileFragment");
        Intrinsics.checkNotNullParameter(pandaFragmentData, "pandaFragmentData");
        pandaFragmentData.getClass();
        ProfileSchemaKey profileSchemaKey = ProfileSchemaKey.TARGET_LANDING_TAB;
        if (StringUtilKt.isNotNullOrEmpty(pandaFragmentData.LIZLLL(profileSchemaKey)) && pandaFragmentData.LIZJ(profileSchemaKey) == 0) {
            String strLIZLLL = pandaFragmentData.LIZLLL(profileSchemaKey);
            String strLIZLLL2 = pandaFragmentData.LIZLLL(ProfileSchemaKey.TARGET_LANDING_FAVORITE_SUB_TAB);
            if (strLIZLLL2 != null) {
                i = Integer.parseInt(strLIZLLL2);
            } else {
                i = -1;
            }
            if (C19274310Ly.LIZ() && C19274410Lz.LIZ() == 1 && Intrinsics.areEqual(strLIZLLL, "16")) {
                C1281520jLP.LIZ(profileFragment.getContext(), new ALambdaS51S0001000_38(i, 9));
            } else {
                FragmentActivity activity = profileFragment.getActivity();
                if (activity != null && (intent = activity.getIntent()) != null) {
                    intent.putExtra(profileSchemaKey.getKeyStr(), pandaFragmentData.LIZLLL(profileSchemaKey));
                }
                if (i != -1) {
                    Bundle arguments = profileFragment.getArguments();
                    if (arguments != null) {
                        arguments.putBoolean("collection_to_sub_tab", true);
                    }
                    Bundle arguments2 = profileFragment.getArguments();
                    if (arguments2 != null) {
                        arguments2.putInt("collection_sub_tab_id", i);
                    }
                }
            }
            pandaFragmentData.LIZ(profileSchemaKey);
        }
        if (!C3157014e.LIZ()) {
            ProfileSchemaKey profileSchemaKey2 = ProfileSchemaKey.TARGET_LANDING_SCHEMA;
            if (StringUtilKt.isNotNullOrEmpty(pandaFragmentData.LIZLLL(profileSchemaKey2)) && pandaFragmentData.LIZJ(profileSchemaKey2) == 0) {
                String strLIZLLL3 = pandaFragmentData.LIZLLL(profileSchemaKey2);
                if (strLIZLLL3 == null) {
                    strLIZLLL3 = "";
                }
                SmartRouter.buildRoute(profileFragment.getContext(), strLIZLLL3).open();
                pandaFragmentData.LIZ(profileSchemaKey2);
            }
            String strLIZLLL4 = pandaFragmentData.LIZLLL(ProfileSchemaKey.ENTER_FROM);
            MyCollectionWidgetAction.f.getClass();
            if (Intrinsics.areEqual(strLIZLLL4, MyCollectionWidgetAction.g.getValue())) {
                ProfileCollectWidgetManager profileCollectWidgetManager = ProfileCollectWidgetManager.LIZ;
                ProfileCollectWidgetManager.LIZJ();
            }
        }
    }
}
