package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import X.C1409505Ww;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1680906bM;
import X.C1681006bN;
import X.C940140aSn;
import X.C945080aal;
import X.InterfaceC1409305Wu;
import X.InterfaceC1409405Wv;
import X.InterfaceC1665506Xi;
import X.InterfaceC1716506h6;
import X.InterfaceC1735306k8;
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
import com.bytedance.android.live.core.utils.DataCenterCommonFields;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveByteCast;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceImpl;
import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIManager;
import com.bytedance.android.livesdk.chatroom.VSDataContext;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ScheduleCloseTimeManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ScheduleCloseWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ShadowNoneBrightnessDialog;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.config.VS_SCHEDULE_CLOSE_TEST;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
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
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ScheduleCloseWidget extends LiveRecyclableWidget implements Observer<KVData> {
    public final C1680906bM a = new InterfaceC1735306k8() { // from class: X.06bM
        @Override // X.InterfaceC1735306k8
        public final /* synthetic */ void LIZIZ() {
        }

        @Override // X.InterfaceC1735306k8
        public final /* synthetic */ void LIZJ() {
        }

        @Override // X.InterfaceC1735306k8
        public final void LIZ() {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
            IHostLiveByteCast iHostLiveByteCastLJIIIIZZ;
            ILiveCastSourceImpl castSourceImpl;
            IPlayerProgressService iPlayerProgressServiceProvideVSProgressService;
            ScheduleCloseWidget scheduleCloseWidget = this.LIZ;
            scheduleCloseWidget.getClass();
            if (!C1713006gX.LIZLLL().LJ().isRecording()) {
                IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
                if (iVSPlayerService != null && (iPlayerProgressServiceProvideVSProgressService = iVSPlayerService.provideVSProgressService(scheduleCloseWidget.dataCenter)) != null) {
                    iPlayerProgressServiceProvideVSProgressService.pause();
                }
                C1641006Nx.h.getClass();
                C1641006Nx c1641006NxLIZ = C06HH.LIZ();
                if (c1641006NxLIZ != null && (interfaceC1162204ZtZk1 = c1641006NxLIZ.Zk1()) != null && interfaceC1162204ZtZk1.getValue().booleanValue() && (iHostLiveByteCastLJIIIIZZ = LiveByteCastUIManager.LJIIIIZZ()) != null && (castSourceImpl = iHostLiveByteCastLJIIIIZZ.getCastSourceImpl()) != null) {
                    castSourceImpl.pause();
                }
                Context context = scheduleCloseWidget.context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ShadowNoneBrightnessDialog(context));
            }
            ScheduleCloseTimeManager.LIZ();
        }
    };
    public final C1681006bN b = new InterfaceC1716506h6() { // from class: X.06bN
        @Override // X.InterfaceC1716506h6
        public final void LJJIJL() {
        }

        @Override // X.InterfaceC1716506h6
        public final void LLIILZL() {
        }

        @Override // X.InterfaceC1716506h6
        public final void S() {
        }

        @Override // X.InterfaceC1716506h6
        public final void U() {
        }

        @Override // X.InterfaceC1716506h6
        public final void W() {
        }

        @Override // X.InterfaceC1716506h6
        public final void X() {
        }

        @Override // X.InterfaceC1716506h6
        public final void Y(boolean z) {
        }

        @Override // X.InterfaceC1716506h6
        public final void onPlayPause() {
        }

        @Override // X.InterfaceC1716506h6
        public final void onRenderStart() {
        }

        @Override // X.InterfaceC1716506h6
        public final void onSeekStart() {
        }

        @Override // X.InterfaceC1716506h6
        public final void LJIJ() {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
            IPlayerProgressService iPlayerProgressServiceProvideVSProgressService;
            C1566805y3 c1566805y3 = VSDataContext.f6253m;
            DataCenter dataCenter = this.LIZ.dataCenter;
            c1566805y3.getClass();
            VSDataContext vSDataContextLIZIZ = C1566805y3.LIZIZ(dataCenter);
            if (vSDataContextLIZIZ != null && (interfaceC1162204ZtCl1 = vSDataContextLIZIZ.cl1()) != null && interfaceC1162204ZtCl1.getValue().booleanValue()) {
                ScheduleCloseWidget scheduleCloseWidget = this.LIZ;
                scheduleCloseWidget.getClass();
                if (!ScheduleCloseTimeManager.LIZIZ) {
                    Context context = scheduleCloseWidget.context;
                    Intrinsics.checkNotNullExpressionValue(context, "context");
                    ShadowNoneBrightnessDialog shadowNoneBrightnessDialog = new ShadowNoneBrightnessDialog(context);
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(shadowNoneBrightnessDialog, new DialogInterface.OnDismissListener() { // from class: X.06bO
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            ALogger.d("VSScheduleCloseWidget", "dismiss shadow dialog, start to PlayNext or goNextFeed");
                        }
                    });
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(shadowNoneBrightnessDialog);
                    ScheduleCloseTimeManager.LIZ();
                    IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
                    if (iVSPlayerService != null && (iPlayerProgressServiceProvideVSProgressService = iVSPlayerService.provideVSProgressService(this.LIZ.dataCenter)) != null) {
                        iPlayerProgressServiceProvideVSProgressService.pause();
                    }
                }
            }
        }

        @Override // X.InterfaceC1716506h6
        public final void LLJJIJI(EpisodeHighLight episodeHighLight) {
            Intrinsics.checkNotNullParameter(episodeHighLight, "episodeHighLight");
        }

        @Override // X.InterfaceC1716506h6
        public final void T(EpisodeHighLight episodeHighLight, Pair<Integer, Boolean> pair) {
            C1664706Xa.LIZ(episodeHighLight, pair);
        }

        @Override // X.InterfaceC1716506h6
        public final void V(EpisodeHighLight episodeHighLight, Pair<Integer, Boolean> pair) {
            C1664706Xa.LIZIZ(episodeHighLight, pair);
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

    public final void Ig() {
        IPlayerProgressService iPlayerProgressServiceProvideVSProgressService;
        IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
        if (iVSPlayerService != null && (iPlayerProgressServiceProvideVSProgressService = iVSPlayerService.provideVSProgressService(this.dataCenter)) != null) {
            iPlayerProgressServiceProvideVSProgressService.removeProgressChangeListener(this.b);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        boolean z = C940140aSn.LIZ;
        if (!C940140aSn.LIZJ(this.context) && !C940140aSn.LJ()) {
            Disposable disposable = ScheduleCloseTimeManager.LIZJ;
            if (disposable != null) {
                disposable.dispose();
            }
            ScheduleCloseTimeManager.LJFF = "not_start";
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        IPlayerProgressService iPlayerProgressServiceProvideVSProgressService;
        super.onResume();
        if (ScheduleCloseTimeManager.LIZLLL > 1) {
            long j = ScheduleCloseTimeManager.LJ;
            if (j > 0) {
                ScheduleCloseTimeManager.LIZIZ(j);
                return;
            }
        }
        if (ScheduleCloseTimeManager.LIZLLL != 1 || ScheduleCloseTimeManager.LJ != -1) {
            return;
        }
        ScheduleCloseTimeManager.LIZLLL = 1;
        IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
        if (iVSPlayerService == null || (iPlayerProgressServiceProvideVSProgressService = iVSPlayerService.provideVSProgressService(this.dataCenter)) == null) {
            return;
        }
        iPlayerProgressServiceProvideVSProgressService.addProgressChangeListener(this.b);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        InterfaceC1665506Xi interfaceC1665506XiProvideVSPlayerTipService;
        this.dataCenter.removeObserver(this);
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        C1680906bM listener = this.a;
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) ScheduleCloseTimeManager.LIZ).remove(listener);
        Ig();
        Disposable disposable2 = ScheduleCloseTimeManager.LIZJ;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        ScheduleCloseTimeManager.LJFF = "not_start";
        IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
        if (iVSPlayerService != null && (interfaceC1665506XiProvideVSPlayerTipService = iVSPlayerService.provideVSPlayerTipService(this.dataCenter)) != null) {
            interfaceC1665506XiProvideVSPlayerTipService.hidePlayerTip("schedule_close");
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        this.dataCenter.observe("cmd_show_schedule_close_action_sheet", this, false);
        C1680906bM listener = this.a;
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) ScheduleCloseTimeManager.LIZ).add(listener);
    }

    public final void Jg(String str) {
        InterfaceC1665506Xi interfaceC1665506XiProvideVSPlayerTipService;
        DataCenterCommonFields dataCenterCommonFieldsCommon;
        String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11b328, str);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (dataCenterCommonFieldsCommon = DataCenterExtensionsKt.common(dataCenter)) != null && dataCenterCommonFieldsCommon.isPortrait()) {
            UIToastUtil uIToastUtil = UIToastUtil.LIZ;
            Context context = this.context;
            Intrinsics.checkNotNull(strLJJIIJ);
            UIToastUtil.showTextToast$default(uIToastUtil, context, strLJJIIJ, 0, false, false, 28, (Object) null);
            return;
        }
        IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
        if (iVSPlayerService == null || (interfaceC1665506XiProvideVSPlayerTipService = iVSPlayerService.provideVSPlayerTipService(this.dataCenter)) == null) {
            return;
        }
        Intrinsics.checkNotNull(strLJJIIJ);
        interfaceC1665506XiProvideVSPlayerTipService.showPlayerTip("schedule_close", strLJJIIJ, true);
        Observable<Long> observableTimer = Observable.timer(2500L, TimeUnit.MILLISECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.c = observableTimer.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(interfaceC1665506XiProvideVSPlayerTipService, 600), 375));
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        boolean z;
        boolean z2;
        boolean z3;
        KVData kVData = (KVData) obj;
        if (kVData != null && Intrinsics.areEqual(kVData.getKey(), "cmd_show_schedule_close_action_sheet")) {
            Boolean bool = Boolean.TRUE;
            Boolean bool2 = (Boolean) kVData.getData(bool);
            if (bool2 != null) {
                boolean zBooleanValue = bool2.booleanValue();
                if (this.isViewValid) {
                    BaseActionSheet baseActionSheet = new BaseActionSheet();
                    baseActionSheet.setDataCenter(this.dataCenter);
                    baseActionSheet.setVertical(zBooleanValue);
                    C1409505Ww[] c1409505WwArr = new C1409505Ww[3];
                    C1409505Ww c1409505Ww = new C1409505Ww();
                    c1409505Ww.LIZ = C1621630sBy.LJJIII(R.string.__res_0x7f11b32b);
                    boolean z4 = false;
                    c1409505Ww.LIZIZ = 0;
                    if (ScheduleCloseTimeManager.LIZLLL == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c1409505Ww.LIZJ = z;
                    c1409505WwArr[0] = c1409505Ww;
                    C1409505Ww c1409505Ww2 = new C1409505Ww();
                    c1409505Ww2.LIZ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11b32c, 30);
                    c1409505Ww2.LIZIZ = 2;
                    if (2 == ScheduleCloseTimeManager.LIZLLL) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    c1409505Ww2.LIZJ = z2;
                    c1409505WwArr[1] = c1409505Ww2;
                    C1409505Ww c1409505Ww3 = new C1409505Ww();
                    c1409505Ww3.LIZ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11b32c, 60);
                    c1409505Ww3.LIZIZ = 3;
                    if (3 == ScheduleCloseTimeManager.LIZLLL) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    c1409505Ww3.LIZJ = z3;
                    c1409505WwArr[2] = c1409505Ww3;
                    List<C1409505Ww> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(c1409505WwArr);
                    if (Intrinsics.areEqual(VS_SCHEDULE_CLOSE_TEST.INSTANCE.getValue(), bool)) {
                        C1409505Ww c1409505Ww4 = new C1409505Ww();
                        c1409505Ww4.LIZ = "1分钟(测试)";
                        c1409505Ww4.LIZIZ = 4;
                        if (4 == ScheduleCloseTimeManager.LIZLLL) {
                            z4 = true;
                        }
                        c1409505Ww4.LIZJ = z4;
                        listMutableListOf.add(c1409505Ww4);
                    }
                    baseActionSheet.setMItems(listMutableListOf);
                    baseActionSheet.setMItemSelectedListener(new InterfaceC1409405Wv() { // from class: X.06k6
                        @Override // X.InterfaceC1409405Wv
                        public final void LIZ(C1409505Ww item) {
                            IPlayerProgressService iPlayerProgressServiceProvideVSProgressService;
                            Intrinsics.checkNotNullParameter(item, "item");
                            int i = ScheduleCloseTimeManager.LIZLLL;
                            int i2 = item.LIZIZ;
                            if (i == i2) {
                                return;
                            }
                            ScheduleCloseTimeManager.LIZLLL = i2;
                            if (i2 != 0) {
                                if (i2 != 1) {
                                    if (i2 != 2) {
                                        if (i2 != 3) {
                                            if (i2 != 4) {
                                                ScheduleCloseTimeManager.LJFF = "cancel";
                                            } else {
                                                this.LIZ.Ig();
                                                ScheduleCloseTimeManager.LIZIZ(60000L);
                                                ScheduleCloseWidget scheduleCloseWidget = this.LIZ;
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append(C1621630sBy.LJJIIJ(R.string.__res_0x7f11b32a, 1));
                                                sb.append("(测试)");
                                                scheduleCloseWidget.Jg(StringBuilderCache.release(sb));
                                            }
                                        } else {
                                            this.LIZ.Ig();
                                            ScheduleCloseTimeManager.LIZIZ(3600000L);
                                            ScheduleCloseWidget scheduleCloseWidget2 = this.LIZ;
                                            String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11b32a, 60L);
                                            Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
                                            scheduleCloseWidget2.Jg(strLJJIIJ);
                                            ScheduleCloseTimeManager.LJFF = "60min";
                                        }
                                    } else {
                                        this.LIZ.Ig();
                                        ScheduleCloseTimeManager.LIZIZ(1800000L);
                                        ScheduleCloseWidget scheduleCloseWidget3 = this.LIZ;
                                        String strLJJIIJ2 = C1621630sBy.LJJIIJ(R.string.__res_0x7f11b32a, 30L);
                                        Intrinsics.checkNotNullExpressionValue(strLJJIIJ2, "getString(...)");
                                        scheduleCloseWidget3.Jg(strLJJIIJ2);
                                        ScheduleCloseTimeManager.LJFF = "30min";
                                    }
                                } else {
                                    Disposable disposable = ScheduleCloseTimeManager.LIZJ;
                                    if (disposable != null) {
                                        disposable.dispose();
                                    }
                                    ScheduleCloseTimeManager.LJ = -1L;
                                    ScheduleCloseWidget scheduleCloseWidget4 = this.LIZ;
                                    scheduleCloseWidget4.getClass();
                                    IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
                                    if (iVSPlayerService != null && (iPlayerProgressServiceProvideVSProgressService = iVSPlayerService.provideVSProgressService(scheduleCloseWidget4.dataCenter)) != null) {
                                        iPlayerProgressServiceProvideVSProgressService.addProgressChangeListener(scheduleCloseWidget4.b);
                                    }
                                    ScheduleCloseWidget scheduleCloseWidget5 = this.LIZ;
                                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b329);
                                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                                    scheduleCloseWidget5.Jg(strLJJIII);
                                    ScheduleCloseTimeManager.LJFF = "until_the_episode";
                                }
                            } else {
                                this.LIZ.Ig();
                                Disposable disposable2 = ScheduleCloseTimeManager.LIZJ;
                                if (disposable2 != null) {
                                    disposable2.dispose();
                                }
                                ScheduleCloseTimeManager.LJ = -2L;
                                ScheduleCloseTimeManager.LJFF = "not_start";
                            }
                            C2359291HGy.LIZLLL().sendLog("timing_off_option_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("vs_timingoff_type", ScheduleCloseTimeManager.LJFF)), Room.class, C274780Aj3.class);
                        }
                    });
                    baseActionSheet.setMLifecycleCallback(new InterfaceC1409305Wu() { // from class: X.06k7
                        @Override // X.InterfaceC1409305Wu
                        public final void onDismiss() {
                        }

                        @Override // X.InterfaceC1409305Wu
                        public final void onShow() {
                            C2359291HGy.LIZLLL().sendLog("timing_off_option_show", null, Room.class, C274780Aj3.class);
                        }
                    });
                    Context context = this.context;
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                    baseActionSheet.show(supportFragmentManager, "ActionSheet");
                }
            }
        }
    }
}
