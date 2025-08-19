package X;

import android.app.Activity;
import android.app.Dialog;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.chain.IJoinCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.MediaFollowModel;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapphost.AppBrandLogger;

/* renamed from: X.0IyV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C488200IyV implements InterfaceC2162308Sk {
    public final /* synthetic */ BdpAppContext LIZ;
    public final /* synthetic */ Activity LIZIZ;
    public final /* synthetic */ C488240IyZ LIZJ;

    public final void LIZ() {
        final C488240IyZ c488240IyZ = this.LIZJ;
        final Activity activity = this.LIZIZ;
        final BdpAppContext bdpAppContext = this.LIZ;
        c488240IyZ.getClass();
        Chain<Object> chainCreate = Chain.create();
        chainCreate.runOnMain();
        Chain chainJoin = chainCreate.map((ICnCall<Object, N>) new ICnCall<Object, Object>() { // from class: X.0Iyd
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object obj, Flow flow) {
                C488240IyZ c488240IyZ2 = c488240IyZ;
                c488240IyZ2.LIZ = true;
                flow.put("dialogkey", c488240IyZ2.LIZIZ(activity, ResUtils.getString(R.string.__res_0x7f115ad8)));
                return null;
            }
        }).join((IJoinCall<N, N>) new IJoinCall() { // from class: X.0IfO
            @Override // com.bytedance.bdp.appbase.chain.IJoinCall
            public final Chain call(Object obj, Flow flow) {
                return new C476210IfA(bdpAppContext).requestMediaFollow();
            }
        });
        chainJoin.runOnMain();
        Chain map = chainJoin.map(new ICnCall<NetResult<MediaFollowModel>, NetResult<MediaFollowModel>>() { // from class: X.0IyX
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final NetResult<MediaFollowModel> call(NetResult<MediaFollowModel> netResult, Flow flow) {
                c488240IyZ.LIZ = false;
                Dialog dialog = (Dialog) flow.get("dialogkey");
                if (dialog != null && dialog.isShowing()) {
                    BdpPool.postMain(new RunnableC488320Iyh(dialog));
                }
                return netResult;
            }
        });
        map.runOnCPU();
        map.map(new ICnCall<NetResult<MediaFollowModel>, Object>() { // from class: X.0IyL
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(NetResult<MediaFollowModel> netResult, Flow flow) {
                NetResult<MediaFollowModel> netResult2 = netResult;
                MediaFollowModel mediaFollowModel = netResult2.data;
                if (mediaFollowModel != null) {
                    if (mediaFollowModel.data.followed == 1) {
                        AppBrandLogger.d("FollowMethodImpl", "has followed success");
                        c488240IyZ.LIZ(0, "followed success");
                        return null;
                    }
                    c488240IyZ.LIZ(2, "followed not success");
                    AppBrandLogger.d("FollowMethodImpl", "followed failed!");
                    return null;
                }
                ErrorInfo errorInfo = netResult2.errInfo;
                int i = errorInfo.errCode;
                if (i == DefLocalErrorCode.netNotAvailableError.code) {
                    c488240IyZ.LIZ(3, "no network");
                    return null;
                }
                if (i == DefLocalErrorCode.resultParseError.code) {
                    c488240IyZ.LIZ(2, "response json parse error");
                    return null;
                }
                if (errorInfo.isServerErrCode) {
                    c488240IyZ.LIZ(i + 20, errorInfo.msg);
                    return null;
                }
                c488240IyZ.LIZ(2, "response null");
                return null;
            }
        }).start();
        C488240IyZ c488240IyZ2 = this.LIZJ;
        BdpAppContext bdpAppContext2 = this.LIZ;
        c488240IyZ2.getClass();
        new C473260IaP("mp_follow_click", bdpAppContext2, null, null).LIZ();
    }

    public C488200IyV(C488240IyZ c488240IyZ, BdpAppContext bdpAppContext, Activity activity) {
        this.LIZJ = c488240IyZ;
        this.LIZ = bdpAppContext;
        this.LIZIZ = activity;
    }
}
