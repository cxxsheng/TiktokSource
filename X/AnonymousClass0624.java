package X;

import Y.AConsumerS91S0100000_3;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.broadcast.interact.AnchorPortraitInteractionFragment;
import com.bytedance.android.livesdk.chatroom.room.business.interact.IRoomEnterDegradeHelper;
import com.bytedance.android.livesdk.chatroom.viewmodule.LiveCommerceTipsWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.shortterm.PopularCardIconModel;
import com.bytedance.android.livesdk.chatroom.widget.degrade.LiveAnchorPerformanceStrategyTask;
import com.bytedance.android.livesdk.notification.AudioLiveNotificationManager;
import com.bytedance.android.livesdk.record.admin.AdminRecordManager;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.focus.IFocusContext;
import com.bytedance.android.livesdkapi.performance.IPerformanceStrategyManager;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.player.IAVPlayer;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0624, reason: invalid class name */
/* loaded from: classes34.dex */
public class AnonymousClass0624 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Function0 a;
    public final /* synthetic */ AnchorPortraitInteractionFragment b;

    @Override // java.lang.Runnable
    public final void run() {
        Lazy<AudioLiveNotificationManager> lazy = AudioLiveNotificationManager.LJFF;
        C1567405y9.LIZ();
        InterfaceC1588630rKk interfaceC1588630rKk = (InterfaceC1588630rKk) this.b.dataContext.Zm1().getValue();
        if (interfaceC1588630rKk != null) {
            interfaceC1588630rKk.wg0(new InterfaceC2350821GtR() { // from class: X.063C
                @Override // X.InterfaceC2350821GtR
                public final void LIZ() {
                    this.LIZ.b.mLiveStream.getLiveCore().startAudioPlayer();
                }

                @Override // X.InterfaceC2350821GtR
                public final C0P8U createPlayer() {
                    IAVPlayer iAVPlayerCreatePlayer;
                    InterfaceC639450Ovs interfaceC639450Ovs = this.LIZ.b.mLiveStream;
                    if (interfaceC639450Ovs != null && (iAVPlayerCreatePlayer = interfaceC639450Ovs.getLiveCore().createPlayer()) != null) {
                        return new C0P8U(iAVPlayerCreatePlayer);
                    }
                    return null;
                }
            });
        }
        RecyclableWidgetManager recyclableWidgetManager = this.b.mWidgetManager;
        C0WAJ c0waj = C1566205xx.LIZ;
        recyclableWidgetManager.vV(R.id.jx3, ((IBroadcastService) c0waj.LIZIZ(IBroadcastService.class)).getWidgetClass(1));
        if (this.b.isDylite() && !this.b.mRoom.isStar()) {
            this.b.stiFramework.tB(PopularCardIconModel.class);
        }
        this.b.mWidgetManager.load(new C1773106qE());
        this.b.mWidgetManager.load(new C063K());
        this.b.mWidgetManager.load(new C15976067f());
        if (LivePluginProperties.LIVE_FANS_GROUP.LIZ().booleanValue()) {
            this.b.mWidgetManager.EV(((IBroadcastService) c0waj.LIZIZ(IBroadcastService.class)).getWidgetClass(4), false, false);
        }
        AnchorPortraitInteractionFragment anchorPortraitInteractionFragment = this.b;
        if (anchorPortraitInteractionFragment.mLiveMode == LiveMode.THIRD_PARTY) {
            anchorPortraitInteractionFragment.loadLiveRecordToolbarButton();
        }
        if (!C062A.LIZ("broadcast_has_used_long_press") && C062A.LIZIZ() < 3 && C1952607e5.LJFF(this.b.mRoom, true) && C061H.LIZ.getValue().booleanValue()) {
            ((InterfaceC1419010mvA) Single.timer(C15841062a.LIZ.getValue().LIZ, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZLLL(this.b))).LIZ(new AConsumerS91S0100000_3(this, 100));
        }
        AnchorPortraitInteractionFragment anchorPortraitInteractionFragment2 = this.b;
        AdminRecordManager.LIZ(anchorPortraitInteractionFragment2.getActivity(), anchorPortraitInteractionFragment2.dataCenter);
        Gson gson = C937190aO2.LIZ;
        if (C063H.LIZJ(this.b.dataCenter)) {
            this.b.mWidgetManager.load(new LiveCommerceTipsWidget());
        }
        if (!C062U.LIZ.getValue().booleanValue() && this.b.getLiveMode() == LiveMode.VIDEO) {
            IFocusContext value = RoomContext.xo1(this.b.dataCenter).go1().getValue();
            InterfaceC639450Ovs interfaceC639450Ovs = this.b.mLiveStream;
            if (interfaceC639450Ovs != null && value != null) {
                InterfaceC637670Ot0 interfaceC637670Ot0LJFF = interfaceC639450Ovs.LJFF();
                if (value instanceof C639420Ovp) {
                    ((C639420Ovp) value).Zk1(interfaceC637670Ot0LJFF);
                }
            }
        }
        if ((this.b.getLiveMode() == LiveMode.VIDEO || this.b.getLiveMode() == LiveMode.MEDIA) && C062W.LIZ.getValue().booleanValue()) {
            AnchorPortraitInteractionFragment anchorPortraitInteractionFragment3 = this.b;
            LiveAnchorPerformanceStrategyTask liveAnchorPerformanceStrategyTask = new LiveAnchorPerformanceStrategyTask(anchorPortraitInteractionFragment3.compositeSubscription, anchorPortraitInteractionFragment3.dataCenter);
            liveAnchorPerformanceStrategyTask.LIZIZ = new InterfaceC15858062r() { // from class: X.062M
                @Override // X.InterfaceC15858062r
                public final void LIZ(int i, String str) {
                    InterfaceC639450Ovs interfaceC639450Ovs2 = this.LIZ.b.mLiveStream;
                    if (interfaceC639450Ovs2 != null) {
                        interfaceC639450Ovs2.a0(i, str);
                    }
                }
            };
            IPerformanceStrategyManager iPerformanceStrategyManager = (IPerformanceStrategyManager) ServiceManager.getService(IPerformanceStrategyManager.class);
            if (iPerformanceStrategyManager != null) {
                iPerformanceStrategyManager.registerPerformanceStrategyTask(100, liveAnchorPerformanceStrategyTask);
            }
        }
        this.b.getLiveMode();
        this.b.mWidgetManager.load(((IInteractService) ServiceManager.getService(IInteractService.class)).createLiveAwemePlayControlWidghet(this.b.getChildFragmentManager(), this.b.mLiveStream));
        IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        AnchorPortraitInteractionFragment anchorPortraitInteractionFragment4 = this.b;
        IRoomEnterDegradeHelper iRoomEnterDegradeHelperNewRoomEnterDegradeHelper = iRoomModuleService.newRoomEnterDegradeHelper(anchorPortraitInteractionFragment4.dataCenter, anchorPortraitInteractionFragment4.mRoom.getRoomId());
        if (iRoomEnterDegradeHelperNewRoomEnterDegradeHelper != null) {
            iRoomEnterDegradeHelperNewRoomEnterDegradeHelper.trigger();
        }
        this.b.loadAnchorBizPanel();
        this.a.invoke();
    }

    public AnonymousClass0624(AnchorPortraitInteractionFragment anchorPortraitInteractionFragment, Function0 function0) {
        this.b = anchorPortraitInteractionFragment;
        this.a = function0;
    }
}
