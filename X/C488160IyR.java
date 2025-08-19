package X;

import android.app.Activity;
import android.app.Dialog;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.chain.IJoinCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.netapi.base.DefLocalErrorCode;
import com.bytedance.bdp.appbase.netapi.base.ErrorInfo;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.event.Event;

/* renamed from: X.0IyR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C488160IyR implements InterfaceC2162208Sj {
    public final /* synthetic */ BdpAppContext LIZ;
    public final /* synthetic */ Activity LIZIZ;
    public final /* synthetic */ C488130IyO LIZJ;

    public final void LIZ() {
        final C488130IyO c488130IyO = this.LIZJ;
        final Activity activity = this.LIZIZ;
        final BdpAppContext bdpAppContext = this.LIZ;
        c488130IyO.getClass();
        Chain<Object> chainCreate = Chain.create();
        chainCreate.runOnMain();
        Chain chainJoin = chainCreate.map((ICnCall<Object, N>) new ICnCall<Object, Object>() { // from class: X.0Iya
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object obj, Flow flow) {
                C488130IyO c488130IyO2 = c488130IyO;
                c488130IyO2.LIZ = true;
                flow.put("dialogKey2", c488130IyO2.LIZIZ(activity, ResUtils.getString(R.string.__res_0x7f115ad8)));
                return null;
            }
        }).join((IJoinCall<N, N>) new IJoinCall<Object, NetResult<C475690IeK>>() { // from class: X.0If9
            @Override // com.bytedance.bdp.appbase.chain.IJoinCall
            public final Chain<NetResult<C475690IeK>> call(Object obj, Flow flow) {
                return new C476180If7(bdpAppContext).requestMediaFollow();
            }
        });
        chainJoin.runOnMain();
        Chain map = chainJoin.map(new ICnCall<NetResult<C475690IeK>, NetResult<C475690IeK>>() { // from class: X.0IyQ
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final NetResult<C475690IeK> call(NetResult<C475690IeK> netResult, Flow flow) {
                c488130IyO.LIZ = false;
                Dialog dialog = (Dialog) flow.get("dialogKey2");
                if (dialog != null && dialog.isShowing()) {
                    BdpPool.postMain(new RunnableC488310Iyg(dialog));
                }
                return netResult;
            }
        });
        map.runOnIO();
        map.map(new ICnCall<NetResult<C475690IeK>, Object>() { // from class: X.0IyK
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(NetResult<C475690IeK> netResult, Flow flow) {
                NetResult<C475690IeK> netResult2 = netResult;
                C475690IeK c475690IeK = netResult2.data;
                if (c475690IeK != null) {
                    if (c475690IeK.LIZ.LIZ == 1) {
                        if (DebugUtil.DEBUGLOG) {
                            BdpLogger.d("FollowMethodImpl", "has followed success");
                        }
                        c488130IyO.LIZ(0, "followed success");
                        return null;
                    }
                    c488130IyO.LIZ(2, "followed not success");
                    if (!DebugUtil.DEBUGLOG) {
                        return null;
                    }
                    BdpLogger.d("FollowMethodImpl", "followed failed!");
                    return null;
                }
                ErrorInfo errorInfo = netResult2.errInfo;
                int i = errorInfo.errCode;
                if (i == DefLocalErrorCode.netNotAvailableError.code) {
                    c488130IyO.LIZ(3, "no network");
                    return null;
                }
                if (i == DefLocalErrorCode.resultParseError.code) {
                    c488130IyO.LIZ(2, "response json parse error");
                    return null;
                }
                if (errorInfo.isServerErrCode) {
                    c488130IyO.LIZ(i + 20, errorInfo.msg);
                    return null;
                }
                c488130IyO.LIZ(2, "response null");
                return null;
            }
        }).start(null);
        C488130IyO c488130IyO2 = this.LIZJ;
        BdpAppContext bdpAppContext2 = this.LIZ;
        c488130IyO2.getClass();
        Event.builder("mp_follow_click", bdpAppContext2, null, null).flush();
    }

    public C488160IyR(C488130IyO c488130IyO, BdpAppContext bdpAppContext, Activity activity) {
        this.LIZJ = c488130IyO;
        this.LIZ = bdpAppContext;
        this.LIZIZ = activity;
    }
}
