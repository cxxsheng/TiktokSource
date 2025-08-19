package X;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.netapi.base.NetResult;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SuffixMetaModel;
import com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaEntity;

/* renamed from: X.0J1F, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J1F implements ICnCall<NetResult<SuffixMetaModel>, C0J1R> {
    @Override // com.bytedance.bdp.appbase.chain.ICnCall
    public final C0J1R call(NetResult<SuffixMetaModel> netResult, Flow flow) {
        NetResult<SuffixMetaModel> netResult2 = netResult;
        SuffixMetaModel suffixMetaModel = netResult2.data;
        if (suffixMetaModel != null) {
            SuffixMetaEntity suffixMetaEntityLIZIZ = C0J1E.LIZIZ(suffixMetaModel.data);
            suffixMetaEntityLIZIZ.a = false;
            return new C0J1R(suffixMetaEntityLIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(netResult2.data.data));
        }
        return new C0J1R(netResult2.errInfo.msg);
    }
}
