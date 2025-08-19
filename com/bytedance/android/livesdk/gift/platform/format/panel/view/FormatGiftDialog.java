package com.bytedance.android.livesdk.gift.platform.format.panel.view;

import X.C07FE;
import X.C1324150kSA;
import X.C1621630sBy;
import X.C1644670sn8;
import X.C1644680sn9;
import X.C1647740ss5;
import X.C1647940ssP;
import X.C1647990ssU;
import X.C1648380st7;
import X.C1648600stT;
import X.C1648610stU;
import X.C1648680stb;
import X.C1649130suK;
import X.C21223317um;
import X.InterfaceC1162304Zu;
import X.InterfaceC1461790o2A;
import X.InterfaceC1616790s4A;
import X.InterfaceC1648120ssh;
import X.ViewOnClickListenerC1648480stH;
import Y.AConsumerS119S0100000_32;
import Y.AObjectS169S0100000_32;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftStateMachineViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.format.FormatGiftPanelScope;
import com.bytedance.android.livesdk.gift.platform.format.panel.statemachine.FormatGiftListViewModel;
import com.bytedance.android.livesdk.gift.platform.format.panel.statemachine.FormatGiftTabViewModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes27.dex */
public final class FormatGiftDialog extends LiveDialogFragment implements C07FE {
    public static final C1648680stb Companion = new Object() { // from class: X.0stb
    };
    public static Disposable disposable;
    public View closeView;
    public final CompositeDisposable compositeDisposable;
    public final DataCenter dataCenter;
    public LocateGiftInfo locateGiftInfo;
    public final Context outerContext;
    public View rootView;
    public final C1647940ssP viewModel;
    public C1324150kSA vsViewModel;

