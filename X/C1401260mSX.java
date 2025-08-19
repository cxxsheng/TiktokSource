package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.moment.dialog.MomentPartSeeDialog;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentUtilsInnerKt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.model.RelationLabelExtra;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mSX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1401260mSX {
    public static final C1401260mSX LIZ = new C1401260mSX();

    public static boolean LIZJ(Aweme aweme) {
        if (!C1404840mYJ.LIZJ(aweme) && LIZIZ(aweme)) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(Aweme aweme) {
        String momentVisible;
        RelationDynamicLabel relationLabel;
        RelationLabelExtra extra;
        if (aweme != null && (relationLabel = aweme.getRelationLabel()) != null && (extra = relationLabel.getExtra()) != null) {
            momentVisible = extra.getMomentVisible();
        } else {
            momentVisible = null;
        }
        if (LIZIZ(aweme)) {
            if (Intrinsics.areEqual(momentVisible, "part_see") || Intrinsics.areEqual(momentVisible, "close_friend")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZIZ(Aweme aweme) {
        String labelInfo;
        RelationDynamicLabel relationLabel;
        Integer numValueOf = null;
        if (aweme != null && (relationLabel = aweme.getRelationLabel()) != null) {
            labelInfo = relationLabel.getLabelInfo();
        } else {
            labelInfo = null;
            if (aweme != null) {
            }
            if (C21629519e6.LJJJJLL(aweme) || ((labelInfo != null && labelInfo.length() == 0) || numValueOf == null || numValueOf.intValue() != 63)) {
                return false;
            }
            return true;
        }
        RelationDynamicLabel relationLabel2 = aweme.getRelationLabel();
        if (relationLabel2 != null) {
            numValueOf = Integer.valueOf(relationLabel2.getType());
        }
        if (C21629519e6.LJJJJLL(aweme)) {
        }
        return false;
    }

    public static void LIZLLL(View view, C1402430mUQ c1402430mUQ, Fragment fragment) {
        Aweme aweme;
        FragmentActivity activity;
        int awemeType;
        Aweme aweme2;
        Aweme aweme3;
        String strLJIILL = null;
        if (c1402430mUQ != null) {
            aweme = c1402430mUQ.LIZ;
        } else {
            aweme = null;
        }
        if (!LIZ(aweme)) {
            return;
        }
        MomentUtilsInnerKt.LJIILIIL();
        if (fragment == null || (activity = fragment.getActivity()) == null || !C1404840mYJ.LIZ(view, c1402430mUQ)) {
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(activity)) {
            DmtToast.makeNeutralToast(activity, R.string.__res_0x7f112e40).show();
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "close_friends_moment");
        if (c1402430mUQ != null && (aweme3 = c1402430mUQ.LIZ) != null) {
            awemeType = aweme3.getAwemeType();
        } else {
            awemeType = 122;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", awemeType);
        if (c1402430mUQ != null) {
            aweme2 = c1402430mUQ.LIZ;
        } else {
            aweme2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("moment_privacy_status", C1402410mUO.LIZJ(aweme2));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_visible_permission_list", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "com.ss.android.ugc.aweme.closefriends.moment.monitor.MomentBusinessMonitor", "sendPartSeeClickMob", "(Lcom/ss/android/ugc/aweme/closefriends/moment/model/MomentModel;)V", "0");
        C1401280mSZ c1401280mSZ = MomentPartSeeDialog.Companion;
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        if (c1402430mUQ != null) {
            strLJIILL = c1402430mUQ.LJIILL();
        }
        c1401280mSZ.getClass();
        C1401280mSZ.LIZ(supportFragmentManager, strLJIILL);
    }
}
