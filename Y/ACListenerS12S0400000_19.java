package Y;

import X.C0W40;
import X.C0W5K;
import X.C0W64;
import X.C0W6I;
import X.C0XNL;
import X.C1027220cjF;
import X.C1322220kP3;
import X.C19270310Kk;
import X.C795810V3o;
import X.C796200V5b;
import X.C796440V5z;
import X.C856560XcB;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.selection.DuxSingleSelectionPanelView;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.modifymobile.BaseModifyMobileFragment;
import com.ss.android.ugc.aweme.account.ui.dialog.NonMainlandDialog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.dialog.DayTimeManagerDialogFragment;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.fasttimemanager.view.TimeManagerSlider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.popview.pizza.PopViewClickType;
import com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.serverpush.subpage.PushSettingHelper;
import com.ss.android.ugc.aweme.setting.ui.SettingsSearchMiddlePageActivity;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.CommerceLabelStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class ACListenerS12S0400000_19 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS12S0400000_19 aCListenerS12S0400000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS12S0400000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS12S0400000_19.class.getName());
            LIZ$0(aCListenerS12S0400000_19, view);
        }
    }

    public static final void onClick$1(ACListenerS12S0400000_19 aCListenerS12S0400000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS12S0400000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS12S0400000_19.class.getName());
            LIZ$1(aCListenerS12S0400000_19, view);
        }
    }

    public static final void onClick$2(ACListenerS12S0400000_19 aCListenerS12S0400000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS12S0400000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS12S0400000_19.class.getName());
            LIZ$2(aCListenerS12S0400000_19, view);
        }
    }

    public static final void onClick$3(ACListenerS12S0400000_19 aCListenerS12S0400000_19, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS12S0400000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS12S0400000_19.class.getName());
            LIZ$3(aCListenerS12S0400000_19, view);
        }
    }

    public static final void onClick$4(ACListenerS12S0400000_19 aCListenerS12S0400000_19, View view) throws Throwable {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS12S0400000_19, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS12S0400000_19.class.getName());
            LIZ$4(aCListenerS12S0400000_19, view);
        }
    }

    public static void LIZ$0(ACListenerS12S0400000_19 aCListenerS12S0400000_19, View view) {
        String simpleName;
        ((NonMainlandDialog) aCListenerS12S0400000_19.l0).dismiss();
        Function0 function0 = (Function0) aCListenerS12S0400000_19.l1;
        if (function0 != null) {
            function0.invoke();
        }
        Integer numCW = ((BaseModifyMobileFragment) aCListenerS12S0400000_19.l2).cW();
        if (numCW != null && numCW.intValue() == 4) {
            ((FragmentActivity) aCListenerS12S0400000_19.l3).getSupportFragmentManager().popBackStack(String.valueOf(Step.MODIFY_MOBILE_INPUT_NUMBER.getValue()), 1);
            C795810V3o.LIZ((FragmentActivity) aCListenerS12S0400000_19.l3).setValue(C796440V5z.LJIILJJIL);
        } else {
            ((FragmentActivity) aCListenerS12S0400000_19.l3).finish();
        }
        C796200V5b.LIZ().LIZIZ(0);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS12S0400000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.mod18.BaseModifyMobileFragment$showNonMainlandKeepDialog$1$onSkipListener$1", "com_ss_android_ugc_aweme_account_business_modifymobile_BaseModifyMobileFragment$showNonMainlandKeepDialog$1$onSkipListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS12S0400000_19 aCListenerS12S0400000_19, View view) {
        String simpleName;
        TimeManagerSlider timeManagerSlider = (TimeManagerSlider) aCListenerS12S0400000_19.l0;
        if (timeManagerSlider != null) {
            ((DayTimeManagerDialogFragment) aCListenerS12S0400000_19.l1).setRemindConfig(timeManagerSlider.getCurrentScale(), ((C1322220kP3) aCListenerS12S0400000_19.l2).LIZLLL, ((DuxButton) aCListenerS12S0400000_19.l3).getContext());
        }
        C856560XcB c856560XcB = C856560XcB.LIZIZ;
        c856560XcB.LIZIZ(((DayTimeManagerDialogFragment) aCListenerS12S0400000_19.l1).getRegistryId(), PopViewClickType.ACCEPT);
        c856560XcB.LIZ(((DayTimeManagerDialogFragment) aCListenerS12S0400000_19.l1).getRegistryId(), PopViewCloseType.CLOSE_AFTER_CLICK_BTN);
        c856560XcB.LIZJ(((DayTimeManagerDialogFragment) aCListenerS12S0400000_19.l1).getRegistryId());
        ((DayTimeManagerDialogFragment) aCListenerS12S0400000_19.l1).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS12S0400000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.ui.fas4.di.DayTimeManagerDialogFragment$initView$3$1", "com_ss_android_ugc_aweme_compliance_protection_antiaddiction_ui_fasttimemanager_dialog_DayTimeManagerDialogFragment$initView$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS12S0400000_19 aCListenerS12S0400000_19, View view) {
        String simpleName;
        ((CommonItemView) aCListenerS12S0400000_19.l0).setChecked(!r1.LJIIIZ());
        PushSettingHelper.LJII((List) aCListenerS12S0400000_19.l1);
        if (((CommonItemView) aCListenerS12S0400000_19.l0).LJIIIZ()) {
            PushSettingHelper pushSettingHelper = PushSettingHelper.LIZ;
            LinearLayout linearLayout = (LinearLayout) CollectionsKt___CollectionsKt.firstOrNull((List) aCListenerS12S0400000_19.l1);
            pushSettingHelper.getClass();
            PushSettingHelper.LJIIJ(linearLayout, 1);
            C0W6I c0w6i = (C0W6I) aCListenerS12S0400000_19.l2;
            if (c0w6i != null) {
                c0w6i.sendRequest("when_to_push", 0);
            }
        } else {
            C0W6I c0w6i2 = (C0W6I) aCListenerS12S0400000_19.l2;
            if (c0w6i2 != null) {
                c0w6i2.sendRequest("when_to_push", 2);
            }
        }
        C0W5K c0w5k = (C0W5K) aCListenerS12S0400000_19.l3;
        if (c0w5k != null) {
            c0w5k.sendRequest(new Object[0]);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS12S0400000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ser6.sub1.PushSettingHelper$processItemForInnerSwitch$1", "com_ss_android_ugc_aweme_setting_serverpush_subpage_PushSettingHelper$processItemForInnerSwitch$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$4(ACListenerS12S0400000_19 aCListenerS12S0400000_19, View view) throws Throwable {
        String simpleName;
        ((Ref.BooleanRef) aCListenerS12S0400000_19.l0).element = true;
        SettingsSearchMiddlePageActivity settingsSearchMiddlePageActivity = (SettingsSearchMiddlePageActivity) aCListenerS12S0400000_19.l1;
        settingsSearchMiddlePageActivity.Z3(settingsSearchMiddlePageActivity.d);
        if (((DuxSingleSelectionPanelView) aCListenerS12S0400000_19.l2).getSelectedItem() != -1) {
            Single singleObserveOn = C19270310Kk.LIZIZ.LIZJ().LIZIZ(((SettingsSearchMiddlePageActivity) aCListenerS12S0400000_19.l1).X3(), "show_search_feed").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            final SettingsSearchMiddlePageActivity settingsSearchMiddlePageActivity2 = (SettingsSearchMiddlePageActivity) aCListenerS12S0400000_19.l1;
            singleObserveOn.subscribe(new SingleObserver<BaseResponse>() { // from class: X.0W6W
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    DuxToastV2.INSTANCE.LJFF(settingsSearchMiddlePageActivity2, new DuxToastContent.DuxToastTextContent("网络不可用"), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(BaseResponse t2) {
                    int i;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    SettingsSearchMiddlePageActivity settingsSearchMiddlePageActivity3 = settingsSearchMiddlePageActivity2;
                    settingsSearchMiddlePageActivity3.c4(settingsSearchMiddlePageActivity3.i);
                    SettingsSearchMiddlePageActivity settingsSearchMiddlePageActivity4 = settingsSearchMiddlePageActivity2;
                    if (Intrinsics.areEqual(settingsSearchMiddlePageActivity4.i, settingsSearchMiddlePageActivity4.e)) {
                        i = settingsSearchMiddlePageActivity2.a;
                    } else {
                        i = settingsSearchMiddlePageActivity2.b;
                    }
                    C855730Xaq.LIZJ.LIZLLL(i, "show_search_feed");
                    SettingsSearchMiddlePageActivity settingsSearchMiddlePageActivity5 = settingsSearchMiddlePageActivity2;
                    settingsSearchMiddlePageActivity5.r = i;
                    settingsSearchMiddlePageActivity5.a4();
                }
            });
            DialogFragment dialogFragment = (DialogFragment) ((Ref.ObjectRef) aCListenerS12S0400000_19.l3).element;
            if (dialogFragment != null) {
                dialogFragment.dismiss();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS12S0400000_19.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.SettingsSearchMiddlePageActivity$clickLandingTabSettingArea$1$1$1", "com_ss_android_ugc_aweme_setting_ui_SettingsSearchMiddlePageActivity$clickLandingTabSettingArea$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS12S0400000_19 aCListenerS12S0400000_19, View view) {
        String uid;
        String aid;
        String str;
        String strOptString;
        String strOptString2;
        String strOptString3;
        Aweme aweme;
        Aweme aweme2;
        VideoItemParams videoItemParams;
        VideoItemParams videoItemParams2;
        VideoItemParams videoItemParams3;
        Aweme aweme3;
        VideoItemParams videoItemParams4;
        Aweme aweme4;
        User author;
        aCListenerS12S0400000_19.getClass();
        String simpleName = null;
        try {
            ((C0W40) aCListenerS12S0400000_19.l0).LJJJJLL((QModel) aCListenerS12S0400000_19.l1, (CommerceLabelStruct) aCListenerS12S0400000_19.l2);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("content_type", UGCMonitor.TYPE_VIDEO);
            QModel qModel = (QModel) aCListenerS12S0400000_19.l1;
            if ((qModel instanceof VideoItemParams) && (videoItemParams4 = (VideoItemParams) qModel) != null && (aweme4 = videoItemParams4.getAweme()) != null && (author = aweme4.getAuthor()) != null) {
                uid = author.getUid();
            } else {
                uid = null;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", uid);
            QModel qModel2 = (QModel) aCListenerS12S0400000_19.l1;
            if ((qModel2 instanceof VideoItemParams) && (videoItemParams3 = (VideoItemParams) qModel2) != null && (aweme3 = videoItemParams3.getAweme()) != null) {
                aid = aweme3.getAid();
            } else {
                aid = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            CommerceLabelStruct commerceLabelStruct = (CommerceLabelStruct) aCListenerS12S0400000_19.l2;
            if (commerceLabelStruct != null) {
                str = commerceLabelStruct.labelText;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("tag_name", str);
            JSONObject jSONObject = (JSONObject) aCListenerS12S0400000_19.l3;
            if (jSONObject == null) {
                strOptString = null;
            } else {
                strOptString = jSONObject.optString("product_id");
            }
            eventMapBuilderNewBuilder.appendParam("product_id", strOptString);
            JSONObject jSONObject2 = (JSONObject) aCListenerS12S0400000_19.l3;
            if (jSONObject2 != null) {
                strOptString2 = jSONObject2.optString(MiPushMessage.KEY_TITLE);
            } else {
                strOptString2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("product_name", strOptString2);
            JSONObject jSONObject3 = (JSONObject) aCListenerS12S0400000_19.l3;
            if (jSONObject3 != null) {
                strOptString3 = jSONObject3.optString("elastic_title");
            } else {
                strOptString3 = null;
            }
            eventMapBuilderNewBuilder.appendParam("cart_name", strOptString3);
            C0W64 shareEventDataService = C1027220cjF.LIZIZ().getShareEventDataService();
            QModel qModel3 = (QModel) aCListenerS12S0400000_19.l1;
            if (!(qModel3 instanceof VideoItemParams) || (videoItemParams2 = (VideoItemParams) qModel3) == null) {
                aweme = null;
            } else {
                aweme = videoItemParams2.getAweme();
            }
            eventMapBuilderNewBuilder.appendParam("tag_video_type", shareEventDataService.LJIIJJI(aweme));
            C0W64 shareEventDataService2 = C1027220cjF.LIZIZ().getShareEventDataService();
            QModel qModel4 = (QModel) aCListenerS12S0400000_19.l1;
            if ((qModel4 instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel4) != null) {
                aweme2 = videoItemParams.getAweme();
            } else {
                aweme2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("shop_id", shareEventDataService2.LJII(aweme2));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_friends_ecom_tag", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ecom.friend.EcomTagFriendPresenter", "com.ss.android.ugc.aweme.feed.ecom.friend.EcomTagFriendPresenter$updateFriend$1$3", "com_ss_android_ugc_aweme_feed_ecom_friend_EcomTagFriendPresenter$updateFriend$1$3__onClick$___twin___", "(Landroid/view/View;)V", "0");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.eco.fri5.EcomTagFriendPresenter$updateFriend$1$3", "com_ss_android_ugc_aweme_feed_ecom_friend_EcomTagFriendPresenter$updateFriend$1$3__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "create dialog error, class: EcomTagFriendPresenter");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS12S0400000_19.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.eco.fri5.EcomTagFriendPresenter$updateFriend$1$3", "com_ss_android_ugc_aweme_feed_ecom_friend_EcomTagFriendPresenter$updateFriend$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS12S0400000_19(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj4;
        this.l2 = obj2;
        this.l3 = obj3;
    }
}
