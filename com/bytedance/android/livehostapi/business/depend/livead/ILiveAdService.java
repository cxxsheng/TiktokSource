package com.bytedance.android.livehostapi.business.depend.livead;

import X.C1461040o0x;
import X.C1461060o0z;
import X.C1461070o10;
import X.C293360BVb;
import X.InterfaceC1414720moF;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import org.json.JSONObject;

@ServiceLookup("com.bytedance.android.livesdk.livead.LiveAdServiceImpl")
/* loaded from: classes25.dex */
public interface ILiveAdService extends IService {
    boolean canShowLiveAdCardWindow();

    boolean canShowLiveAdLandingPageDialogFragment();

    void clearAdParamsInLiveContainer();

    Disposable commitCardRemove(C1461060o0z c1461060o0z, InterfaceC1414720moF<C293360BVb> interfaceC1414720moF);

    Disposable getCardCount(C1461070o10 c1461070o10, InterfaceC1414720moF<C1461040o0x> interfaceC1414720moF);

    JSONObject getCurrentRoomInfo(FragmentActivity fragmentActivity);

    HashMap<String, String> initLiveParamsBeforeOpenMiniApp();

    void putAdParamsToLiveContainer(JSONObject jSONObject, String str, String str2);

    void updateCurrentRoomInfo(FragmentActivity fragmentActivity, String str, Object obj);
}
