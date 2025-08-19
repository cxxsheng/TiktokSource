package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.im.core.model.csbbox.CSBBox;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.im.csbbox.IMCSBBoxExp;
import com.ss.android.ugc.aweme.im.sdk.csbbox.CSBBoxInfoSetting;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.session.IAction;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0yN1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1859120yN1 extends AbstractC1859050yMu {
    @Override // X.AbstractC1859050yMu
    public final String LJIIZILJ() {
        return "csb_box";
    }

    @Override // X.AbstractC1859050yMu
    public final int LJJ() {
        return 58;
    }

    @Override // X.AbstractC1859050yMu
    public final IAction LIZ() {
        return new IAction() { // from class: X.0yOG
            @Override // com.ss.android.ugc.aweme.im.service.session.IAction
            public final void LIZ(Context context, AbstractC1859050yMu abstractC1859050yMu, int i, int i2, Map<String, String> map) {
                CSBBox cSBBoxLIZ;
                if (i != 1 && i != 2) {
                    return;
                }
                String strLIZLLL = ((C1919350zwA) CSBBoxInfoSetting.LIZIZ.getValue()).LIZLLL();
                if (TextUtils.isEmpty(strLIZLLL)) {
                    IMLog2.LIZJ(IMModuleTag.CSBBox, "csb box schema is empty, can not goto from session");
                    return;
                }
                SmartRouter.buildRoute(C1740710vI2.LJ(), strLIZLLL).open();
                IMModuleTag iMModuleTag = IMModuleTag.CSBBox;
                IMLog2.LIZJ(iMModuleTag, "csb box schema goto from session");
                if (!IMCSBBoxExp.getClickClearRead() || (cSBBoxLIZ = C1859940yOL.LIZ().LIZ()) == null) {
                    return;
                }
                IMKevaConfig.Companion.getClass();
                IMLog2.LJIIJ(iMModuleTag, "enter ecom page from search, check last unread time", MapsKt__MapsKt.mapOf(TuplesKt.to("lastUnreadTime", Long.valueOf(C1750190vXK.LIZ().getLastClearCSBBoxUnreadTime())), TuplesKt.to("boxLastUnreadTime", Long.valueOf(cSBBoxLIZ.LJFF()))));
                long lastClearCSBBoxUnreadTime = C1750190vXK.LIZ().getLastClearCSBBoxUnreadTime();
                C1750190vXK.LIZ().setLastClearCSBBoxUnreadTime(Math.max(C1750190vXK.LIZ().getLastClearCSBBoxUnreadTime(), cSBBoxLIZ.LJFF()));
                if (lastClearCSBBoxUnreadTime == C1750190vXK.LIZ().getLastClearCSBBoxUnreadTime()) {
                    return;
                }
                IMLog2.LJIIJ(iMModuleTag, "enter ecom page from search, need check and clear dot", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("lastUnreadTime", Long.valueOf(C1750190vXK.LIZ().getLastClearCSBBoxUnreadTime()))));
                C1859880yOF.LIZ();
            }
        };
    }

    @Override // X.AbstractC1859050yMu
    public final void LJJIIZ() {
        LJJJJI(CSBBoxInfoSetting.LIZIZ());
        LJJIL(AppImageUri.LJ(CSBBoxInfoSetting.LIZ()));
    }
}
