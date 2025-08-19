package X;

import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LVCardSpanType;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockBeanInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.09Is, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2391909Is implements InterfaceC2392009It {
    @Override // X.InterfaceC2392009It
    public final boolean LIZIZ(InterfaceC2383809Fp lVideBean) {
        Intrinsics.checkNotNullParameter(lVideBean, "lVideBean");
        return true;
    }

    @Override // X.InterfaceC2392009It
    public final LVCardSpanType LIZ() {
        return LVCardSpanType.FULL_SPAN;
    }

    @Override // X.InterfaceC2392009It
    public final C09L0 createViewHolder(final ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C09L0(parent) { // from class: X.09Iw
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(C19405010pB.LIZJ(R.layout.__res_0x7f0d238e, parent));
                Intrinsics.checkNotNullParameter(parent, "parent");
            }
        };
    }

    @Override // X.InterfaceC2392009It
    public final C09L0 LIZJ(ViewGroup parent, C10CN c10cn, C09H8 c09h8) {
        C10CN c10cn2 = C10CN.LIZ;
        Intrinsics.checkNotNullParameter(parent, "parent");
        return null;
    }

    @Override // X.InterfaceC2392009It
    public final void LIZLLL(C09L0 holder, InterfaceC2383809Fp data, int i) throws JSONException {
        BlockBeanInfo blockBeanInfo;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(data, "data");
        String imprId = null;
        if ((data instanceof BlockBeanInfo) && (blockBeanInfo = (BlockBeanInfo) data) != null) {
            JSONObject jSONObject = new JSONObject();
            LogPbBean logPb = blockBeanInfo.getLogPb();
            if (logPb != null) {
                imprId = logPb.getImprId();
            }
            jSONObject.put("impr_id", imprId);
            jSONObject.put("block_style", blockBeanInfo.getBlockStyle());
            jSONObject.put("block_id", blockBeanInfo.getBlockId());
            TerminalMonitor.monitorStatusRate("lvideo_block_style_err", 1, jSONObject);
        }
    }

    @Override // X.InterfaceC2392009It
    public final void LJ(C09L0 c09l0, InterfaceC2383809Fp interfaceC2383809Fp, int i, List<Object> list) {
        C09HQ.LIZ(c09l0, interfaceC2383809Fp, list);
    }
}
