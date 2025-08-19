package com.bytedance.android.livehostapi.business.depend.livead;

import X.C0BVS;
import X.C0BVT;
import X.C1461050o0y;
import X.C1HOL;
import X.C1HOM;
import X.C1HON;
import X.C1HOO;
import X.C2331661G8r;
import X.C2331671G8s;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livehostapi.business.depend.livead.model.StampSensitiveResponse;
import io.reactivex.disposables.Disposable;
import java.util.Map;

@ServiceLookup("com.bytedance.android.livesdk.livead.LiveMiniAppService")
/* loaded from: classes48.dex */
public interface ILiveMiniAppService extends IMiddlewareLiveMiniAppService {
    void changeLiveStreamStatus(int i);

    Disposable checkSensitiveTitle(Integer num, String str, C1HOO<StampSensitiveResponse> c1hoo);

    void closeFloatWindow();

    Disposable deleteStamp(C2331661G8r c2331661G8r, C1HOO<C0BVS> c1hoo);

    Map<String, String> getCurrentRoomInfo();

    Disposable hasChangeCoverAuth(C1HOO<C0BVT> c1hoo);

    Disposable saveStamp(C2331671G8s c2331671G8s, C1HOO<Object> c1hoo);

    Disposable searchStamp(C1HON c1hon, C1HOO<Object> c1hoo);

    Disposable selectStamp(C1HOL c1hol, C1HOO<Object> c1hoo);

    void setMiniAppActivityStatue(boolean z);

    boolean supportMiniApp();

    void updateCommerceCount(int i);

    Disposable updateStamp(C1HOM c1hom, C1HOO<C0BVS> c1hoo);

    Disposable uploadImage(String str, C1HOO<C1461050o0y> c1hoo);
}
