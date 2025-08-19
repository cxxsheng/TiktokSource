package X;

import com.bytedance.android.anniex.api.AnnieXApi;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.dsl.api.IDSLManagerService;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rwR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1612000rwR implements OnMessageListener, Observer<KVData> {
    public final InterfaceC1612240rwp a;
    public final CompositeDisposable b;
    public final IMessageManager c;
    public final boolean d;
    public final boolean e;

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public void onMessage(IMessage iMessage) {
    }

    public final DataCenter LIZ() {
        return this.a.getDataCenter();
    }

    public final IRoom LIZIZ() {
        DataCenter dataCenterLIZ = LIZ();
        if (dataCenterLIZ == null) {
            return null;
        }
        return (IRoom) dataCenterLIZ.get("data_room", (String) null);
    }

    public void LJ() {
        this.b.clear();
        IMessageManager iMessageManager = this.c;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        DataCenter dataCenterLIZ = LIZ();
        if (dataCenterLIZ != null) {
            dataCenterLIZ.removeObserver(this);
        }
    }

    public final boolean LIZJ() {
        if (!DataCenterMiddlewareExKt.isMiddlewareBroadcastVideo(LIZ()) && !DataCenterMiddlewareExKt.isMiddlewareBroadcastAudio(LIZ()) && !DataCenterMiddlewareExKt.LIZIZ(LIZ()) && !DataCenterMiddlewareExKt.LIZ(LIZ()) && !((IMiddlewareRoomService) ServiceManager.LJIIJ(IMiddlewareRoomService.class)).isNewFeedStyle(LIZ())) {
            return false;
        }
        return true;
    }

    public final boolean LIZLLL() {
        if (!LJI()) {
            if (((IMiddlewareRoomService) ServiceManager.LJIIJ(IMiddlewareRoomService.class)).isNewFeedStyle(LIZ()) || ((IMiddlewareRoomService) ServiceManager.LJIIJ(IMiddlewareRoomService.class)).isNewStyleForTTLite(LIZ())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LJI() {
        if (!DataCenterMiddlewareExKt.isMiddlewareBroadcastVideo(LIZ()) && !DataCenterMiddlewareExKt.LIZIZ(LIZ()) && !DataCenterMiddlewareExKt.isMiddlewareBroadcastAudio(LIZ()) && !DataCenterMiddlewareExKt.LIZ(LIZ())) {
            return false;
        }
        return true;
    }

    public final void LJFF() {
        IBaseUser owner;
        Integer value;
        IRoom iRoomLIZIZ = LIZIZ();
        if (iRoomLIZIZ != null && (owner = iRoomLIZIZ.getOwner()) != null) {
            UserProfileEvent userProfileEvent = new UserProfileEvent(owner.getIdString());
            userProfileEvent.mSource = "anchor_profile";
            userProfileEvent.setClickUserPosition("live_open_top_left_anchor");
            userProfileEvent.setReportType("data_card_anchor");
            userProfileEvent.setExtraFollowParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.PROFILE_USER_INFO));
            if (owner.getBorder() != null && ((C0AXZ) owner.getBorder()).LIZIZ() != null) {
                userProfileEvent.wearId = ((C0AXZ) owner.getBorder()).LIZIZ();
            }
            RxBus.LIZJ().LIZ(userProfileEvent);
            ((IMiddlewareRoomService) ServiceManager.LJIIJ(IMiddlewareRoomService.class)).userInfoAutoAntiDeterioration();
            Integer value2 = C0BZU.LIZ.getValue();
            if (value2 != null && value2.intValue() == 2 && (value = C1612010rwS.LIZ.getValue()) != null && value.intValue() == 1) {
                String str = C787120UnT.LIZ;
                Intrinsics.checkNotNull(str);
                C2323751Fqs c2323751Fqs = new C2323751Fqs("shop_card_slice", str);
                IDSLManagerService iDSLManagerService = (IDSLManagerService) ServiceManager.getService(IDSLManagerService.class);
                if (iDSLManagerService != null && !iDSLManagerService.hasLocalGlobalCache(c2323751Fqs)) {
                    ALogger.i("Live_LynxAir", "start preload.");
                    AnnieXApi.INSTANCE.preloadTemplate(str, false, null);
                }
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
    }

    public AbstractC1612000rwR(InterfaceC1612240rwp userInfoAbility) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        Boolean bool;
        Boolean bool2;
        Intrinsics.checkNotNullParameter(userInfoAbility, "userInfoAbility");
        this.a = userInfoAbility;
        this.b = new CompositeDisposable();
        DataCenter dataCenterLIZ = LIZ();
        this.c = dataCenterLIZ != null ? (IMessageManager) dataCenterLIZ.get("data_message_manager", (String) null) : null;
        DataCenter dataCenterLIZ2 = LIZ();
        if (dataCenterLIZ2 != null && (bool2 = (Boolean) dataCenterLIZ2.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool2.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.d = zBooleanValue;
        DataCenter dataCenterLIZ3 = LIZ();
        if (dataCenterLIZ3 != null && (bool = (Boolean) dataCenterLIZ3.get("data_is_portrait", (String) Boolean.TRUE)) != null) {
            zBooleanValue2 = bool.booleanValue();
        } else {
            zBooleanValue2 = true;
        }
        this.e = zBooleanValue2;
    }
}
