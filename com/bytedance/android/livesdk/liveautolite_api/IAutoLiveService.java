package com.bytedance.android.livesdk.liveautolite_api;

import X.C078W;
import android.view.ViewStub;
import com.bytedance.android.live.base.IService;
import com.bytedance.ies.sdk.widgets.Widget;

/* loaded from: classes49.dex */
public interface IAutoLiveService extends IService {

    public interface IRoomService {
        C078W getAutoToolbarBehavior(ViewStub viewStub);
    }

    public interface IStartService {
        String getAutoParams();

        Widget getLiveStartWidget();

        void inflateStartView(ViewStub viewStub);
    }

    IRoomService getRoomService();

    IStartService getStartService();
}
