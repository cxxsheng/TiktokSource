package com.bytedance.android.live.user.api;

import X.C07A5;
import X.C07AT;
import X.C1627510sLS;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Single;

@ServiceLookup("com.bytedance.android.live.user.UserServiceV2")
/* loaded from: classes34.dex */
public interface IUserServiceV2 extends IService {
    public static final C07AT Companion = new Object() { // from class: X.07AT
    };

    C07A5 createUserContext(DataCenter dataCenter, C1627510sLS c1627510sLS);

    IRoom getRoomFromStaticRoomContext();

    C07A5 getUserContext(long j);

    C07A5 getUserContext(DataCenter dataCenter);

    LayerDescriptor<? extends LayerContext> getUserServiceWidgetDescriptor();

    Single<? extends IBaseUser> updateCurrentUser(DataCenter dataCenter, String str);
}
