package com.bytedance.android.live.profile.mysteriousman;

import X.C1430760nE7;
import X.C1621630sBy;
import X.C957450aui;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UserProfileDataResp;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.profile.monitor.EndType;
import com.bytedance.android.live.profile.monitor.ProfileMonitor;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.event.NewLiveProfileDialogShowEvent;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class MysteriousManDialogFragment extends LiveDialogFragment {
    public static final C957450aui Companion = new C957450aui();
    public static long lastOpenTime;
    public DataCenter dataCenter;
    public ProfileMonitor profileMonitor;
    public C1430760nE7<UserProfileDataResp, UserProfileDataResp.UserProfileExtra> response;
    public IRoom room;
    public View rootView;
    public UserProfileEvent userProfileEvent;
    public MysteriousManViewHolder viewHolder;

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/profile/mysteriousman/MysteriousManDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MysteriousManDialogFragment";
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final ProfileMonitor getProfileMonitor() {
        return this.profileMonitor;
    }

    public final C1430760nE7<UserProfileDataResp, UserProfileDataResp.UserProfileExtra> getResponse() {
        return this.response;
    }

    public final IRoom getRoom() {
        return this.room;
    }

    public final View getRootView() {
        return this.rootView;
    }

    public final UserProfileEvent getUserProfileEvent() {
        return this.userProfileEvent;
    }

    public MysteriousManDialogFragment() {
        setShouldUseNewPanel(true);
        setNoTitleAndCancelOutside(true);
        this.userProfileEvent = new UserProfileEvent("0");
    }

    public final void setDataCenter(DataCenter dataCenter) {
        this.dataCenter = dataCenter;
    }

    public final void setProfileMonitor(ProfileMonitor profileMonitor) {
        this.profileMonitor = profileMonitor;
    }

    public final void setResponse(C1430760nE7<UserProfileDataResp, UserProfileDataResp.UserProfileExtra> c1430760nE7) {
        this.response = c1430760nE7;
    }

    public final void setRoom(IRoom iRoom) {
        this.room = iRoom;
    }

    public final void setRootView(View view) {
        this.rootView = view;
    }

    public final void setUserProfileEvent(UserProfileEvent userProfileEvent) {
        Intrinsics.checkNotNullParameter(userProfileEvent, "<set-?>");
        this.userProfileEvent = userProfileEvent;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        if (isVertical()) {
            i = R.style.__res_0x7f120b78;
        } else {
            i = R.style.__res_0x7f120c94;
        }
        setStyle(1, i);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        ProfileMonitor profileMonitor = this.profileMonitor;
        if (profileMonitor != null) {
            profileMonitor.LIZ(EndType.Success, "MysteriousManProfile");
        }
        RxBus.LIZJ().LIZ(new NewLiveProfileDialogShowEvent(false));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        View view;
        Dialog dialog = getDialog();
        setBanLandscapeStyleSetting(true);
        super.onActivityCreated(bundle);
        if (dialog != null && (window = dialog.getWindow()) != null) {
            if (!isVertical()) {
                window.setType(1000);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 1024);
                window.setLayout(UtilityKotlinExtentionsKt.LJIIJ(340) + UtilityKotlinExtentionsKt.LJIIJ(12), -1);
                View view2 = this.rootView;
                Object parent = null;
                if (view2 != null) {
                    parent = view2.getParent();
                }
                if ((parent instanceof ViewGroup) && (view = (View) parent) != null) {
                    LayoutParamExtensionsKt.LJIILL(view, -1);
                    view.setPadding(0, 0, UtilityKotlinExtentionsKt.LJIIJ(12), UtilityKotlinExtentionsKt.LJIIJ(12));
                }
                window.setGravity(85);
            } else {
                window.setLayout(-1, C1621630sBy.LJIL() - C1621630sBy.LJJII());
                window.setGravity(80);
            }
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0274 A[PHI: r5
      0x0274: PHI (r5v1 com.bytedance.android.live.base.model.user.IBaseUser) = 
      (r5v0 com.bytedance.android.live.base.model.user.IBaseUser)
      (r5v10 com.bytedance.android.live.base.model.user.IBaseUser)
     binds: [B:136:0x0270, B:8:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0279 A[PHI: r4 r5
      0x0279: PHI (r4v1 com.bytedance.android.live.base.model.user.NewProfileUser) = 
      (r4v0 com.bytedance.android.live.base.model.user.NewProfileUser)
      (r4v4 com.bytedance.android.live.base.model.user.NewProfileUser)
     binds: [B:139:0x0275, B:11:0x0027] A[DONT_GENERATE, DONT_INLINE]
      0x0279: PHI (r5v2 com.bytedance.android.live.base.model.user.IBaseUser) = 
      (r5v1 com.bytedance.android.live.base.model.user.IBaseUser)
      (r5v9 com.bytedance.android.live.base.model.user.IBaseUser)
     binds: [B:139:0x0275, B:11:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006f A[PHI: r7
      0x006f: PHI (r7v9 com.bytedance.android.live.base.model.user.IBaseUser) = 
      (r7v2 com.bytedance.android.live.base.model.user.IBaseUser)
      (r7v11 com.bytedance.android.live.base.model.user.IBaseUser)
     binds: [B:23:0x006d, B:17:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v53, types: [com.bytedance.android.live.api.IImageModel] */
    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(android.view.View r22, android.os.Bundle r23) {
        /*
            Method dump skipped, instructions count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profile.mysteriousman.MysteriousManDialogFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a3c, viewGroup, false);
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
