package X;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.minigame.merge.appbase.base.utils.NativeDimenUtil;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.1CDB, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CDB extends C1CD2 implements InterfaceC2230921CDf {
    public boolean c;
    public final HashMap<String, C1CDA> d;
    public final List<InterfaceC2230871CDa> e;

    public final void LJFF(GameAdModel gameAdModel) {
        if (gameAdModel == null) {
            return;
        }
        BdpLogger.d("G_Ad.Banner.Impl", "onBannerAdStateChange: resize", "adUnitId", gameAdModel.adUnitId, "width", Integer.valueOf(gameAdModel.width), "height", Integer.valueOf(gameAdModel.height));
        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
        sandboxJsonObject.put("width", Integer.valueOf(NativeDimenUtil.convertPxToRx(gameAdModel.width)));
        sandboxJsonObject.put("height", Integer.valueOf(NativeDimenUtil.convertPxToRx(gameAdModel.height)));
        gameAdModel.onAdStateChanged("resize", sandboxJsonObject.toJson());
    }

    public C1CDB(C1CD6 c1cd6, C1CDR c1cdr) {
        super(c1cd6, c1cdr);
        this.d = new HashMap<>();
        this.e = Collections.synchronizedList(new ArrayList());
    }
}
