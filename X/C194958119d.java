package X;

import Y.AContinuationS683S0100000_38;
import android.content.Context;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.View;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ProfileUrgeLiveExperiment;
import com.ss.android.ugc.aweme.profile.fansshake.FansShakeStateManager;
import com.ss.android.ugc.aweme.profile.fansshake.FansShakeView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.119d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public class C194958119d extends AbstractC194967119m {
    public final /* synthetic */ FansShakeStateManager LIZIZ;

    public final void LIZLLL() {
        if (!this.LIZIZ.LIZIZ.isEmpty()) {
            FansShakeStateManager fansShakeStateManager = this.LIZIZ;
            SmartRouter.buildRoute(fansShakeStateManager.LJI, fansShakeStateManager.LIZIZ).open();
        } else {
            FansShakeStateManager fansShakeStateManager2 = this.LIZIZ;
            fansShakeStateManager2.LJ(fansShakeStateManager2.LIZJ);
        }
    }

    @Override // X.AbstractC194967119m
    public final void LIZ() {
        HashMap map;
        ((Vibrator) this.LIZIZ.LJI.getSystemService("vibrator")).vibrate(20L);
        String str = "rewarded";
        String str2 = "";
        if (ProfileUrgeLiveExperiment.LIZ()) {
            FansShakeStateManager fansShakeStateManager = this.LIZIZ;
            if (!fansShakeStateManager.LIZJ) {
                str = "unrewarded";
            }
            String str3 = fansShakeStateManager.LIZ;
            str3.getClass();
            if (!str3.equals("gift")) {
                map = null;
                if (!str3.equals("default")) {
                    if (!this.LIZIZ.LIZ.isEmpty()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(this.LIZIZ.LIZ);
                        FansShakeStateManager fansShakeStateManager2 = this.LIZIZ;
                        InterfaceC19395910ni interfaceC19395910ni = new InterfaceC19395910ni() { // from class: X.119i
                            @Override // X.InterfaceC19395910ni
                            public final void onSuccess(boolean z) {
                            }

                            @Override // X.InterfaceC19395910ni
                            public final void onSuccess(String str4) {
                                this.LIZ.LIZJ(str4);
                            }

                            @Override // X.InterfaceC19395910ni
                            public final void onFail(String str4, int i) {
                                if (!TextUtils.isEmpty(str4)) {
                                    DmtToast.makeNegativeToast(this.LIZ.LIZIZ.LJI, str4).show();
                                }
                            }
                        };
                        User user = fansShakeStateManager2.LJII;
                        if (user != null) {
                            FansShakeStateManager.LJIIJ.updateUrge(user.getUid(), arrayList, "profile").continueWith(new AContinuationS683S0100000_38(interfaceC19395910ni, 8), Task.UI_THREAD_EXECUTOR);
                        }
                    }
                    if (this.LIZIZ.LIZLLL) {
                        LIZLLL();
                    }
                    if (this.LIZIZ.LIZ.equals("live")) {
                        str2 = "livesdk_urge_open_live_button_click";
                    }
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(this.LIZIZ.LIZ);
                    FansShakeStateManager fansShakeStateManager3 = this.LIZIZ;
                    InterfaceC19395910ni interfaceC19395910ni2 = new InterfaceC19395910ni() { // from class: X.119f
                        @Override // X.InterfaceC19395910ni
                        public final void onSuccess(boolean z) {
                        }

                        @Override // X.InterfaceC19395910ni
                        public final void onSuccess(String str4) {
                            this.LIZ.LIZJ(str4);
                            User user2 = this.LIZ.LIZIZ.LJII;
                            if (user2 != null) {
                                EventBusWrapper.post(new C194759111m(user2.getUid()));
                            }
                        }

                        @Override // X.InterfaceC19395910ni
                        public final void onFail(String str4, int i) {
                            if (i == 5151) {
                                Context context = this.LIZ.LIZIZ.LJI;
                                DmtToast.makeNegativeToast(context, context.getResources().getString(R.string.__res_0x7f112f21, this.LIZ.LIZIZ.LIZIZ())).show();
                            } else if (i == 5152) {
                                DmtToast.makeNegativeToast(this.LIZ.LIZIZ.LJI, R.string.__res_0x7f112f28).show();
                            } else {
                                if (TextUtils.isEmpty(str4)) {
                                    return;
                                }
                                DmtToast.makeNegativeToast(this.LIZ.LIZIZ.LJI, str4).show();
                            }
                        }
                    };
                    User user2 = fansShakeStateManager3.LJII;
                    if (user2 != null) {
                        FansShakeStateManager.LJIIJ.urge(user2.getUid(), arrayList2, "profile").continueWith(new AContinuationS683S0100000_38(interfaceC19395910ni2, 6), Task.UI_THREAD_EXECUTOR);
                    }
                    this.LIZIZ.LIZJ(Boolean.FALSE, "update_urge_click");
                }
            } else {
                LIZLLL();
                map = new HashMap();
                map.put("button_status", str);
                map.put("anchor_id", this.LIZIZ.LJII.getUid());
                str2 = "livesdk_update_reward_button_click";
            }
            if (this.LIZIZ.LJII != null && !str2.isEmpty()) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("user_id", AccountProxyService.userService().getCurUserId());
                eventMapBuilderNewBuilder.appendParam("author_id", this.LIZIZ.LJII.getUid());
                eventMapBuilderNewBuilder.appendParam("enter_from", "personal_page");
                if (map != null && !map.isEmpty()) {
                    eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) map);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.fansshake.FansShakeStateManager", "com.ss.android.ugc.aweme.profile.fansshake.FansShakeStateManager$GuestShakeStrategy", "logUrgeButtonClick", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
                return;
            }
            return;
        }
        int i = this.LIZ;
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i == 5) {
                        this.LIZIZ.LJ(true);
                        LIZIZ("rewarded");
                        return;
                    }
                    return;
                }
                this.LIZIZ.LJ(false);
                LIZIZ("unrewarded");
                return;
            }
            FansShakeStateManager fansShakeStateManager4 = this.LIZIZ;
            InterfaceC19395910ni interfaceC19395910ni3 = new InterfaceC19395910ni() { // from class: X.119e
                @Override // X.InterfaceC19395910ni
                public final void onSuccess(String str4) {
                }

                @Override // X.InterfaceC19395910ni
                public final void onSuccess(boolean z) {
                    if (z) {
                        C194958119d c194958119d = this.LIZ;
                        c194958119d.LIZ = 4;
                        DmtToast.makePositiveToast(c194958119d.LIZIZ.LJI, R.string.__res_0x7f112f22).show();
                        User user3 = this.LIZ.LIZIZ.LJII;
                        if (user3 != null && user3.getUrgeDetail() != null) {
                            this.LIZ.LIZIZ.LJII.getUrgeDetail().setUserUrged(2);
                        }
                        FansShakeView fansShakeView = (FansShakeView) this.LIZ.LIZIZ.LJIIIIZZ;
                        fansShakeView.LIZ(fansShakeView.p);
                    } else {
                        C194958119d c194958119d2 = this.LIZ;
                        c194958119d2.LIZ = 2;
                        ((FansShakeView) c194958119d2.LIZIZ.LJIIIIZZ).LJ();
                        FansShakeStateManager fansShakeStateManager5 = this.LIZ.LIZIZ;
                        ((View) fansShakeStateManager5.LJIIIIZZ).setContentDescription(fansShakeStateManager5.LJI.getString(R.string.__res_0x7f112f06));
                        DmtToast.makePositiveToast(this.LIZ.LIZIZ.LJI, R.string.__res_0x7f112f22).show();
                        User user4 = this.LIZ.LIZIZ.LJII;
                        if (user4 != null && user4.getUrgeDetail() != null) {
                            this.LIZ.LIZIZ.LJII.getUrgeDetail().setUserUrged(1);
                        }
                    }
                    this.LIZ.LIZIZ.LIZLLL(true);
                    User user5 = this.LIZ.LIZIZ.LJII;
                    if (user5 != null) {
                        EventBusWrapper.post(new C194759111m(user5.getUid()));
                    }
                }

                @Override // X.InterfaceC19395910ni
                public final void onFail(String str4, int i2) {
                    if (i2 == 5151) {
                        Context context = this.LIZ.LIZIZ.LJI;
                        DmtToast.makeNegativeToast(context, context.getResources().getString(R.string.__res_0x7f112f21, this.LIZ.LIZIZ.LIZIZ())).show();
                    } else {
                        if (i2 == 5152) {
                            DmtToast.makeNegativeToast(this.LIZ.LIZIZ.LJI, R.string.__res_0x7f112f28).show();
                            return;
                        }
                        if (!TextUtils.isEmpty(str4)) {
                            DmtToast.makeNegativeToast(this.LIZ.LIZIZ.LJI, str4).show();
                        }
                        if (i2 != 5151) {
                            return;
                        }
                    }
                    C194958119d c194958119d = this.LIZ;
                    c194958119d.LIZ = 2;
                    ((FansShakeView) c194958119d.LIZIZ.LJIIIIZZ).LJ();
                    User user3 = this.LIZ.LIZIZ.LJII;
                    if (user3 != null && user3.getUrgeDetail() != null) {
                        this.LIZ.LIZIZ.LJII.getUrgeDetail().setUserUrged(1);
                    }
                }
            };
            ArrayList arrayList3 = new ArrayList();
            User user3 = fansShakeStateManager4.LJII;
            if (user3 == null) {
                return;
            }
            FansShakeStateManager.LJIIJ.urge(user3.getUid(), arrayList3, "").continueWith(new AContinuationS683S0100000_38(interfaceC19395910ni3, 6), Task.UI_THREAD_EXECUTOR);
            return;
        }
        Context context = this.LIZIZ.LJI;
        DmtToast.makeNegativeToast(context, context.getResources().getString(R.string.__res_0x7f112f21, this.LIZIZ.LIZIZ())).show();
        this.LIZIZ.LIZLLL(false);
    }

    public C194958119d(FansShakeStateManager fansShakeStateManager) {
        this.LIZIZ = fansShakeStateManager;
    }

    public final void LIZIZ(String str) {
        String uid;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("user_id", AccountProxyService.userService().getCurUserId());
        User user = this.LIZIZ.LJII;
        String uid2 = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        User user2 = this.LIZIZ.LJII;
        if (user2 != null) {
            uid2 = user2.getUid();
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", uid2);
        eventMapBuilderNewBuilder.appendParam("button_status", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_update_reward_button_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.fansshake.FansShakeStateManager", "com.ss.android.ugc.aweme.profile.fansshake.FansShakeStateManager$GuestShakeStrategy", "logRewardClick", "(Ljava/lang/String;)V", "0");
    }

    public final void LIZJ(String str) {
        User user = this.LIZIZ.LJII;
        if (user != null && str != null && user.getUrgeDetail() != null) {
            this.LIZIZ.LJII.getUrgeDetail().setFansShakeData(str);
            JSONObject fansShakeData = this.LIZIZ.LJII.getUrgeDetail().getFansShakeData();
            String strOptString = fansShakeData.optString("toast", "");
            if (!strOptString.isEmpty()) {
                DmtToast.makePositiveToast(this.LIZIZ.LJI, strOptString).show();
            }
            this.LIZIZ.LIZ = fansShakeData.optString("next_urge_type", "");
            this.LIZIZ.LIZIZ = fansShakeData.optString("schema", "");
            this.LIZIZ.LIZLLL = fansShakeData.optString("show_tipping_panel", "0").equals(ProfileManager.VERSION);
            FansShakeView fansShakeView = (FansShakeView) this.LIZIZ.LJIIIIZZ;
            fansShakeView.LIZ(fansShakeView.p);
        }
    }
}
