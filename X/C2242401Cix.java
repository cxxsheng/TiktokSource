package X;

import Y.ACListenerS16S2000000_2;
import Y.AConsumerS135S0100000_48;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.alert.StyleController;
import com.bytedance.dux.dialog.base.AbstractDialog;
import com.bytedance.dux.dialog.base.AbstractDialogBuilder;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.interaction.api.clonex.CloneXVirtualAvatarSettings;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.AdditionalComment;
import com.ss.android.ugc.aweme.socialnotice.bean.AdditionalDigg;
import com.ss.android.ugc.aweme.socialnotice.bean.AdditionalInfo;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.CompatTipStruct;
import com.ss.android.ugc.aweme.socialnotice.bean.ThanksDiggInfo;
import com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams;
import com.ss.android.ugc.aweme.socialnotice.view.diyview.thanks.ThanksDiggAudioView;
import com.ss.android.ugc.aweme.socialnotice.view.diyview.thanks.ThanksDiggDialogHelper;
import com.ss.android.ugc.aweme.socialnotice.view.transmit.general.InteractiveCFDiggTransmit;
import com.ss.android.ugc.aweme.socialnotice.view.transmit.general.InteractiveGeneralAtTransmit;
import com.ss.android.ugc.aweme.socialnotice.view.transmit.general.InteractiveTransmitType;
import com.ss.android.ugc.aweme.socialnotice.view.transmit.general.RouteType;
import com.ss.android.ugc.aweme.story.StoryFeedPageParam;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS70S0210000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Cix, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2242401Cix {
    public static final Map<InteractiveTransmitType, C2242381Civ> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(InteractiveTransmitType.GENERAL, new C2242381Civ()), TuplesKt.to(InteractiveTransmitType.TODAYINTHEPAST, new C2242381Civ() { // from class: X.1Ciy
        public final String LIZJ = "InteractiveTodayGeneralTransmit";

        @Override // X.C2242381Civ
        public final String LJIIIIZZ() {
            return this.LIZJ;
        }

        public static void LJIIL(BaseNotice baseNotice, FragmentActivity fragmentActivity) {
            C2242301Cin c2242301Cin;
            final Aweme aweme;
            AwemeStatus status;
            if (fragmentActivity != null && (c2242301Cin = baseNotice.interactiveGeneralNoticeStruct) != null && (aweme = c2242301Cin.getAweme()) != null) {
                if ((aweme.getStatus() != null && (status = aweme.getStatus()) != null && status.isDelete()) || aweme.isDelete()) {
                    DmtToast.makeNeutralToast(fragmentActivity, R.string.__res_0x7f11b6e3).show();
                    CrashlyticsWrapper.log("GeneralNotificationHolder", "no network 1");
                    return;
                }
                try {
                    Observable.fromCallable(new Callable() { // from class: X.024O
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return DetailFeedManager.LIZLLL(aweme.getAid(), "");
                        }
                    }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS520S0200000_48(baseNotice, fragmentActivity, BuildConfig.VERSION_CODE), 97));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.v.tra18.gen.int125", "enedpag", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.logException(e);
                }
            }
        }

        @Override // X.C2242381Civ
        public final void LJ(BaseNotice notice, Activity activity, INoticeMobParams iNoticeMobParams) {
            Intrinsics.checkNotNullParameter(notice, "notice");
            LJIIL(notice, (FragmentActivity) activity);
        }

        @Override // X.C2242381Civ
        public final void LJI(BaseNotice notice, Activity activity, INoticeMobParams iNoticeMobParams) {
            Intrinsics.checkNotNullParameter(notice, "notice");
            LJIIL(notice, (FragmentActivity) activity);
        }

        @Override // X.C2242381Civ
        public final void LJII(BaseNotice notice, FragmentActivity fragmentActivity, INoticeMobParams iNoticeMobParams) {
            Intrinsics.checkNotNullParameter(notice, "notice");
            LJIIL(notice, fragmentActivity);
        }
    }), TuplesKt.to(InteractiveTransmitType.REWARD, new C2242381Civ() { // from class: X.1Ciu
        @Override // X.C2242381Civ
        public final void LJ(BaseNotice notice, Activity activity, INoticeMobParams iNoticeMobParams) throws JSONException {
            Intrinsics.checkNotNullParameter(notice, "notice");
            LJIIL(notice, (FragmentActivity) activity, RouteType.CELL);
        }

        @Override // X.C2242381Civ
        public final void LJI(BaseNotice notice, Activity activity, INoticeMobParams iNoticeMobParams) throws JSONException {
            Intrinsics.checkNotNullParameter(notice, "notice");
            LJIIL(notice, (FragmentActivity) activity, RouteType.COVER);
        }

        public static void LJIIL(BaseNotice baseNotice, FragmentActivity fragmentActivity, RouteType routeType) throws JSONException {
            Aweme aweme;
            String secUid;
            C14GB c14gbLIZ = C2240821CgP.LIZ(baseNotice);
            if (c14gbLIZ == null || (aweme = c14gbLIZ.getAweme()) == null || fragmentActivity == null) {
                return;
            }
            JSONObject jSONObjectPut = new JSONObject().put("account_type", C2241731Chs.LJ(baseNotice));
            SmartRoute smartRouteLIZJ = C2242381Civ.LIZJ(fragmentActivity, baseNotice, "aweme://aweme/detail/");
            if (smartRouteLIZJ == null) {
                return;
            }
            smartRouteLIZJ.withParam("id", aweme.getAid());
            smartRouteLIZJ.withParam("profile_enterprise_type", aweme.getEnterpriseType());
            smartRouteLIZJ.withParam("refer", "message");
            smartRouteLIZJ.withParam("is_story", aweme.isStory());
            smartRouteLIZJ.withParam("notice_label_tracking", c14gbLIZ.getLabelTracking());
            User user = c14gbLIZ.getUser();
            if (user == null || (secUid = user.getSecUid()) == null) {
                secUid = "";
            }
            smartRouteLIZJ.withParam("ref_id", secUid);
            smartRouteLIZJ.withParam("feed_param_log_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut));
            smartRouteLIZJ.withParam("origin_type_notice", "notice");
            if (routeType != RouteType.COVER || !C967070bAE.LIZ(485)) {
                smartRouteLIZJ.withParam("comment_list_tab", 4);
            }
            if (!AccountProxyService.userService().getCurUser().isCanReward()) {
                DmtToast.makeNeutralToast(fragmentActivity, R.string.__res_0x7f110aee).show();
            } else {
                smartRouteLIZJ.open();
            }
        }

        @Override // X.C2242381Civ
        public final void LJII(BaseNotice notice, FragmentActivity fragmentActivity, INoticeMobParams iNoticeMobParams) {
            String enterFrom;
            String enterMethod;
            String previousPage;
            String uid;
            Intrinsics.checkNotNullParameter(notice, "notice");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String secUid = null;
            if (iNoticeMobParams != null) {
                enterFrom = iNoticeMobParams.getEnterFrom();
            } else {
                enterFrom = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            if (iNoticeMobParams != null) {
                enterMethod = iNoticeMobParams.getEnterMethod();
            } else {
                enterMethod = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
            if (iNoticeMobParams != null) {
                previousPage = iNoticeMobParams.getPreviousPage();
            } else {
                previousPage = null;
            }
            eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
            eventMapBuilderNewBuilder.appendParam("to_user_id", notice.getUserId());
            eventMapBuilderNewBuilder.appendParam("account_type", C2241731Chs.LJ(notice));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.view.transmit.general.InteractiveRewardTransmit", "com.ss.android.ugc.aweme.socialnotice.view.transmit.general.InteractiveRewardTransmit", "clickHead", "(Lcom/ss/android/ugc/aweme/socialnotice/bean/BaseNotice;Landroid/app/Activity;Lcom/ss/android/ugc/aweme/socialnotice/listener/INoticeMobParams;)V", "0");
            C14GB c14gbLIZ = C2240821CgP.LIZ(notice);
            if (c14gbLIZ != null && c14gbLIZ.getAweme() != null && fragmentActivity != null) {
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(fragmentActivity, "aweme://user/profile/");
                User user = c14gbLIZ.getUser();
                if (user != null) {
                    uid = user.getUid();
                } else {
                    uid = null;
                }
                smartRouteBuildRoute.withParam("uid", uid);
                smartRouteBuildRoute.withParam("enter_from", "message");
                User user2 = c14gbLIZ.getUser();
                if (user2 != null) {
                    secUid = user2.getSecUid();
                }
                smartRouteBuildRoute.withParam("sec_user_id", secUid);
                smartRouteBuildRoute.open();
            }
        }
    }), TuplesKt.to(InteractiveTransmitType.CLONEX, new C2242381Civ() { // from class: X.1AVW
        public final User LIZJ = AccountProxyService.userService().getCurUser();

        public final void LJIIL(BaseNotice baseNotice, FragmentActivity fragmentActivity) {
            User user;
            if (fragmentActivity == null) {
                return;
            }
            C1AVY c1avy = C1AVY.b;
            if (c1avy.LIZ() && !c1avy.LJIILJJIL()) {
                C14GB c14gbLIZ = C2240821CgP.LIZ(baseNotice);
                if (c14gbLIZ != null && (user = c14gbLIZ.getUser()) != null) {
                    C1AUM c1aum = C1AUM.LIZIZ;
                    User currentUser = this.LIZJ;
                    Intrinsics.checkNotNullExpressionValue(currentUser, "currentUser");
                    c1aum.LJIIJJI(fragmentActivity, currentUser, user, "message", "notification_notice", null);
                    return;
                }
                return;
            }
            DmtToast.makeNeutralToast(fragmentActivity, CloneXVirtualAvatarSettings.LIZ().getCloneXUnableToast()).show();
        }

        @Override // X.C2242381Civ
        public final void LIZLLL(BaseNotice notice, FragmentActivity fragmentActivity) {
            User user;
            Intrinsics.checkNotNullParameter(notice, "notice");
            if (fragmentActivity == null) {
                return;
            }
            C1AVY c1avy = C1AVY.b;
            if (c1avy.LIZ() && !c1avy.LJIILJJIL()) {
                if (c1avy.LJIIIZ().LJ()) {
                    C14GB c14gbLIZ = C2240821CgP.LIZ(notice);
                    if (c14gbLIZ != null && (user = c14gbLIZ.getUser()) != null) {
                        C1AUM c1aum = C1AUM.LIZIZ;
                        User currentUser = this.LIZJ;
                        Intrinsics.checkNotNullExpressionValue(currentUser, "currentUser");
                        c1aum.LJ(fragmentActivity, "message", "notification_notice", null, currentUser, user, null);
                        return;
                    }
                    return;
                }
                C1AUM c1aum2 = C1AUM.LIZIZ;
                User currentUser2 = this.LIZJ;
                Intrinsics.checkNotNullExpressionValue(currentUser2, "currentUser");
                c1aum2.LIZ(fragmentActivity, "message", "notification_notice", null, currentUser2, false);
                return;
            }
            DmtToast.makeNeutralToast(fragmentActivity, CloneXVirtualAvatarSettings.LIZ().getCloneXUnableToast()).show();
        }

        @Override // X.C2242381Civ
        public final void LJ(BaseNotice notice, Activity activity, INoticeMobParams iNoticeMobParams) {
            Intrinsics.checkNotNullParameter(notice, "notice");
            LJIIL(notice, (FragmentActivity) activity);
        }

        @Override // X.C2242381Civ
        public final void LJII(BaseNotice notice, FragmentActivity fragmentActivity, INoticeMobParams iNoticeMobParams) {
            Intrinsics.checkNotNullParameter(notice, "notice");
            LJIIL(notice, fragmentActivity);
        }
    }), TuplesKt.to(InteractiveTransmitType.POI, new C2242381Civ() { // from class: X.1Cis
        @Override // X.C2242381Civ
        public final void LJIIIZ(SmartRoute route, BaseNotice baseNotice, RouteType routeType) {
            boolean zBooleanValue;
            String str;
            String json;
            Intrinsics.checkNotNullParameter(route, "route");
            Intrinsics.checkNotNullParameter(routeType, "routeType");
            if (routeType == RouteType.COVER || routeType == RouteType.CELL) {
                Boolean bool = (Boolean) C0B0K.a.LIZ("push");
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (zBooleanValue) {
                    str = "click_push";
                } else {
                    str = "click_tab";
                }
                linkedHashMap.put("message_enter_method", str);
                try {
                    json = C09E0.LIZ().toJson(linkedHashMap);
                    Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.v.tra18.gen.int90", "buugmp", "java/lang/Exception", ProfileManager.VERSION);
                    json = "";
                }
                Bundle bundle = new Bundle();
                if (json.length() > 0) {
                    bundle.putString("ugc_mob_params", json);
                    route.withParam(bundle);
                }
            }
        }
    }), TuplesKt.to(InteractiveTransmitType.THANKSDIGG, new C2242381Civ() { // from class: X.1Cir
        public static void LJIIL(BaseNotice baseNotice, final FragmentActivity fragmentActivity) {
            final C2242301Cin c2242301Cin;
            final String uid;
            final String str;
            final StyleController c1797130wl2;
            User user;
            if (baseNotice.getType() != 527 || fragmentActivity == null || (c2242301Cin = baseNotice.interactiveGeneralNoticeStruct) == null) {
                return;
            }
            List<User> listLJJIJL = c2242301Cin.LJJIJL();
            String thanksDiggContent = null;
            if (listLJJIJL != null && (user = listLJJIJL.get(0)) != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            ThanksDiggInfo thanksDiggInfoLJJIJ = c2242301Cin.LJJIJ();
            if (thanksDiggInfoLJJIJ != null) {
                final int thanksDiggType = thanksDiggInfoLJJIJ.getThanksDiggType();
                if (thanksDiggType != 1) {
                    if (thanksDiggType != 2) {
                        return;
                    } else {
                        str = "voice";
                    }
                } else {
                    str = "text";
                }
                ThanksDiggDialogHelper.LIZ.getClass();
                if (thanksDiggType != 1) {
                    if (thanksDiggType == 2) {
                        UrlModel urlModelLJI = c2242301Cin.LJI();
                        ThanksDiggInfo thanksDiggInfoLJJIJ2 = c2242301Cin.LJJIJ();
                        if (thanksDiggInfoLJJIJ2 != null) {
                            thanksDiggContent = thanksDiggInfoLJJIJ2.getThanksDiggContent();
                        }
                        c1797130wl2 = new C1797130wl2(urlModelLJI, thanksDiggContent, fragmentActivity, uid);
                    } else {
                        return;
                    }
                } else {
                    String strLIZLLL = c2242301Cin.LIZLLL();
                    UrlModel urlModelLJI2 = c2242301Cin.LJI();
                    ThanksDiggInfo thanksDiggInfoLJJIJ3 = c2242301Cin.LJJIJ();
                    if (thanksDiggInfoLJJIJ3 != null) {
                        thanksDiggContent = thanksDiggInfoLJJIJ3.getThanksDiggContent();
                    }
                    c1797130wl2 = new StyleController(strLIZLLL, urlModelLJI2, thanksDiggContent) { // from class: X.0LiR
                        public final String LIZ;
                        public final UrlModel LIZIZ;
                        public final String LIZJ;

                        @Override // com.bytedance.dux.dialog.alert.StyleController
                        public final void attachToDialog(DuxAlertDialog dialog) {
                            Intrinsics.checkNotNullParameter(dialog, "dialog");
                        }

                        @Override // com.bytedance.dux.dialog.alert.StyleController
                        public final void attachToParent(Context context, FrameLayout parent) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d054c, (ViewGroup) null);
                            SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.npi);
                            ThanksDiggDialogHelper.LIZ.getClass();
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((String) ThanksDiggDialogHelper.LIZIZ.getValue());
                            lightenImageRequestBuilderLoad.callerId("thanks digg icon");
                            lightenImageRequestBuilderLoad.into(smartImageView);
                            lightenImageRequestBuilderLoad.display();
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(this.LIZIZ));
                            lightenImageRequestBuilderLoad2.callerId("thanks digg avatar");
                            lightenImageRequestBuilderLoad2.into((ISmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.mt4));
                            lightenImageRequestBuilderLoad2.display();
                            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.gla)).setText(this.LIZ);
                            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.gk__res_0x7f0a2ec5)).setText(this.LIZJ);
                            parent.addView(viewInflate);
                        }

                        {
                            this.LIZ = "";
                            this.LIZJ = "";
                            this.LIZ = strLIZLLL;
                            this.LIZIZ = urlModelLJI2;
                            this.LIZJ = thanksDiggContent;
                        }
                    };
                }
                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(fragmentActivity);
                duxAlertDialogBuilder.verticalButton();
                String string = fragmentActivity.getString(R.string.__res_0x7f110b22);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, string, new DialogInterface.OnClickListener() { // from class: X.1CgE
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        String uid2;
                        String str2 = uid;
                        if (str2 != null) {
                            C942740aWz.LIZ(str2, str, "personal_detail");
                        }
                        ThanksDiggDialogHelper thanksDiggDialogHelper = ThanksDiggDialogHelper.LIZ;
                        C2242301Cin c2242301Cin2 = c2242301Cin;
                        Activity activity = fragmentActivity;
                        thanksDiggDialogHelper.getClass();
                        if (activity != null) {
                            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "aweme://user/profile/");
                            User user2 = c2242301Cin2.getUser();
                            String secUid = null;
                            if (user2 != null) {
                                uid2 = user2.getUid();
                            } else {
                                uid2 = null;
                            }
                            smartRouteBuildRoute.withParam("uid", uid2);
                            smartRouteBuildRoute.withParam("enter_from", "message");
                            User user3 = c2242301Cin2.getUser();
                            if (user3 != null) {
                                secUid = user3.getSecUid();
                            }
                            smartRouteBuildRoute.withParam("sec_user_id", secUid);
                            smartRouteBuildRoute.open();
                        }
                        dialogInterface.dismiss();
                    }
                }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
                duxAlertDialogBuilder.body(c1797130wl2);
                duxAlertDialogBuilder.onDismiss(new DialogInterface.OnDismissListener() { // from class: X.0wl3
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        ThanksDiggAudioView thanksDiggAudioView;
                        if (thanksDiggType == 2) {
                            StyleController styleController = c1797130wl2;
                            if ((styleController instanceof C1797130wl2) && (thanksDiggAudioView = ((C1797130wl2) styleController).LIZ) != null) {
                                thanksDiggAudioView.getPlayer().release();
                            }
                        }
                    }
                });
                ACListenerS16S2000000_2 aCListenerS16S2000000_2 = new ACListenerS16S2000000_2(uid, str, 1);
                duxAlertDialogBuilder.LJI = true;
                duxAlertDialogBuilder.LIZJ = aCListenerS16S2000000_2;
                AbstractDialogBuilder.LIZIZ(duxAlertDialogBuilder, AbstractDialog.CloseIconStyle.DARK);
                duxAlertDialogBuilder.show();
                if (uid != null) {
                    C942740aWz.LIZ(uid, str, "show");
                }
            }
        }

        @Override // X.C2242381Civ
        public final void LJ(BaseNotice notice, Activity activity, INoticeMobParams iNoticeMobParams) {
            Intrinsics.checkNotNullParameter(notice, "notice");
            LJIIL(notice, (FragmentActivity) activity);
        }

        @Override // X.C2242381Civ
        public final void LJI(BaseNotice notice, Activity activity, INoticeMobParams iNoticeMobParams) {
            Intrinsics.checkNotNullParameter(notice, "notice");
            LJIIL(notice, (FragmentActivity) activity);
        }

        @Override // X.C2242381Civ
        public final void LJII(BaseNotice notice, FragmentActivity fragmentActivity, INoticeMobParams iNoticeMobParams) {
            String uid;
            Intrinsics.checkNotNullParameter(notice, "notice");
            C14GB c14gbLIZ = C2240821CgP.LIZ(notice);
            if (c14gbLIZ != null && fragmentActivity != null) {
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(fragmentActivity, "aweme://user/profile/");
                User user = c14gbLIZ.getUser();
                String secUid = null;
                if (user != null) {
                    uid = user.getUid();
                } else {
                    uid = null;
                }
                smartRouteBuildRoute.withParam("uid", uid);
                smartRouteBuildRoute.withParam("enter_from", "message");
                User user2 = c14gbLIZ.getUser();
                if (user2 != null) {
                    secUid = user2.getSecUid();
                }
                smartRouteBuildRoute.withParam("sec_user_id", secUid);
                smartRouteBuildRoute.open();
            }
        }
    }), TuplesKt.to(InteractiveTransmitType.COMMON_FRIENDS_DIGG, new InteractiveCFDiggTransmit()), TuplesKt.to(InteractiveTransmitType.LIKE, new C2242381Civ() { // from class: X.1Cj1
        @Override // X.C2242381Civ
        public final void LIZ(BaseNotice baseNotice, RouteType routeType) {
            C2242301Cin c2242301Cin;
            AdditionalInfo additionalInfoLIZJ;
            AdditionalDigg additionalDigg;
            String cid;
            C2242301Cin c2242301Cin2;
            Aweme aweme;
            Intrinsics.checkNotNullParameter(routeType, "routeType");
            if ((routeType == RouteType.CELL || routeType == RouteType.COVER) && baseNotice != null && (c2242301Cin = baseNotice.interactiveGeneralNoticeStruct) != null && (additionalInfoLIZJ = c2242301Cin.LIZJ()) != null && (additionalDigg = additionalInfoLIZJ.getAdditionalDigg()) != null && (cid = additionalDigg.getCid()) != null && (c2242301Cin2 = baseNotice.interactiveGeneralNoticeStruct) != null && (aweme = c2242301Cin2.getAweme()) != null && !C1044620dBJ.LJJIIZ(aweme)) {
                CommentService.LIZ.getClass();
                CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(aweme.getAid(), "message", 0, CommentListScene.DETAIL_PAGE);
                videoCommentPageParam.setInsertCids(cid, false, false);
                commentServiceLLLL.LLIILZL(null, aweme, videoCommentPageParam);
            }
        }

        @Override // X.C2242381Civ
        public final void LJ(BaseNotice notice, Activity activity, INoticeMobParams iNoticeMobParams) {
            Intrinsics.checkNotNullParameter(notice, "notice");
            LJIIL((FragmentActivity) activity, notice, iNoticeMobParams, RouteType.CELL);
        }

        @Override // X.C2242381Civ
        public final void LJI(BaseNotice notice, Activity activity, INoticeMobParams iNoticeMobParams) {
            Intrinsics.checkNotNullParameter(notice, "notice");
            LJIIL((FragmentActivity) activity, notice, iNoticeMobParams, RouteType.COVER);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r15v2, types: [android.content.Context] */
        /* JADX WARN: Type inference failed for: r15v4, types: [android.content.Context] */
        public final void LJIIL(FragmentActivity fragmentActivity, BaseNotice baseNotice, INoticeMobParams iNoticeMobParams, RouteType routeType) {
            boolean z;
            Bundle bundle;
            String enterFrom;
            boolean z2;
            boolean z3;
            boolean z4;
            String str;
            User user;
            String str2;
            String enterFrom2;
            String str3;
            boolean z5;
            String aid;
            String uid;
            boolean z6;
            boolean z7;
            boolean z8;
            String toastText;
            FragmentActivity fragmentActivity2 = fragmentActivity;
            C2242301Cin c2242301Cin = baseNotice.interactiveGeneralNoticeStruct;
            if (c2242301Cin == null) {
                return;
            }
            int iLJJIIZ = c2242301Cin.LJJIIZ();
            Aweme aweme = c2242301Cin.getAweme();
            CompatTipStruct compatTipStruct = baseNotice.compatTipStruct;
            if (compatTipStruct != null && compatTipStruct.getShowCompatTip() && fragmentActivity2 != null) {
                CompatTipStruct compatTipStruct2 = baseNotice.compatTipStruct;
                if (compatTipStruct2 != null) {
                    toastText = compatTipStruct2.getToastText();
                } else {
                    toastText = null;
                }
                DuxToast.showText(fragmentActivity2, toastText);
                return;
            }
            String str4 = null;
            if (aweme != null && aweme.getAwemeType() == 122) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (c2242301Cin.LJJIIZ() == 12) {
                    str3 = "notice_digg";
                } else {
                    Aweme aweme2 = c2242301Cin.getAweme();
                    if (aweme2 != null && aweme2.getAwemeType() == 122) {
                        str3 = "notice_digg_comment";
                    } else {
                        str3 = null;
                    }
                }
                if (C967070bAE.LIZ(41) && routeType == RouteType.COVER) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL()) {
                    StoryFeedPageParam storyFeedPageParamLIZ = C1149180ftx.LIZ(new ALambdaS932S0100000_48(c2242301Cin, 449));
                    if (c2242301Cin.LJJIJL() != null && (!r0.isEmpty())) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (c2242301Cin.LJJIIZ() != 3 && c2242301Cin.LJJIIZ() != 15 && c2242301Cin.LJJIIZ() != 10) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (C967070bAE.LIZ(41) && routeType == RouteType.COVER) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    MomentService momentService = MomentService.INSTANCE;
                    boolean zLJIJJLI = momentService.LJIJJLI();
                    boolean zLJJIJ = momentService.LJJIJ(c2242301Cin.getAweme());
                    if (c2242301Cin.LJJIJL() != null && z6 && z7 && !z8 && !zLJIJJLI && !zLJJIJ) {
                        storyFeedPageParamLIZ.LJIIZILJ = 2;
                        List<User> listLJJIJL = c2242301Cin.LJJIJL();
                        if (listLJJIJL != null) {
                            Iterator it = listLJJIJL.iterator();
                            while (it.hasNext()) {
                                it.next();
                                storyFeedPageParamLIZ.LJIJ = c2242301Cin.LJJIJL();
                            }
                        }
                    }
                    C1406180maT c1406180maT = C1406180maT.LIZIZ;
                    FragmentActivity applicationContext = fragmentActivity2;
                    if (fragmentActivity2 == null) {
                        applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    }
                    c1406180maT.LJFF(applicationContext, storyFeedPageParamLIZ);
                    return;
                }
                C194921117s c194921117s = C194921117s.LIZIZ;
                FragmentActivity applicationContext2 = fragmentActivity2;
                if (fragmentActivity2 == null) {
                    applicationContext2 = AppContextManager.INSTANCE.getApplicationContext();
                }
                Aweme aweme3 = c2242301Cin.getAweme();
                if (aweme3 != null) {
                    aid = aweme3.getAid();
                } else {
                    aid = null;
                }
                String strLIZJ = c194921117s.LIZJ();
                User user2 = c2242301Cin.getUser();
                if (user2 != null) {
                    uid = user2.getUid();
                } else {
                    uid = null;
                }
                c194921117s.LJIILL(applicationContext2, aid, str3, strLIZJ, uid, z5);
                return;
            }
            if (iLJJIIZ == 11) {
                Bundle bundle2 = new Bundle();
                User userLIZJ = C10W6.LIZJ();
                if (userLIZJ != null) {
                    bundle2.putSerializable("share_info", userLIZJ);
                }
                LJIILIIL(baseNotice, fragmentActivity2, iNoticeMobParams, bundle2, routeType);
                return;
            }
            if (iLJJIIZ != 13 && iLJJIIZ != 14) {
                if (iLJJIIZ == 16) {
                    if (aweme != null && aweme.isCopyRightLongVideo()) {
                        LJIILIIL(baseNotice, fragmentActivity2, iNoticeMobParams, null, routeType);
                        return;
                    }
                    Bundle bundle3 = new Bundle();
                    if (iNoticeMobParams != null) {
                        str2 = iNoticeMobParams.get("feed_param_log_extra");
                    } else {
                        str2 = null;
                    }
                    FragmentBundleDataDelegateKt.put(bundle3, "feed_param_log_extra", str2);
                    if (iNoticeMobParams != null) {
                        enterFrom2 = iNoticeMobParams.getEnterFrom();
                    } else {
                        enterFrom2 = null;
                    }
                    FragmentBundleDataDelegateKt.put(bundle3, "previous_page", enterFrom2);
                    LJIILIIL(baseNotice, fragmentActivity2, iNoticeMobParams, bundle3, routeType);
                    return;
                }
                if (iLJJIIZ == 18) {
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(fragmentActivity2, "//notification_digg_aggr");
                    if (iNoticeMobParams != null) {
                        str = iNoticeMobParams.get("digg_label");
                    } else {
                        str = null;
                    }
                    smartRouteBuildRoute.withParam("digg_label", str);
                    C2242301Cin c2242301Cin2 = baseNotice.interactiveGeneralNoticeStruct;
                    if (c2242301Cin2 != null) {
                        user = c2242301Cin2.getUser();
                    } else {
                        user = null;
                    }
                    smartRouteBuildRoute.withParam("digg_user", (Serializable) user);
                    smartRouteBuildRoute.withParam("notice_id", baseNotice.getNid());
                    smartRouteBuildRoute.withParam("interactive_biz_id", baseNotice.interactiveBizId);
                    smartRouteBuildRoute.open();
                    return;
                }
                if (aweme != null && aweme.isCopyRightLongVideo()) {
                    LJIILIIL(baseNotice, fragmentActivity2, iNoticeMobParams, null, routeType);
                    return;
                }
                String strLJIILJJIL = c2242301Cin.LJIILJJIL();
                if (strLJIILJJIL != null && StringsKt__StringsKt.contains$default((CharSequence) strLJIILJJIL, (CharSequence) "need_extra_client_params", false, 2, (Object) null)) {
                    bundle = new Bundle();
                    if (iNoticeMobParams != null) {
                        enterFrom = iNoticeMobParams.getEnterFrom();
                    } else {
                        enterFrom = null;
                    }
                    FragmentBundleDataDelegateKt.put(bundle, "previous_page", enterFrom);
                    if (iNoticeMobParams != null) {
                        str4 = iNoticeMobParams.get("feed_param_log_extra");
                    }
                    FragmentBundleDataDelegateKt.put(bundle, "feed_param_log_extra", str4);
                    if (c2242301Cin.LJJIJL() != null && (!r0.isEmpty())) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (c2242301Cin.LJJIIZ() != 3 && c2242301Cin.LJJIIZ() != 15 && c2242301Cin.LJJIIZ() != 10) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (C967070bAE.LIZ(41) && routeType == RouteType.COVER) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (c2242301Cin.LJJIJL() != null && z2 && z3 && !z4) {
                        FragmentBundleDataDelegateKt.put(bundle, "comment_list_tab", 2);
                        ArrayList<String> arrayList = new ArrayList<>();
                        List<User> listLJJIJL2 = c2242301Cin.LJJIJL();
                        if (listLJJIJL2 != null) {
                            Iterator it2 = listLJJIJL2.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(((User) it2.next()).getUid());
                            }
                        }
                        bundle.putStringArrayList("user_id_list", arrayList);
                    }
                } else {
                    bundle = null;
                }
                LJIILIIL(baseNotice, fragmentActivity2, iNoticeMobParams, bundle, routeType);
                return;
            }
            Bundle bundle4 = new Bundle();
            FragmentBundleDataDelegateKt.put(bundle4, "sec_user_id", C10W6.LIZJ().getSecUid());
            LJIILIIL(baseNotice, fragmentActivity2, iNoticeMobParams, bundle4, routeType);
        }

        public final void LJIILIIL(BaseNotice baseNotice, FragmentActivity fragmentActivity, INoticeMobParams iNoticeMobParams, Bundle bundle, RouteType routeType) {
            String strLJIIIIZZ;
            int i = C2242461Cj3.LIZ[routeType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    C2242301Cin c2242301Cin = baseNotice.interactiveGeneralNoticeStruct;
                    if (c2242301Cin != null) {
                        strLJIIIIZZ = c2242301Cin.LJIIIIZZ();
                    } else {
                        return;
                    }
                } else {
                    C2242301Cin c2242301Cin2 = baseNotice.interactiveGeneralNoticeStruct;
                    if (c2242301Cin2 == null) {
                        return;
                    } else {
                        strLJIIIIZZ = c2242301Cin2.LJIILJJIL();
                    }
                }
            } else {
                C2242301Cin c2242301Cin3 = baseNotice.interactiveGeneralNoticeStruct;
                if (c2242301Cin3 == null) {
                    return;
                } else {
                    strLJIIIIZZ = c2242301Cin3.LJIIIIZZ();
                }
            }
            if (strLJIIIIZZ != null && strLJIIIIZZ.length() != 0) {
                SmartRoute smartRouteLIZJ = C2242381Civ.LIZJ(fragmentActivity, baseNotice, strLJIIIIZZ);
                if (bundle != null && smartRouteLIZJ != null) {
                    smartRouteLIZJ.withParam(bundle);
                }
                LJIIJ(fragmentActivity, smartRouteLIZJ, baseNotice, iNoticeMobParams, RouteType.CELL);
            }
        }
    }), TuplesKt.to(InteractiveTransmitType.COMMENT, new C2242381Civ() { // from class: X.1Cj0
        @Override // X.C2242381Civ
        public final void LIZIZ(EventMapBuilder builder, BaseNotice notice) {
            Comment comment;
            String cid;
            Intrinsics.checkNotNullParameter(builder, "builder");
            Intrinsics.checkNotNullParameter(notice, "notice");
            if (!C2242311Cio.LJIIIZ(notice)) {
                builder.appendParam("fans_num_5000", C2241851Ci4.LIZ());
                builder.appendStagingFlag();
                C21633819en.LIZ(builder, AppMonitor.INSTANCE.getCurrentActivity());
                AdditionalComment additionalCommentLIZ = C2242311Cio.LIZ(notice);
                if (additionalCommentLIZ != null && (comment = additionalCommentLIZ.getComment()) != null && (cid = comment.getCid()) != null) {
                    builder.appendParam("comment_id", cid);
                }
            }
        }

        @Override // X.C2242381Civ
        public final void LIZ(BaseNotice baseNotice, RouteType routeType) {
            Comment comment;
            String cid;
            String aid;
            int commentUnvisible;
            Aweme aweme;
            C2242301Cin c2242301Cin;
            C2242301Cin c2242301Cin2;
            Aweme aweme2;
            Intrinsics.checkNotNullParameter(routeType, "routeType");
            if (!C2242311Cio.LJIIIZ(baseNotice)) {
                if (routeType == RouteType.CELL || routeType == RouteType.COVER) {
                    AdditionalComment additionalCommentLIZ = C2242311Cio.LIZ(baseNotice);
                    if (additionalCommentLIZ != null) {
                        comment = additionalCommentLIZ.getComment();
                    } else {
                        comment = null;
                    }
                    if (comment != null) {
                        if (comment.getStatus() == 0) {
                            cid = "";
                        } else {
                            cid = comment.getCid();
                        }
                    } else {
                        cid = null;
                    }
                    if (baseNotice != null && (c2242301Cin2 = baseNotice.interactiveGeneralNoticeStruct) != null && (aweme2 = c2242301Cin2.getAweme()) != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    if (additionalCommentLIZ != null) {
                        commentUnvisible = additionalCommentLIZ.getCommentUnvisible();
                    } else {
                        commentUnvisible = 0;
                    }
                    C1066020djp.LIZ(commentUnvisible, cid, aid);
                    if (baseNotice != null && (c2242301Cin = baseNotice.interactiveGeneralNoticeStruct) != null) {
                        aweme = c2242301Cin.getAweme();
                    } else {
                        aweme = null;
                    }
                    if (IMExtensionsKt.isNonNullOrEmpty(cid) && aweme != null && !C1044620dBJ.LJJIIZ(aweme)) {
                        CommentService.LIZ.getClass();
                        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                        VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(aweme.getAid(), "message", 0, CommentListScene.DETAIL_PAGE);
                        videoCommentPageParam.setInsertCids(cid, false, false);
                        commentServiceLLLL.LLIILZL(null, aweme, videoCommentPageParam);
                    }
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v2, types: [android.content.Context] */
        /* JADX WARN: Type inference failed for: r6v4, types: [android.content.Context] */
        @Override // X.C2242381Civ
        public final void LJ(BaseNotice notice, Activity activity, INoticeMobParams iNoticeMobParams) {
            Aweme aweme;
            String aid;
            Activity activity2 = activity;
            Intrinsics.checkNotNullParameter(notice, "notice");
            C2242301Cin c2242301Cin = notice.interactiveGeneralNoticeStruct;
            String uid = null;
            if (c2242301Cin != null && (aweme = c2242301Cin.getAweme()) != null && aweme.getAwemeType() == 122) {
                if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL()) {
                    boolean zLJIJJLI = MomentService.INSTANCE.LJIJJLI();
                    C1406180maT c1406180maT = C1406180maT.LIZIZ;
                    Activity applicationContext = activity2;
                    if (activity2 == null) {
                        applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    }
                    c1406180maT.LJFF(applicationContext, C1149180ftx.LIZ(new ALambdaS70S0210000_48(aweme, notice, zLJIJJLI, 4)));
                    return;
                }
                User user = c2242301Cin.getUser();
                C194921117s c194921117s = C194921117s.LIZIZ;
                Activity applicationContext2 = activity2;
                if (activity2 == null) {
                    applicationContext2 = AppContextManager.INSTANCE.getApplicationContext();
                }
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                String strLIZJ = c194921117s.LIZJ();
                if (user != null) {
                    uid = user.getUid();
                }
                c194921117s.LJIILL(applicationContext2, aid, "notice_comment", strLIZJ, uid, false);
                return;
            }
            super.LJ(notice, activity2, iNoticeMobParams);
        }

        @Override // X.C2242381Civ
        public final void LJIIIZ(SmartRoute route, BaseNotice baseNotice, RouteType routeType) {
            C2242301Cin c2242301Cin;
            String strLJIIIIZZ;
            Intrinsics.checkNotNullParameter(route, "route");
            Intrinsics.checkNotNullParameter(routeType, "routeType");
            if (baseNotice != null && (c2242301Cin = baseNotice.interactiveGeneralNoticeStruct) != null) {
                Aweme aweme = c2242301Cin.getAweme();
                if (C2242311Cio.LJIIIZ(baseNotice)) {
                    int i = C2242471Cj4.LIZ[routeType.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i == 5) {
                                        strLJIIIIZZ = c2242301Cin.LJJIIJZLJL();
                                    } else {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                } else {
                                    strLJIIIIZZ = c2242301Cin.LJ();
                                }
                            } else {
                                C784430Uj8 c784430Uj8LJII = c2242301Cin.LJII();
                                if (c784430Uj8LJII == null) {
                                    return;
                                } else {
                                    strLJIIIIZZ = c784430Uj8LJII.LIZIZ();
                                }
                            }
                        } else {
                            strLJIIIIZZ = c2242301Cin.LJIILJJIL();
                        }
                    } else {
                        strLJIIIIZZ = c2242301Cin.LJIIIIZZ();
                    }
                    if (strLJIIIIZZ != null && StringsKt__StringsJVMKt.startsWith$default(strLJIIIIZZ, "aweme://comment/merge/detail", false, 2, null)) {
                        CommentService.LIZ.getClass();
                        CommentServiceImpl.LLLL().LJJJIL(aweme);
                        return;
                    }
                    return;
                }
                int i2 = C2242451Cj2.LIZ[routeType.ordinal()];
                if (i2 != 1 && i2 != 2) {
                    return;
                }
                route.withParam("fans_num_5000", C205160159n.LIZJ());
            }
        }
    }), TuplesKt.to(InteractiveTransmitType.AT, new InteractiveGeneralAtTransmit()));

    public static C2242381Civ LIZ(InteractiveTransmitType interactiveTransmitType) {
        C2242381Civ c2242381Civ = LIZ.get(interactiveTransmitType);
        if (c2242381Civ == null) {
            return new C2242381Civ();
        }
        return c2242381Civ;
    }
}
