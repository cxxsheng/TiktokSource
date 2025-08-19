package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.setting;

import X.C05F3;
import X.C0AYX;
import X.C0BP6;
import X.C0C62;
import X.C0CCE;
import X.C0PSE;
import X.C0Q6W;
import X.C0Q6X;
import X.C1621630sBy;
import X.C268680AYd;
import X.C269730Aau;
import X.C270760AcZ;
import X.C271160AdD;
import X.C271170AdE;
import X.C271180AdF;
import X.C271190AdG;
import X.C274780Aj3;
import X.C298690BgW;
import X.C307640Bux;
import X.C309360Bxj;
import X.C309490Bxw;
import X.C312290C5w;
import X.C650330PWa;
import X.C656470PiE;
import X.C669130Q6i;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1461790o2A;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import X.InterfaceC312270C5u;
import X.InterfaceC656480PiF;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UserAttr;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.multilink.internal.api.core.service.IMultiLinkInternalService;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.model.CloseOrderSongDialogSource;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.util.KSongOrderSongUtilKt;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.setting.SwitchItemType;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.model.UpdateSongSettingType;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS1002S0100000_15;
import kotlin.jvm.internal.ALambdaS11S1210000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.ALambdaS952S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes8.dex */
public final class KSongSettingDialog extends LiveDialogFragment {
    public static final C271190AdG Companion = new Object() { // from class: X.0AdG
    };
    public ImageView backView;
    public Disposable closeChallengeDisposable;
    public ConstraintLayout container;
    public LinearLayout contentArea;
    public View dividerLine;
    public View outside;
    public TextView titleTv;
    public FrameLayout topArea;
    public int settingDialogHeight = C1621630sBy.LIZJ(481.0f);
    public final Lazy switchViewMap$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(174));
    public final Lazy compositeDisposable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(173));
    public final Lazy kSongSettingViewModel$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(1147));
    public final Function3<SwitchItemType, Boolean, String, Unit> updateSettingByType = new Function3<SwitchItemType, Boolean, String, Unit>() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.setting.KSongSettingDialog$updateSettingByType$1
        {
            super(3);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(SwitchItemType switchItemType, Boolean bool, String str) {
            SwitchItemType type = switchItemType;
            boolean zBooleanValue = bool.booleanValue();
            String actionType = str;
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(actionType, "actionType");
            C0AYX kSongSettingViewModel = this.this$0.getKSongSettingViewModel();
            if (kSongSettingViewModel != null) {
                kSongSettingViewModel.LT0(this.this$0.obtainUpdateSongSettingType(type), zBooleanValue, new ALambdaS11S1210000_15(this.this$0, type, zBooleanValue, actionType, 2));
            }
            return Unit.INSTANCE;
        }
    };
    public final Function3<SwitchItemType, Boolean, String, Unit> confirmCallback = new ALambdaS1002S0100000_15(this, 11);
    public final Function2<SwitchItemType, Boolean, Unit> cancelCallback = new ALambdaS952S0100000_15(this, 35);
    public final Function2<SwitchItemType, Boolean, Unit> updateSettingCallback = new ALambdaS952S0100000_15(this, 36);

    public final boolean isMultiLinkScene(int i) {
        return i == 5 || i == 8 || i == 12 || i == 16;
    }

    private final Map<SwitchItemType, C656470PiE> getSwitchViewMap() {
        return (Map) this.switchViewMap$delegate.getValue();
    }

    @JvmStatic
    public static final KSongSettingDialog newInstance() {
        Companion.getClass();
        return new KSongSettingDialog();
    }

    public final boolean closeAudienceSingSwitchPreCheck() {
        if (C0PSE.LIZ()) {
            ToastUtil.centerToast(R.string.__res_0x7f119de8);
            return false;
        }
        return true;
    }

    public final CompositeDisposable getCompositeDisposable() {
        return (CompositeDisposable) this.compositeDisposable$delegate.getValue();
    }

    public final C0AYX getKSongSettingViewModel() {
        return (C0AYX) this.kSongSettingViewModel$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        getCompositeDisposable().clear();
    }

    public final boolean hasApplyUser() {
        InterfaceC1162304Zu interfaceC1162304Zu;
        List list;
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) c650330PWaLIZ.f.LIZ(c650330PWaLIZ, C650330PWa.o[4])) == null || (list = (List) interfaceC1162304Zu.getValue()) == null || list.size() <= 0) {
            return false;
        }
        return true;
    }

    public final void hideTouchOutSide() {
        Dialog dialog;
        View viewFindViewById;
        if (((Boolean) C0Q6W.LLLLZLLLI.getValue(null, C0Q6W.LIZ[209])).booleanValue() && (dialog = getDialog()) != null && (viewFindViewById = dialog.findViewById(R.id._1fo_res_0x7f0ab2a4)) != null) {
            viewFindViewById.setVisibility(8);
        }
    }

    private final boolean needShowHideLyricsForSubtitle() {
        int i;
        IInteractService iInteractService;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        C0C62 c0c62LJFF = C309360Bxj.LJFF();
        if (c0c62LJFF != null && (interfaceC1702406epLJJ = c0c62LJFF.LJJ()) != null && (value = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII = value.LJJIII()) != null) {
            i = c312290C5wLJJIII.LIZ;
        } else {
            i = 0;
        }
        if ((!C0Q6X.LIZIZ().LIZIZ() || (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) == null || !iInteractService.hitStageAB() || i != 5) && (i != 0 || !C309490Bxw.LIZJ().isLiveTypeAudio() || !C669130Q6i.LIZLLL(C270760AcZ.LJIIIIZZ()))) {
            return false;
        }
        return true;
    }

    public final void openRulePage() {
        C298690BgW.f.getClass();
        if (!C271160AdD.LJ()) {
            return;
        }
        Context context = getContext();
        if (context != null) {
            C0BP6.LIZLLL(context, 29, null);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("anchor_id", C309490Bxw.LIZJ().getOwnerUserIdString());
        linkedHashMap.put("room_id", C309490Bxw.LIZJ().getIdStr());
        linkedHashMap.put("live_type", C270760AcZ.LIZLLL());
        linkedHashMap.put("function_type2", KtvLoggerHelper.LJJIJIIJI(C270760AcZ.LIZJ()));
        C271170AdE.LIZ(linkedHashMap);
        C271170AdE.LIZJ(linkedHashMap);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_chorus_intro_click", linkedHashMap, IRoom.class, C274780Aj3.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void updateMultiChorusSwitchState() {
        C269730Aau c269730Aau;
        boolean z;
        C269730Aau c269730Aau2;
        C298690BgW.f.getClass();
        if (C271160AdD.LJ()) {
            C650330PWa.n.getClass();
            MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
            if (mutableLiveDataLIZIZ != null && (c269730Aau = (C269730Aau) mutableLiveDataLIZIZ.getValue()) != null && c269730Aau.LIZ) {
                C656470PiE c656470PiEObtainSwitchItemView = obtainSwitchItemView(SwitchItemType.MULTI_CHORUS);
                if (c656470PiEObtainSwitchItemView != null) {
                    MutableLiveData mutableLiveDataLIZIZ2 = C268680AYd.LIZIZ();
                    if (mutableLiveDataLIZIZ2 != null && (c269730Aau2 = (C269730Aau) mutableLiveDataLIZIZ2.getValue()) != null) {
                        z = c269730Aau2.LIZIZ;
                    } else {
                        z = false;
                    }
                    c656470PiEObtainSwitchItemView.LIZJ(z, false);
                    C656470PiE.LIZIZ(0, c656470PiEObtainSwitchItemView);
                    return;
                }
                return;
            }
        }
        C656470PiE c656470PiEObtainSwitchItemView2 = obtainSwitchItemView(SwitchItemType.MULTI_CHORUS);
        if (c656470PiEObtainSwitchItemView2 == null) {
            return;
        }
        C656470PiE.LIZIZ(8, c656470PiEObtainSwitchItemView2);
    }

    public final void dismissMainDialog(Context context) {
        KSongOrderSongUtilKt.LJIIIIZZ(context, CloseOrderSongDialogSource.OPEN_KTV_CHALLENGE_SETTING_DIALOG);
    }

    private final void addHideLyricsForSubtitle(Context context) {
        addSwitchItemView(new C656470PiE(new InterfaceC656480PiF() { // from class: X.0PRk
            @Override // X.InterfaceC656480PiF
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC656480PiF
            public final String LIZJ() {
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119a23);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                return strLJJIII;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC656480PiF
            public final boolean LIZ() {
                C269730Aau c269730Aau;
                C650330PWa.n.getClass();
                MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
                if (mutableLiveDataLIZIZ != null && (c269730Aau = (C269730Aau) mutableLiveDataLIZIZ.getValue()) != null) {
                    return c269730Aau.LIZLLL;
                }
                return false;
            }

            @Override // X.InterfaceC656480PiF
            public final void LIZIZ(boolean z) {
                this.LIZ.updateSettingCallback.invoke(SwitchItemType.HIDE_LYRICS_FOR_SUBTITLE, Boolean.valueOf(z));
            }
        }, context), SwitchItemType.HIDE_LYRICS_FOR_SUBTITLE);
    }

    public final void injectKtvTopControlBarHeight(int i) {
        if (i == 0) {
            this.settingDialogHeight = C1621630sBy.LIZJ(533.0f);
        }
    }

    public final String obtainActionType(boolean z) {
        if (z) {
            return SwitchActionResultType.OPEN_TYPE.getValue();
        }
        return SwitchActionResultType.CLOSE_TYPE.getValue();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bf0);
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0PaE
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return true;
            }
        });
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        return dialogOnCreateDialog;
    }

    public final void reversalSwitchCheckedState(SwitchItemType switchItemType) {
        C271180AdF.LIZIZ(SwitchActionResultType.FAILED_TYPE.getValue(), switchItemType);
    }

    public final C656470PiE obtainSwitchItemView(SwitchItemType switchItemType) {
        LinearLayout linearLayout = this.contentArea;
        if (linearLayout == null) {
            return null;
        }
        View childAt = linearLayout.getChildAt(linearLayout.indexOfChild(getSwitchViewMap().get(switchItemType)));
        if (!(childAt instanceof C656470PiE)) {
            return null;
        }
        return (C656470PiE) childAt;
    }

    public final UpdateSongSettingType obtainUpdateSongSettingType(SwitchItemType switchItemType) {
        if (switchItemType == SwitchItemType.AUDIENCE_SING) {
            return UpdateSongSettingType.AUDIENCE_ADD_SONG;
        }
        if (switchItemType == SwitchItemType.MULTI_CHORUS) {
            return UpdateSongSettingType.AUDIENCE_MULTI_CHORUS;
        }
        if (switchItemType == SwitchItemType.HIDE_LYRICS_FOR_SUBTITLE) {
            return UpdateSongSettingType.HIDE_LYRICS_SUBTITLE_OPEN;
        }
        return UpdateSongSettingType.UNKNOWN;
    }

    public final void updateKtvChallengeSwitchStatus(boolean z) {
        if (z) {
            C656470PiE c656470PiEObtainSwitchItemView = obtainSwitchItemView(SwitchItemType.KTV_CHALLENGE);
            if (c656470PiEObtainSwitchItemView != null) {
                C656470PiE.LIZIZ(0, c656470PiEObtainSwitchItemView);
                return;
            }
            return;
        }
        C656470PiE c656470PiEObtainSwitchItemView2 = obtainSwitchItemView(SwitchItemType.KTV_CHALLENGE);
        if (c656470PiEObtainSwitchItemView2 == null) {
            return;
        }
        C656470PiE.LIZIZ(8, c656470PiEObtainSwitchItemView2);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(80);
            window.setSoftInputMode(48);
        }
    }

    private final void initView(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ConstraintLayout constraintLayout;
        FrameLayout frameLayout;
        ImageView imageView;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        C0CCE value;
        BehaviorSubject behaviorSubjectLJJIIJ;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value2;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value3;
        BehaviorSubject behaviorSubjectLJJIIJ2;
        Disposable disposableSubscribe2;
        C656470PiE c656470PiEObtainSwitchItemView;
        IMiddlewareUserService iMiddlewareUserService;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Observable<? extends UserAttr> observableObserveCurrentUserAttr;
        Disposable disposableSubscribe3;
        LinearLayout linearLayout = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ssz);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.outside = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (view != null) {
            constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.container);
        } else {
            constraintLayout = null;
        }
        this.container = constraintLayout;
        if (view != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0vi_res_0x7f0aaed9);
        } else {
            frameLayout = null;
        }
        this.topArea = frameLayout;
        if (view != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.aor);
        } else {
            imageView = null;
        }
        this.backView = imageView;
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vz6);
        } else {
            textView = null;
        }
        this.titleTv = textView;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.evc);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.dividerLine = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (view != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e3l);
        }
        this.contentArea = linearLayout;
        View view2 = this.outside;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 520)));
        }
        ImageView imageView2 = this.backView;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 521)));
        }
        LinearLayout linearLayout2 = this.contentArea;
        if (linearLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout2);
        }
        Context context = getContext();
        if (context != null) {
            addSwitchItemView(new C656470PiE(new InterfaceC656480PiF() { // from class: X.0PS2
                @Override // X.InterfaceC656480PiF
                public final void LIZLLL() {
                }

                @Override // X.InterfaceC656480PiF
                public final String LIZJ() {
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119d91);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                    return strLJJIII;
                }

                @Override // X.InterfaceC656480PiF
                public final boolean LIZ() {
                    C0PR0.d.getClass();
                    C0PSC c0pscLIZIZ = C0PR1.LIZIZ();
                    if (c0pscLIZIZ != null && c0pscLIZIZ.ZV0()) {
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC656480PiF
                public final void LIZIZ(boolean z) {
                    this.LIZ.updateSettingCallback.invoke(SwitchItemType.KTV_CHALLENGE, Boolean.valueOf(z));
                }
            }, context), SwitchItemType.KTV_CHALLENGE);
            addSwitchItemView(new C656470PiE(new InterfaceC656480PiF() { // from class: X.0PRl
                @Override // X.InterfaceC656480PiF
                public final void LIZLLL() {
                }

                @Override // X.InterfaceC656480PiF
                public final String LIZJ() {
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119de1);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                    return strLJJIII;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC656480PiF
                public final boolean LIZ() {
                    C269730Aau c269730Aau;
                    C650330PWa.n.getClass();
                    MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
                    if (mutableLiveDataLIZIZ != null && (c269730Aau = (C269730Aau) mutableLiveDataLIZIZ.getValue()) != null && c269730Aau.LIZ) {
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC656480PiF
                public final void LIZIZ(boolean z) {
                    this.LIZ.updateSettingCallback.invoke(SwitchItemType.AUDIENCE_SING, Boolean.valueOf(z));
                }
            }, context), SwitchItemType.AUDIENCE_SING);
            addSwitchItemView(new C656470PiE(new InterfaceC656480PiF() { // from class: X.0PRj
                @Override // X.InterfaceC656480PiF
                public final void LIZLLL() {
                    this.LIZ.openRulePage();
                }

                @Override // X.InterfaceC656480PiF
                public final String LIZJ() {
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a6f6);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                    return strLJJIII;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC656480PiF
                public final boolean LIZ() {
                    C269730Aau c269730Aau;
                    C650330PWa.n.getClass();
                    MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
                    if (mutableLiveDataLIZIZ != null && (c269730Aau = (C269730Aau) mutableLiveDataLIZIZ.getValue()) != null && c269730Aau.LIZIZ) {
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC656480PiF
                public final void LIZIZ(boolean z) {
                    boolean zBooleanValue;
                    IMultiLinkInternalService iMultiLinkInternalService;
                    C0C8G multiLinkComponentService;
                    C0CBI c0cbiLJLJLJ;
                    Client client;
                    LiveData factor$default;
                    Boolean bool;
                    IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
                    if (iStrategyService != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "live_enable_dynamic_switch_mix_type", Boolean.FALSE, false, false, 12, null)) != null && (bool = (Boolean) factor$default.getValue()) != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    if (z && zBooleanValue && (iMultiLinkInternalService = (IMultiLinkInternalService) ServiceManager.getService(IMultiLinkInternalService.class)) != null && (multiLinkComponentService = iMultiLinkInternalService.getMultiLinkComponentService()) != null && (c0cbiLJLJLJ = multiLinkComponentService.LJLJLJ()) != null && (client = c0cbiLJLJLJ.getClient()) != null && !client.LJJLL()) {
                        client.LLLFZ(Config.MixStreamType.RTC_CLIENT_MIX);
                    }
                    this.LIZ.updateSettingCallback.invoke(SwitchItemType.MULTI_CHORUS, Boolean.valueOf(z));
                }
            }, context), SwitchItemType.MULTI_CHORUS);
            if (needShowHideLyricsForSubtitle()) {
                addHideLyricsForSubtitle(context);
            }
        }
        TextView textView2 = this.titleTv;
        if (textView2 != null) {
            textView2.setClickable(true);
        }
        TextView textView3 = this.titleTv;
        if (textView3 != null) {
            textView3.setFocusableInTouchMode(true);
        }
        if (LiveAccessibilityHelper.INSTANCE != null) {
            LiveAccessibilityHelper.LIZ(this.titleTv, C1621630sBy.LJJIII(R.string.__res_0x7f119e49));
        }
        C271160AdD c271160AdD = C298690BgW.f;
        AConsumerS102S0100000_15 aConsumerS102S0100000_15 = new AConsumerS102S0100000_15(this, 225);
        c271160AdD.getClass();
        Disposable disposableLJII = C271160AdD.LJII(aConsumerS102S0100000_15);
        if (disposableLJII != null) {
            RxUtilKt.LIZIZ(disposableLJII, getCompositeDisposable());
        }
        C650330PWa.n.getClass();
        MutableLiveData mutableLiveDataLIZIZ = C268680AYd.LIZIZ();
        if (mutableLiveDataLIZIZ != null) {
            C307640Bux.LIZ(mutableLiveDataLIZIZ, this, new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.setting.KSongSettingDialog.initView.5
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C269730Aau) obj).LIZ);
                }
            }, new AObjectS153S0100000_15(this, 141));
        }
        if (C270760AcZ.LJIIIIZZ() || KtvUtilsKt.LJ()) {
            InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
            if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value2 = room.getValue()) != null && value2.isLiveTypeAudio()) {
                C0C62 c0c62LJFF = C309360Bxj.LJFF();
                if (c0c62LJFF != null && (interfaceC1702406epLJJ = c0c62LJFF.LJJ()) != null && (value3 = interfaceC1702406epLJJ.getValue()) != null && (behaviorSubjectLJJIIJ2 = value3.LJJIIJ()) != null && (disposableSubscribe2 = behaviorSubjectLJJIIJ2.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 522), 226))) != null) {
                    getCompositeDisposable().add(disposableSubscribe2);
                }
            } else {
                C0C62 c0c62LJFF2 = C309360Bxj.LJFF();
                if (c0c62LJFF2 != null && (interfaceC1702406epLLIIZ = c0c62LJFF2.LLIIZ()) != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (behaviorSubjectLJJIIJ = value.LJJIIJ()) != null && (disposableSubscribe = behaviorSubjectLJJIIJ.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 523), 226))) != null) {
                    getCompositeDisposable().add(disposableSubscribe);
                }
            }
        }
        if (!C270760AcZ.LJIIIIZZ() && C0PSE.LIZJ() && (iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)) != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (observableObserveCurrentUserAttr = iMiddlewareUserCenterUser.observeCurrentUserAttr()) != null && (disposableSubscribe3 = observableObserveCurrentUserAttr.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 519), 226))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe3, getCompositeDisposable());
        }
        if (C271160AdD.LJ() && (c656470PiEObtainSwitchItemView = obtainSwitchItemView(SwitchItemType.MULTI_CHORUS)) != null) {
            c656470PiEObtainSwitchItemView.LIZ();
        }
        ConstraintLayout constraintLayout2 = this.container;
        if (constraintLayout2 != null) {
            constraintLayout2.setImportantForAccessibility(2);
        }
        LinearLayout linearLayout3 = this.contentArea;
        if (linearLayout3 != null) {
            linearLayout3.setImportantForAccessibility(2);
        }
        LiveAccessibilityHelper.LIZIZ(this.backView, C1621630sBy.LJJIII(R.string.__res_0x7f119f3d), true);
        LiveAccessibilityHelper.LIZ(this.titleTv, C1621630sBy.LJJIII(R.string.__res_0x7f119e49));
    }

    private final void addSwitchItemView(C656470PiE c656470PiE, SwitchItemType switchItemType) {
        LinearLayout linearLayout = this.contentArea;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(linearLayout, c656470PiE);
        }
        LinearLayout linearLayout2 = this.contentArea;
        if (linearLayout2 != null) {
            linearLayout2.addView(c656470PiE);
        }
        getSwitchViewMap().put(switchItemType, c656470PiE);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ConstraintLayout constraintLayout = this.container;
        if (constraintLayout != null && (layoutParams = constraintLayout.getLayoutParams()) != null) {
            layoutParams.height = this.settingDialogHeight;
        } else {
            layoutParams = null;
        }
        ConstraintLayout constraintLayout2 = this.container;
        if (constraintLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, layoutParams);
        }
        hideTouchOutSide();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d39e3, viewGroup, false);
        initView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
