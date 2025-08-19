package X;

import android.app.Activity;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.friends.model.TokenShareDialogParams;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10lF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19380610lF {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJ(Activity activity) {
        if (activity != null) {
            TokenShareDialogParams tokenShareDialogParams = new TokenShareDialogParams("find_friends", "", 0, false, -1, null, null);
            tokenShareDialogParams.setNeedMobShow(true);
            C19453610x1.LIZIZ.inviteFriends(activity, tokenShareDialogParams);
        }
    }

    public static void LIZIZ(Activity activity, String str) {
        if (activity == null) {
            return;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "//radar");
        smartRouteBuildRoute.withParam("enter_from", "discovery");
        smartRouteBuildRoute.open();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", "button");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("face_to_face_add_friends", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.friends.add.ManualRelationAction", "com.ss.android.ugc.aweme.friends.add.ManualRelationAction", "onFace2FaceClick", "(Landroid/app/Activity;Ljava/lang/String;)V", "0");
    }

    public static void LIZLLL(Activity activity, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (activity == null) {
            return;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "//aweme/scan");
        smartRouteBuildRoute.withParam("finishAfterScan", false);
        smartRouteBuildRoute.withParam("page_enter_from", enterFrom);
        smartRouteBuildRoute.open();
        if (!C2360411HLg.LIZIZ.LIZJ("find_friends")) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("qr_code_scan_enter", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.friends.add.ManualRelationAction", "com.ss.android.ugc.aweme.friends.add.ManualRelationAction", "onScanClick", "(Landroid/app/Activity;Ljava/lang/String;)V", "0");
        }
    }

    public static void LIZJ(Activity activity, User user, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (activity == null || user == null) {
            return;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "aweme://qrcodev2");
        C20701015sj c20701015sj = new C20701015sj();
        c20701015sj.LIZIZ(C10W6.LJII(user), enterFrom);
        c20701015sj.LIZ(C10W6.LJFF(user), C10W6.LJI(user), C10W6.LJIIJJI(user));
        smartRouteBuildRoute.withParam("extra_params", c20701015sj.LIZ);
        smartRouteBuildRoute.open();
    }

    public static void LIZ(Activity activity, String enterFrom, String triggerScene, C19331910dO c19331910dO) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(triggerScene, "triggerScene");
        if (activity == null) {
            return;
        }
        TokenCert tokenCertWith = TokenCert.Companion.with("bpea-contact_manual_relation_action_request_permission");
        C1146250fpE c1146250fpE = new C1146250fpE();
        c1146250fpE.LIZJ(enterFrom);
        c1146250fpE.LJ(triggerScene);
        C821120W2x c821120W2x = new C821120W2x(activity, tokenCertWith, c1146250fpE.LIZ());
        c821120W2x.LIZLLL = c19331910dO;
        c821120W2x.LJ = true;
        c821120W2x.LJFF = true;
        c821120W2x.LJI = true;
        C19343610fH.LIZIZ.LIZ().LJIIJ(c821120W2x.LIZ());
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_contact_friends", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.friends.add.ManualRelationAction", "com.ss.android.ugc.aweme.friends.add.ManualRelationAction", "onContactClick", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/contact/api/callback/ContactRequestCallBack;)V", "0");
    }
}
