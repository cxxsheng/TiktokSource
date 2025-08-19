package com.bytedance.android.livesdk.chatroom.room.business.live_ad;

import X.C04YG;
import X.C0APP;
import X.C1637570sbg;
import X.C945080aal;
import X.InterfaceC1162304Zu;
import X.InterfaceC1702406ep;
import X.InterfaceC1702506eq;
import Y.AConsumerS119S0100000_32;
import android.graphics.Bitmap;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.message.model.VSBusinessConfigureMessage;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.EnterExtra;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessBarrageConfigure;
import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessConfigure;
import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessResourceConfigure;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS60S1300000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RoomBusinessObserver implements IRoomLifecycleObserver, OnMessageListener {
    public final RoomSession a;
    public C0APP b;
    public BusinessConfigure c;
    public CompositeDisposable d;
    public long e;
    public IMessageManager f;
    public final String g;

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final String businessTypeV2() {
        return "BusinessConfigure";
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.IEnvData
    public final Map<String, Object> getEnvData() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final Map<String, Object> getPropertyParams() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return null;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver, com.bytedance.android.logsdk.collect.data.ITrackData
    public final boolean isIgnored() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onOrientationChangeV2(int i) {
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomBackgroundV2() {
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPrepareV2() {
    }

    public final void LIZJ() {
        C0APP c0app = this.b;
        if (c0app == null) {
            Intrinsics.throwUninitializedPropertyAccessException("businessConfigureData");
            c0app = null;
        }
        ArrayList arrayList = (ArrayList) c0app.LIZ;
        if (arrayList.isEmpty()) {
            this.c = null;
            return;
        }
        BusinessConfigure businessConfigure = (BusinessConfigure) arrayList.remove(0);
        if (businessConfigure.resourceConfig == null) {
            LIZJ();
            return;
        }
        BusinessConfigure businessConfigure2 = this.c;
        if (businessConfigure2 != null) {
            long j = businessConfigure2.delayMills;
            if (j > 0) {
                businessConfigure.remainDelayMills = businessConfigure.delayMills - j;
            }
        }
        this.c = businessConfigure;
        long j2 = businessConfigure.remainDelayMills;
        if (j2 > 0) {
            RxUtilKt.LIZIZ(Observable.timer(j2, TimeUnit.MILLISECONDS).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, businessConfigure, 47), 118)), this.d);
        } else {
            LIZIZ(businessConfigure);
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomPreloadV2(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
    }

    public RoomBusinessObserver(RoomSession roomSession) {
        Intrinsics.checkNotNullParameter(roomSession, "roomSession");
        this.a = roomSession;
        this.d = new CompositeDisposable();
        this.g = "";
    }

    public final void LJ(BusinessConfigure businessConfigure) {
        BusinessBarrageConfigure businessBarrageConfigure;
        BusinessResourceConfigure businessResourceConfigure = businessConfigure.resourceConfig;
        if (businessResourceConfigure != null && (businessBarrageConfigure = businessResourceConfigure.barrageConfig) != null && businessBarrageConfigure.b && businessBarrageConfigure.d && businessBarrageConfigure.isJumpIconReady()) {
            LIZLLL(businessConfigure);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        VSBusinessConfigureMessage vSBusinessConfigureMessage;
        BusinessConfigure businessConfigure;
        if ((iMessage instanceof VSBusinessConfigureMessage) && (vSBusinessConfigureMessage = (VSBusinessConfigureMessage) iMessage) != null && (businessConfigure = vSBusinessConfigureMessage.b) != null) {
            businessConfigure.expectedShowTS = System.currentTimeMillis();
            LIZIZ(businessConfigure);
        }
    }

    public final void LIZLLL(BusinessConfigure businessConfigure) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        LiveData liveData;
        businessConfigure.expectedShowTS = System.currentTimeMillis();
        C0APP c0app = null;
        if (businessConfigure.businessType == 3) {
            C0APP c0app2 = this.b;
            if (c0app2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("businessConfigureData");
            } else {
                c0app = c0app2;
            }
            c0app.LIZJ.addLast(businessConfigure);
        } else {
            C0APP c0app3 = this.b;
            if (c0app3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("businessConfigureData");
            } else {
                c0app = c0app3;
            }
            c0app.LIZIZ.addLast(businessConfigure);
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.a.LJI, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) roomContextLIZLLL.t4.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[88])) != null && (liveData = (LiveData) interfaceC1162304Zu.getValue()) != null) {
            liveData.postValue(Boolean.TRUE);
        }
        LIZJ();
    }

    public final void LIZIZ(BusinessConfigure businessConfigure) {
        BusinessBarrageConfigure businessBarrageConfigure;
        IImageModel jumpIcon;
        ImageModel imageModel;
        BusinessBarrageConfigure businessBarrageConfigure2;
        BusinessBarrageConfigure businessBarrageConfigure3;
        IImageModel jumpIcon2;
        BusinessBarrageConfigure businessBarrageConfigure4;
        IImageModel iImageModel;
        BusinessBarrageConfigure businessBarrageConfigure5;
        IImageModel iImageModel2;
        long j = businessConfigure.businessType;
        ImageModel imageModel2 = null;
        if (j == 2) {
            BusinessResourceConfigure businessResourceConfigure = businessConfigure.resourceConfig;
            if (businessResourceConfigure != null && (businessBarrageConfigure5 = businessResourceConfigure.barrageConfig) != null && (iImageModel2 = businessBarrageConfigure5.h) != null) {
                imageModel = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, iImageModel2);
            } else {
                imageModel = null;
            }
            LIZ(imageModel, "logo", new ALambdaS505S0200000_32(businessConfigure, this, 43));
            BusinessResourceConfigure businessResourceConfigure2 = businessConfigure.resourceConfig;
            if (businessResourceConfigure2 != null && (businessBarrageConfigure4 = businessResourceConfigure2.barrageConfig) != null && (iImageModel = businessBarrageConfigure4.f6982m) != null) {
                imageModel2 = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, iImageModel);
            }
            LIZ(imageModel2, "tail", new ALambdaS505S0200000_32(businessConfigure, this, 44));
            BusinessResourceConfigure businessResourceConfigure3 = businessConfigure.resourceConfig;
            if (businessResourceConfigure3 != null && (businessBarrageConfigure3 = businessResourceConfigure3.barrageConfig) != null && (jumpIcon2 = businessBarrageConfigure3.getJumpIcon()) != null && jumpIcon2.isValid()) {
                LIZ((ImageModel) ModelUtilsKt.LIZ(ImageModel.class, jumpIcon2), "jumpIcon", new ALambdaS505S0200000_32(businessConfigure, this, 45));
                return;
            }
            BusinessResourceConfigure businessResourceConfigure4 = businessConfigure.resourceConfig;
            if (businessResourceConfigure4 != null && (businessBarrageConfigure2 = businessResourceConfigure4.barrageConfig) != null) {
                businessBarrageConfigure2.setJumpIconReady(true);
            }
            LJ(businessConfigure);
            return;
        }
        if (j == 1) {
            BusinessResourceConfigure businessResourceConfigure5 = businessConfigure.resourceConfig;
            if (businessResourceConfigure5 != null && (businessBarrageConfigure = businessResourceConfigure5.barrageConfig) != null && (jumpIcon = businessBarrageConfigure.getJumpIcon()) != null && jumpIcon.isValid()) {
                LIZ((ImageModel) ModelUtilsKt.LIZ(ImageModel.class, jumpIcon), "jumpIcon", new ALambdaS505S0200000_32(businessConfigure, this, 46));
                return;
            } else {
                LIZLLL(businessConfigure);
                return;
            }
        }
        if (j != 3) {
            return;
        }
        LIZLLL(businessConfigure);
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomEnterV2(Room roomInterface, EnterExtra enterExtra) {
        long roomId;
        ArrayList arrayList;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        InterfaceC1702506eq interfaceC1702506eq;
        EpisodeExtraInfo episodeExtraInfo;
        List<BusinessConfigure> list;
        Intrinsics.checkNotNullParameter(roomInterface, "roomInterface");
        Intrinsics.checkNotNullParameter(enterExtra, "enterExtra");
        this.d = new CompositeDisposable();
        Room room = (Room) ModelXCastToKt.toModel(roomInterface);
        if (room != null) {
            roomId = room.getRoomId();
        } else {
            roomId = 0;
        }
        this.e = roomId;
        IMessageManager value = null;
        if (room != null && (episodeExtraInfo = room.episodeExtra) != null && (list = episodeExtraInfo.businessConfigure) != null) {
            arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Object objLIZ = ModelUtilsKt.LIZ(BusinessConfigure.class, it.next());
                if (objLIZ != null) {
                    arrayList.add(objLIZ);
                }
            }
        } else {
            arrayList = null;
        }
        this.b = new C0APP(arrayList);
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, this.a.LJI, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1702506eq = (InterfaceC1702506eq) roomContextLIZLLL.P8.LIZ(roomContextLIZLLL, RoomContext.S9[15])) != null) {
            C0APP c0app = this.b;
            if (c0app == null) {
                Intrinsics.throwUninitializedPropertyAccessException("businessConfigureData");
                c0app = null;
            }
            interfaceC1702506eq.LIZLLL(c0app);
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, this.a.LJI, 0L, 2);
        if (roomContextLIZLLL2 != null && (interfaceC1702406epLJIIL = roomContextLIZLLL2.LJIIL()) != null) {
            value = interfaceC1702406epLJIIL.getValue();
        }
        this.f = value;
        if (value != null) {
            value.addMessageListener(MessageType.VS_BUSINESS_CONFIGURE_MESSAGE.getIntType(), this);
        }
        LIZJ();
    }

    public final void LIZ(ImageModel imageModel, String str, Function1<? super Bitmap, Unit> function1) {
        if (imageModel != null) {
            Observable<Bitmap> observableLJIIJ = LiveImageUtils.LJIIJ(imageModel);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(observableLJIIJ.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, (RoomBusinessObserver) function1, (Function1<? super Bitmap, Unit>) 42), 118), new AConsumerS119S0100000_32((Function1) new ALambdaS60S1300000_32(this, (RoomBusinessObserver) str, (String) imageModel, (ImageModel) function1, (Function1<? super Bitmap, Unit>) 0), 118)), this.d);
        }
    }

    @Override // com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver
    public final void onRoomExitV2(long j, String userId, boolean z, Room room, RoomError error, EndReason reason) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(reason, "reason");
        IMessageManager iMessageManager = this.f;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        this.f = null;
        this.d.dispose();
    }
}
