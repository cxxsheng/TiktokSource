package X;

import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.model.IBtmModel;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.android.ecom.bcm.track.api.p007const.AppendScene;
import com.bytedance.android.ecom.bcm.track.impl.setting.Setting;
import com.bytedance.android.ecom.bcm.track.impl.util.ChainUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import org.json.JSONObject;

/* renamed from: X.1EzL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2303521EzL extends AbstractC2303671Eza implements C0O6P {
    public final int[][] LIZ = {new int[]{0, 1, 0, 0}, new int[]{0, 1, 2, 3}, new int[]{2, 2, 2, 2}, new int[]{0, 1, 2, 0}};

    @Override // X.C0O6P
    public final int LIZIZ() {
        return 2;
    }

    @Override // X.C0O6P
    public final int[][] LIZLLL() {
        return this.LIZ;
    }

    @Override // X.C0O6P
    public final int LIZJ(BcmRawChain.Item item) {
        String pageId;
        if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJIIZ() == 1) {
            pageId = BtmExtKt.getBtmABC0D0(item.getBtm());
        } else {
            pageId = item.getPageId();
        }
        if (pageId == null) {
            return 0;
        }
        switch (pageId.hashCode()) {
            case -1534073227:
                if (!pageId.equals("a1128.b3295.c0.d0")) {
                    return 0;
                }
                return 2;
            case -436516321:
                if (!pageId.equals("a1128.b7947.c0.d0")) {
                    return 0;
                }
                ChainUtils.LIZ.getClass();
                if (!ChainUtils.LJFF(item)) {
                    return 0;
                }
                return 2;
            case 1314723808:
                if (pageId.equals("a1.b6388.c0.d0")) {
                    return 1;
                }
                return 0;
            case 1876640078:
                if (!pageId.equals("a1.b0715.c0.d0")) {
                    return 0;
                }
                return 3;
            default:
                return 0;
        }
    }

    @Override // X.AbstractC2303671Eza, X.InterfaceC2303681Ezb
    public final void LIZ(IBtmModel iBtmModel, C2303641EzX c2303641EzX, AppendScene appendScene) {
        JSONObject jSONObjectPutOpt;
        BcmParams page;
        JSONObject jSONObject;
        if (Setting.LIZ.LJIIIZ().LIZ() != 1) {
            return;
        }
        ChainUtils chainUtils = ChainUtils.LIZ;
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf("live_guide_mall");
        chainUtils.getClass();
        BcmRawChain bcmRawChainLIZ = ChainUtils.LIZ(iBtmModel, listListOf, 20);
        if (bcmRawChainLIZ == null) {
            return;
        }
        try {
            C0O6Q c0o6qLIZ = C0O6O.LIZ(this, bcmRawChainLIZ.getList());
            BcmRawChain.Item item = c0o6qLIZ.LIZ;
            if (item != null) {
                BcmRawChain.Item.Content content = item.getContent();
                if (content != null && (page = content.getPage()) != null && (jSONObject = page.toJSONObject()) != null) {
                    jSONObjectPutOpt = jSONObject.putOpt("chain_length", Integer.valueOf(c0o6qLIZ.LIZIZ - 1));
                } else {
                    jSONObjectPutOpt = null;
                }
                c2303641EzX.LIZIZ(jSONObjectPutOpt, "mall_recommend_info");
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.bc.tr.im.ma.LiveGuideMall", "appendEntranceInfo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
