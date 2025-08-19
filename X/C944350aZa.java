package X;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService;
import com.bytedance.android.live.room.api.experience.service.ILiveExpOptService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

/* renamed from: X.0aZa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C944350aZa {
    public static final C944360aZb LIZLLL = new SettingKey<C944360aZb>() { // from class: X.0aZc
        {
            new C944360aZb();
            new C944360aZb();
        }
    }.getValue();
    public final CompositeDisposable LIZ = new CompositeDisposable();
    public C776830USo LIZIZ;
    public boolean LIZJ;

    public final void LIZ(RoomContext roomContext) {
        final Room value;
        Disposable disposableRegisterExpBizListener;
        InterfaceC1620900sAn sceneState;
        Disposable disposableRegisterExpBizListener2;
        InterfaceC1620900sAn sceneState2;
        InterfaceC1162204Zt<Room> room;
        C944360aZb c944360aZb = LIZLLL;
        if (!c944360aZb.LIZIZ() || this.LIZJ) {
            return;
        }
        this.LIZJ = true;
        if (roomContext != null && (room = roomContext.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        if (c944360aZb.LIZLLL()) {
            ILiveExpMiddlewareService iLiveExpMiddlewareService = (ILiveExpMiddlewareService) ServiceManager.getService(ILiveExpOptService.class);
            if (iLiveExpMiddlewareService != null && (sceneState2 = iLiveExpMiddlewareService.getSceneState(null, C1611160rv5.LJ)) != null && sceneState2.LIZ()) {
                RxBus.LIZJ().LIZ(new C944410aZg(false));
            }
            ILiveExpMiddlewareService iLiveExpMiddlewareService2 = (ILiveExpMiddlewareService) ServiceManager.getService(ILiveExpOptService.class);
            if (iLiveExpMiddlewareService2 != null && (disposableRegisterExpBizListener2 = iLiveExpMiddlewareService2.registerExpBizListener(C1611160rv5.LJ, new C06H6() { // from class: X.0aZf
                @Override // X.C06H6, X.InterfaceC1620800sAd
                public final boolean LIZ() {
                    RxBus.LIZJ().LIZ(new C944410aZg(true));
                    return super.LIZ();
                }

                @Override // X.C06H6, X.InterfaceC1620800sAd
                public final boolean LIZJ() {
                    RxBus.LIZJ().LIZ(new C944410aZg(false));
                    return super.LIZJ();
                }
            })) != null) {
                RxUtilKt.LIZIZ(disposableRegisterExpBizListener2, this.LIZ);
            }
        }
        if (c944360aZb.LIZJ() && value != null && value.isGameRoom() == 1) {
            ILiveExpMiddlewareService iLiveExpMiddlewareService3 = (ILiveExpMiddlewareService) ServiceManager.getService(ILiveExpOptService.class);
            if (iLiveExpMiddlewareService3 != null && (sceneState = iLiveExpMiddlewareService3.getSceneState(null, new C1611030rus() { // from class: X.0rv6
            })) != null && sceneState.LIZ()) {
                LIZIZ(value, true);
            }
            ILiveExpMiddlewareService iLiveExpMiddlewareService4 = (ILiveExpMiddlewareService) ServiceManager.getService(ILiveExpOptService.class);
            if (iLiveExpMiddlewareService4 != null && (disposableRegisterExpBizListener = iLiveExpMiddlewareService4.registerExpBizListener(new C1611030rus() { // from class: X.0rv6
            }, new C06H6() { // from class: X.0aZd
                @Override // X.C06H6, X.InterfaceC1620800sAd
                public final boolean LIZ() {
                    this.LIZ.LIZIZ(value, false);
                    return super.LIZ();
                }

                @Override // X.C06H6, X.InterfaceC1620800sAd
                public final boolean LIZJ() {
                    this.LIZ.LIZIZ(value, true);
                    return super.LIZJ();
                }
            })) != null) {
                RxUtilKt.LIZIZ(disposableRegisterExpBizListener, this.LIZ);
            }
        }
    }

    public final void LIZIZ(Room room, boolean z) {
        ILivePlayerClient iLivePlayerClientPlayer = LivePlatformPlayerManager.curRoomPlayer(room.getRoomId(), false).player();
        if (iLivePlayerClientPlayer != null) {
            if (z && iLivePlayerClientPlayer.isPlaying() && !iLivePlayerClientPlayer.isMute()) {
                this.LIZIZ = iLivePlayerClientPlayer.getDropFrameConfig();
                C944360aZb c944360aZb = LIZLLL;
                iLivePlayerClientPlayer.setDropFrame(1, c944360aZb.LIZ(), c944360aZb.LJ());
                return;
            }
            C776830USo c776830USo = this.LIZIZ;
            if (c776830USo == null) {
                return;
            }
            C776830USo dropFrameConfig = iLivePlayerClientPlayer.getDropFrameConfig();
            int i = c776830USo.LIZ;
            int i2 = dropFrameConfig.LIZ;
            if (i == i2 && c776830USo.LIZIZ == dropFrameConfig.LIZIZ) {
                return;
            }
            C944360aZb c944360aZb2 = LIZLLL;
            if (i2 != c944360aZb2.LIZ() || dropFrameConfig.LIZIZ != c944360aZb2.LJ()) {
                return;
            }
            iLivePlayerClientPlayer.setDropFrame(1, c776830USo.LIZ, c776830USo.LIZIZ);
        }
    }
}
