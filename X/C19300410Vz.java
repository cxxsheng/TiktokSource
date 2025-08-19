package X;

import Y.AConsumerS125S0100000_38;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsDataService;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.friends.model.FriendStatusChangeEvent;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.experiment.ProfileMoreItemsSettings;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.RelationLog;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS105S0110000_38;
import kotlin.jvm.internal.ALambdaS50S0301000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Vz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19300410Vz extends C10VO {
    public final int d;
    public final C19300110Vw e;
    public int f;
    public String g;
    public InterfaceC1402490mUW h;

    @Override // X.C10VR
    public final String getTag() {
        if (this.d == 3) {
            return "close_friends_profile";
        }
        return "close_friends";
    }

    @Override // X.C10VR
    public final boolean isViewVisible() {
        User user;
        User user2;
        String uid;
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null && curUser.isBusinessAccount()) {
            return false;
        }
        User user3 = this.c;
        if ((user3 != null && user3.isBusinessAccount()) || !C194921117s.LIZIZ.isExperimentOn()) {
            return false;
        }
        int i = this.d;
        if (i != 0) {
            if (i == 3) {
                Lazy lazy = ProfileMoreItemsSettings.LIZ;
                if (ProfileMoreItemsSettings.LIZ()) {
                    if (!C1DCZ.LIZIZ.LIZ().LJI(this.c, "ProfileMoreCloseFriendsAction")) {
                        if (CloseFriendsRelationService.LIZIZ.LIZLLL()) {
                            CloseFriendsDataService closeFriendsDataService = CloseFriendsDataService.INSTANCE;
                            User user4 = this.c;
                            if (user4 != null) {
                                uid = user4.getUid();
                            } else {
                                uid = null;
                            }
                            if (!closeFriendsDataService.LJIILJJIL(uid).isForwardCf()) {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                    return true;
                }
                User user5 = this.c;
                if (user5 != null && C10W6.LJIILJJIL(user5.getFollowStatus()) && ((user2 = this.c) == null || user2.getNewFriendType() != 0)) {
                    if (!C1115400f1T.LIZIZ()) {
                        return true;
                    }
                    User user6 = this.c;
                    if (user6 != null && user6.getNewFriendType() == 1) {
                        return true;
                    }
                }
            }
        } else {
            User user7 = this.c;
            if (user7 != null) {
                if (this.e.LIZ) {
                    return true;
                }
                if (C10W6.LJIILJJIL(user7.getFollowStatus()) && (user = this.c) != null && user.getNewFriendType() == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C19300410Vz.class.getName());
            LIZIZ(this, view);
        }
    }

    public final void LIZJ(int i) {
        User user = this.b.getUser();
        if (user == null) {
            return;
        }
        this.b.Te1(i, true);
        if (TextUtils.equals(user.getUid(), this.g)) {
            String uid = user.getUid();
            if (uid == null) {
                uid = "";
            }
            EventBusWrapper.post(new FriendStatusChangeEvent(uid, i));
        }
        if (this.f == 1 && i == 2) {
            this.b.Ul1(Boolean.TRUE);
        }
        this.a.onClickCallBack();
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [X.1177] */
    public static void LIZIZ(C19300410Vz c19300410Vz, View view) {
        Object objCreateFailure;
        int i;
        String uid;
        String uid2;
        c19300410Vz.getClass();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        String simpleName = null;
        if (!NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext())) {
            DmtToast.makeNeutralToast(appContextManager.getApplicationContext(), R.string.__res_0x7f116da3).show();
        } else {
            User user = c19300410Vz.c;
            if (user != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("changeCloseFriendForRefactor, ");
                sb.append(C1919730zwm.LIZ(user));
                RelationLog.i("profile_more_cf", StringBuilderCache.release(sb));
                if (c19300410Vz.h == null) {
                    try {
                        objCreateFailure = c19300410Vz.a.getWindowPartentFragment();
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.ui.act1.pro255", "inclofri1cha26wid", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("initCloseFriendChangWidget, getWindowPartentFragment error: -> ");
                        sb2.append(thM1869exceptionOrNullimpl.getMessage());
                        RelationLog.i("profile_more_cf", StringBuilderCache.release(sb2));
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    Fragment fragment = (Fragment) objCreateFailure;
                    if (c19300410Vz.d == 0) {
                        i = 0;
                    } else {
                        i = 3;
                    }
                    ALambdaS50S0301000_38 aLambdaS50S0301000_38 = new ALambdaS50S0301000_38(i, c19300410Vz, fragment, (AnonymousClass1177) new C117O() { // from class: X.1177
                        @Override // X.C117M
                        public final void LIZJ(C117K error) {
                            Intrinsics.checkNotNullParameter(error, "error");
                        }

                        @Override // X.C117M
                        public final void LIZIZ(C117N resp) {
                            Intrinsics.checkNotNullParameter(resp, "resp");
                            if (CloseFriendsRelationService.LIZIZ.LIZLLL()) {
                                DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), resp.LIZ.LJ);
                            }
                        }

                        @Override // X.C117O, X.C117M
                        public final void LIZ(C117N resp) {
                            Intrinsics.checkNotNullParameter(resp, "resp");
                            if (!CloseFriendsRelationService.LIZIZ.LIZLLL()) {
                                String strLIZ = CloseFriendsDataService.INSTANCE.LJI().LIZ(resp.LIZ.LIZIZ.getValue());
                                if (strLIZ.length() > 0) {
                                    DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), strLIZ);
                                }
                            }
                        }
                    }, 0);
                    C10W2 c10w2 = new C10W2();
                    aLambdaS50S0301000_38.invoke(c10w2);
                    c19300410Vz.h = CloseFriendsDataService.INSTANCE.LJIILIIL(new C10W3(c10w2));
                }
                InterfaceC1402490mUW interfaceC1402490mUW = c19300410Vz.h;
                if (interfaceC1402490mUW != null) {
                    interfaceC1402490mUW.LIZIZ(user);
                }
                InterfaceC1402490mUW interfaceC1402490mUW2 = c19300410Vz.h;
                if (interfaceC1402490mUW2 != null) {
                    interfaceC1402490mUW2.LIZ();
                }
                CloseFriendsRelationService closeFriendsRelationService = CloseFriendsRelationService.LIZIZ;
                if (closeFriendsRelationService.getTwoWayCloseFriendEnable()) {
                    c19300410Vz.a.onClickCallBack();
                }
                if (!closeFriendsRelationService.getTwoWayCloseFriendEnable() && user.getIsCloseFriend() != 1 && user.getCloseFriendType() != 1 && user.getCloseFriendType() != 3 && !c19300410Vz.e.LIZIZ && !C19362310iI.LIZIZ.LJIIIIZZ() && user.newFriendType == 2) {
                    c19300410Vz.b.Te1(1, true);
                    c19300410Vz.f = 2;
                    User user2 = c19300410Vz.c;
                    if (user2 != null) {
                        uid = user2.getUid();
                    } else {
                        uid = null;
                    }
                    c19300410Vz.g = uid;
                    C19391710n2 c19391710n2 = C19391710n2.LIZIZ;
                    User user3 = c19300410Vz.c;
                    if (user3 == null || (uid2 = user3.getUid()) == null) {
                        uid2 = "";
                    }
                    Intrinsics.checkNotNullExpressionValue(c19391710n2.LJJIII(uid2, true).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS105S0110000_38(true, c19300410Vz, 18), 126), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(c19300410Vz, 767), 126)), "subscribe(...)");
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(System.currentTimeMillis());
                sb3.append(",2,");
                sb3.append(c19300410Vz.toString());
                sb3.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb3.append(simpleName);
                sb3.append(',');
                sb3.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb3.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.act1.pro255", "com_ss_android_ugc_aweme_profile_ui_action_ProfileMoreCloseFriendsAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19300410Vz(C10VT helper, int i, C19300110Vw moreItemContext) {
        super(helper);
        Intrinsics.checkNotNullParameter(helper, "helper");
        Intrinsics.checkNotNullParameter(moreItemContext, "moreItemContext");
        this.d = i;
        this.e = moreItemContext;
        this.f = 1;
    }
}
