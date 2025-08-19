package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ocr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484540ocr extends C1449260nhx<IHostLiveLocalLife> implements InterfaceC955680arr {
    public C1484540ocr() {
        super(ServiceManager.LJIIJ(IHostLiveLocalLife.class));
    }

    @Override // X.InterfaceC955680arr
    public final void LIZ(Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ((IHostLiveLocalLife) this.LIZ).sendPoiLog("life_live_author_card_gold_business_info_show", params, null, null, null, null);
    }
}
