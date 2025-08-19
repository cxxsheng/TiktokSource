package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.json.JSONObjectEnvPair;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.model.PoiBizStruct;
import com.ss.android.ugc.aweme.poi.model.PoiLynxStruct;
import com.ss.android.ugc.aweme.services.IMainService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cUc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1018150cUc extends AbstractC874350YBq implements InterfaceC1017720cTv {
    public final BulletContainerView i;

    @Override // X.InterfaceC1332560kfj
    public final void K0() {
    }

    @Override // X.AbstractC874350YBq
    public final void q2() {
    }

    @Override // X.AbstractC874350YBq
    public final boolean t2() {
        return true;
    }

    @Override // X.AbstractC874350YBq
    public final void u2() {
    }

    @Override // X.AbstractC874350YBq
    public final void v2(float f) {
    }

    @Override // X.AbstractC874350YBq
    public final void w2() {
    }

    @Override // X.InterfaceC1017720cTv
    public final void k0() {
        x2("nearby_card_expose");
    }

    @Override // X.InterfaceC1017720cTv
    public final void onDetachedFromWindow() {
        x2("nearby_card_leave");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC874350YBq
    public final String r2() {
        String aid = ((Aweme) this.a).getAid();
        if (aid == null) {
            return "";
        }
        return aid;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1018150cUc(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.i = (BulletContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.r4d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x2(String str) {
        int cardType;
        PoiLynxStruct poiLynxStruct;
        IMainService iMainServiceCreateIMainServicebyMonsterPlugin = MainServiceImpl.createIMainServicebyMonsterPlugin(false);
        JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[2];
        jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("eventName", str);
        JSONObjectEnvPair[] jSONObjectEnvPairArr2 = new JSONObjectEnvPair[3];
        PoiBizStruct poiBizStruct = ((Aweme) this.a).getPoiBizStruct();
        if (poiBizStruct != null && (poiLynxStruct = poiBizStruct.getPoiLynxStruct()) != null) {
            cardType = poiLynxStruct.getCardType();
        } else {
            cardType = 0;
        }
        jSONObjectEnvPairArr2[0] = JsonDslUtilKt.objto("cardType", cardType);
        jSONObjectEnvPairArr2[1] = JsonDslUtilKt.objto("enter_from", "homepage_fresh");
        jSONObjectEnvPairArr2[2] = JsonDslUtilKt.objto("cardIndex", getAdapterPosition());
        jSONObjectEnvPairArr[1] = JsonDslUtilKt.objto("data", JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr2));
        iMainServiceCreateIMainServicebyMonsterPlugin.notifyRnAndH5(JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr));
    }
}
