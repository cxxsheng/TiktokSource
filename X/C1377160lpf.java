package X;

import Y.ADListenerS713S0100000_29;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.face2face.Face2FaceAddFriendActivity;
import com.ss.android.ugc.aweme.face2face.bottomdialog.Face2FaceInviteDialogFragment;
import com.ss.android.ugc.aweme.face2face.bottomdialog.Face2FaceSayHelloDialogFragment;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceInviteUser;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceNotice;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.promotion.api.campaign.exps.SocialCampaignSettings;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0lpf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1377160lpf {
    public static C1377130lpc LIZ;

    public static void LIZ(Face2FaceNotice face2FaceNotice) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "face_to_face");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("douyidou_activity_follow_back_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.face2face.bottomdialog.Face2FaceBottomFragmentManager", "com.ss.android.ugc.aweme.face2face.bottomdialog.Face2FaceBottomFragmentManager", "mobGuideFollowBackDialogShow", "(Lcom/ss/android/ugc/aweme/face2face/net/Face2FaceNotice;)V", "0");
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("event_type", "spring_festival");
        eventMapBuilderNewBuilder2.appendParam("enter_from", "face_to_face");
        eventMapBuilderNewBuilder2.appendParam("to_user_id", face2FaceNotice.getFroInviteUser().uId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("note_invite_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.face2face.bottomdialog.Face2FaceBottomFragmentManager", "com.ss.android.ugc.aweme.face2face.bottomdialog.Face2FaceBottomFragmentManager", "mobGuideFollowBackDialogShow", "(Lcom/ss/android/ugc/aweme/face2face/net/Face2FaceNotice;)V", "0");
    }

    public static void LIZIZ(FollowStatus followStatus, User user) {
        int couponStatus;
        FragmentActivity fragmentActivity;
        if (followStatus != null && user != null && followStatus.isFollowSuccess() && followStatus.getFollowStatus() != 0 && followStatus.getFollowStatus() != 3 && (couponStatus = followStatus.getCouponStatus()) != 0 && couponStatus != 3) {
            if (couponStatus != 4) {
                Activity topActivity = ActivityStack.getTopActivity();
                if (topActivity instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) topActivity;
                } else {
                    fragmentActivity = null;
                }
                if (fragmentActivity instanceof Face2FaceAddFriendActivity) {
                    Face2FaceSayHelloDialogFragment face2FaceSayHelloDialogFragmentNewActivityStyleInstance = Face2FaceSayHelloDialogFragment.newActivityStyleInstance(followStatus, user);
                    face2FaceSayHelloDialogFragmentNewActivityStyleInstance.show(fragmentActivity.getSupportFragmentManager(), face2FaceSayHelloDialogFragmentNewActivityStyleInstance.getFlag());
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "face_to_face");
                    eventMapBuilderNewBuilder.appendParam("finish_type", C1381780lx7.LIZ(user));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("douyidou_activity_finish_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.face2face.bottomdialog.Face2FaceBottomFragmentManager", "com.ss.android.ugc.aweme.face2face.bottomdialog.Face2FaceBottomFragmentManager", "showByFace2FaceFollowStatus", "(Lcom/ss/android/ugc/aweme/profile/model/FollowStatus;Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
                    return;
                }
                C1377130lpc c1377130lpc = new C1377130lpc();
                c1377130lpc.LIZ = user;
                c1377130lpc.LIZIZ = followStatus;
                LIZ = c1377130lpc;
                return;
            }
            String strLIZIZ = SocialCampaignSettings.LIZIZ();
            if (!(!StringsKt__StringsKt.isBlank(strLIZIZ))) {
                return;
            }
            DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), strLIZIZ).show();
        }
    }

    public static void LIZJ(Face2FaceNotice face2FaceNotice, InterfaceC1377140lpd interfaceC1377140lpd) {
        int iLIZ;
        Activity topActivity = ActivityStack.getTopActivity();
        if (!(topActivity instanceof FragmentActivity)) {
            if (interfaceC1377140lpd != null) {
                ((C1377180lph) interfaceC1377140lpd).LIZIZ();
                return;
            }
            return;
        }
        C1377150lpe c1377150lpe = (C1377150lpe) ViewModelProviders.of((FragmentActivity) topActivity).get(C1377150lpe.class);
        if (c1377150lpe != null) {
            int i = c1377150lpe.a;
            C1105830em2 c1105830em2LIZ = SocialCampaignSettings.LIZ().LIZ();
            if (c1105830em2LIZ != null) {
                iLIZ = c1105830em2LIZ.LIZ();
            } else {
                iLIZ = 2;
            }
            if (i < iLIZ) {
                if (face2FaceNotice == null) {
                    if (interfaceC1377140lpd != null) {
                        ((C1377180lph) interfaceC1377140lpd).LIZIZ();
                        return;
                    }
                    return;
                }
                Face2FaceInviteUser face2FaceInviteUser = face2FaceNotice.fromInviteUser;
                if (face2FaceInviteUser != null && face2FaceInviteUser.followStatus == 0) {
                    if (face2FaceNotice.couponStatus != 3) {
                        if (interfaceC1377140lpd != null) {
                            ((C1377180lph) interfaceC1377140lpd).LIZIZ();
                            return;
                        }
                        return;
                    }
                    Face2FaceInviteDialogFragment face2FaceInviteDialogFragmentNewActivityStyleInstance = Face2FaceInviteDialogFragment.newActivityStyleInstance(face2FaceNotice);
                    face2FaceInviteDialogFragmentNewActivityStyleInstance.setOnDismissListener(new ADListenerS713S0100000_29(interfaceC1377140lpd, 5));
                    if (topActivity instanceof Face2FaceAddFriendActivity) {
                        try {
                            face2FaceInviteDialogFragmentNewActivityStyleInstance.show(((Face2FaceAddFriendActivity) topActivity).getSupportFragmentManager(), face2FaceInviteDialogFragmentNewActivityStyleInstance.getFlag());
                            c1377150lpe.a++;
                            LIZ(face2FaceNotice);
                            return;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fac1.bot13.fac7", "sbfac4facnot", "java/lang/Exception", ProfileManager.VERSION);
                            C1377130lpc c1377130lpc = new C1377130lpc();
                            c1377130lpc.LIZJ = face2FaceNotice;
                            LIZ = c1377130lpc;
                            if (interfaceC1377140lpd != null) {
                                ((C1377180lph) interfaceC1377140lpd).LIZIZ();
                                return;
                            }
                            return;
                        }
                    }
                    C1377130lpc c1377130lpc2 = new C1377130lpc();
                    c1377130lpc2.LIZJ = face2FaceNotice;
                    LIZ = c1377130lpc2;
                    if (interfaceC1377140lpd != null) {
                        ((C1377180lph) interfaceC1377140lpd).LIZIZ();
                        return;
                    }
                    return;
                }
                if (interfaceC1377140lpd != null) {
                    ((C1377180lph) interfaceC1377140lpd).LIZIZ();
                    return;
                }
                return;
            }
        }
        if (interfaceC1377140lpd != null) {
            ((C1377180lph) interfaceC1377140lpd).LIZIZ();
        }
    }
}
