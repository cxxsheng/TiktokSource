package X;

import com.ss.android.ugc.aweme.commerce.sdk.share.qrcode.GoodShareQrCodeParams;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15mE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20660715mE {
    public int LIZ;
    public C20662215mT LJ;
    public InterfaceC1087550eIY LJFF;
    public Function1<? super RelationPanelData, Unit> LJI;
    public final Map<String, String> LIZIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("weixin", "0"), TuplesKt.to("weixin_moments", "0"), TuplesKt.to("qq", "0"), TuplesKt.to("qzone", "0"), TuplesKt.to("weibo", "0"));
    public final Map<String, String> LIZJ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("report_good", "0"), TuplesKt.to("copy", "0"), TuplesKt.to("qr_code", "0"));
    public ShareQrCodeParams LIZLLL = GoodShareQrCodeParams.INSTANCE;
    public C20662415mV LJII = new C20662415mV(new C20662315mU());

    public final void LIZJ(ShareQrCodeParams qrCodeParams) {
        Intrinsics.checkNotNullParameter(qrCodeParams, "qrCodeParams");
        this.LIZLLL = qrCodeParams;
    }

    public final void LIZ(Map actionList) {
        Intrinsics.checkNotNullParameter(actionList, "actionList");
        this.LIZJ.clear();
        this.LIZJ.putAll(actionList);
    }

    public final void LIZIZ(Map channelList) {
        Intrinsics.checkNotNullParameter(channelList, "channelList");
        this.LIZIZ.clear();
        this.LIZIZ.putAll(channelList);
    }
}
