package Y;

import X.C0L2B;
import X.C0QY6;
import X.C1383140lzJ;
import X.C1383160lzL;
import X.C1383170lzM;
import X.C1389190m94;
import X.C1391540mCr;
import X.C1391630mD0;
import X.C1391640mD1;
import X.C1391960mDX;
import X.C2268221DjV;
import X.C420420GTt;
import X.C430240GnD;
import X.C698400RKx;
import X.C701020RUz;
import X.InterfaceC1372250lhk;
import X.InterfaceC1391570mCu;
import X.InterfaceC1391590mCw;
import X.InterfaceC497690JWy;
import X.InterfaceC765020Tsv;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import cn.everphohto.template_base.textedit.controller.PlayerTextEditController;
import cn.everphohto.template_base.textedit.view.PlayerTextEditView;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.timon.permission_keeper.PermissionKeeperBusinessService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.face2face.group.Face2FacePermissionActivity;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.property.BeautyArchitectureTransformation;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniBeautyData;
import com.ss.android.ugc.aweme.shortvideo.infini.utils.NewBeautyModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity;
import com.ss.android.ugc.aweme.shortvideo.payment.TrialTimeType;
import com.ss.android.ugc.aweme.shortvideo.payment.experiment.PreviewTimeConfigStyle;
import com.ss.android.ugc.aweme.shortvideo.payment.presenter.BottomBtnPresenter;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager;
import com.ss.android.ugc.aweme.tools.infini.beauty.InfiniBeautyPanelComponent;
import com.ss.android.ugc.aweme.tools.infini.beauty.business.InfiniBeautyBusinessApiImpl;
import com.ss.android.ugc.aweme.tools.infini.beauty.mob.InfiniBeautyMobHelper;
import com.ss.android.ugc.aweme.tools.infini.subtitle.SelectAudioTrackSubtitles;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.editor.SubtitleEditLayout;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.aweme.utils.FactoryPermissionUtils;
import com.ss.android.ugc.cut_reportor_interface.ICutReporter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS154S1100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class ACListenerS553S0100000_29 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
            case 6:
                onClick$6(this, dialogInterface, i);
                break;
            case 7:
                onClick$7(this, dialogInterface, i);
                break;
            case 8:
                onClick$8(this, dialogInterface, i);
                break;
            case 9:
                onClick$9(this, dialogInterface, i);
                break;
            case 10:
                onClick$10(this, dialogInterface, i);
                break;
            case 11:
                onClick$11(this, dialogInterface, i);
                break;
            case 12:
                onClick$12(this, dialogInterface, i);
                break;
            case 13:
                onClick$13(this, dialogInterface, i);
                break;
            case 14:
                onClick$14(this, dialogInterface, i);
                break;
            case 15:
                onClick$15(this, dialogInterface, i);
                break;
            case 16:
                onClick$16(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, dialogInterface, i);
                break;
            case 18:
                onClick$18(this, dialogInterface, i);
                break;
            case 19:
                onClick$19(this, dialogInterface, i);
                break;
            case 20:
                onClick$20(this, dialogInterface, i);
                break;
            case 21:
                onClick$21(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onClick$22(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS553S0100000_29(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$3(ACListenerS553S0100000_29 aCListenerS553S0100000_29, DialogInterface dialogInterface, int i) {
        CreativePermissionManager.LJJ((Context) aCListenerS553S0100000_29.l0, null);
    }

    public static final void onClick$11(ACListenerS553S0100000_29 aCListenerS553S0100000_29, DialogInterface dialogInterface, int i) {
        InfiniBeautyBusinessApiImpl infiniBeautyBusinessApiImpl = (InfiniBeautyBusinessApiImpl) aCListenerS553S0100000_29.l0;
        InfiniBeautyMobHelper.LIZLLL(infiniBeautyBusinessApiImpl.LJFF, C1391630mD0.LIZLLL(infiniBeautyBusinessApiImpl.LIZJ()), "panel_none", "cancel");
    }

    public static final void onClick$13(ACListenerS553S0100000_29 aCListenerS553S0100000_29, DialogInterface dialogInterface, int i) {
        C1391960mDX c1391960mDX = (C1391960mDX) aCListenerS553S0100000_29.l0;
        InterfaceC1391570mCu interfaceC1391570mCu = c1391960mDX.LJIIL.LIZIZ.LJFF;
        if (interfaceC1391570mCu != null) {
            interfaceC1391570mCu.LJI("panel_none", "cancel", C1391630mD0.LIZLLL(c1391960mDX.getData()));
        }
    }

    public static final void onClick$14(ACListenerS553S0100000_29 aCListenerS553S0100000_29, DialogInterface dialogInterface, int i) {
        C1391960mDX c1391960mDX = (C1391960mDX) aCListenerS553S0100000_29.l0;
        InterfaceC1391570mCu interfaceC1391570mCu = c1391960mDX.LJIIL.LIZIZ.LJFF;
        if (interfaceC1391570mCu != null) {
            interfaceC1391570mCu.LJIIJ(C1391630mD0.LJ(c1391960mDX.getData()), "cancel");
        }
    }

    public static final void onClick$18(ACListenerS553S0100000_29 aCListenerS553S0100000_29, DialogInterface dialogInterface, int i) {
        SubtitleEditLayout subtitleEditLayout = (SubtitleEditLayout) aCListenerS553S0100000_29.l0;
        InterfaceC1372250lhk interfaceC1372250lhk = subtitleEditLayout.h;
        if (interfaceC1372250lhk != null) {
            interfaceC1372250lhk.LJ(subtitleEditLayout.l);
        }
        ((SubtitleEditLayout) aCListenerS553S0100000_29.l0).LIZIZ();
    }

    public static final void onClick$2(ACListenerS553S0100000_29 aCListenerS553S0100000_29, DialogInterface dialogInterface, int i) {
        if (!((Face2FacePermissionActivity) aCListenerS553S0100000_29.l0).Z3()) {
            C1383140lzJ.LIZ("reject");
        }
        ((Face2FacePermissionActivity) aCListenerS553S0100000_29.l0).finish();
    }

    public static final void onClick$20(ACListenerS553S0100000_29 aCListenerS553S0100000_29, DialogInterface dialogInterface, int i) {
        C1383160lzL.LIZIZ("reject", ((C1383170lzM) aCListenerS553S0100000_29.l0).LJI);
        dialogInterface.dismiss();
        Function1<Boolean, Unit> function1 = ((C1383170lzM) aCListenerS553S0100000_29.l0).LIZLLL;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }

    public static final void onClick$22(ACListenerS553S0100000_29 aCListenerS553S0100000_29, DialogInterface dialogInterface, int i) {
        C1383160lzL.LIZ("reject", ((C1383170lzM) aCListenerS553S0100000_29.l0).LJI);
        dialogInterface.dismiss();
        Function1<Boolean, Unit> function1 = ((C1383170lzM) aCListenerS553S0100000_29.l0).LIZLLL;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }

    public static final void onClick$4(ACListenerS553S0100000_29 aCListenerS553S0100000_29, DialogInterface dialogInterface, int i) {
        PaymentInfoSettingActivity paymentInfoSettingActivity = (PaymentInfoSettingActivity) aCListenerS553S0100000_29.l0;
        paymentInfoSettingActivity.getClass();
        CreativeMonitorExperiment.LJII("paidvideo_edit_page_button_click", new ALambdaS154S1100000_29(paymentInfoSettingActivity, "keep_close", 11));
        ((PaymentInfoSettingActivity) aCListenerS553S0100000_29.l0).finish();
    }

    public static final void onClick$6(ACListenerS553S0100000_29 aCListenerS553S0100000_29, DialogInterface dialogInterface, int i) {
        ((BottomBtnPresenter) aCListenerS553S0100000_29.l0).LLJJL().f3312m.postValue(0L);
    }

    public static final void onClick$7(ACListenerS553S0100000_29 aCListenerS553S0100000_29, DialogInterface dialogInterface, int i) {
        CreativeMonitorExperiment.LJII("close_trytime_toast_click", new ALambdaS154S1100000_29((BottomBtnPresenter) aCListenerS553S0100000_29.l0, "set_up_free_trial", 13));
    }

    public static final void onClick$9(ACListenerS553S0100000_29 aCListenerS553S0100000_29, DialogInterface dialogInterface, int i) {
        PaymentInfoSettingActivity paymentInfoSettingActivity = (PaymentInfoSettingActivity) aCListenerS553S0100000_29.l0;
        paymentInfoSettingActivity.c = true;
        paymentInfoSettingActivity.f = 1;
        CreativeMonitorExperiment.LJII("paidvideo_edit_page_button_click", new ALambdaS154S1100000_29(paymentInfoSettingActivity, "open", 11));
        ((PaymentInfoSettingActivity) aCListenerS553S0100000_29.l0).B4();
    }

    public static final void onClick$0(ACListenerS553S0100000_29 aCListenerS553S0100000_29, DialogInterface dialogInterface, int i) {
        ((PlayerTextEditController) aCListenerS553S0100000_29.l0).LJIIL();
        PlayerTextEditController playerTextEditController = (PlayerTextEditController) aCListenerS553S0100000_29.l0;
        ICutReporter iCutReporter = playerTextEditController.LJIILLIIL;
        if (iCutReporter != null) {
            PlayerTextEditView playerTextEditView = playerTextEditController.LIZ;
            if (playerTextEditView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playerTextEditView");
                playerTextEditView = null;
            }
            iCutReporter.report(1015, String.valueOf(playerTextEditView.getCurSelectPos() + 1), ProfileManager.VERSION, null, null, null, null);
        }
    }

    public static final void onClick$1(ACListenerS553S0100000_29 aCListenerS553S0100000_29, DialogInterface dialogInterface, int i) {
        if (!((Face2FacePermissionActivity) aCListenerS553S0100000_29.l0).Z3()) {
            C1383140lzJ.LIZ("permit");
        }
        final Face2FacePermissionActivity face2FacePermissionActivity = (Face2FacePermissionActivity) aCListenerS553S0100000_29.l0;
        face2FacePermissionActivity.getClass();
        SimpleLocationHelper.Companion.getINSTANCE().requestLocationPermissionWithCertification(face2FacePermissionActivity, TokenCert.Companion.with("bpea-familiar_face_to_face_requestPermission"), new C0L2B() { // from class: X.0lzK
            @Override // X.C0L2B
            public final void onPermissionDenied() {
                FactoryPermissionUtils.openSettingActivity(face2FacePermissionActivity);
                face2FacePermissionActivity.finish();
            }

            @Override // X.C0L2B
            public final void onPermissionGranted() {
                if (!face2FacePermissionActivity.Z3()) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("in_douyidou", 0);
                    eventMapBuilderNewBuilder.appendParam("event_type", "permit");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("exact_location_auth_notification_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.face2face.group.tools.F2fLocationMob", "com.ss.android.ugc.aweme.im.face2face.group.tools.F2fLocationMob", "mobSystemLocationDialogClick", "(ZLjava/lang/String;Ljava/lang/String;)V", "0");
                }
                Face2FacePermissionActivity face2FacePermissionActivity2 = face2FacePermissionActivity;
                face2FacePermissionActivity2.Y3(face2FacePermissionActivity2.b);
            }
        });
    }

    public static final void onClick$10(ACListenerS553S0100000_29 aCListenerS553S0100000_29, DialogInterface dialogInterface, int i) {
        boolean zIsLogin;
        InterfaceC497690JWy accountService;
        DraftTransManager.LIZ().LJII("login_question", "receiver", "right");
        Activity activity = (Activity) aCListenerS553S0100000_29.l0;
        InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
        if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
            zIsLogin = accountService.isLogin();
        } else {
            zIsLogin = false;
        }
        CreativeLoginDSLKt.LJ(new C420420GTt(zIsLogin), new C430240GnD(activity, "", "schema_record", 8));
    }

    public static final void onClick$12(ACListenerS553S0100000_29 aCListenerS553S0100000_29, DialogInterface dialogInterface, int i) {
        C1391960mDX c1391960mDX = (C1391960mDX) aCListenerS553S0100000_29.l0;
        InterfaceC1391570mCu interfaceC1391570mCu = c1391960mDX.LJIIL.LIZIZ.LJFF;
        if (interfaceC1391570mCu != null) {
            interfaceC1391570mCu.LJI("panel_none", "delete", C1391630mD0.LIZLLL(c1391960mDX.getData()));
        }
        List listX = super/*com.ss.android.ugc.aweme.business.CKBeautyBusinessManagerImpl*/.X();
        C1391960mDX c1391960mDX2 = (C1391960mDX) aCListenerS553S0100000_29.l0;
        Iterator it = listX.iterator();
        while (it.hasNext()) {
            c1391960mDX2.LJIIJ.LIZLLL(((C701020RUz) it.next()).LIZ);
        }
    }

    public static final void onClick$16(ACListenerS553S0100000_29 aCListenerS553S0100000_29, DialogInterface dialogInterface, int i) {
        if (BeautyArchitectureTransformation.LIZ()) {
            ((InfiniBeautyPanelComponent) aCListenerS553S0100000_29.l0).bM0().LJI("page_cancel", "cancel", C1391630mD0.LIZLLL(((InfiniBeautyPanelComponent) aCListenerS553S0100000_29.l0).x0()));
        } else {
            InfiniBeautyMobHelper.LIZLLL(((InfiniBeautyPanelComponent) aCListenerS553S0100000_29.l0).getCreationData(), C1391630mD0.LIZLLL(((InfiniBeautyPanelComponent) aCListenerS553S0100000_29.l0).x0()), "page_cancel", "cancel");
        }
    }

    public static final void onClick$17(ACListenerS553S0100000_29 aCListenerS553S0100000_29, DialogInterface dialogInterface, int i) {
        if (SelectAudioTrackSubtitles.LIZIZ()) {
            ((NewInfiniSubtitleScene) aCListenerS553S0100000_29.l0).getUiActions().LJIILLIIL.invoke();
        } else {
            ((NewInfiniSubtitleScene) aCListenerS553S0100000_29.l0).LLLLLILLIL();
            ((NewInfiniSubtitleScene) aCListenerS553S0100000_29.l0).getUiActions().LJIILIIL.invoke();
        }
    }

    public static final void onClick$19(ACListenerS553S0100000_29 aCListenerS553S0100000_29, DialogInterface dialogInterface, int i) {
        Activity activity;
        C1383160lzL.LIZIZ("permit", ((C1383170lzM) aCListenerS553S0100000_29.l0).LJI);
        ((C1383170lzM) aCListenerS553S0100000_29.l0).getClass();
        Context context = ((C1383170lzM) aCListenerS553S0100000_29.l0).LIZ;
        if ((context instanceof FragmentActivity) && (activity = (Activity) context) != null) {
            Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
            intent.setFlags(268435456);
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 65281);
        }
        Function1<Boolean, Unit> function1 = ((C1383170lzM) aCListenerS553S0100000_29.l0).LIZLLL;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }

    public static final void onClick$21(ACListenerS553S0100000_29 aCListenerS553S0100000_29, DialogInterface dialogInterface, int i) {
        final Activity activity;
        C1383160lzL.LIZ("permit", ((C1383170lzM) aCListenerS553S0100000_29.l0).LJI);
        final C1383170lzM c1383170lzM = (C1383170lzM) aCListenerS553S0100000_29.l0;
        Context context = c1383170lzM.LIZ;
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
            if (!companion.isLocationPermissionsGranted()) {
                companion.getINSTANCE().requestLocationPermissionWithCertification(activity, TokenCert.Companion.with("bpea-familiar_face_to_face_requestPermission"), new C0L2B() { // from class: X.0lzN
                    @Override // X.C0L2B
                    public final void onPermissionDenied() {
                        Function1<Boolean, Unit> function1 = c1383170lzM.LIZLLL;
                        if (function1 != null) {
                            function1.invoke(Boolean.FALSE);
                        }
                        c1383170lzM.getClass();
                        Intent intentLIZIZ = PermissionKeeperBusinessService.LIZ().LIZIZ();
                        if (intentLIZIZ != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intentLIZIZ);
                        } else {
                            FactoryPermissionUtils.openSettingActivity(activity);
                        }
                    }

                    @Override // X.C0L2B
                    public final void onPermissionGranted() {
                        String str = c1383170lzM.LJI;
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("in_douyidou", 1);
                        eventMapBuilderNewBuilder.appendParam("event_type", "permit");
                        if (str != null) {
                            eventMapBuilderNewBuilder.appendParam("enter_method", str);
                        }
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("exact_location_auth_notification_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.face2face.mob.F2fLocationMob", "com.ss.android.ugc.aweme.face2face.mob.F2fLocationMob", "mobSystemLocationDialogClick", "(ZLjava/lang/String;Ljava/lang/String;)V", "0");
                        c1383170lzM.LIZ();
                    }
                });
            } else {
                c1383170lzM.LIZ();
            }
        }
    }

    public static final void onClick$8(ACListenerS553S0100000_29 aCListenerS553S0100000_29, DialogInterface dialogInterface, int i) {
        ((BottomBtnPresenter) aCListenerS553S0100000_29.l0).LLJL().o = 0;
        ((BottomBtnPresenter) aCListenerS553S0100000_29.l0).LLJL().z = 0L;
        ((BottomBtnPresenter) aCListenerS553S0100000_29.l0).LLJL().A = 0L;
        ((BottomBtnPresenter) aCListenerS553S0100000_29.l0).LLJL().al1(TrialTimeType.CLOSE);
        ((BottomBtnPresenter) aCListenerS553S0100000_29.l0).LLJL().g.postValue("已关闭");
        ((BottomBtnPresenter) aCListenerS553S0100000_29.l0).LLJJL().f3312m.postValue(0L);
        CreativeMonitorExperiment.LJII("close_trytime_toast_click", new ALambdaS154S1100000_29((BottomBtnPresenter) aCListenerS553S0100000_29.l0, "confirm_close", 13));
    }

    public static final void onClick$15(ACListenerS553S0100000_29 aCListenerS553S0100000_29, DialogInterface dialogInterface, int i) {
        List<NewBeautyModel> beautyModelList;
        NewBeautyModel newBeautyModel;
        int intensity;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        Boolean hasApplyDefault;
        Boolean showDot;
        Boolean boolIsSelected;
        Object next;
        if (BeautyArchitectureTransformation.LIZ()) {
            ((InfiniBeautyPanelComponent) aCListenerS553S0100000_29.l0).bM0().LJI("page_cancel", "delete", C1391630mD0.LIZLLL(((InfiniBeautyPanelComponent) aCListenerS553S0100000_29.l0).x0()));
        } else {
            InfiniBeautyMobHelper.LIZLLL(((InfiniBeautyPanelComponent) aCListenerS553S0100000_29.l0).getCreationData(), C1391630mD0.LIZLLL(((InfiniBeautyPanelComponent) aCListenerS553S0100000_29.l0).x0()), "page_cancel", "delete");
        }
        InfiniBeautyPanelComponent infiniBeautyPanelComponent = (InfiniBeautyPanelComponent) aCListenerS553S0100000_29.l0;
        InfiniBeautyData infiniBeautyData = infiniBeautyPanelComponent.ik().r5().getData().getInfiniBeautyData();
        if (infiniBeautyData != null) {
            beautyModelList = infiniBeautyData.getBeautyModelList();
        } else {
            beautyModelList = null;
        }
        Iterator it = ((ArrayList) C1391630mD0.LIZJ(infiniBeautyPanelComponent.x0())).iterator();
        while (true) {
            boolean zBooleanValue3 = false;
            if (!it.hasNext()) {
                break;
            }
            C1391640mD1 c1391640mD1 = (C1391640mD1) it.next();
            if (beautyModelList != null) {
                Iterator<T> it2 = beautyModelList.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (Intrinsics.areEqual(((NewBeautyModel) next).getEffectId(), c1391640mD1.LJI())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                newBeautyModel = (NewBeautyModel) next;
            } else {
                newBeautyModel = null;
            }
            C698400RKx c698400RKx = c1391640mD1.LJ.LJII;
            if (newBeautyModel != null) {
                intensity = newBeautyModel.getIntensity();
            } else {
                intensity = 0;
            }
            c698400RKx.LIZIZ = intensity;
            C1391540mCr c1391540mCr = c1391640mD1.LJ;
            if (newBeautyModel != null && (boolIsSelected = newBeautyModel.isSelected()) != null) {
                zBooleanValue = boolIsSelected.booleanValue();
            } else {
                zBooleanValue = false;
            }
            c1391540mCr.LIZ = zBooleanValue;
            C1391540mCr c1391540mCr2 = c1391640mD1.LJ;
            if (newBeautyModel != null && (showDot = newBeautyModel.getShowDot()) != null) {
                zBooleanValue2 = showDot.booleanValue();
            } else {
                zBooleanValue2 = false;
            }
            c1391540mCr2.LJ = zBooleanValue2;
            C1391540mCr c1391540mCr3 = c1391640mD1.LJ;
            if (newBeautyModel != null && (hasApplyDefault = newBeautyModel.getHasApplyDefault()) != null) {
                zBooleanValue3 = hasApplyDefault.booleanValue();
            }
            c1391540mCr3.LJFF = zBooleanValue3;
        }
        if (BeautyArchitectureTransformation.LIZ()) {
            infiniBeautyPanelComponent.u0().LIZIZ().applyBeauty();
        } else {
            ((InterfaceC1391590mCw) infiniBeautyPanelComponent.o.getValue()).applyBeauty();
        }
        ((InfiniBeautyPanelComponent) aCListenerS553S0100000_29.l0).hidePanel();
        if (BeautyArchitectureTransformation.LIZ()) {
            ((InfiniBeautyPanelComponent) aCListenerS553S0100000_29.l0).bM0().LJIJJ("cancel", C1391630mD0.LJI(((InfiniBeautyPanelComponent) aCListenerS553S0100000_29.l0).x0()), false, C1391630mD0.LIZLLL(((InfiniBeautyPanelComponent) aCListenerS553S0100000_29.l0).x0()));
        } else {
            InfiniBeautyMobHelper.LJII("cancel", C1391630mD0.LJI(((InfiniBeautyPanelComponent) aCListenerS553S0100000_29.l0).x0()), false, C1391630mD0.LIZLLL(((InfiniBeautyPanelComponent) aCListenerS553S0100000_29.l0).x0()));
        }
    }

    public static final void onClick$5(ACListenerS553S0100000_29 aCListenerS553S0100000_29, DialogInterface dialogInterface, int i) {
        int iIntValue;
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        C1389190m94 c1389190m94LLJL = ((BottomBtnPresenter) aCListenerS553S0100000_29.l0).LLJL();
        Integer value = ((BottomBtnPresenter) aCListenerS553S0100000_29.l0).LLJL().p.getValue();
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        c1389190m94LLJL.o = iIntValue;
        C1389190m94 c1389190m94LLJL2 = ((BottomBtnPresenter) aCListenerS553S0100000_29.l0).LLJL();
        Long value2 = ((BottomBtnPresenter) aCListenerS553S0100000_29.l0).LLJJL().g.getValue();
        if (value2 != null) {
            jLongValue = value2.longValue();
        } else {
            jLongValue = 0;
        }
        c1389190m94LLJL2.z = jLongValue;
        C1389190m94 c1389190m94LLJL3 = ((BottomBtnPresenter) aCListenerS553S0100000_29.l0).LLJL();
        Long value3 = ((BottomBtnPresenter) aCListenerS553S0100000_29.l0).LLJJL().h.getValue();
        if (value3 != null) {
            jLongValue2 = value3.longValue();
        } else {
            jLongValue2 = 0;
        }
        c1389190m94LLJL3.A = jLongValue2;
        if (PreviewTimeConfigStyle.LIZ()) {
            if (((BottomBtnPresenter) aCListenerS553S0100000_29.l0).LLJL().z >= 0 && ((BottomBtnPresenter) aCListenerS553S0100000_29.l0).LLJL().A >= 0) {
                ((BottomBtnPresenter) aCListenerS553S0100000_29.l0).LLJL().g.postValue(C0QY6.LIZ((int) (((BottomBtnPresenter) aCListenerS553S0100000_29.l0).LLJL().A - ((BottomBtnPresenter) aCListenerS553S0100000_29.l0).LLJL().z)));
            }
        } else if (((BottomBtnPresenter) aCListenerS553S0100000_29.l0).LLJL().o > 0) {
            ((BottomBtnPresenter) aCListenerS553S0100000_29.l0).LLJL().g.postValue(C0QY6.LIZ(((BottomBtnPresenter) aCListenerS553S0100000_29.l0).LLJL().o));
        }
        C1389190m94 c1389190m94LLJL4 = ((BottomBtnPresenter) aCListenerS553S0100000_29.l0).LLJL();
        Long value4 = ((BottomBtnPresenter) aCListenerS553S0100000_29.l0).LLJJL().g.getValue();
        if (value4 != null) {
            jLongValue3 = value4.longValue();
        } else {
            jLongValue3 = 0;
        }
        c1389190m94LLJL4.x = jLongValue3;
        C1389190m94 c1389190m94LLJL5 = ((BottomBtnPresenter) aCListenerS553S0100000_29.l0).LLJL();
        Long value5 = ((BottomBtnPresenter) aCListenerS553S0100000_29.l0).LLJJL().h.getValue();
        if (value5 != null) {
            jLongValue4 = value5.longValue();
        } else {
            jLongValue4 = 0;
        }
        c1389190m94LLJL5.y = jLongValue4;
        if (((BottomBtnPresenter) aCListenerS553S0100000_29.l0).LLJL().r == TrialTimeType.CLOSE) {
            ((BottomBtnPresenter) aCListenerS553S0100000_29.l0).LLJL().al1(TrialTimeType.RECOMMEND);
        }
        ((BottomBtnPresenter) aCListenerS553S0100000_29.l0).LLJJL().f3312m.postValue(0L);
    }
}
