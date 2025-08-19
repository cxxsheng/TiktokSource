package com.bytedance.android.livesdk.interactivity.roomintro.view;

import X.C05F3;
import X.C0PBC;
import X.C1295704vQ;
import X.C1442240nWd;
import X.C1442340nWn;
import X.C1442420nWv;
import X.C1579790r6U;
import X.C1615660s2L;
import X.C1615680s2N;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C2359291HGy;
import X.C268420AXd;
import X.C624702Pa;
import X.C920310Zwo;
import X.C941030aUE;
import X.C945080aal;
import X.C954330apg;
import X.InterfaceC1448270ngM;
import X.InterfaceC1485280oe3;
import X.InterfaceC1621510sBm;
import X.InterfaceC918970Zue;
import Y.ACListenerS19S0200000_6;
import Y.ACListenerS59S0100000_22;
import Y.AConsumerS117S0100000_30;
import Y.ATListenerS636S0100000_30;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoadListenerAdapter;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.InputMethodUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.uikit.layout.WrapLineFlowLayout;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.interactivity.api.roomintro.api.RoomIntroApi;
import com.bytedance.android.livesdk.interactivity.roomintro.v2.RoomIntroDataSource;
import com.bytedance.android.livesdk.interactivity.roomintro.v2.adapter.RoomIntroLabelAdapter;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.widget.TextCorrectionEditText;
import com.bytedance.android.uicomponent.button.UIButton;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class RoomIntroDialogV2 extends LiveDialogFragment {
    public static final Companion Companion = new Companion();
    public ViewGroup appointmentContainer;
    public TextView appointmentSelectText;
    public final CompositeDisposable compositeDisposable;
    public RoomIntroDataSource dataSource;
    public C1442420nWv editViewAdapter;
    public boolean hasLogAnnounceShow;
    public TextCorrectionEditText introEditView;
    public TextView introEditViewShowTextView;
    public WrapLineFlowLayout introGuideContainer;
    public RoomIntroLabelAdapter labelAdapter;
    public ViewGroup localLifePoiContainer;
    public TextView localLifePoiText;
    public HSImageView offSwitchIntroImage;
    public ViewGroup poiContainer;
    public TextView poiSelectStateView;
    public LiveSwitchButton roomIntroSwitchButton;
    public View root;
    public UIButton submitButton;
    public WrapLineFlowLayout tagsContainer;

    @JvmStatic
    public static final void requestOpen(FragmentActivity fragmentActivity, C920310Zwo c920310Zwo) {
        Companion.getClass();
        Companion.LIZ(fragmentActivity, c920310Zwo);
    }

    public RoomIntroDialogV2() {
        setNoTitleAndCancelOutside(true);
        this.compositeDisposable = new CompositeDisposable();
    }

    private final void initEditView() {
        C1442420nWv c1442420nWv;
        RoomIntroDataSource roomIntroDataSource = this.dataSource;
        TextCorrectionEditText textCorrectionEditText = this.introEditView;
        TextView textView = this.introEditViewShowTextView;
        WrapLineFlowLayout wrapLineFlowLayout = this.introGuideContainer;
        if (roomIntroDataSource == null) {
            c1442420nWv = null;
        } else {
            c1442420nWv = new C1442420nWv(roomIntroDataSource, textCorrectionEditText, textView, wrapLineFlowLayout);
        }
        this.editViewAdapter = c1442420nWv;
        RoomIntroDataSource roomIntroDataSource2 = this.dataSource;
        if (roomIntroDataSource2 != null) {
            roomIntroDataSource2.LJIIL = c1442420nWv;
        }
        if (c1442420nWv != null) {
            c1442420nWv.LIZIZ();
        }
    }

    public final boolean isKeyboardShowing() {
        InputMethodManager inputMethodManager;
        Context context = getContext();
        Object systemService = null;
        if (context != null) {
            systemService = context.getSystemService("input_method");
        }
        if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
            return isKeyboardShowing(inputMethodManager);
        }
        return false;
    }

    private final void initLabels() {
        RoomIntroLabelAdapter roomIntroLabelAdapter;
        RoomIntroDataSource roomIntroDataSource = this.dataSource;
        WrapLineFlowLayout wrapLineFlowLayout = this.tagsContainer;
        CompositeDisposable cd = this.compositeDisposable;
        Intrinsics.checkNotNullParameter(cd, "cd");
        if (roomIntroDataSource != null && wrapLineFlowLayout != null) {
            roomIntroLabelAdapter = new RoomIntroLabelAdapter(roomIntroDataSource, wrapLineFlowLayout, cd);
        } else {
            roomIntroLabelAdapter = null;
        }
        this.labelAdapter = roomIntroLabelAdapter;
        if (roomIntroLabelAdapter != null) {
            roomIntroLabelAdapter.LIZ(new ALambdaS861S0100000_30(this, 687));
        }
    }

    private final void initOffSwitchIntroImage() {
        ImageLoadListenerAdapter imageLoadListenerAdapter = new ImageLoadListenerAdapter() { // from class: X.0BZn
            @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
            public final void onLoadSuccess(IImageModel iImageModel, int i, int i2, boolean z) {
                int iLJJI = (i2 * (C1621630sBy.LJJI() - UtilityKotlinExtentionsKt.LJIIJ(32))) / i;
                HSImageView hSImageView = this.LIZ.offSwitchIntroImage;
                if (hSImageView != null) {
                    hSImageView.setMinimumHeight(iLJJI);
                    hSImageView.setClickable(false);
                }
            }
        };
        HSImageView hSImageView = this.offSwitchIntroImage;
        if (hSImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView, new ACListenerS19S0200000_6(this, imageLoadListenerAdapter, 45));
        }
        C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(getContext());
        c1615680s2NLJIIJJI.LJII("https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_broadcast_image_room_intro_demo.png");
        c1615680s2NLJIIJJI.LIZ(ImageView.ScaleType.FIT_CENTER);
        c1615680s2NLJIIJJI.LJ = new C1615660s2L(null, imageLoadListenerAdapter, false);
        c1615680s2NLJIIJJI.LJIIIIZZ(R.drawable.__res_0x7f086615);
        c1615680s2NLJIIJJI.LJFF(this.offSwitchIntroImage);
    }

    private final void initPoi() {
        PropertyOwner propertyOwner;
        Observable observableLIZJ;
        Disposable disposableSubscribe;
        RoomIntroDataSource roomIntroDataSource = this.dataSource;
        if (roomIntroDataSource != null && (propertyOwner = roomIntroDataSource.LJIJJ) != null && (observableLIZJ = C0PBC.LIZJ(propertyOwner)) != null && (disposableSubscribe = observableLIZJ.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1144), 516))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.compositeDisposable);
            return;
        }
        ALogger.i("RoomIntroDialogV2", "no poi");
        ViewGroup viewGroup = this.poiContainer;
        if (viewGroup == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(viewGroup);
    }

    private final void initSwitchButton() {
        boolean zLJIIJ;
        boolean zIsChecked;
        LiveSwitchButton liveSwitchButton;
        C268420AXd c268420AXd;
        LiveSwitchButton liveSwitchButton2 = this.roomIntroSwitchButton;
        if (liveSwitchButton2 != null) {
            liveSwitchButton2.setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: X.0nWt
                @Override // X.InterfaceC1621510sBm
                public final void onCheckedChanged(LiveSwitchButton liveSwitchButton3, boolean z) {
                    this.a.switchView(z);
                    if (!z) {
                        this.a.updateRoomIntro(false);
                    }
                }
            });
        }
        RoomIntroDataSource roomIntroDataSource = this.dataSource;
        if (roomIntroDataSource != null && (c268420AXd = roomIntroDataSource.LIZIZ) != null) {
            zLJIIJ = c268420AXd.LJIIJ();
        } else {
            zLJIIJ = false;
        }
        LiveSwitchButton liveSwitchButton3 = this.roomIntroSwitchButton;
        if (liveSwitchButton3 != null) {
            zIsChecked = liveSwitchButton3.isChecked();
        } else {
            zIsChecked = false;
        }
        if (zLJIIJ != zIsChecked && (liveSwitchButton = this.roomIntroSwitchButton) != null) {
            liveSwitchButton.LJ(false, false);
        }
        switchView(zLJIIJ);
    }

    private final void initAnnounce() {
        PropertyOwner propertyOwner;
        Observable observableLIZJ;
        Disposable disposableSubscribe;
        if (!C1442340nWn.LIZ.getValue().LIZ()) {
            return;
        }
        RoomIntroDataSource roomIntroDataSource = this.dataSource;
        if (roomIntroDataSource != null && (propertyOwner = roomIntroDataSource.LJIJJLI) != null && (observableLIZJ = C0PBC.LIZJ(propertyOwner)) != null && (disposableSubscribe = observableLIZJ.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1140), 516))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.compositeDisposable);
            return;
        }
        ALogger.i("RoomIntroDialogV2", "no appointment");
        ViewGroup viewGroup = this.appointmentContainer;
        if (viewGroup == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(viewGroup);
    }

    private final void initLocalLifePoi() {
        PropertyOwner propertyOwner;
        Observable observableLIZJ;
        Disposable disposableSubscribe;
        PropertyOwner propertyOwner2;
        Observable observableLIZJ2;
        Disposable disposableSubscribe2;
        RoomIntroDataSource roomIntroDataSource = this.dataSource;
        if (roomIntroDataSource != null && (propertyOwner = roomIntroDataSource.LJIL) != null && (observableLIZJ = C0PBC.LIZJ(propertyOwner)) != null && (disposableSubscribe = observableLIZJ.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS906S0100000_22(this, ReportExperiment.MASK_REPORT), 516))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.compositeDisposable);
            RoomIntroDataSource roomIntroDataSource2 = this.dataSource;
            if (roomIntroDataSource2 != null && (propertyOwner2 = roomIntroDataSource2.LJIILL) != null && (observableLIZJ2 = C0PBC.LIZJ(propertyOwner2)) != null && (disposableSubscribe2 = observableLIZJ2.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1141), 516))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, this.compositeDisposable);
            }
            ViewGroup viewGroup = this.localLifePoiContainer;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, C05F3.LIZ(500L, new ALambdaS914S0100000_30(this, 1142)));
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
        }
        ALogger.i("RoomIntroDialogV2", "no local life poi");
        ViewGroup viewGroup2 = this.localLifePoiContainer;
        if (viewGroup2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(viewGroup2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void openLocalLifeSelectPoiDialog() {
        DialogFragment poiSearchModalDialog;
        FragmentManager supportFragmentManager;
        String str;
        C920310Zwo c920310Zwo;
        Long lLIZLLL;
        String string;
        C920310Zwo c920310Zwo2;
        PropertyOwner propertyOwner;
        C1442240nWd c1442240nWd;
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null) {
            FragmentActivity activity = getActivity();
            C954330apg c954330apg = new C954330apg();
            c954330apg.LIZJ = (int) (C1621630sBy.LJIL() * 0.7d);
            RoomIntroDataSource roomIntroDataSource = this.dataSource;
            String str2 = "";
            if (roomIntroDataSource == null || (propertyOwner = roomIntroDataSource.LJIL) == null || (c1442240nWd = (C1442240nWd) propertyOwner.c) == null || (str = c1442240nWd.LIZJ) == null) {
                str = "";
            }
            c954330apg.LIZ = str;
            boolean z = false;
            c954330apg.LIZIZ = false;
            c954330apg.LIZLLL.put("anchor_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getIdString());
            RoomIntroDataSource roomIntroDataSource2 = this.dataSource;
            if (roomIntroDataSource2 != null && (c920310Zwo2 = roomIntroDataSource2.LIZ) != null && c920310Zwo2.LIZ == null) {
                z = true;
            }
            if (z) {
                c954330apg.LIZLLL.put("live_status", "before");
            } else {
                c954330apg.LIZLLL.put("live_status", "living");
                Map<String, String> map = c954330apg.LIZLLL;
                RoomIntroDataSource roomIntroDataSource3 = this.dataSource;
                if (roomIntroDataSource3 != null && (c920310Zwo = roomIntroDataSource3.LIZ) != null && (lLIZLLL = c920310Zwo.LIZLLL()) != null && (string = lLIZLLL.toString()) != null) {
                    str2 = string;
                }
                map.put("room_id", str2);
            }
            c954330apg.LIZLLL.put("enter_from", "room_detail_poi_set");
            poiSearchModalDialog = iHostBusiness.getPoiSearchModalDialog(activity, c954330apg, new InterfaceC1448270ngM() { // from class: X.0nWl
                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC1448270ngM
                public final void LIZ(C1442240nWd poiInfo) {
                    String str3;
                    PropertyOwner propertyOwner2;
                    C1442240nWd c1442240nWd2;
                    Intrinsics.checkNotNullParameter(poiInfo, "poiInfo");
                    if (poiInfo.LIZ) {
                        RoomIntroDataSource roomIntroDataSource4 = this.LIZ.dataSource;
                        if (roomIntroDataSource4 != null && (propertyOwner2 = roomIntroDataSource4.LJIL) != null && (c1442240nWd2 = (C1442240nWd) propertyOwner2.c) != null) {
                            str3 = c1442240nWd2.LIZJ;
                        } else {
                            str3 = null;
                        }
                        if (TextUtils.equals(str3, poiInfo.LIZJ)) {
                            ToastUtil.centerToast(R.string.__res_0x7f11a476);
                            return;
                        }
                    }
                    RoomIntroDataSource roomIntroDataSource5 = this.LIZ.dataSource;
                    if (roomIntroDataSource5 != null) {
                        PropertyOwner<C1442240nWd> propertyOwner3 = roomIntroDataSource5.LJIIIZ;
                        if (propertyOwner3 == null) {
                            ALogger.e("RoomIntroDialogV2", "local life poi is not useable");
                        } else {
                            propertyOwner3.LIZJ(poiInfo);
                        }
                    }
                }
            });
        } else {
            poiSearchModalDialog = null;
        }
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(getContext());
        if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null && poiSearchModalDialog != null) {
            poiSearchModalDialog.showNow(supportFragmentManager, "RoomIntroDialogV2SelectPoi");
        }
    }

    private final void setRootView(View view) {
        if (view != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS636S0100000_30(this, 3));
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bb6);
        setShouldUseNewPanel(true);
    }

    public final boolean isRespSuccess(Integer num) {
        if (num == null) {
            return false;
        }
        num.intValue();
        if (num.intValue() != 0 && num.intValue() != 30001) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        this.compositeDisposable.clear();
        InputMethodUtil.hideImm(this.introEditView);
    }

    private final boolean isKeyboardShowing(InputMethodManager inputMethodManager) {
        Integer num = (Integer) C624702Pa.LIZ(inputMethodManager, "getInputMethodWindowVisibleHeight", new Object[0]);
        if (num == null || num.intValue() <= 0) {
            return false;
        }
        return true;
    }

    public final void logAnnounceInfo(String str) {
        String strLIZJ;
        String str2;
        C920310Zwo c920310Zwo;
        RoomIntroDataSource roomIntroDataSource;
        C920310Zwo c920310Zwo2;
        Long lLIZLLL;
        C920310Zwo c920310Zwo3;
        String strLIZ;
        C920310Zwo c920310Zwo4;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[3];
        RoomIntroDataSource roomIntroDataSource2 = this.dataSource;
        String str3 = "";
        if (roomIntroDataSource2 == null || (c920310Zwo4 = roomIntroDataSource2.LIZ) == null) {
            strLIZJ = "";
        } else {
            strLIZJ = c920310Zwo4.LIZJ();
        }
        pairArr[0] = TuplesKt.to("live_type", strLIZJ);
        RoomIntroDataSource roomIntroDataSource3 = this.dataSource;
        if (roomIntroDataSource3 != null && (c920310Zwo3 = roomIntroDataSource3.LIZ) != null && (strLIZ = c920310Zwo3.LIZ()) != null) {
            str3 = strLIZ;
        }
        pairArr[1] = TuplesKt.to("anchor_id", str3);
        RoomIntroDataSource roomIntroDataSource4 = this.dataSource;
        if (roomIntroDataSource4 == null || (c920310Zwo = roomIntroDataSource4.LIZ) == null || c920310Zwo.LIZLLL() == null || ((roomIntroDataSource = this.dataSource) != null && (c920310Zwo2 = roomIntroDataSource.LIZ) != null && (lLIZLLL = c920310Zwo2.LIZLLL()) != null && lLIZLLL.longValue() == 0)) {
            str2 = "live_take_page";
        } else {
            str2 = "live_take_detail";
        }
        pairArr[2] = TuplesKt.to("event_page", str2);
        iLiveLoggerLIZLLL.sendLog(str, MapsKt__MapsKt.mutableMapOf(pairArr), new Object[0]);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        Window window2;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            window2.setGravity(80);
            window2.setLayout(-1, -2);
            window2.setBackgroundDrawable(new ColorDrawable(0));
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id._1fo_res_0x7f0ab2a4)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, C05F3.LIZ(500L, new ALambdaS914S0100000_30(this, 1145)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void logLocalLifePoi(String str) {
        String strLIZJ;
        String string;
        String str2;
        String str3;
        PropertyOwner propertyOwner;
        C1442240nWd c1442240nWd;
        C920310Zwo c920310Zwo;
        RoomIntroDataSource roomIntroDataSource;
        C920310Zwo c920310Zwo2;
        Long lLIZLLL;
        C920310Zwo c920310Zwo3;
        String strLIZ;
        C920310Zwo c920310Zwo4;
        Long lLIZLLL2;
        C920310Zwo c920310Zwo5;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[5];
        RoomIntroDataSource roomIntroDataSource2 = this.dataSource;
        String str4 = "";
        if (roomIntroDataSource2 == null || (c920310Zwo5 = roomIntroDataSource2.LIZ) == null) {
            strLIZJ = "";
        } else {
            strLIZJ = c920310Zwo5.LIZJ();
        }
        pairArr[0] = TuplesKt.to("live_type", strLIZJ);
        RoomIntroDataSource roomIntroDataSource3 = this.dataSource;
        if (roomIntroDataSource3 == null || (c920310Zwo4 = roomIntroDataSource3.LIZ) == null || (lLIZLLL2 = c920310Zwo4.LIZLLL()) == null || (string = lLIZLLL2.toString()) == null) {
            string = "";
        }
        pairArr[1] = TuplesKt.to("room_id", string);
        RoomIntroDataSource roomIntroDataSource4 = this.dataSource;
        if (roomIntroDataSource4 != null && (c920310Zwo3 = roomIntroDataSource4.LIZ) != null && (strLIZ = c920310Zwo3.LIZ()) != null) {
            str4 = strLIZ;
        }
        pairArr[2] = TuplesKt.to("anchor_id", str4);
        RoomIntroDataSource roomIntroDataSource5 = this.dataSource;
        if (roomIntroDataSource5 == null || (c920310Zwo = roomIntroDataSource5.LIZ) == null || c920310Zwo.LIZLLL() == null || ((roomIntroDataSource = this.dataSource) != null && (c920310Zwo2 = roomIntroDataSource.LIZ) != null && (lLIZLLL = c920310Zwo2.LIZLLL()) != null && lLIZLLL.longValue() == 0)) {
            str2 = "live_take_page";
        } else {
            str2 = "live_take_detail";
        }
        pairArr[3] = TuplesKt.to("event_page", str2);
        RoomIntroDataSource roomIntroDataSource6 = this.dataSource;
        if (roomIntroDataSource6 != null && (propertyOwner = roomIntroDataSource6.LJIL) != null && (c1442240nWd = (C1442240nWd) propertyOwner.c) != null && c1442240nWd.LIZ) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        pairArr[4] = TuplesKt.to("has_poi", str3);
        iLiveLoggerLIZLLL.sendLog(str, MapsKt__MapsKt.mutableMapOf(pairArr), new Object[0]);
    }

    public final void switchView(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        int iIntValue;
        if (z) {
            RoomIntroDataSource roomIntroDataSource = this.dataSource;
            if (roomIntroDataSource != null) {
                if (!roomIntroDataSource.LJIILIIL.c.LIZ()) {
                    roomIntroDataSource.LJIILIIL.LIZJ(C1579790r6U.LIZ(Unit.INSTANCE));
                }
                Integer num = (Integer) C0PBC.LIZIZ(roomIntroDataSource.LJIILJJIL);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                roomIntroDataSource.LJIILJJIL.LIZJ(C1579790r6U.LIZ(Integer.valueOf(iIntValue + 1)));
            }
            View view = this.root;
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sgu)) != null) {
                UtilityKotlinExtentionsKt.LJIJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
            }
            View view2 = this.root;
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.zoq)) != null) {
                UtilityKotlinExtentionsKt.LJIJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
            }
            View view3 = this.root;
            if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.wf1)) != null) {
                UtilityKotlinExtentionsKt.LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
                return;
            }
            return;
        }
        View view4 = this.root;
        if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.sgu)) != null) {
            UtilityKotlinExtentionsKt.LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        }
        View view5 = this.root;
        if (view5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.zoq)) != null) {
            UtilityKotlinExtentionsKt.LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        View view6 = this.root;
        if (view6 == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.wf1)) == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00fd A[PHI: r11
      0x00fd: PHI (r11v1 java.lang.Boolean) = (r11v0 java.lang.Boolean), (r11v4 java.lang.Boolean) binds: [B:67:0x00fa, B:50:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateRoomIntro(boolean r15) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.roomintro.view.RoomIntroDialogV2.updateRoomIntro(boolean):void");
    }

    public static final class Companion {
        @JvmStatic
        public static void LIZ(FragmentActivity fragmentActivity, C920310Zwo params) {
            InterfaceC918970Zue interfaceC918970Zue;
            Intrinsics.checkNotNullParameter(params, "params");
            if (fragmentActivity == null) {
                return;
            }
            Observable<C941030aUE<C268420AXd>> roomIntro = ((RoomIntroApi) LiveClient.get().getService(RoomIntroApi.class)).getRoomIntro(params.LIZLLL(), params.LIZJ(), params.LIZIZ());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = roomIntro.compose(new C945080aal());
            if (observableCompose != 0 && (interfaceC918970Zue = (InterfaceC918970Zue) observableCompose.as(C1634230sWI.LJ(fragmentActivity))) != null) {
                interfaceC918970Zue.LIZJ(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(fragmentActivity, params, 144), 516), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(fragmentActivity, 1138), 516));
            }
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        IImageModel avatarThumb;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser currentUser;
        Intrinsics.checkNotNullParameter(view, "view");
        setRootView(this.root);
        initSwitchButton();
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUser = interfaceC1485280oe3User.getCurrentUser()) != null) {
            avatarThumb = currentUser.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        ImageUtil.LJIIL((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._08__res_0x7f0ab104), avatarThumb);
        initOffSwitchIntroImage();
        initLabels();
        initEditView();
        initPoi();
        initAnnounce();
        initLocalLifePoi();
        UIButton uIButton = this.submitButton;
        if (uIButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(uIButton, new ACListenerS59S0100000_22(this, 22));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3aa3, viewGroup, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            this.roomIntroSwitchButton = (LiveSwitchButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zny);
            this.offSwitchIntroImage = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.sgv);
            this.introEditView = (TextCorrectionEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hik);
            this.introEditViewShowTextView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hil);
            this.introGuideContainer = (WrapLineFlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.l5y);
            this.submitButton = (UIButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.blr);
            this.tagsContainer = (WrapLineFlowLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zz5);
            this.root = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            this.poiContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.txa);
            this.appointmentContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a27);
            this.appointmentSelectText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a3e);
            this.poiSelectStateView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t_u_res_0x7f0a84dd);
            this.localLifePoiContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pzk);
            this.localLifePoiText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pzm);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return null;
    }
}
