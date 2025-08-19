package com.bytedance.android.livesdk.chatroom.vs_base.view;

import X.AbstractC1711206gF;
import X.C07FE;
import X.C1739506ko;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.livesdk.castscreen.AdaptiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.ui.uistate.ReplayAdaptiveDialogUIState;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class ReplayAdaptiveDialogFragment extends AdaptiveDialogFragment implements C07FE {
    public static final C1739506ko Companion = new Object() { // from class: X.06ko
    };
    public boolean isVertical;

    public abstract DataCenter getDataCenter();

    public abstract String getDialogTag();

    @Override // com.bytedance.android.livesdk.castscreen.AdaptiveDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/vs_base/view/ReplayAdaptiveDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.castscreen.AdaptiveDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ReplayAdaptiveDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment
    public boolean isVertical() {
        return this.isVertical;
    }

    @Override // X.C07FE
    public int getActualContentWidth() {
        return UtilityKotlinExtentionsKt.LIZJ(375);
    }

    public ReplayAdaptiveDialogFragment() {
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        this.isVertical = ReplayRoomFragmentScopeUtil.LIZ(ReplayAdaptiveDialogUIState.class).LJIIIZ();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        ((ReplayAdaptiveDialogUIState) ReplayRoomFragmentScopeUtil.LIZ(ReplayAdaptiveDialogUIState.class)).LJIILL(getDialogTag());
        super.dismiss();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment
    public void setVertical(boolean z) {
        this.isVertical = z;
    }

    @Override // com.bytedance.android.livesdk.castscreen.AdaptiveDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        setStyle(1, ((ReplayAdaptiveDialogUIState) ReplayRoomFragmentScopeUtil.LIZ(ReplayAdaptiveDialogUIState.class)).LJIJJ(getActivity()));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0178  */
    @Override // com.bytedance.android.livesdk.castscreen.AdaptiveDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onActivityCreated(android.os.Bundle r14) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.vs_base.view.ReplayAdaptiveDialogFragment.onActivityCreated(android.os.Bundle):void");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(ReplayAdaptiveDialogUIState.class);
        String key = getDialogTag();
        abstractC1711206gFLIZ.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        if (abstractC1711206gFLIZ.LJIIIIZZ() && abstractC1711206gFLIZ.LJ()) {
            MatchRoomLandScapeAnimUtil.LIZ.getClass();
            MatchRoomLandScapeAnimUtil.LJIJJ(key, this, -1);
        }
        super.onViewCreated(view, bundle);
    }
}