    @Override // X.C07FE
    public int getActualContentWidth() {
        return -1;
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment
    public String getDegradeTag() {
        return "gift_format_panel";
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final LocateGiftInfo getLocateGiftInfo() {
        return this.locateGiftInfo;
    }

    public final C1647940ssP getViewModel() {
        return this.viewModel;
    }

    private final void syncList() {
        C1644670sn8.LJFF(new C1647990ssU(false, true, 3, false));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public boolean onBackPressed() {
        C1644670sn8.LJFF(new C1644680sn9(0L, 7));
        return super.onBackPressed();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        C1644670sn8.LJ(this);
        this.compositeDisposable.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        InterfaceC1616790s4A<Unit> interfaceC1616790s4ATl1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        super.onResume();
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1616790s4ATl1 = giftContextLIZIZ.tl1()) != null && (publishSubjectOnEvent = interfaceC1616790s4ATl1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 438), 242))) != null) {
            this.compositeDisposable.add(disposableSubscribe);
        }
    }

    private final void bindObservers() throws JSONException {
        Object objLJFF;
        Object objLJFF2;
        InterfaceC1648120ssh interfaceC1648120sshLIZIZ;
        InterfaceC1648120ssh interfaceC1648120sshLIZIZ2;
        InterfaceC1648120ssh interfaceC1648120sshLIZIZ3;
        AObjectS169S0100000_32 aObjectS169S0100000_32 = new AObjectS169S0100000_32(this, 39);
        FormatGiftPanelScope formatGiftPanelScope = C1649130suK.LIZ;
        Object objLJFF3 = null;
        if (formatGiftPanelScope != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(formatGiftPanelScope, FormatGiftListViewModel.class);
        } else {
            objLJFF = null;
        }
        AbsGiftStateMachineViewModel absGiftStateMachineViewModel = (AbsGiftStateMachineViewModel) objLJFF;
        if (absGiftStateMachineViewModel != null && (interfaceC1648120sshLIZIZ3 = absGiftStateMachineViewModel.LIZIZ(this, aObjectS169S0100000_32)) != null) {
            aObjectS169S0100000_32.onChanged(interfaceC1648120sshLIZIZ3);
        }
        AObjectS169S0100000_32 aObjectS169S0100000_322 = new AObjectS169S0100000_32(this, 40);
        FormatGiftPanelScope formatGiftPanelScope2 = C1649130suK.LIZ;
        if (formatGiftPanelScope2 != null) {
            ScopeManager.LIZ.getClass();
            objLJFF2 = ScopeManager.LJFF(formatGiftPanelScope2, FormatGiftTabViewModel.class);
        } else {
            objLJFF2 = null;
        }
        AbsGiftStateMachineViewModel absGiftStateMachineViewModel2 = (AbsGiftStateMachineViewModel) objLJFF2;
        if (absGiftStateMachineViewModel2 != null && (interfaceC1648120sshLIZIZ2 = absGiftStateMachineViewModel2.LIZIZ(this, aObjectS169S0100000_322)) != null) {
            aObjectS169S0100000_322.onChanged(interfaceC1648120sshLIZIZ2);
        }
        AObjectS169S0100000_32 aObjectS169S0100000_323 = new AObjectS169S0100000_32(this, 41);
        FormatGiftPanelScope formatGiftPanelScope3 = C1649130suK.LIZ;
        if (formatGiftPanelScope3 != null) {
            ScopeManager.LIZ.getClass();
            objLJFF3 = ScopeManager.LJFF(formatGiftPanelScope3, C1648380st7.class);
        }
        AbsGiftStateMachineViewModel absGiftStateMachineViewModel3 = (AbsGiftStateMachineViewModel) objLJFF3;
        if (absGiftStateMachineViewModel3 != null && (interfaceC1648120sshLIZIZ = absGiftStateMachineViewModel3.LIZIZ(this, aObjectS169S0100000_323)) != null) {
            aObjectS169S0100000_323.onChanged(interfaceC1648120sshLIZIZ);
        }
    }

    private final void loadWidget() {
        InterfaceC1162304Zu interfaceC1162304Zu;
        WidgetManager widgetManagerOf = WidgetManager.of(this, getView());
        widgetManagerOf.setDataCenter(this.dataCenter);
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) giftContextLIZIZ.N.LIZ(giftContextLIZIZ, GiftContext.p2[46])) != null) {
            interfaceC1162304Zu.setValue(Boolean.TRUE);
        }
        C1647940ssP c1647940ssP = this.viewModel;
        widgetManagerOf.load(R.id.jy1, new ViewOnClickListenerC1648480stH(c1647940ssP));
        widgetManagerOf.load(R.id.j0y, new FormatGiftListWidget(c1647940ssP, this.vsViewModel));
    }

    public final void setLocateGiftInfo(LocateGiftInfo locateGiftInfo) {
        this.locateGiftInfo = locateGiftInfo;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        return super.onCreateDialog(bundle);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
    }

    public final void handleState(InterfaceC1648120ssh interfaceC1648120ssh) {
        if (!(interfaceC1648120ssh instanceof C1648610stU) && (interfaceC1648120ssh instanceof C1648600stT)) {
            LocateGiftInfo locateGiftInfo = this.locateGiftInfo;
            if (locateGiftInfo == null) {
                C1644670sn8.LJFF(new GiftStateMachineConfig.Event() { // from class: X.0stY
                    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig.Event
                    public final String LIZ() {
                        return "LocateFirstGift";
                    }
                });
            } else {
                C1644670sn8.LJFF(new C1647740ss5(locateGiftInfo));
            }
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        setVertical(true);
        if (DigHoleScreenUtil.LIZIZ(getContext(), isVertical(), false)) {
            i = R.style.__res_0x7f120be2;
        } else {
            i = R.style.__res_0x7f120be0;
        }
        setStyle(1, i);
        Context context = this.outerContext;
        if (context instanceof FragmentActivity) {
            this.vsViewModel = (C1324150kSA) ViewModelProviders.of((FragmentActivity) context).get(C1324150kSA.class);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        Window window2;
        ViewGroup.LayoutParams layoutParams;
        Window window3;
        ViewGroup.LayoutParams layoutParams2 = null;
        try {
            Dialog dialog = getDialog();
            if (dialog != null && (window3 = dialog.getWindow()) != null) {
                window3.setDimAmount(0.0f);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.for.pa.v.FormatGiftDialog", "oaccr", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request feature before set content, ");
            sb.append(e.getMessage());
            C21223317um.LIZJ(4, "FormatGiftDialog", StringBuilderCache.release(sb), null);
        }
        super.onActivityCreated(bundle);
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window2 = dialog2.getWindow()) != null) {
            window2.setGravity(80);
            window2.setSoftInputMode(48);
            window2.setLayout(-1, -1);
            View view = getView();
            if (view != null) {
                layoutParams = view.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                View view2 = getView();
                if (view2 != null && (layoutParams2 = view2.getLayoutParams()) != null) {
                    layoutParams2.height = C1621630sBy.LJIIZILJ(getActivity());
                }
                View view3 = getView();
                if (view3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams2);
                }
            }
        }
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0suV
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return true;
            }
        });
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window = dialog3.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 0);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws JSONException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view2 = this.rootView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.dkl);
        }
        this.closeView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Context context = this.outerContext;
        if ((context instanceof FragmentActivity) && context != null) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: X.0LbA
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        ViewEventTracker.onViewClick(view3);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view3);
                        } else {
                            OperateMonitor.onClick(view3, ViewOnClickListenerC550170LbA.class.getName());
                            LIZ(this, view3);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC550170LbA viewOnClickListenerC550170LbA, View view3) {
                        String simpleName;
                        viewOnClickListenerC550170LbA.getClass();
                        C1644670sn8.LJFF(new C1644680sn9(0L, 7));
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC550170LbA.toString());
                                sb.append(',');
                                if (view3 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view3.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.for.pa.v.FormatGiftDialog$onViewCreated$1$1", "com_bytedance_android_livesdk_gift_platform_format_panel_view_FormatGiftDialog$onViewCreated$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            bindObservers();
            loadWidget();
            return;
        }
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3b7d, viewGroup, false);
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public FormatGiftDialog(DataCenter dataCenter, Context outerContext, C1647940ssP viewModel, Long l) {
        LocateGiftInfo locateGiftInfo;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(outerContext, "outerContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.dataCenter = dataCenter;
        this.outerContext = outerContext;
        this.viewModel = viewModel;
        setNoTitleAndCancelOutside(true);
        if (l != null) {
            locateGiftInfo = new LocateGiftInfo(0, l.longValue(), "寻找礼物失败啦～重新打开礼物栏试试", 0, true, 0);
        } else {
            locateGiftInfo = null;
        }
        this.locateGiftInfo = locateGiftInfo;
        this.compositeDisposable = new CompositeDisposable();
    }
}
