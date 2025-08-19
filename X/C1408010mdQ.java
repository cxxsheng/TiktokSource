package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.core.verify.api.ZhimaVerifyApi;
import com.bytedance.android.live.core.verify.responbean.CertificationSubmit;
import com.bytedance.android.live.core.verify.utils.IdentityVerifyUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.ILiveSDKService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mdQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1408010mdQ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activityLIZ = C1295704vQ.LIZ(context);
        Bundle bundle = new Bundle();
        bundle.putString("enter_from", "safety");
        ((ILiveSDKService) ServiceManager.LJIIJ(ILiveSDKService.class)).handleRealNameConflictWithoutDialog(activityLIZ, 111, null, bundle);
    }

    public static void LIZ(Activity activity) {
        String secUserId;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Bundle bundle = new Bundle();
        bundle.putString("enter_from", "minor");
        bundle.putString("request_page", "live_detail");
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && iUserService.user().isLogin()) {
            secUserId = iUserService.user().getSecUserId(iUserService.user().getCurrentUserIdStr());
        } else {
            secUserId = null;
        }
        IdentityVerifyUtil.LJIILJJIL(activity, bundle, null, new InterfaceC1407830md8() { // from class: X.0md6
            @Override // X.InterfaceC1407830md8
            public final Observable<C941030aUE<CertificationSubmit>> onGetZhiMaSubmit(Map<String, String> map) {
                HashMap map2 = new HashMap();
                map2.put(Scene.SCENE_SERVICE, ProfileManager.VERSION);
                map2.putAll(map);
                return ((ZhimaVerifyApi) LiveClient.get().getService(ZhimaVerifyApi.class)).getCertificationCommonSubmit(map2);
            }
        }, new InterfaceC1408120mdb() { // from class: X.08Hi
            @Override // X.InterfaceC1408120mdb
            public final void onVerify(boolean z, Map<String, Object> map) {
            }
        }, "recharge", secUserId, false);
    }
}
