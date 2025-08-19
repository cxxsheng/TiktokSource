package com.bytedance.android.livesdk.chatroom.room.engine;

import X.AbstractC919550Zva;
import X.C915080ZoN;
import X.C921380ZyX;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController;
import com.bytedance.android.livesdk.chatroom.room.RoomEnterInfo;
import com.bytedance.android.livesdk.chatroom.room.core.IPreEnterRoomManager;
import com.bytedance.android.livesdk.chatroom.room.core.config.LiveStartRoomOptUtils;
import com.bytedance.android.livesdk.chatroom.room.engine.PreEnterRoomManager;
import com.bytedance.android.livesdk.config.LIVE_PRE_ENTER_OPTIMIZE;
import com.bytedance.android.livesdk.config.LIVE_PRE_ENTER_ROOM_LOGIC_OPT;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import com.bytedance.android.livesdkapi.model.BackendItem;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PreEnterRoomManager implements IPreEnterRoomManager {
    public static final Lazy<PreEnterRoomManager> LJII = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS320S0000000_22.get$arr$(460));
    public IEnterRoomController LIZ;
    public IEnterRoomController.EnterListener LIZIZ;
    public IEnterRoomController LJ;
    public C921380ZyX LJFF;
    public final MutableLiveData<Room> LIZJ = new MutableLiveData<>();
    public final MutableLiveData<BackendGeneratedData> LIZLLL = new MutableLiveData<>();
    public final MutableLiveData<BackendGeneratedData> LJI = new MutableLiveData<>();

    @Override // com.bytedance.android.livesdk.chatroom.room.core.IPreEnterRoomManager
    public final MutableLiveData<BackendGeneratedData> getFeedViewStoreData() {
        return this.LJI;
    }

    @Override // com.bytedance.android.livesdk.chatroom.room.core.IPreEnterRoomManager
    public final void resetControllerForSession(long j) {
        IEnterRoomController iEnterRoomController = this.LJ;
        if (iEnterRoomController != null && j == iEnterRoomController.getRoomId()) {
            this.LJ = null;
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.room.core.IPreEnterRoomManager
    public final AbstractC919550Zva LIZ(long j) {
        boolean z;
        C921380ZyX c921380ZyX = this.LJFF;
        if (c921380ZyX != null && c921380ZyX.b == j) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.LJFF = null;
            return c921380ZyX;
        }
        this.LJFF = null;
        return null;
    }

    public final MutableLiveData<Room> LIZIZ(long j) {
        MutableLiveData<Room> mutableLiveData = this.LIZJ;
        Room value = mutableLiveData.getValue();
        if ((value != null && j == value.getRoomId()) || 0 != 0) {
            return mutableLiveData;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.room.core.IPreEnterRoomManager
    public final IEnterRoomController getCurPreEnterRoomController(long j) {
        IEnterRoomController iEnterRoomController = this.LIZ;
        if (iEnterRoomController != null && j == iEnterRoomController.getRoomId()) {
            return iEnterRoomController;
        }
        IEnterRoomController iEnterRoomController2 = this.LJ;
        if (iEnterRoomController2 == null || j != iEnterRoomController2.getRoomId()) {
            return null;
        }
        return iEnterRoomController2;
    }

    @Override // com.bytedance.android.livesdk.chatroom.room.core.IPreEnterRoomManager
    public final MutableLiveData<BackendGeneratedData> getPreEnterRoomBackendData(long j) {
        BackendGeneratedData value;
        MutableLiveData<BackendGeneratedData> mutableLiveData = this.LIZLLL;
        if (mutableLiveData == null || (value = mutableLiveData.getValue()) == null || j != value.roomId) {
            return null;
        }
        return mutableLiveData;
    }

    @Override // com.bytedance.android.livesdk.chatroom.room.core.IPreEnterRoomManager
    public final void removeSplitEnterData(long j) {
        Room value = this.LIZJ.getValue();
        if (value != null && value.getRoomId() == j) {
            this.LIZJ.setValue(null);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.room.core.IPreEnterRoomManager
    public final boolean preEnterRoom(long j, Bundle bundle) {
        int i;
        IEnterRoomController iEnterRoomControllerNewEnterRoomController;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (LiveStartRoomOptUtils.enablePreEnterRoom() && j > 0 && (i = bundle.getInt("live.intent.extra.ITEM_TYPE", 1)) != 25) {
            switch (i) {
                case 14:
                case 15:
                case 16:
                    break;
                default:
                    Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle);
                    if (enterLiveExtra != null) {
                        bundle.putString("enter_from_merge", enterLiveExtra.getString("enter_from_merge"));
                    }
                    Bundle enterLiveExtra2 = RoomBundleUtilsKt.getEnterLiveExtra(bundle);
                    if (enterLiveExtra2 != null) {
                        bundle.putString("enter_method", enterLiveExtra2.getString("enter_method"));
                    }
                    RoomEnterInfo roomEnterInfo = new RoomEnterInfo(bundle);
                    IEnterRoomController iEnterRoomController = this.LIZ;
                    if (iEnterRoomController != null && iEnterRoomController.getRoomId() == j) {
                        return false;
                    }
                    IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
                    if (iRoomModuleService != null) {
                        iEnterRoomControllerNewEnterRoomController = iRoomModuleService.newEnterRoomController(new IEnterRoomController.EnterListener() { // from class: X.0Zvk
                            @Override // com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController.EnterListener
                            public final void onEnterRoomInfo(Object obj) {
                            }

                            @Override // com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController.EnterListener
                            public final void onSplitEnterRoom(Room room) {
                                if (room == null) {
                                    return;
                                }
                                this.LIZ.LIZJ.setValue(room);
                            }

                            @Override // com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController.EnterListener
                            public final void onEnterSucceed(Object obj) {
                                if (!(obj instanceof C919820Zw1)) {
                                    return;
                                }
                                IEnterRoomController.EnterListener enterListener = this.LIZ.LIZIZ;
                                if (enterListener != null) {
                                    enterListener.onEnterSucceed(obj);
                                }
                                PreEnterRoomManager preEnterRoomManager = this.LIZ;
                                preEnterRoomManager.LIZIZ = null;
                                preEnterRoomManager.LIZ = null;
                            }

                            @Override // com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController.EnterListener
                            public final void onEnterFailed(int i2, String str, String str2, String str3) {
                                IEnterRoomController.EnterListener enterListener = this.LIZ.LIZIZ;
                                if (enterListener != null) {
                                    enterListener.onEnterFailed(i2, str, str2, str3);
                                }
                                PreEnterRoomManager preEnterRoomManager = this.LIZ;
                                preEnterRoomManager.LIZIZ = null;
                                preEnterRoomManager.LIZ = null;
                            }
                        }, j, "", roomEnterInfo, null);
                    } else {
                        iEnterRoomControllerNewEnterRoomController = null;
                    }
                    if (LIVE_PRE_ENTER_ROOM_LOGIC_OPT.INSTANCE.getValue().booleanValue()) {
                        this.LIZIZ = null;
                        this.LIZ = null;
                    }
                    this.LIZ = iEnterRoomControllerNewEnterRoomController;
                    Integer value = LIVE_PRE_ENTER_OPTIMIZE.INSTANCE.getValue();
                    if (value != null && value.intValue() == 1) {
                        this.LJ = iEnterRoomControllerNewEnterRoomController;
                    }
                    ALogger.d("BackendTask:", "点击预进房任务preEnterRoom");
                    if (iEnterRoomControllerNewEnterRoomController != null) {
                        iEnterRoomControllerNewEnterRoomController.start(false);
                    }
                    SettingKey<C915080ZoN> settingKey = LiveInfraSettingKeys.LIVE_BACKEND_TASK_CONFIG;
                    if (!settingKey.getValue().LIZJ()) {
                        if (iEnterRoomControllerNewEnterRoomController != null) {
                            iEnterRoomControllerNewEnterRoomController.LIZ();
                        }
                    } else if (settingKey.getValue().LIZ()) {
                        C921380ZyX c921380ZyX = new C921380ZyX(j, roomEnterInfo);
                        this.LJFF = c921380ZyX;
                        c921380ZyX.LIZLLL();
                        return true;
                    }
                    return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.room.core.IPreEnterRoomManager
    public final <T> void setFeedViewStoreData(long j, T t2, Class<T> responseType) {
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        if (this.LJI.getValue() == null) {
            this.LJI.setValue(new BackendGeneratedData());
        }
        BackendItem backendItem = new BackendItem(j, t2);
        BackendGeneratedData value = this.LJI.getValue();
        if (value != null) {
            value.setBackendItem(responseType, backendItem);
        }
    }
}
