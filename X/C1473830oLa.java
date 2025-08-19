package X;

import com.bytedance.android.live.broadcastgame.opengame.network.model.OpenPlatformRespExtra;
import com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod;
import com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.bdp.live.livecontainer.sonicgame.AuthCallback;
import com.bytedance.bdp.live.livecontainer.sonicgame.AuthResult;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0oLa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1473830oLa implements AuthCallback {
    public final /* synthetic */ C1473820oLZ LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ ExtraResponse<C1473990oLq, OpenPlatformRespExtra> LIZLLL;

    @Override // com.bytedance.bdp.live.livecontainer.sonicgame.AuthCallback
    public final void onFail(String errMsg) throws JSONException {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("auth fail, msg: ");
        sb.append(errMsg);
        C1465310o7q.LJ("GetUserInfoV2Method", StringBuilderCache.release(sb));
        this.LIZ.LJIILIIL(OpenApiErrorInfo.INTERNAL_ERROR, new Throwable(errMsg));
    }

    @Override // com.bytedance.bdp.live.livecontainer.sonicgame.AuthCallback
    public final void onDeny(List<AuthResult> result) throws JSONException {
        Intrinsics.checkNotNullParameter(result, "result");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("auth deny, result: ");
        sb.append(result.get(0).getAuthResult());
        C1465310o7q.LJFF("GetUserInfoV2Method", StringBuilderCache.release(sb));
        String authResult = result.get(0).getAuthResult();
        if (Intrinsics.areEqual(authResult, "sysDeny")) {
            C1473820oLZ c1473820oLZ = this.LIZ;
            c1473820oLZ.getClass();
            BaseOpenMethod.LJIILLIIL(c1473820oLZ, C1473820oLZ.LJIJ(result), OpenApiErrorInfo.AUTHORIZE_SYS_DENY);
        } else {
            if (!Intrinsics.areEqual(authResult, "userDeny")) {
                return;
            }
            C1473820oLZ c1473820oLZ2 = this.LIZ;
            c1473820oLZ2.getClass();
            BaseOpenMethod.LJIILLIIL(c1473820oLZ2, C1473820oLZ.LJIJ(result), OpenApiErrorInfo.AUTHORIZE_USER_DENY);
        }
    }

    @Override // com.bytedance.bdp.live.livecontainer.sonicgame.AuthCallback
    public final void onSuccess(List<AuthResult> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        C1465310o7q.LJFF("GetUserInfoV2Method", "auth success");
        JSONObject jSONObjectPut = new JSONObject().put("nickName", this.LIZIZ).put("avatarUrl", this.LIZJ).put("role", this.LIZLLL.LIZJ.LIZ.LIZLLL).put("openUID", this.LIZLLL.LIZJ.LIZ.LIZ);
        C1473820oLZ c1473820oLZ = this.LIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("userInfo", jSONObjectPut);
        c1473820oLZ.LJIIZILJ(jSONObject);
    }

    public C1473830oLa(C1473820oLZ c1473820oLZ, String str, String str2, ExtraResponse<C1473990oLq, OpenPlatformRespExtra> extraResponse) {
        this.LIZ = c1473820oLZ;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = extraResponse;
    }
}
