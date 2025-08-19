package X;

import O.O;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.closefriends.browse.EnableMomentBrowseRecord;
import com.ss.android.ugc.aweme.closefriends.browse.GuidePanelViewType;
import com.ss.android.ugc.aweme.closefriends.browse.NewMomentBrowseRecordGuideKeva;
import com.ss.android.ugc.aweme.closefriends.browse.NewMomentBrowseRecordGuidePanel;
import com.ss.android.ugc.aweme.closefriends.popview.CloseFriendsFeedTrigger;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mSa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1401290mSa {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        if (MomentService.INSTANCE.LJFF()) {
            return false;
        }
        EnableMomentBrowseRecord.LIZ.getClass();
        if (!EnableMomentBrowseRecord.LIZ()) {
            return false;
        }
        Lazy lazy = NewMomentBrowseRecordGuideKeva.LIZ;
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        if (((Keva) NewMomentBrowseRecordGuideKeva.LIZ.getValue()).getBoolean(curUserId, false) || !CloseFriendsRelationService.LIZIZ.LIZ() || C118W.LIZIZ.LJII()) {
            return false;
        }
        return true;
    }

    public static NewMomentBrowseRecordGuidePanel LIZIZ(Context context, C1402430mUQ c1402430mUQ, long j, Function3 goToSeeCallBack) {
        boolean z;
        Aweme aweme;
        boolean z2;
        boolean z3;
        GuidePanelViewType guidePanelViewType;
        FragmentActivity fragmentActivity;
        List<String> listLJI;
        Intrinsics.checkNotNullParameter(goToSeeCallBack, "goToSeeCallBack");
        if (LIZ() && (((listLJI = PopViewManager.LJI(CloseFriendsFeedTrigger.LIZ)) == null || listLJI.isEmpty()) && !C1119910f8k.LIZIZ)) {
            z = true;
        } else {
            z = false;
        }
        NewMomentBrowseRecordGuidePanel newMomentBrowseRecordGuidePanel = null;
        if (!z) {
            return null;
        }
        if (c1402430mUQ != null) {
            aweme = c1402430mUQ.LIZ;
        } else {
            aweme = null;
        }
        boolean zLIZJ = C1404840mYJ.LIZJ(aweme);
        if (C21629519e6.LJJJJLL(aweme) && zLIZJ && j <= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (C21629519e6.LJJJJLL(aweme) && zLIZJ && !C1401300mSb.LIZ(aweme)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (C21629519e6.LJIJI(aweme) && (!C21629519e6.LJJJJLL(aweme) || z2 || z3)) {
            guidePanelViewType = GuidePanelViewType.TYPE_1;
        } else {
            if (C21629519e6.LJIJI(aweme) && C1404840mYJ.LIZJ(aweme) && C21629519e6.LJJJJLL(aweme) && j > 0 && C1401300mSb.LIZ(aweme)) {
                guidePanelViewType = GuidePanelViewType.TYPE_2;
            }
            return null;
        }
        if (guidePanelViewType != null) {
            C1287504u6 c1287504u6 = new C1287504u6(c1402430mUQ, guidePanelViewType, goToSeeCallBack);
            Activity activity = ViewUtils.getActivity(context);
            if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
                Fragment fragmentFindFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag("NewMomentBrowseRecordGuidePanel");
                if (!(fragmentFindFragmentByTag instanceof NewMomentBrowseRecordGuidePanel) || (newMomentBrowseRecordGuidePanel = (NewMomentBrowseRecordGuidePanel) fragmentFindFragmentByTag) == null) {
                    newMomentBrowseRecordGuidePanel = new NewMomentBrowseRecordGuidePanel();
                }
                newMomentBrowseRecordGuidePanel.params = c1287504u6;
                try {
                    if (!newMomentBrowseRecordGuidePanel.isAdded()) {
                        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                        newMomentBrowseRecordGuidePanel.show(supportFragmentManager, "NewMomentBrowseRecordGuidePanel");
                        return newMomentBrowseRecordGuidePanel;
                    }
                } catch (IllegalStateException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.bro24.new104", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
                    ALog.i("NewMomentBrowseRecordGuidePanel", O.C("e: ", e.getMessage()));
                }
            }
            return newMomentBrowseRecordGuidePanel;
        }
        return null;
    }
}
