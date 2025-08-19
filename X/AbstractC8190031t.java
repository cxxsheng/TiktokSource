package X;

import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.031t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public abstract class AbstractC8190031t extends AbsAlienCardFactory {
    public final BusinessIdModel LIZ;

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory
    public final void LJIIZILJ() {
    }

    @Override // X.InterfaceC1677240tdf
    public final BusinessIdModel getBusinessId() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory
    public final AbstractC1674240tYp LJIILLIIL() {
        return new C8401039w(this.LIZ.getBusinessId());
    }

    public AbstractC8190031t(BusinessIdModel businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        this.LIZ = businessId;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory
    public final Map LJIJI(Aweme aweme, InterfaceC1659530tB6 interfaceC1659530tB6) {
        String eventType;
        FeedParam feedParamP;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        Integer numValueOf = null;
        if (interfaceC1659530tB6 == null || (feedParamP = interfaceC1659530tB6.getFeedParamP()) == null || (eventType = feedParamP.getEventType()) == null) {
            eventType = "";
        }
        map2.put("enter_from", eventType);
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getFeedFetchCount());
        }
        map2.put("current_feed_count", String.valueOf(numValueOf));
        map.put("creation_card_context", map2);
        return map;
    }
}
