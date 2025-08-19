package X;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.ss.android.ugc.aweme.closefriends.browse.NewMomentBrowseRecordGuidePanel;
import com.ss.android.ugc.aweme.closefriends.experiment.CloseFriendsNewJourneyExperiment;
import com.ss.android.ugc.aweme.closefriends.popview.CloseFriendsFeedTrigger;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mU1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1402180mU1 {
    public final void LIZ(Context context, Bundle bundle, boolean z) {
        FragmentActivity fragmentActivityTryAsFragmentActivity;
        Fragment newMomentBrowseRecordGuidePanel;
        FragmentManager supportFragmentManager;
        if (context == null || !PopViewManager.LJI(CloseFriendsFeedTrigger.LIZ).isEmpty()) {
            return;
        }
        int i = 0;
        if ((((Boolean) CloseFriendsNewJourneyExperiment.LIZ.getValue()).booleanValue() || C03AK.LIZ.LIZ().getBoolean("closefriends_guide_shown", false)) && (fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(context)) != null) {
            String string = null;
            if (!(!fragmentActivityTryAsFragmentActivity.isDestroyed()) || Intrinsics.areEqual(((C1400630mRW) ViewModelProviders.of(fragmentActivityTryAsFragmentActivity).get(C1400630mRW.class)).a.getValue(), Boolean.TRUE)) {
                return;
            }
            if (C8389039k.LIZ()) {
                FragmentActivity fragmentActivityTryAsFragmentActivity2 = ObjectExtKt.tryAsFragmentActivity(context);
                if (fragmentActivityTryAsFragmentActivity2 != null && (supportFragmentManager = fragmentActivityTryAsFragmentActivity2.getSupportFragmentManager()) != null) {
                    newMomentBrowseRecordGuidePanel = supportFragmentManager.findFragmentByTag("NewMomentBrowseRecordGuidePanel");
                } else {
                    newMomentBrowseRecordGuidePanel = null;
                }
                if (!(newMomentBrowseRecordGuidePanel instanceof NewMomentBrowseRecordGuidePanel) || newMomentBrowseRecordGuidePanel == null) {
                    newMomentBrowseRecordGuidePanel = new NewMomentBrowseRecordGuidePanel();
                }
                if (newMomentBrowseRecordGuidePanel.isAdded()) {
                    return;
                }
            }
            if (bundle != null) {
                string = bundle.getString("guideEnterFrom");
                i = bundle.getInt("widgetGuideType");
            }
            C1119910f8k c1119910f8k = C1119910f8k.LIZ;
            if (string == null) {
                string = "cameraTop";
            }
            new DialogInterfaceOnDismissListenerC1119930f8m() { // from class: X.0f8j
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    EventBusWrapper.post(new C1121080fAd(false, "type_widget"));
                    C1119880f8h.LIZ("CloseFriendsActivity", "closeFriendsGuideDialog dismiss", null);
                }

                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    C1402410mUO.LJIILJJIL();
                    EventBusWrapper.post(new C1121080fAd(true, "type_widget"));
                    C1119880f8h.LIZ("CloseFriendsActivity", "closeFriendsGuideDialog show", null);
                }
            };
            c1119910f8k.LIZJ(context, z, string, bundle, i);
        }
    }
}
