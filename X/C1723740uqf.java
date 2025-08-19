package X;

import com.bytedance.im.mangguo.IMAbMangoCardExperiment;
import com.bytedance.im.mangguo.IMMangoPlusSettings;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.SupportSchemaUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.pluspanel.PlusPanelStruct;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uqf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1723740uqf extends AbstractC1718440ui7 implements InterfaceC1723840uqp {
    public final PlusPanelStruct LJIIJ;

    @Override // X.AbstractC1722200uoB
    public final int LIZLLL() {
        return 56;
    }

    @Override // X.AbstractC1718440ui7
    public final boolean isEnable() {
        String action;
        if (((Boolean) IMAbMangoCardExperiment.LIZ.getValue()).booleanValue() && (!((C1725540utZ) IMMangoPlusSettings.LIZIZ.getValue()).LIZ())) {
            PlusPanelStruct plusPanelStruct = this.LJIIJ;
            if (plusPanelStruct != null) {
                action = plusPanelStruct.getAction();
            } else {
                action = null;
            }
            return SupportSchemaUtils.LIZIZ(action, new C1726000uuJ(this.LIZ.LIZ, null, 2));
        }
        IMLog2.LJIIJ(IMModuleTag.MANGO_CARD25, "close by settings", null);
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1723740uqf(InputPanelParams params, PlusPanelStruct plusPanelStruct) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIJ = plusPanelStruct;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00ed  */
    @Override // X.AbstractC1722200uoB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJII(android.content.Context r23, androidx.fragment.app.Fragment r24) throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1723740uqf.LJII(android.content.Context, androidx.fragment.app.Fragment):boolean");
    }
}
