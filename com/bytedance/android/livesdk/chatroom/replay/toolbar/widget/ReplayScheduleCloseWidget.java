package com.bytedance.android.livesdk.chatroom.replay.toolbar.widget;

import X.C1621630sBy;
import X.C1637570sbg;
import X.C1704306f8;
import X.C1704906fE;
import X.C1722206i1;
import X.C1722306i2;
import X.C1734306jy;
import X.C945080aal;
import X.InterfaceC1669606Yx;
import X.InterfaceC1716706h8;
import X.InterfaceC1734406jz;
import X.InterfaceC1734706k2;
import X.InterfaceC1735506kA;
import X.InterfaceC1736106kG;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.chatroom.replay.floatwindow.ReplayFloatWindowManager;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.widget.ReplayScheduleCloseWidget;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.widget.ShadowNoneBrightnessDialog;
import com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.ReplayConfigSettingKeys;
import com.bytedance.android.livesdk.chatroom.vs_base.toolbar.widget.ReplayScheduleCloseTimeManager;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.vs_base.view.actionsheet.ReplayActionSheet;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayScheduleCloseWidget extends LiveRecyclableWidget implements Observer<KVData> {
    public final C1722206i1 a = new InterfaceC1734706k2() { // from class: X.06i1
        @Override // X.InterfaceC1734706k2
        public final void LIZIZ() {
        }

        @Override // X.InterfaceC1734706k2
        public final void LIZJ() {
        }

        @Override // X.InterfaceC1734706k2
        public final void onPlayEnd() {
            this.LIZ.Ig();
        }

        @Override // X.InterfaceC1734706k2
        public final void LIZ() {
            IReplayInnerProgressService iReplayInnerProgressServiceProvideVSProgressService;
            ReplayScheduleCloseWidget replayScheduleCloseWidget = this.LIZ;
            replayScheduleCloseWidget.getClass();
            InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
            if (interfaceC1669606YxLJ != null && (iReplayInnerProgressServiceProvideVSProgressService = interfaceC1669606YxLJ.provideVSProgressService(replayScheduleCloseWidget.dataCenter)) != null) {
                iReplayInnerProgressServiceProvideVSProgressService.pause();
            }
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCastScreenMode = AnonymousClass0701.LIZIZ().castScreenMode(replayScheduleCloseWidget.dataCenter);
            if (interfaceC1162204ZtCastScreenMode != null && interfaceC1162204ZtCastScreenMode.getValue().booleanValue()) {
                AnonymousClass0701.LIZIZ().pause();
            }
            if (replayScheduleCloseWidget.context != null) {
                Context context = replayScheduleCloseWidget.context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ShadowNoneBrightnessDialog(context));
            }
            ReplayScheduleCloseTimeManager.LIZ();
            Map<String, C073T> map = ReplayFloatWindowManager.LJIIIZ;
            C1707706fg.LIZ().LIZJ();
        }
    };
    public final C1722306i2 b = new InterfaceC1716706h8() { // from class: X.06i2
        @Override // X.InterfaceC1716706h8
        public final void LJJIJL() {
        }

        @Override // X.InterfaceC1716706h8
        public final void LLIILZL() {
        }

        @Override // X.InterfaceC1716706h8
        public final void N9(boolean z) {
        }

        @Override // X.InterfaceC1716706h8
        public final void S() {
        }

        @Override // X.InterfaceC1716706h8
        public final void onPlayPause() {
        }

        @Override // X.InterfaceC1716706h8
        public final void onRenderStart() {
        }

        @Override // X.InterfaceC1716706h8
        public final void onSeekStart() {
        }

        @Override // X.InterfaceC1716706h8
        public final void ye(float f, long j, boolean z) {
        }

        @Override // X.InterfaceC1716706h8
        public final void LJIJ() {
            InterfaceC1669606Yx interfaceC1669606YxLJ;
            IReplayInnerProgressService iReplayInnerProgressServiceProvideVSProgressService;
            if (this.a.Ig() && (interfaceC1669606YxLJ = C1704906fE.LJ()) != null && (iReplayInnerProgressServiceProvideVSProgressService = interfaceC1669606YxLJ.provideVSProgressService(this.a.dataCenter)) != null) {
                iReplayInnerProgressServiceProvideVSProgressService.pause();
            }
        }

        @Override // X.InterfaceC1716706h8
        public final void LLJJIJI(EpisodeHighLight episodeHighLight) {
            Intrinsics.checkNotNullParameter(episodeHighLight, "episodeHighLight");
        }
    };
    public Disposable c;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final boolean Ig() {
        if (!ReplayScheduleCloseTimeManager.LIZIZ) {
            Context context = this.context;
            if (context != null) {
                ShadowNoneBrightnessDialog shadowNoneBrightnessDialog = new ShadowNoneBrightnessDialog(context);
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(shadowNoneBrightnessDialog, new DialogInterface.OnDismissListener() { // from class: X.06bP
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        ALogger.d("VSScheduleCloseWidget", "dismiss shadow dialog, start to PlayNext or goNextFeed");
                        Function0<Unit> function0 = ReplayScheduleCloseTimeManager.LJFF;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        ReplayScheduleCloseTimeManager.LJFF = null;
                    }
                });
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(shadowNoneBrightnessDialog);
            }
            ReplayScheduleCloseTimeManager.LIZ();
            return true;
        }
        return false;
    }

    public final void Jg() {
        IReplayInnerProgressService iReplayInnerProgressServiceProvideVSProgressService;
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        if (interfaceC1669606YxLJ != null && (iReplayInnerProgressServiceProvideVSProgressService = interfaceC1669606YxLJ.provideVSProgressService(this.dataCenter)) != null) {
            iReplayInnerProgressServiceProvideVSProgressService.removeProgressChangeListener(this.b);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        if (!C1704306f8.LIZIZ(this.context)) {
            Disposable disposable = ReplayScheduleCloseTimeManager.LIZJ;
            if (disposable != null) {
                disposable.dispose();
            }
            ReplayScheduleCloseTimeManager.LJI = "not_start";
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        IReplayInnerProgressService iReplayInnerProgressServiceProvideVSProgressService;
        super.onResume();
        if (ReplayScheduleCloseTimeManager.LIZLLL > 1) {
            long j = ReplayScheduleCloseTimeManager.LJ;
            if (j > 0) {
                ReplayScheduleCloseTimeManager.LIZIZ(j);
                return;
            }
        }
        if (ReplayScheduleCloseTimeManager.LIZLLL != 1 || ReplayScheduleCloseTimeManager.LJ != -1) {
            return;
        }
        ReplayScheduleCloseTimeManager.LIZLLL = 1;
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        if (interfaceC1669606YxLJ == null || (iReplayInnerProgressServiceProvideVSProgressService = interfaceC1669606YxLJ.provideVSProgressService(this.dataCenter)) == null) {
            return;
        }
        iReplayInnerProgressServiceProvideVSProgressService.addProgressChangeListener(this.b);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        InterfaceC1734406jz interfaceC1734406jzProvideVSPlayerTipService;
        this.dataCenter.removeObserver(this);
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        C1722206i1 listener = this.a;
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) ReplayScheduleCloseTimeManager.LIZ).remove(listener);
        Jg();
        Disposable disposable2 = ReplayScheduleCloseTimeManager.LIZJ;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        ReplayScheduleCloseTimeManager.LJI = "not_start";
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        if (interfaceC1669606YxLJ != null && (interfaceC1734406jzProvideVSPlayerTipService = interfaceC1669606YxLJ.provideVSPlayerTipService(this.dataCenter)) != null) {
            interfaceC1734406jzProvideVSPlayerTipService.hidePlayerTip("schedule_close");
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        this.dataCenter.observe("cmd_show_schedule_close_action_sheet", this, false);
        C1722206i1 listener = this.a;
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) ReplayScheduleCloseTimeManager.LIZ).add(listener);
    }

    public final void Kg(String str) {
        InterfaceC1734406jz interfaceC1734406jzProvideVSPlayerTipService;
        String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11add2, str);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && DataCenterExtensionsKt.LIZLLL(dataCenter, true)) {
            UIToastUtil uIToastUtil = UIToastUtil.LIZ;
            Context context = this.context;
            Intrinsics.checkNotNull(strLJJIIJ);
            UIToastUtil.showTextToast$default(uIToastUtil, context, strLJJIIJ, 0, false, false, 28, (Object) null);
            return;
        }
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        if (interfaceC1669606YxLJ == null || (interfaceC1734406jzProvideVSPlayerTipService = interfaceC1669606YxLJ.provideVSPlayerTipService(this.dataCenter)) == null) {
            return;
        }
        Intrinsics.checkNotNull(strLJJIIJ);
        interfaceC1734406jzProvideVSPlayerTipService.showPlayerTip("schedule_close", strLJJIIJ, true);
        Observable<Long> observableTimer = Observable.timer(2500L, TimeUnit.MILLISECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.c = observableTimer.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(interfaceC1734406jzProvideVSPlayerTipService, 385), 201));
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        KVData kVData = (KVData) obj;
        if (kVData != null && Intrinsics.areEqual(kVData.getKey(), "cmd_show_schedule_close_action_sheet")) {
            Boolean bool = Boolean.TRUE;
            Boolean bool2 = (Boolean) kVData.getData(bool);
            if (bool2 != null) {
                boolean zBooleanValue = bool2.booleanValue();
                if (this.isViewValid) {
                    boolean z5 = true;
                    ReplayActionSheet replayActionSheet = new ReplayActionSheet(1);
                    replayActionSheet.setLandscapeContentWidth(290);
                    replayActionSheet.setViewHolderPadding(38);
                    replayActionSheet.setTextItemHeight(58.0f);
                    replayActionSheet.setDataCenter(this.dataCenter);
                    replayActionSheet.setVertical(zBooleanValue);
                    C1734306jy[] c1734306jyArr = new C1734306jy[4];
                    C1734306jy c1734306jy = new C1734306jy();
                    c1734306jy.LIZ = C1621630sBy.LJJIII(R.string.__res_0x7f11add5);
                    c1734306jy.LIZIZ = 0;
                    if (ReplayScheduleCloseTimeManager.LIZLLL == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c1734306jy.LIZJ = z;
                    c1734306jyArr[0] = c1734306jy;
                    C1734306jy c1734306jy2 = new C1734306jy();
                    c1734306jy2.LIZ = C1621630sBy.LJJIII(R.string.__res_0x7f11b32d);
                    c1734306jy2.LIZIZ = 1;
                    if (1 == ReplayScheduleCloseTimeManager.LIZLLL) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    c1734306jy2.LIZJ = z2;
                    c1734306jyArr[1] = c1734306jy2;
                    C1734306jy c1734306jy3 = new C1734306jy();
                    c1734306jy3.LIZ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11add6, 30);
                    c1734306jy3.LIZIZ = 2;
                    if (2 == ReplayScheduleCloseTimeManager.LIZLLL) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    c1734306jy3.LIZJ = z3;
                    c1734306jyArr[2] = c1734306jy3;
                    C1734306jy c1734306jy4 = new C1734306jy();
                    c1734306jy4.LIZ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11add6, 60);
                    c1734306jy4.LIZIZ = 3;
                    if (3 == ReplayScheduleCloseTimeManager.LIZLLL) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    c1734306jy4.LIZJ = z4;
                    c1734306jyArr[3] = c1734306jy4;
                    List<? extends C1734306jy> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(c1734306jyArr);
                    if (Intrinsics.areEqual(ReplayConfigSettingKeys.REPLAY_SCHEDULE_CLOSE_TEST.getValue(), bool)) {
                        C1734306jy c1734306jy5 = new C1734306jy();
                        c1734306jy5.LIZ = "1分钟(测试)";
                        c1734306jy5.LIZIZ = 4;
                        if (4 != ReplayScheduleCloseTimeManager.LIZLLL) {
                            z5 = false;
                        }
                        c1734306jy5.LIZJ = z5;
                        listMutableListOf.add(c1734306jy5);
                    }
                    replayActionSheet.setMItems(listMutableListOf);
                    replayActionSheet.setMItemSelectedListener(new InterfaceC1735506kA() { // from class: X.06k0
                        @Override // X.InterfaceC1735506kA
                        public final void LIZ(C1734306jy item) {
                            IReplayInnerProgressService iReplayInnerProgressServiceProvideVSProgressService;
                            Intrinsics.checkNotNullParameter(item, "item");
                            int i = ReplayScheduleCloseTimeManager.LIZLLL;
                            int i2 = item.LIZIZ;
                            if (i == i2) {
                                return;
                            }
                            ReplayScheduleCloseTimeManager.LIZLLL = i2;
                            C1704306f8.LIZJ = false;
                            int i3 = ReplayScheduleCloseTimeManager.LIZLLL;
                            if (i3 != 0) {
                                if (i3 != 1) {
                                    if (i3 != 2) {
                                        if (i3 != 3) {
                                            if (i3 != 4) {
                                                ReplayScheduleCloseTimeManager.LJI = "cancel";
                                            } else {
                                                this.LIZ.Jg();
                                                ReplayScheduleCloseTimeManager.LIZIZ(60000L);
                                                ReplayScheduleCloseWidget replayScheduleCloseWidget = this.LIZ;
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append(C1621630sBy.LJJIIJ(R.string.__res_0x7f11add4, 1));
                                                sb.append("(测试)");
                                                replayScheduleCloseWidget.Kg(StringBuilderCache.release(sb));
                                            }
                                        } else {
                                            this.LIZ.Jg();
                                            ReplayScheduleCloseTimeManager.LIZIZ(3600000L);
                                            ReplayScheduleCloseWidget replayScheduleCloseWidget2 = this.LIZ;
                                            String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11add4, 60L);
                                            Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
                                            replayScheduleCloseWidget2.Kg(strLJJIIJ);
                                            ReplayScheduleCloseTimeManager.LJI = "60min";
                                        }
                                    } else {
                                        this.LIZ.Jg();
                                        ReplayScheduleCloseTimeManager.LIZIZ(1800000L);
                                        ReplayScheduleCloseWidget replayScheduleCloseWidget3 = this.LIZ;
                                        String strLJJIIJ2 = C1621630sBy.LJJIIJ(R.string.__res_0x7f11add4, 30L);
                                        Intrinsics.checkNotNullExpressionValue(strLJJIIJ2, "getString(...)");
                                        replayScheduleCloseWidget3.Kg(strLJJIIJ2);
                                        ReplayScheduleCloseTimeManager.LJI = "30min";
                                    }
                                } else {
                                    Disposable disposable = ReplayScheduleCloseTimeManager.LIZJ;
                                    if (disposable != null) {
                                        disposable.dispose();
                                    }
                                    ReplayScheduleCloseTimeManager.LJ = -1L;
                                    ReplayScheduleCloseWidget replayScheduleCloseWidget4 = this.LIZ;
                                    replayScheduleCloseWidget4.getClass();
                                    InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
                                    if (interfaceC1669606YxLJ != null && (iReplayInnerProgressServiceProvideVSProgressService = interfaceC1669606YxLJ.provideVSProgressService(replayScheduleCloseWidget4.dataCenter)) != null) {
                                        iReplayInnerProgressServiceProvideVSProgressService.addProgressChangeListener(replayScheduleCloseWidget4.b);
                                    }
                                    ReplayScheduleCloseWidget replayScheduleCloseWidget5 = this.LIZ;
                                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11add3);
                                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                                    replayScheduleCloseWidget5.Kg(strLJJIII);
                                    ReplayScheduleCloseTimeManager.LJI = "until_the_episode";
                                    C1704306f8.LIZJ = true;
                                }
                            } else {
                                this.LIZ.Jg();
                                Disposable disposable2 = ReplayScheduleCloseTimeManager.LIZJ;
                                if (disposable2 != null) {
                                    disposable2.dispose();
                                }
                                ReplayScheduleCloseTimeManager.LJ = -2L;
                                ReplayScheduleCloseTimeManager.LJI = "not_start";
                            }
                            C1721806hx.LIZ(this.LIZ.dataCenter).LIZLLL("timing_off_option_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("vs_timingoff_type", ReplayScheduleCloseTimeManager.LJI)), new Object[0]);
                        }
                    });
                    replayActionSheet.setMLifecycleCallback(new InterfaceC1736106kG() { // from class: X.06k1
                        @Override // X.InterfaceC1736106kG
                        public final void onDismiss() {
                        }

                        @Override // X.InterfaceC1736106kG
                        public final void onShow() {
                            C1721806hx.LIZ(this.LIZ.dataCenter).LIZLLL("timing_off_option_show", null, new Object[0]);
                        }
                    });
                    Context context = this.context;
                    if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                        replayActionSheet.show(supportFragmentManager, "ActionSheet");
                    }
                }
            }
        }
    }
}
