package Y;

import X.C1640310sg6;
import X.C1651290sxo;
import X.C21158117kG;
import X.C21206317s2;
import X.C21248617yr;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.profit.privilege.model.danmu.DanmakuTabList;
import com.bytedance.android.live.profit.privilege.model.danmu.IScreenChatTabResponse;
import com.bytedance.android.live.profit.privilege.model.danmu.ITabItem;
import com.bytedance.android.live.profit.privilege.model.touch.GiftPanelTouchData;
import com.bytedance.android.live.profit.privilege.model.touch.GiftPanelTouchResponse;
import com.bytedance.android.live.profit.privilege.model.touch.ListTouchPositionResponse;
import com.bytedance.android.live.profit.privilege.model.touch.RechargeButtonTouch;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public class AObjectS0S0100100_32 implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS0S0100100_32 aObjectS0S0100100_32, Object obj) {
        IText buttonText;
        long j = aObjectS0S0100100_32.j1;
        C21206317s2 c21206317s2 = (C21206317s2) aObjectS0S0100100_32.l0;
        GiftPanelTouchResponse giftPanelTouchResponse = (GiftPanelTouchResponse) obj;
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        C1640310sg6 c1640310sg6 = C1640310sg6.LIZ;
        String userId = c21206317s2.LIZJ();
        long jLIZIZ = c21206317s2.LIZIZ();
        Intrinsics.checkNotNullParameter(userId, "userId");
        String schema = null;
        JSONObject jSONObjectLJIIJ = C1640310sg6.LJIIJ(null, null, true);
        JSONObject jSONObjectLJIILIIL = C1640310sg6.LJIILIIL(Long.valueOf(jCurrentTimeMillis));
        Long lValueOf = Long.valueOf(jLIZIZ);
        c1640310sg6.getClass();
        C1640310sg6.LJIILL("ttlive_gift_panel_touch_status_all", jSONObjectLJIIJ, jSONObjectLJIILIIL, C1640310sg6.LJIIJJI(lValueOf, null));
        C21158117kG c21158117kG = c21206317s2.j;
        Intrinsics.checkNotNull(giftPanelTouchResponse);
        Intrinsics.checkNotNullParameter(giftPanelTouchResponse, "<this>");
        RechargeButtonTouch rechargeButtonTouch = giftPanelTouchResponse.getRechargeButtonTouch();
        if (rechargeButtonTouch != null) {
            buttonText = rechargeButtonTouch.getButtonText();
        } else {
            buttonText = null;
        }
        RechargeButtonTouch rechargeButtonTouch2 = giftPanelTouchResponse.getRechargeButtonTouch();
        if (rechargeButtonTouch2 != null) {
            schema = rechargeButtonTouch2.getSchema();
        }
        c21158117kG.setValue(new GiftPanelTouchData(new C1651290sxo(buttonText, schema, giftPanelTouchResponse.getExtra())));
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS0S0100100_32 aObjectS0S0100100_32, Object obj) {
        long j = aObjectS0S0100100_32.j1;
        C21206317s2 c21206317s2 = (C21206317s2) aObjectS0S0100100_32.l0;
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        C1640310sg6 c1640310sg6 = C1640310sg6.LIZ;
        String userId = c21206317s2.LIZJ();
        long jLIZIZ = c21206317s2.LIZIZ();
        Intrinsics.checkNotNullParameter(userId, "userId");
        JSONObject jSONObjectLJIIJ = C1640310sg6.LJIIJ(null, null, true);
        JSONObject jSONObjectLJIILIIL = C1640310sg6.LJIILIIL(Long.valueOf(jCurrentTimeMillis));
        Long lValueOf = Long.valueOf(jLIZIZ);
        c1640310sg6.getClass();
        C1640310sg6.LJIILL("ttlive_privilege_info_growth_status_all", jSONObjectLJIIJ, jSONObjectLJIILIIL, C1640310sg6.LJIIJJI(lValueOf, null));
        c21206317s2.LIZLLL(((ListTouchPositionResponse) ((ExtraResponse) obj).LIZJ).getTouchPositionMap());
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS0S0100100_32 aObjectS0S0100100_32, Object obj) {
        long j = aObjectS0S0100100_32.j1;
        C21206317s2 c21206317s2 = (C21206317s2) aObjectS0S0100100_32.l0;
        IScreenChatTabResponse iScreenChatTabResponse = (IScreenChatTabResponse) obj;
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        C1640310sg6 c1640310sg6 = C1640310sg6.LIZ;
        String userId = c21206317s2.LIZJ();
        long jLIZIZ = c21206317s2.LIZIZ();
        Intrinsics.checkNotNullParameter(userId, "userId");
        JSONObject jSONObjectLJIIJ = C1640310sg6.LJIIJ(null, null, true);
        JSONObject jSONObjectLJIILIIL = C1640310sg6.LJIILIIL(Long.valueOf(jCurrentTimeMillis));
        Long lValueOf = Long.valueOf(jLIZIZ);
        c1640310sg6.getClass();
        C1640310sg6.LJIILL("ttlive_privilege_danmaku_tab_status_all", jSONObjectLJIIJ, jSONObjectLJIILIIL, C1640310sg6.LJIIJJI(lValueOf, null));
        if (iScreenChatTabResponse != null && (!iScreenChatTabResponse.getItem().isEmpty())) {
            List<ITabItem> item = iScreenChatTabResponse.getItem();
            int shadowType = (int) iScreenChatTabResponse.getShadowType();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(item);
            Iterator it = arrayList.iterator();
            boolean z = false;
            int i = -1;
            int i2 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (((ITabItem) next).getStyle() == 0) {
                    i = i2;
                    z = true;
                }
                i2 = i3;
            }
            FlexModel flexModel = (FlexModel) C21248617yr.LIZLLL(ITabItem.class);
            ITabItem iTabItem = (ITabItem) flexModel;
            iTabItem.setStatus(0);
            iTabItem.setStyle(21);
            arrayList.add(0, flexModel);
            c21206317s2.d.setValue(new DanmakuTabList(arrayList, true, z, i, shadowType, ""));
        } else {
            c21206317s2.d.setValue(new DanmakuTabList(new ArrayList(), true, false, -1, (int) iScreenChatTabResponse.getShadowType(), ""));
        }
        return Unit.INSTANCE;
    }

    public AObjectS0S0100100_32(long j, C21206317s2 c21206317s2, int i) {
        this.$t = i;
        this.j1 = j;
        this.l0 = c21206317s2;
    }
}
