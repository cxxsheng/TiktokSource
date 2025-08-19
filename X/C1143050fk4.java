package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.goldbooster_api.DefaultAdCommentServiceImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IRewardedAdCommentService;
import com.ss.android.ugc.aweme.rewarded_ad.listener.RewardedVideoAdListener;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0fk4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1143050fk4 implements RewardedVideoAdListener {
    @Override // com.ss.android.ugc.aweme.rewarded_ad.listener.RewardedVideoAdListener
    public final void onError(int i, String str, JSONObject jSONObject) {
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.listener.RewardedVideoAdListener
    public final void onSuccess() {
    }

    @Override // com.ss.android.ugc.aweme.rewarded_ad.listener.RewardedVideoAdListener
    public final void onComplete(int i, int i2, int i3) {
        if (i >= i2) {
            IRewardedAdCommentService iRewardedAdCommentServiceLJII = DefaultAdCommentServiceImpl.LJII();
            if (!Intrinsics.areEqual((Object) null, "surprise_box")) {
                if (iRewardedAdCommentServiceLJII != null) {
                    iRewardedAdCommentServiceLJII.LIZJ();
                    return;
                }
                return;
            }
            AppContextManager.INSTANCE.getApplicationContext();
            throw null;
        }
    }
}
