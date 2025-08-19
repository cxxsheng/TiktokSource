package X;

import android.view.ViewGroup;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.absettings.SearchItemParamsWeakMapRemoveOpt;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.ugc.android.cachalot.api.IContainerGetter;
import com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.monitor.CachalotEvent;
import com.ss.ugc.android.cachalot.core.renderpipeline.RenderCombinedType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ykv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC887460Ykv<T> extends AbstractCachalotCard<T> implements IContainerGetter, InterfaceC869950Xxm {
    @Override // X.InterfaceC869950Xxm
    public void LJJII(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public void onViewRecycled() {
        InterfaceC887500Ykz interfaceC887500Ykz;
        super.onViewRecycled();
        if (SearchItemParamsWeakMapRemoveOpt.LIZ()) {
            C1184410gom.LIZJ(getView());
        }
        Object container = getContainer();
        if ((container instanceof InterfaceC887500Ykz) && (interfaceC887500Ykz = (InterfaceC887500Ykz) container) != null) {
            interfaceC887500Ykz.onViewRecycled();
        }
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard, com.ss.ugc.android.cachalot.api.ICachalotCard
    public final String getCardTypeName() {
        String cardType;
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        BusinessDataItem businessDataItem = getModel().getBusinessDataItem();
        RenderInfoItem renderInfo = getRenderInfo();
        if (renderInfo == null || (jsonObjectLIZ = renderInfo.LIZ()) == null || (jsonElement = jsonObjectLIZ.get("type")) == null || (cardType = jsonElement.getAsString()) == null) {
            RenderCombinedType renderCombinedType = getRenderCombinedType();
            if (renderCombinedType != null) {
                cardType = renderCombinedType.getCardType();
            } else {
                cardType = null;
            }
        }
        return C887920Ylf.LIZIZ(businessDataItem, cardType);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC887460Ykv(ViewGroup parent, CachalotContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public void onBindFinish(CachalotEvent cachalotEvent, FeedStructModel model, T t2) {
        Intrinsics.checkNotNullParameter(cachalotEvent, "cachalotEvent");
        Intrinsics.checkNotNullParameter(model, "model");
        super.onBindFinish(cachalotEvent, model, t2);
    }
}
