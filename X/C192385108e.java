package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.PoiRequestApiServiceImpl;
import com.ss.android.ugc.aweme.poi.model.LifeCommerceStruct;
import com.ss.android.ugc.aweme.poi.service.IPoiRequestApiService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.ProfileMoreItemViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import defpackage.v2;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.108e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192385108e extends C10VO {
    @Override // X.C10VR
    public final String getTag() {
        return "life_unsubscribe_group_product_card";
    }

    public final Keva LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("life_follow_spu_card_setting");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    @Override // X.C10VR
    public final boolean isViewVisible() {
        User user;
        User user2;
        LifeCommerceStruct lifeCommerce;
        User user3;
        if (!AccountProxyService.userService().isLogin() || (user = this.c) == null || user.getLifeCommerce() == null || (user2 = this.c) == null || (lifeCommerce = user2.getLifeCommerce()) == null || lifeCommerce.getLifeFollowSpuCardState() == null || ((user3 = this.c) != null && user3.getFollowStatus() == 0)) {
            return false;
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C192385108e.class.getName());
            LIZIZ(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C192385108e(C10VT helper) {
        String uid;
        String uid2;
        LifeCommerceStruct lifeCommerce;
        Integer lifeFollowSpuCardState;
        String uid3;
        LifeCommerceStruct lifeCommerce2;
        Integer lifeFollowSpuCardState2;
        String uid4;
        super(helper);
        Intrinsics.checkNotNullParameter(helper, "helper");
        Keva kevaLIZJ = LIZJ();
        User user = this.c;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        if (kevaLIZJ.getInt(uid, -1) == -1) {
            User user2 = this.c;
            if (user2 != null && (lifeCommerce2 = user2.getLifeCommerce()) != null && (lifeFollowSpuCardState2 = lifeCommerce2.getLifeFollowSpuCardState()) != null && lifeFollowSpuCardState2.intValue() == 1) {
                Keva kevaLIZJ2 = LIZJ();
                User user3 = this.c;
                if (user3 != null) {
                    uid4 = user3.getUid();
                } else {
                    uid4 = null;
                }
                kevaLIZJ2.storeInt(uid4, 1);
            } else {
                User user4 = this.c;
                if (user4 != null && (lifeCommerce = user4.getLifeCommerce()) != null && (lifeFollowSpuCardState = lifeCommerce.getLifeFollowSpuCardState()) != null && lifeFollowSpuCardState.intValue() == 0) {
                    Keva kevaLIZJ3 = LIZJ();
                    User user5 = this.c;
                    if (user5 != null) {
                        uid3 = user5.getUid();
                    } else {
                        uid3 = null;
                    }
                    kevaLIZJ3.storeInt(uid3, 0);
                } else {
                    Keva kevaLIZJ4 = LIZJ();
                    User user6 = this.c;
                    if (user6 != null) {
                        uid2 = user6.getUid();
                    } else {
                        uid2 = null;
                    }
                    kevaLIZJ4.storeInt(uid2, -1);
                }
            }
        }
        ProfileMoreItemViewModel profileMoreItemViewModel = this.b;
        Keva kevaLIZJ5 = LIZJ();
        User user7 = this.c;
        profileMoreItemViewModel.yl1().setValue(Boolean.valueOf(kevaLIZJ5.getInt(user7 != null ? user7.getUid() : null, -1) == 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.108d] */
    public static void LIZIZ(C192385108e c192385108e, final View view) {
        String uid;
        String str;
        String uid2;
        int i;
        String simpleName = null;
        if (view == null) {
            c192385108e.getClass();
        } else {
            User user = c192385108e.c;
            if (user != null && user.getUid() != null) {
                final boolean zAreEqual = Intrinsics.areEqual(c192385108e.b.yl1().getValue(), Boolean.TRUE);
                boolean z = !zAreEqual;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "others_homepage");
                User user2 = c192385108e.c;
                if (user2 != null) {
                    uid = user2.getUid();
                } else {
                    uid = null;
                }
                eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
                if (z) {
                    str = "on";
                } else {
                    str = "off";
                }
                eventMapBuilderNewBuilder.appendParam("to_status", str);
                eventMapBuilderNewBuilder.appendParam("enter_method", c192385108e.b.getEnterMethod());
                TrackerAttributionWrapper.mobClickHelperOnEventV3("life_change_product_recommend_subscription", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreLifeUnsubscribeGroupProductCardAction", "com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreLifeUnsubscribeGroupProductCardAction", "logClickSubscribeEvent", "(Z)V", "0");
                IPoiRequestApiService iPoiRequestApiServiceLJIIL = PoiRequestApiServiceImpl.LJIIL();
                if (iPoiRequestApiServiceLJIIL != 0) {
                    User user3 = c192385108e.c;
                    if (user3 != null) {
                        uid2 = user3.getUid();
                    } else {
                        uid2 = null;
                    }
                    if (zAreEqual) {
                        i = 2;
                    } else {
                        i = 1;
                    }
                    iPoiRequestApiServiceLJIIL.LIZLLL(uid2, i, new InterfaceC192390108j() { // from class: X.108d
                        @Override // X.InterfaceC192390108j
                        public final void onError() {
                            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116fed).show();
                        }

                        @Override // X.InterfaceC192390108j
                        public final void LIZ(BaseResponse resp) {
                            String uid3;
                            Intrinsics.checkNotNullParameter(resp, "resp");
                            this.LIZ.b.yl1().setValue(Boolean.valueOf(!zAreEqual));
                            String uid4 = null;
                            if (!zAreEqual) {
                                Keva kevaLIZJ = this.LIZ.LIZJ();
                                User user4 = this.LIZ.c;
                                if (user4 != null) {
                                    uid3 = user4.getUid();
                                } else {
                                    uid3 = null;
                                }
                                kevaLIZJ.storeInt(uid3, 1);
                                Context context = view.getContext();
                                String string = view.getContext().getString(R.string.__res_0x7f116f59);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                User user5 = this.LIZ.c;
                                Intrinsics.checkNotNull(user5);
                                String str2 = String.format(string, Arrays.copyOf(new Object[]{user5.getNickname()}, 1));
                                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                                DmtToast.makeNeutralToast(context, str2).show();
                                User user6 = this.LIZ.c;
                                if (user6 != null) {
                                    uid4 = user6.getUid();
                                }
                                EventBusWrapper.post(new C192382108b(uid4, 1));
                                return;
                            }
                            Keva kevaLIZJ2 = this.LIZ.LIZJ();
                            User user7 = this.LIZ.c;
                            if (user7 != null) {
                                uid4 = user7.getUid();
                            }
                            kevaLIZJ2.storeInt(uid4, 0);
                        }
                    });
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c192385108e.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.act1.ProfileMoreLifeUnsubscribeGroupProductCardAction", "com_ss_android_ugc_aweme_profile_ui_action_ProfileMoreLifeUnsubscribeGroupProductCardAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
