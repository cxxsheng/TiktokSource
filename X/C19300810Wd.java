package X;

import Y.ACListenerS560S0100000_38;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import defpackage.v2;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Wd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19300810Wd extends C10VO {
    @Override // X.C10VR
    public final String getTag() {
        return "follow";
    }

    @Override // X.C10VR
    public final boolean isViewVisible() {
        String str;
        if (C19315810an.LJFF(this.c)) {
            User user = this.c;
            String enterFrom = this.a.getEnterFrom();
            C19348710g6 c19348710g6Rl1 = this.b.rl1();
            if (c19348710g6Rl1 != null) {
                str = c19348710g6Rl1.LJIJ;
            } else {
                str = null;
            }
            if (C10YQ.LJII(user, "ProfileFollowAction", enterFrom, str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19300810Wd(C10VT helper) {
        super(helper);
        Intrinsics.checkNotNullParameter(helper, "helper");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C19300810Wd.class.getName());
            LIZIZ(this, view);
        }
    }

    public final void LIZJ(boolean z) {
        String uid;
        InterfaceC19319110bK interfaceC19319110bKLIZJ = C19471010zp.LIZIZ.LIZJ();
        if (interfaceC19319110bKLIZJ != null) {
            interfaceC19319110bKLIZJ.LJIIIZ(new InterfaceC19359610hr() { // from class: X.08So
                @Override // X.InterfaceC19359610hr
                public final void onFollowSuccess(FollowStatus followStatus) {
                }

                @Override // X.InterfaceC19359610hr
                public final void onFollowFail(Exception exc) {
                    Activity validTopActivity = ActivityStack.getValidTopActivity();
                    if (validTopActivity != null) {
                        C819590Vyk.LJFF(validTopActivity, exc, R.string.__res_0x7f11316d);
                    }
                }
            });
            C19358810hj c19358810hj = new C19358810hj();
            User user = this.c;
            String secUid = null;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            c19358810hj.LIZJ(uid);
            User user2 = this.c;
            if (user2 != null) {
                secUid = user2.getSecUid();
            }
            c19358810hj.LIZIZ(secUid);
            C19358710hi c19358710hi = c19358810hj.LIZ;
            c19358710hi.LIZJ = 1;
            c19358710hi.LIZLLL = 19;
            Integer numEl1 = this.b.el1();
            if (numEl1 != null) {
                c19358810hj.LIZ.LJ = numEl1.intValue();
            }
            String strBl1 = this.b.bl1();
            if (strBl1 != null) {
                HashMap map = new HashMap();
                map.put("conversation_id", strBl1);
                c19358810hj.LIZ.LJJIFFI = GsonProtectorUtils.toJson(GsonUtil.getGson(), map);
            }
            C19358710hi c19358710hi2 = c19358810hj.LIZ;
            c19358710hi2.LJIJ = -1;
            c19358710hi2.LJI = "others_homepage";
            c19358810hj.LIZ.LJIIZILJ = this.b.getEnterMethod();
            interfaceC19319110bKLIZJ.LJIIZILJ(c19358810hj.LIZ());
        }
        onMobEvent("follow");
    }

    public final void onMobEvent(String str) {
        String registerFrom;
        String uid;
        String str2;
        String stringExtra;
        Intent intent;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.a.getEnterFrom());
        eventMapBuilderNewBuilder.appendParam("enter_method", this.b.getEnterMethod());
        String previousPage = this.b.getPreviousPage();
        Integer numValueOf = null;
        if (previousPage == null) {
            C19348710g6 c19348710g6Rl1 = this.b.rl1();
            if (c19348710g6Rl1 != null) {
                previousPage = c19348710g6Rl1.LJIJ;
            } else {
                previousPage = null;
            }
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
        User user = this.c;
        if (user != null) {
            registerFrom = user.getRegisterFrom();
        } else {
            registerFrom = null;
        }
        eventMapBuilderNewBuilder.appendParam("register_from", registerFrom);
        User user2 = this.c;
        if (user2 != null) {
            uid = user2.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        if (Intrinsics.areEqual(this.a.getEnterFrom(), "fans")) {
            str2 = "personal_homepage";
        } else {
            str2 = "friends_list";
        }
        eventMapBuilderNewBuilder.appendParam("home_enter_page", str2);
        User user3 = this.c;
        if (user3 != null) {
            numValueOf = Integer.valueOf(user3.getFollowStatus());
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", numValueOf);
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity == null || (intent = topActivity.getIntent()) == null || (stringExtra = intent.getStringExtra("local_comment_id_to_profile")) == null) {
            stringExtra = "";
        }
        eventMapBuilderNewBuilder.appendParam("comment_id", stringExtra);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreFollowAction", "com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreFollowAction", "onMobEvent", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(C19300810Wd c19300810Wd, View view) {
        FragmentActivity windowContext;
        c19300810Wd.onMobEvent("click_follow");
        User user = c19300810Wd.c;
        String simpleName = null;
        if (user != null) {
            if (user.isBlock && C19315810an.LJFF(user) && (windowContext = c19300810Wd.a.getWindowContext()) != null) {
                DmtDialog.Builder builder = new DmtDialog.Builder(windowContext);
                builder.setTitle(R.string.__res_0x7f11b4d0);
                builder.setMessage(R.string.__res_0x7f11b4cf);
                builder.setPositiveButton(R.string.__res_0x7f11314f, new ACListenerS560S0100000_38(c19300810Wd, 11));
                builder.setNegativeButton(R.string.__res_0x7f110cca, (DialogInterface.OnClickListener) null);
                builder.create().showDefaultDialog();
            } else {
                C19348710g6 c19348710g6Rl1 = c19300810Wd.b.rl1();
                if (c19348710g6Rl1 != null) {
                    RelationService.INSTANCE.mobFollowFromCard(new C19423510sA(c19348710g6Rl1.LIZIZ, c19348710g6Rl1.LJJIII, c19348710g6Rl1.LJI, c19348710g6Rl1.LJJJZ, c19348710g6Rl1.LJJLJLI, c19348710g6Rl1.LJJL));
                }
                C19348710g6 c19348710g6Rl12 = c19300810Wd.b.rl1();
                if (c19348710g6Rl12 != null) {
                    RelationService.INSTANCE.mobFollowPushOffLineFriends(C19348910g8.LIZ(c19348710g6Rl12));
                }
                c19300810Wd.LIZJ(true);
            }
        }
        c19300810Wd.a.onClickCallBack();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c19300810Wd.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.act1.ProfileMoreFollowAction", "com_ss_android_ugc_aweme_profile_ui_action_ProfileMoreFollowAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
