package X;

import Y.ACListenerS16S0200000_2;
import Y.ACallableS425S0100000_38;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.commerce.service.productcard.StatusResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.TeenModeServiceImpl;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV3Experiment;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.IMChatExt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import com.ss.android.ugc.aweme.im.service.service.IExternalMiscService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.IFollowRelationService;
import com.ss.android.ugc.aweme.profile.event.ProfileMobEvent;
import com.ss.android.ugc.aweme.profile.model.GeneralPermission;
import com.ss.android.ugc.aweme.profile.model.ProfileMoreItemViewModel;
import com.ss.android.ugc.aweme.profile.model.ProfileShareAwemeListViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.action.ProfileCancelFollowAction;
import com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreAddMateAction;
import com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreBlockItSeeMeAction;
import com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreNotSeeDailyAction;
import com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreNotSeeHimAction;
import com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreNotShowDailyAction;
import com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreTaIsFriendAction;
import com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreTopFollowerAction;
import com.ss.android.ugc.aweme.profile.ui.widget.ProfileMoreExtraCheckDialogParams;
import com.ss.android.ugc.aweme.profile.ui.widget.ProfileMoreItemExtraCheckDialog;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.MateRelationStructData;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.10VV, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10VV {
    public static final /* synthetic */ int LIZ = 0;

    public static C10VO LIZ(final String viewType, final C10VT helper, C19300110Vw moreItemContext) {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(helper, "helper");
        Intrinsics.checkNotNullParameter(moreItemContext, "moreItemContext");
        switch (viewType.hashCode()) {
            case -2142667741:
                if (!viewType.equals("hide_my_daily")) {
                    return null;
                }
                return new ProfileMoreNotShowDailyAction(helper);
            case -1519941772:
                if (!viewType.equals("set_special_follow")) {
                    return null;
                }
                return new C10VU(helper);
            case -1482545143:
                if (!viewType.equals("cancel_mates")) {
                    return null;
                }
                return new C10VO(helper) { // from class: X.10Rn
                    @Override // X.C10VR
                    public final String getTag() {
                        return "cancel_mates";
                    }

                    @Override // X.C10VR
                    public final boolean isViewVisible() {
                        return C1DCZ.LIZIZ.LIZ().LJI(this.c, "ProfileCancelMateAction");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(helper);
                        Intrinsics.checkNotNullParameter(helper, "helper");
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, C19288810Rn.class.getName());
                            LIZIZ(this, view);
                        }
                    }

                    public static void LIZIZ(C19288810Rn c19288810Rn, View view) {
                        String simpleName;
                        User user = c19288810Rn.c;
                        if (user != null) {
                            UrlModel urlModelLIZ = C10W6.LIZ(user);
                            FragmentActivity windowContext = c19288810Rn.a.getWindowContext();
                            User user2 = c19288810Rn.c;
                            Intrinsics.checkNotNull(user2);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ProfileMoreItemExtraCheckDialog(c19288810Rn.a.getWindowContext(), new ProfileMoreExtraCheckDialogParams(urlModelLIZ, windowContext.getString(R.string.__res_0x7f116d58, UserNameUtils.LIZIZ(user2, "")), BrandService.INSTANCE.getString(R.string.__res_0x7f116d57), c19288810Rn.a.getWindowContext().getString(R.string.__res_0x7f116d55), c19288810Rn.a.getWindowContext().getString(R.string.__res_0x7f116d56), new ALambdaS922S0100000_38(c19288810Rn, 765))));
                            C19288910Ro.LIZIZ(0, c19288810Rn.c, "show", c19288810Rn.b.getEnterMethod(), c19288810Rn.a.getEnterFrom());
                        }
                        c19288810Rn.a.onClickCallBack();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c19288810Rn.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.act1.ProfileMoreCancelMatesAction", "com_ss_android_ugc_aweme_profile_ui_action_ProfileMoreCancelMatesAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                };
            case -1398975741:
                if (!viewType.equals("hangout_and_learning_mark")) {
                    return null;
                }
                return new C10XC(helper);
            case -1349560754:
                if (!viewType.equals("close_friends")) {
                    return null;
                }
                return new C19300410Vz(helper, 0, moreItemContext);
            case -1268958287:
                if (!viewType.equals("follow")) {
                    return null;
                }
                return new C19300810Wd(helper);
            case -1264646021:
                if (!viewType.equals("remind_follow_back")) {
                    return null;
                }
                return new C10ZA(helper);
            case -1236040733:
                if (!viewType.equals("add_mate")) {
                    return null;
                }
                return new ProfileMoreAddMateAction(helper);
            case -1185349059:
                if (!viewType.equals("setup_group")) {
                    return null;
                }
                return new C10VX(helper);
            case -1183629894:
                if (!viewType.equals("mate_forward_apply")) {
                    return null;
                }
                return new C10VO(helper) { // from class: X.10MA
                    @Override // X.C10VR
                    public final String getTag() {
                        return "mate_forward_apply";
                    }

                    @Override // X.C10VR
                    public final boolean isViewVisible() {
                        MateRelationStructData mateRelation;
                        User user = this.c;
                        if (!C10YQ.LJIIIIZZ(user, "ProfileMoreMateForwardAction")) {
                            RelationLog.i("ProfileMoreMateForwardAction", "基础条件监测不通过");
                        } else if (C19362310iI.LIZIZ.LJI().LIZIZ() && user != null && (mateRelation = user.getMateRelation()) != null && C19308410Zb.LIZLLL(mateRelation)) {
                            return true;
                        }
                        return false;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(helper);
                        Intrinsics.checkNotNullParameter(helper, "helper");
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, C10MA.class.getName());
                            LIZIZ(this, view);
                        }
                    }

                    @Override // X.C10VO
                    public final boolean LIZ(ViewGroup container) throws Throwable {
                        Drawable drawable;
                        Intrinsics.checkNotNullParameter(container, "container");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a.getWindowContext()), R.layout.__res_0x7f0d2bd7, container, true);
                        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.r0c);
                        if (imageView != null && (drawable = imageView.getDrawable()) != null) {
                            DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), R.color.__res_0x7f0601ae));
                        }
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this, 912));
                        return true;
                    }

                    public static void LIZIZ(C10MA c10ma, View view) {
                        String simpleName;
                        Context context;
                        String uid;
                        c10ma.getClass();
                        if (view != null && (context = view.getContext()) != null) {
                            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, context.getString(R.string.__res_0x7f116f8e), null, null, 0, false, null, false, 252, null);
                            User user = c10ma.c;
                            if (user == null || (uid = user.getUid()) == null) {
                                uid = "";
                            }
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("application_sent_toast", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreMateForwardAction", "com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreMateForwardAction", "mobClickMateForwardApplied", "(Ljava/lang/String;)V", "0");
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c10ma.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.act1.ProfileMoreMateForwardAction", "com_ss_android_ugc_aweme_profile_ui_action_ProfileMoreMateForwardAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                };
            case -934521548:
                if (!viewType.equals("report")) {
                    return null;
                }
                return new C10VO(helper) { // from class: X.10Wc
                    @Override // X.C10VR
                    public final String getTag() {
                        return "report";
                    }

                    @Override // X.C10VR
                    public final boolean isViewVisible() {
                        return true;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(helper);
                        Intrinsics.checkNotNullParameter(helper, "helper");
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, C19300710Wc.class.getName());
                            LIZIZ(this, view);
                        }
                    }

                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public static void LIZIZ(X.C19300710Wc r15, android.view.View r16) {
                        /*
                            Method dump skipped, instructions count: 642
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C19300710Wc.LIZIZ(X.10Wc, android.view.View):void");
                    }
                };
            case -770465062:
                if (!viewType.equals("unfollow_request")) {
                    return null;
                }
                return new C19297910Va(helper);
            case -382454902:
                if (!viewType.equals("unfollow")) {
                    return null;
                }
                return new ProfileCancelFollowAction(helper);
            case -367617717:
                if (!viewType.equals("set_update_reminder")) {
                    return null;
                }
                return new C10VO(helper) { // from class: X.10VW
                    @Override // X.C10VR
                    public final String getTag() {
                        return "set_update_reminder";
                    }

                    @Override // X.C10VR
                    public final boolean isViewVisible() {
                        if (C1115400f1T.LIZIZ() || !C1090650eNY.LIZ || !C10W6.LJIILIIL(this.c)) {
                            return false;
                        }
                        return true;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(helper);
                        Intrinsics.checkNotNullParameter(helper, "helper");
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, C10VW.class.getName());
                            LIZIZ(this, view);
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public static void LIZIZ(C10VW c10vw, View view) {
                        String simpleName;
                        User user;
                        int iBooleanValue;
                        c10vw.a.onClickCallBack();
                        FragmentManager fragmentManager = c10vw.a.getWindowPartentFragment().getFragmentManager();
                        if (fragmentManager != null && (user = c10vw.c) != null) {
                            IFollowRelationService iFollowRelationService = C985103mQ.LIZ;
                            String value = c10vw.b.nl1().getValue();
                            if (value == null) {
                                value = "profile_more";
                            }
                            Boolean value2 = c10vw.b.xl1().getValue();
                            if (value2 != null) {
                                iBooleanValue = value2.booleanValue();
                            } else {
                                iBooleanValue = 0;
                            }
                            iFollowRelationService.LJIIJJI(fragmentManager, user, "others_homepage", value, iBooleanValue);
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c10vw.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.act1.ProfileMoreSetUpdateReminderAction", "com_ss_android_ugc_aweme_profile_ui_action_ProfileMoreSetUpdateReminderAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                };
            case -293975397:
                if (!viewType.equals("remove_fans")) {
                    return null;
                }
                return new C19289010Rp(helper);
            case 66207502:
                if (!viewType.equals("unsubscribe_product_card")) {
                    return null;
                }
                return new C10VO(helper) { // from class: X.108g
                    @Override // X.C10VR
                    public final String getTag() {
                        return "unsubscribe_product_card";
                    }

                    @Override // X.C10VR
                    public final boolean isViewVisible() {
                        User user;
                        User user2;
                        if (!AccountProxyService.userService().isLogin() || !CommerceService.createICommerceServicebyMonsterPlugin(false).getProductCardService().LIZIZ() || (user = this.c) == null || !user.getShowSubscription() || ((user2 = this.c) != null && user2.getFollowStatus() == 0)) {
                            return false;
                        }
                        return true;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) throws Throwable {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, C192387108g.class.getName());
                            LIZIZ(this, view);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                    {
                        /*
                            r3 = this;
                            java.lang.String r0 = "helper"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                            r3.<init>(r4)
                            com.ss.android.ugc.aweme.profile.model.ProfileMoreItemViewModel r2 = r3.b
                            com.ss.android.ugc.aweme.profile.model.User r0 = r3.c
                            if (r0 == 0) goto L21
                            boolean r1 = r0.getHasSubscription()
                            r0 = 1
                            if (r1 != r0) goto L21
                        L15:
                            androidx.lifecycle.MutableLiveData r1 = r2.zl1()
                            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                            r1.setValue(r0)
                            return
                        L21:
                            r0 = 0
                            goto L15
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C192387108g.<init>(X.10VT):void");
                    }

                    public static void LIZIZ(final C192387108g c192387108g, View view) throws Throwable {
                        String uid;
                        String str;
                        User user = c192387108g.c;
                        String simpleName = null;
                        if (user != null && user.getSecUid() != null) {
                            final boolean zAreEqual = Intrinsics.areEqual(c192387108g.b.zl1().getValue(), Boolean.TRUE);
                            boolean z = !zAreEqual;
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_from", "others_homepage");
                            User user2 = c192387108g.c;
                            if (user2 != null) {
                                uid = user2.getUid();
                            } else {
                                uid = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("author_id", uid);
                            if (z) {
                                str = "on";
                            } else {
                                str = "off";
                            }
                            eventMapBuilderNewBuilder.appendParam("to_status", str);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("change_product_subscription", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreUnsubscribeProductCardAction", "com.ss.android.ugc.aweme.profile.ui.action.ProfileMoreUnsubscribeProductCardAction", "logClickSubscribeEvent", "(Z)V", "0");
                            Single.create(new SingleOnSubscribe() { // from class: X.10ou
                                @Override // io.reactivex.SingleOnSubscribe
                                public final void subscribe(SingleEmitter<StatusResponse> emitter) {
                                    InterfaceC19403410ov productCardService;
                                    String secUid;
                                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                                    ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin = CommerceService.createICommerceServicebyMonsterPlugin(false);
                                    if (iCommerceServiceCreateICommerceServicebyMonsterPlugin != null && (productCardService = iCommerceServiceCreateICommerceServicebyMonsterPlugin.getProductCardService()) != null) {
                                        User user3 = this.LIZ.c;
                                        if (user3 != null) {
                                            secUid = user3.getSecUid();
                                        } else {
                                            secUid = null;
                                        }
                                        StatusResponse statusResponseLIZJ = productCardService.LIZJ(secUid, !zAreEqual);
                                        if (statusResponseLIZJ != null) {
                                            emitter.onSuccess(statusResponseLIZJ);
                                            return;
                                        }
                                    }
                                    emitter.onError(new Throwable());
                                }
                            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<StatusResponse>() { // from class: X.108h
                                @Override // io.reactivex.SingleObserver
                                public final void onSubscribe(Disposable d) {
                                    Intrinsics.checkNotNullParameter(d, "d");
                                }

                                @Override // io.reactivex.SingleObserver
                                public final void onError(Throwable e) {
                                    Intrinsics.checkNotNullParameter(e, "e");
                                    DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116fed).show();
                                }

                                @Override // io.reactivex.SingleObserver
                                public final void onSuccess(StatusResponse statusResponse) {
                                    StatusResponse statusResponse2 = statusResponse;
                                    Intrinsics.checkNotNullParameter(statusResponse2, "statusResponse");
                                    if (statusResponse2.getStatusCode() == 0) {
                                        User user3 = this.a.c;
                                        if (user3 != null) {
                                            user3.setHasSubscription(!zAreEqual);
                                        }
                                        this.a.b.zl1().setValue(Boolean.valueOf(!zAreEqual));
                                        return;
                                    }
                                    DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f116fed).show();
                                }
                            });
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c192387108g.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.act1.ProfileMoreUnsubscribeProductCardAction", "com_ss_android_ugc_aweme_profile_ui_action_ProfileMoreUnsubscribeProductCardAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                };
            case 69800278:
                if (!viewType.equals("hide_my_post")) {
                    return null;
                }
                return new ProfileMoreBlockItSeeMeAction(helper);
            case 93832333:
                if (!viewType.equals("block")) {
                    return null;
                }
                return new C10WM(helper);
            case 99034330:
                if (!viewType.equals("remove_friends")) {
                    return null;
                }
                return new ProfileMoreTaIsFriendAction(helper);
            case 109400031:
                if (!viewType.equals("share")) {
                    return null;
                }
                return new C10VO(helper) { // from class: X.10W9
                    @Override // X.C10VR
                    public final String getTag() {
                        return "share";
                    }

                    @Override // X.C10VR
                    public final boolean isViewVisible() {
                        User user = this.c;
                        if (user == null || user.isSecret()) {
                            return false;
                        }
                        return true;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(helper);
                        Intrinsics.checkNotNullParameter(helper, "helper");
                    }

                    @Override // X.C10VO
                    public final boolean LIZ(ViewGroup container) {
                        Intrinsics.checkNotNullParameter(container, "container");
                        Intrinsics.checkNotNullExpressionValue(Task.call(new ACallableS425S0100000_38(this, 5), ThreadPoolHelper.getIOExecutor()), "call(...)");
                        return false;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, C10W9.class.getName());
                            LIZIZ(this, view);
                        }
                    }

                    public static void LIZIZ(final C10W9 c10w9, View view) {
                        final String strDl1;
                        String uid;
                        GeneralPermission generalPermission;
                        User user = c10w9.c;
                        String simpleName = null;
                        if (user != null && (generalPermission = user.getGeneralPermission()) != null && generalPermission.getShareToast() == 1) {
                            DmtToast.makeNeutralToast(c10w9.a.getWindowContext(), R.string.__res_0x7f110c04).show();
                            c10w9.a.onClickCallBack();
                        } else {
                            C1027220cjF.LIZIZ().getShareService().reportECShareClick(c10w9.c, "click", "others_homepage");
                            final FragmentActivity activity = c10w9.a.getWindowPartentFragment().getActivity();
                            ProfileMoreItemViewModel profileMoreItemViewModel = c10w9.b;
                            if (profileMoreItemViewModel != null) {
                                strDl1 = profileMoreItemViewModel.dl1();
                            } else {
                                strDl1 = null;
                            }
                            final Bundle bundle = new Bundle();
                            HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("previous_page", "others_homepage"));
                            mapHashMapOf.put("enter_method", "click_share_button_friends");
                            bundle.putSerializable("mob_param_send_message", mapHashMapOf);
                            bundle.putSerializable("mob_param_send_message_response", mapHashMapOf);
                            if (SettingsManager.getInstance().getIntValue("share_user_profile_setting", 1) == 1 && activity != null) {
                                final MutableLiveData<List<Aweme>> mutableLiveData = ((ProfileShareAwemeListViewModel) ViewModelProviders.of(activity).get(ProfileShareAwemeListViewModel.class)).awemeListLiveData;
                                mutableLiveData.observe(activity, new Observer<List<? extends Aweme>>(activity, strDl1, bundle, mutableLiveData) { // from class: X.10WA
                                    public final /* synthetic */ FragmentActivity b;
                                    public final /* synthetic */ Bundle c;
                                    public final /* synthetic */ MutableLiveData<List<Aweme>> d;

                                    @Override // androidx.lifecycle.Observer
                                    public final void onChanged(Object obj) {
                                        IExternalExperimentService experimentService;
                                        List arrayList = (List) obj;
                                        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
                                        if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (experimentService = iIMServiceCreateIIMServicebyMonsterPlugin.getExperimentService()) != null && experimentService.LJJLIIIJL()) {
                                            if (arrayList == null) {
                                                User user2 = this.a.c;
                                                if (user2 != null && user2.isBlock) {
                                                    arrayList = new ArrayList();
                                                } else {
                                                    return;
                                                }
                                            }
                                        } else if (arrayList == null) {
                                            return;
                                        }
                                        ShareUtilImpl.LJJJLIIL().LJIILL(this.b, this.a.c, arrayList, this.c);
                                        this.d.removeObserver(this);
                                    }

                                    {
                                        this.c = bundle;
                                        this.d = mutableLiveData;
                                    }
                                });
                            } else {
                                ShareUtilImpl.LJJJLIIL().LJIILL(c10w9.a.getWindowContext(), c10w9.c, c10w9.b.Yk1(), bundle);
                            }
                            c10w9.a.onClickCallBack();
                            ProfileMobEvent.Name name = ProfileMobEvent.Name.click_share_person;
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_from", "others_homepage");
                            User user2 = c10w9.c;
                            if (user2 != null) {
                                uid = user2.getUid();
                            } else {
                                uid = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
                            eventMapBuilderNewBuilder.appendParam("from_group_id", c10w9.b.getAwemeId());
                            String strLJFF = PoiServiceImpl.LLJJJJLIIL().LJFF();
                            if (strLJFF != null) {
                                eventMapBuilderNewBuilder.appendParam("life_share_ext", strLJFF);
                            }
                            ProfileMobEvent.LIZJ(name, eventMapBuilderNewBuilder.builder(), c10w9.b.jl1());
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c10w9.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.act1.ProfileMoreShareAction", "com_ss_android_ugc_aweme_profile_ui_action_ProfileMoreShareAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                };
            case 415059948:
                if (!viewType.equals("im_message")) {
                    return null;
                }
                return new C10VO(viewType, helper) { // from class: X.10ZB
                    public final String d;

                    @Override // X.C10VR
                    public final String getTag() {
                        return this.d;
                    }

                    @Override // X.C10VR
                    public final boolean isViewVisible() {
                        String str;
                        if (!IMProxy.get().canIm()) {
                            return false;
                        }
                        if (!C192374107t.LIZJ(this.c)) {
                            int i = C19286110Qm.LIZ;
                            IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
                            if (iIMServiceCreateIIMServicebyMonsterPlugin != null && iIMServiceCreateIIMServicebyMonsterPlugin.isImReduction()) {
                                return false;
                            }
                        }
                        InterfaceC1863300yTl mobService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMobService();
                        FragmentActivity windowContext = this.a.getWindowContext();
                        mobService.getClass();
                        HashMap map = new HashMap();
                        map.put("enter_from", "others_homepage");
                        if (windowContext != null && ToolUtils.isInstalledApp(windowContext, "my.maya.android")) {
                            str = "open";
                        } else {
                            str = "install";
                        }
                        map.put("action_type", str);
                        C1866710yZG.LJFF("duoshan_banner_show", map);
                        return true;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) throws JSONException {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, C10ZB.class.getName());
                            LIZIZ(this, view);
                        }
                    }

                    public final void LIZJ(JSONObject jSONObject) {
                        C10ZF xPlanService = IMProxy.get().getXPlanService();
                        FragmentActivity windowContext = this.a.getWindowContext();
                        IMUser iMUserConvert = IMProxy.get().getContactService().convert(this.c);
                        IMChatExt iMChatExt = new IMChatExt();
                        iMChatExt.commerceScene = "homepage";
                        iMChatExt.objectId = this.b.getAwemeId();
                        xPlanService.LJI(3, windowContext, null, iMChatExt, iMUserConvert, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        this.a.onClickCallBack();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(helper);
                        Intrinsics.checkNotNullParameter(helper, "helper");
                        Intrinsics.checkNotNullParameter(viewType, "viewType");
                        this.d = viewType;
                    }

                    /* JADX WARN: Type inference failed for: r1v11, types: [T, kotlin.Unit] */
                    /* JADX WARN: Type inference failed for: r1v45, types: [T, kotlin.Unit] */
                    public static void LIZIZ(C10ZB c10zb, View view) throws JSONException {
                        String uid;
                        String uid2;
                        int followStatus;
                        String aid;
                        String aid2;
                        String authorUid;
                        String imPigeonSchema;
                        String imPigeonSchema2;
                        List<Long> roleIds;
                        String imPigeonUserType;
                        User user;
                        String imPigeonSchema3;
                        String imPigeonSchema4;
                        c10zb.getClass();
                        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMobService().getClass();
                        String simpleName = null;
                        if (ImAbNewReportV3Experiment.LIZ()) {
                            CallScope callScope = new CallScope();
                            AwemePaasTargetUtilsKt.getCurrentAppTarget();
                            if (!callScope.getHasMatched()) {
                                CallResult callResult = callScope.getCallResult();
                                if (Intrinsics.areEqual(c10zb.d, "im_chat") && (user = c10zb.c) != null && (imPigeonSchema3 = user.getImPigeonSchema()) != null && StringExtKt.isNotNullOrEmpty(imPigeonSchema3) && view != null) {
                                    if (!TeenModeServiceImpl.LIZ().isEnableShowTeenageTip(R.string.__res_0x7f118a7c)) {
                                        Context context = view.getContext();
                                        User user2 = c10zb.c;
                                        if (user2 != null) {
                                            imPigeonSchema4 = user2.getImPigeonSchema();
                                        } else {
                                            imPigeonSchema4 = null;
                                        }
                                        SmartRouter.buildRoute(context, imPigeonSchema4).open();
                                    }
                                } else {
                                    IMProxy.get().getXPlanService().LIZ(c10zb.a.getWindowContext(), IMProxy.get().getContactService().convert(c10zb.c), 3, C19310810Zz.LIZ(new C19308510Zc(c10zb.b.kl1(), c10zb.b.rl1(), c10zb.b.getUser(), c10zb.b.jl1(), c10zb.b.fl1(), "click_stranger_chat_button")));
                                }
                                callResult.value = Unit.INSTANCE;
                            }
                            callScope.getCallResult();
                        } else {
                            InterfaceC1863300yTl mobService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMobService();
                            User user3 = c10zb.c;
                            if (user3 != null) {
                                uid = user3.getUid();
                            } else {
                                uid = null;
                            }
                            mobService.getClass();
                            C1866710yZG.onEvent("chat", "others_homepage", uid, 0L);
                            JSONObject jSONObject = new JSONObject();
                            String strFl1 = c10zb.b.fl1();
                            if (strFl1 != null && strFl1.length() > 0) {
                                C945810abw.LIZIZ(strFl1, jSONObject);
                            }
                            try {
                                User user4 = c10zb.c;
                                if (user4 != null) {
                                    roleIds = user4.getRoleIds();
                                } else {
                                    roleIds = null;
                                }
                                jSONObject.put("to_role_ids", roleIds);
                                User user5 = c10zb.c;
                                if (user5 != null) {
                                    imPigeonUserType = user5.getImPigeonUserType();
                                } else {
                                    imPigeonUserType = null;
                                }
                                jSONObject.put("to_user_type", imPigeonUserType);
                                ProfileMoreItemViewModel viewModel = c10zb.b;
                                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                                IIMService iIMService = IMProxy.get();
                                if (iIMService != null && iIMService.getExperimentService().LJJIJIL()) {
                                    C19308810Zf.LIZ(jSONObject, viewModel.kl1(), viewModel.rl1());
                                }
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.act1.pro82", "doGoImPage", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            InterfaceC1863300yTl mobService2 = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMobService();
                            User user6 = c10zb.c;
                            if (user6 != null) {
                                uid2 = user6.getUid();
                            } else {
                                uid2 = null;
                            }
                            User user7 = c10zb.c;
                            if (user7 != null) {
                                followStatus = user7.getFollowStatus();
                            } else {
                                followStatus = -1;
                            }
                            String strValueOf = String.valueOf(followStatus);
                            String awemeId = c10zb.b.getAwemeId();
                            String enterFrom = c10zb.b.getEnterFrom();
                            String requestId = c10zb.b.getRequestId();
                            JSONObject jSONObjectJl1 = c10zb.b.jl1();
                            JSONObject jSONObjectAl1 = c10zb.b.al1();
                            User user8 = c10zb.c;
                            String enterFrom2 = c10zb.a.getEnterFrom();
                            mobService2.getClass();
                            C1865600yXT.LIZ(uid2, strValueOf, awemeId, enterFrom, requestId, "click_stranger_chat_button", "", jSONObjectJl1, jSONObjectAl1, user8, enterFrom2, jSONObject);
                            Aweme aweme = c10zb.b.getAweme();
                            if (aweme != null) {
                                aid = aweme.getAid();
                            } else {
                                aid = null;
                            }
                            jSONObject.put("video_id", aid);
                            JSONObject jSONObject2 = new JSONObject();
                            IExternalMiscService miscService = IMProxy.get().getMiscService();
                            Aweme aweme2 = c10zb.b.getAweme();
                            if (aweme2 != null) {
                                aid2 = aweme2.getAid();
                            } else {
                                aid2 = null;
                            }
                            Aweme aweme3 = c10zb.b.getAweme();
                            if (aweme3 != null) {
                                authorUid = aweme3.getAuthorUid();
                            } else {
                                authorUid = null;
                            }
                            miscService.setLastGroupId(aid2, authorUid, "profile");
                            try {
                                jSONObject2.put("second_previous_page", c10zb.b.getPreviousPage());
                                jSONObject2.put("enter_from_for_mob", "others_homepage");
                                jSONObject2.put("enter_method_for_mob", "click_stranger_chat_button");
                                jSONObject2.put("log_extra", jSONObject);
                            } catch (JSONException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.ui.act1.pro82", "doGoImPage", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            }
                            if (Intrinsics.areEqual(c10zb.d, "im_message")) {
                                c10zb.LIZJ(jSONObject2);
                            } else {
                                CallScope callScope2 = new CallScope();
                                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                                if (!callScope2.getHasMatched()) {
                                    CallResult callResult2 = callScope2.getCallResult();
                                    User user9 = c10zb.c;
                                    if (user9 != null && (imPigeonSchema = user9.getImPigeonSchema()) != null && StringExtKt.isNotNullOrEmpty(imPigeonSchema) && view != null) {
                                        if (!TeenModeServiceImpl.LIZ().isEnableShowTeenageTip(R.string.__res_0x7f118a7c)) {
                                            Context context2 = view.getContext();
                                            User user10 = c10zb.c;
                                            if (user10 != null) {
                                                imPigeonSchema2 = user10.getImPigeonSchema();
                                            } else {
                                                imPigeonSchema2 = null;
                                            }
                                            SmartRouter.buildRoute(context2, imPigeonSchema2).open();
                                        }
                                    } else {
                                        c10zb.LIZJ(jSONObject2);
                                    }
                                    callResult2.value = Unit.INSTANCE;
                                }
                                callScope2.getCallResult();
                            }
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c10zb.toString());
                                sb.append(',');
                                if (view != null) {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pr.ui.act1.pro82", "com_ss_android_ugc_aweme_profile_ui_action_ProfileMoreMessageAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                };
            case 915235891:
                if (!viewType.equals("set_alias")) {
                    return null;
                }
                return new C10VO(helper) { // from class: X.10YI
                    @Override // X.C10VR
                    public final String getTag() {
                        return "set_alias";
                    }

                    @Override // X.C10VR
                    public final boolean isViewVisible() {
                        return RelationService.INSTANCE.remarkNameService().LIZ(this.c);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(helper);
                        Intrinsics.checkNotNullParameter(helper, "helper");
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, C10YI.class.getName());
                            LIZIZ(this, view);
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:32:0x0093  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public static void LIZIZ(X.C10YI r6, android.view.View r7) {
                        /*
                            Method dump skipped, instructions count: 312
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C10YI.LIZIZ(X.10YI, android.view.View):void");
                    }
                };
            case 984020506:
                if (!viewType.equals("hide_others_daily")) {
                    return null;
                }
                return new ProfileMoreNotSeeDailyAction(helper);
            case 1108410353:
                if (!viewType.equals("life_unsubscribe_group_product_card")) {
                    return null;
                }
                return new C192385108e(helper);
            case 1423005880:
                if (!viewType.equals("close_friends_profile")) {
                    return null;
                }
                return new C19300410Vz(helper, 3, moreItemContext);
            case 1586912257:
                if (!viewType.equals("ta_is_friend")) {
                    return null;
                }
                return new ProfileMoreTaIsFriendAction(helper);
            case 1650182183:
                if (!viewType.equals("top_following")) {
                    return null;
                }
                return new ProfileMoreTopFollowerAction(helper);
            case 1909970323:
                if (!viewType.equals("im_chat")) {
                    return null;
                }
                return new C10VO(viewType, helper) { // from class: X.10ZB
                    public final String d;

                    @Override // X.C10VR
                    public final String getTag() {
                        return this.d;
                    }

                    @Override // X.C10VR
                    public final boolean isViewVisible() {
                        String str;
                        if (!IMProxy.get().canIm()) {
                            return false;
                        }
                        if (!C192374107t.LIZJ(this.c)) {
                            int i = C19286110Qm.LIZ;
                            IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
                            if (iIMServiceCreateIIMServicebyMonsterPlugin != null && iIMServiceCreateIIMServicebyMonsterPlugin.isImReduction()) {
                                return false;
                            }
                        }
                        InterfaceC1863300yTl mobService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMobService();
                        FragmentActivity windowContext = this.a.getWindowContext();
                        mobService.getClass();
                        HashMap map = new HashMap();
                        map.put("enter_from", "others_homepage");
                        if (windowContext != null && ToolUtils.isInstalledApp(windowContext, "my.maya.android")) {
                            str = "open";
                        } else {
                            str = "install";
                        }
                        map.put("action_type", str);
                        C1866710yZG.LJFF("duoshan_banner_show", map);
                        return true;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) throws JSONException {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, C10ZB.class.getName());
                            LIZIZ(this, view);
                        }
                    }

                    public final void LIZJ(JSONObject jSONObject) {
                        C10ZF xPlanService = IMProxy.get().getXPlanService();
                        FragmentActivity windowContext = this.a.getWindowContext();
                        IMUser iMUserConvert = IMProxy.get().getContactService().convert(this.c);
                        IMChatExt iMChatExt = new IMChatExt();
                        iMChatExt.commerceScene = "homepage";
                        iMChatExt.objectId = this.b.getAwemeId();
                        xPlanService.LJI(3, windowContext, null, iMChatExt, iMUserConvert, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        this.a.onClickCallBack();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(helper);
                        Intrinsics.checkNotNullParameter(helper, "helper");
                        Intrinsics.checkNotNullParameter(viewType, "viewType");
                        this.d = viewType;
                    }

                    /* JADX WARN: Type inference failed for: r1v11, types: [T, kotlin.Unit] */
                    /* JADX WARN: Type inference failed for: r1v45, types: [T, kotlin.Unit] */
                    public static void LIZIZ(C10ZB c10zb, View view) throws JSONException {
                        String uid;
                        String uid2;
                        int followStatus;
                        String aid;
                        String aid2;
                        String authorUid;
                        String imPigeonSchema;
                        String imPigeonSchema2;
                        List<Long> roleIds;
                        String imPigeonUserType;
                        User user;
                        String imPigeonSchema3;
                        String imPigeonSchema4;
                        c10zb.getClass();
                        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMobService().getClass();
                        String simpleName = null;
                        if (ImAbNewReportV3Experiment.LIZ()) {
                            CallScope callScope = new CallScope();
                            AwemePaasTargetUtilsKt.getCurrentAppTarget();
                            if (!callScope.getHasMatched()) {
                                CallResult callResult = callScope.getCallResult();
                                if (Intrinsics.areEqual(c10zb.d, "im_chat") && (user = c10zb.c) != null && (imPigeonSchema3 = user.getImPigeonSchema()) != null && StringExtKt.isNotNullOrEmpty(imPigeonSchema3) && view != null) {
                                    if (!TeenModeServiceImpl.LIZ().isEnableShowTeenageTip(R.string.__res_0x7f118a7c)) {
                                        Context context = view.getContext();
                                        User user2 = c10zb.c;
                                        if (user2 != null) {
                                            imPigeonSchema4 = user2.getImPigeonSchema();
                                        } else {
                                            imPigeonSchema4 = null;
                                        }
                                        SmartRouter.buildRoute(context, imPigeonSchema4).open();
                                    }
                                } else {
                                    IMProxy.get().getXPlanService().LIZ(c10zb.a.getWindowContext(), IMProxy.get().getContactService().convert(c10zb.c), 3, C19310810Zz.LIZ(new C19308510Zc(c10zb.b.kl1(), c10zb.b.rl1(), c10zb.b.getUser(), c10zb.b.jl1(), c10zb.b.fl1(), "click_stranger_chat_button")));
                                }
                                callResult.value = Unit.INSTANCE;
                            }
                            callScope.getCallResult();
                        } else {
                            InterfaceC1863300yTl mobService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMobService();
                            User user3 = c10zb.c;
                            if (user3 != null) {
                                uid = user3.getUid();
                            } else {
                                uid = null;
                            }
                            mobService.getClass();
                            C1866710yZG.onEvent("chat", "others_homepage", uid, 0L);
                            JSONObject jSONObject = new JSONObject();
                            String strFl1 = c10zb.b.fl1();
                            if (strFl1 != null && strFl1.length() > 0) {
                                C945810abw.LIZIZ(strFl1, jSONObject);
                            }
                            try {
                                User user4 = c10zb.c;
                                if (user4 != null) {
                                    roleIds = user4.getRoleIds();
                                } else {
                                    roleIds = null;
                                }
                                jSONObject.put("to_role_ids", roleIds);
                                User user5 = c10zb.c;
                                if (user5 != null) {
                                    imPigeonUserType = user5.getImPigeonUserType();
                                } else {
                                    imPigeonUserType = null;
                                }
                                jSONObject.put("to_user_type", imPigeonUserType);
                                ProfileMoreItemViewModel viewModel = c10zb.b;
                                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                                IIMService iIMService = IMProxy.get();
                                if (iIMService != null && iIMService.getExperimentService().LJJIJIL()) {
                                    C19308810Zf.LIZ(jSONObject, viewModel.kl1(), viewModel.rl1());
                                }
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.act1.pro82", "doGoImPage", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            InterfaceC1863300yTl mobService2 = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMobService();
                            User user6 = c10zb.c;
                            if (user6 != null) {
                                uid2 = user6.getUid();
                            } else {
                                uid2 = null;
                            }
                            User user7 = c10zb.c;
                            if (user7 != null) {
                                followStatus = user7.getFollowStatus();
                            } else {
                                followStatus = -1;
                            }
                            String strValueOf = String.valueOf(followStatus);
                            String awemeId = c10zb.b.getAwemeId();
                            String enterFrom = c10zb.b.getEnterFrom();
                            String requestId = c10zb.b.getRequestId();
                            JSONObject jSONObjectJl1 = c10zb.b.jl1();
                            JSONObject jSONObjectAl1 = c10zb.b.al1();
                            User user8 = c10zb.c;
                            String enterFrom2 = c10zb.a.getEnterFrom();
                            mobService2.getClass();
                            C1865600yXT.LIZ(uid2, strValueOf, awemeId, enterFrom, requestId, "click_stranger_chat_button", "", jSONObjectJl1, jSONObjectAl1, user8, enterFrom2, jSONObject);
                            Aweme aweme = c10zb.b.getAweme();
                            if (aweme != null) {
                                aid = aweme.getAid();
                            } else {
                                aid = null;
                            }
                            jSONObject.put("video_id", aid);
                            JSONObject jSONObject2 = new JSONObject();
                            IExternalMiscService miscService = IMProxy.get().getMiscService();
                            Aweme aweme2 = c10zb.b.getAweme();
                            if (aweme2 != null) {
                                aid2 = aweme2.getAid();
                            } else {
                                aid2 = null;
                            }
                            Aweme aweme3 = c10zb.b.getAweme();
                            if (aweme3 != null) {
                                authorUid = aweme3.getAuthorUid();
                            } else {
                                authorUid = null;
                            }
                            miscService.setLastGroupId(aid2, authorUid, "profile");
                            try {
                                jSONObject2.put("second_previous_page", c10zb.b.getPreviousPage());
                                jSONObject2.put("enter_from_for_mob", "others_homepage");
                                jSONObject2.put("enter_method_for_mob", "click_stranger_chat_button");
                                jSONObject2.put("log_extra", jSONObject);
                            } catch (JSONException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.ui.act1.pro82", "doGoImPage", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            }
                            if (Intrinsics.areEqual(c10zb.d, "im_message")) {
                                c10zb.LIZJ(jSONObject2);
                            } else {
                                CallScope callScope2 = new CallScope();
                                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                                if (!callScope2.getHasMatched()) {
                                    CallResult callResult2 = callScope2.getCallResult();
                                    User user9 = c10zb.c;
                                    if (user9 != null && (imPigeonSchema = user9.getImPigeonSchema()) != null && StringExtKt.isNotNullOrEmpty(imPigeonSchema) && view != null) {
                                        if (!TeenModeServiceImpl.LIZ().isEnableShowTeenageTip(R.string.__res_0x7f118a7c)) {
                                            Context context2 = view.getContext();
                                            User user10 = c10zb.c;
                                            if (user10 != null) {
                                                imPigeonSchema2 = user10.getImPigeonSchema();
                                            } else {
                                                imPigeonSchema2 = null;
                                            }
                                            SmartRouter.buildRoute(context2, imPigeonSchema2).open();
                                        }
                                    } else {
                                        c10zb.LIZJ(jSONObject2);
                                    }
                                    callResult2.value = Unit.INSTANCE;
                                }
                                callScope2.getCallResult();
                            }
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c10zb.toString());
                                sb.append(',');
                                if (view != null) {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pr.ui.act1.pro82", "com_ss_android_ugc_aweme_profile_ui_action_ProfileMoreMessageAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                };
            case 1997767143:
                if (!viewType.equals("hide_her_post")) {
                    return null;
                }
                return new ProfileMoreNotSeeHimAction(helper);
            default:
                return null;
        }
    }
}
