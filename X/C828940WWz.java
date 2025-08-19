package X;

import android.view.View;
import com.ss.android.ugc.aweme.bizmodule.common.moving.reminder.MaskedFullscreenDialogFragment;
import com.ss.android.ugc.aweme.fence.GuideTypeModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WWz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C828940WWz {
    public static MaskedFullscreenDialogFragment LIZ(View view, View diamondView, InterfaceC823860WDl interfaceC823860WDl, GuideTypeModel guideModel, C999000bzj mobData, C999310c0E c999310c0E) {
        Intrinsics.checkNotNullParameter(diamondView, "diamondView");
        Intrinsics.checkNotNullParameter(guideModel, "guideModel");
        Intrinsics.checkNotNullParameter(mobData, "mobData");
        MaskedFullscreenDialogFragment maskedFullscreenDialogFragment = new MaskedFullscreenDialogFragment();
        maskedFullscreenDialogFragment.anchorView = view;
        maskedFullscreenDialogFragment.diamondView = diamondView;
        maskedFullscreenDialogFragment.callBack = interfaceC823860WDl;
        maskedFullscreenDialogFragment.guideModel = guideModel;
        maskedFullscreenDialogFragment.mobData = mobData;
        maskedFullscreenDialogFragment.setMNearbySkylightViewModel(c999310c0E);
        return maskedFullscreenDialogFragment;
    }
}
