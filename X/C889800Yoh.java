package X;

import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.search.cachalot.factory.dynamic.CachalotDynamicCardUnion;
import com.ss.android.ugc.aweme.search.cachalot.factory.dynamic.MixCachalotDynamicCard;
import com.ss.android.ugc.aweme.search.dynamic.ability.common.MixAutoPlayAbility;
import com.ss.android.ugc.aweme.search.dynamic.ability.common.preserve_data.BulletContainerWithDataCompat;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import com.ss.ugc.android.cachalot.core.renderpipeline.FeedCardHost;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yoh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C889800Yoh extends AbstractC892640YtH implements IPatchSupportedViewHolder {
    public static final /* synthetic */ int c = 0;

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final void LLILL(int i, BaseFlowFeed data, Map<Object, Set<String>> dirtyFields) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dirtyFields, "dirtyFields");
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final void LLLLLLLZIL(BaseFlowFeed data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return "PatchAbility";
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final /* synthetic */ void onPositionChanged(int i, DynamicPatch dynamicPatch) {
        IPatchSupportedViewHolder.CC.$default$onPositionChanged(this, i, dynamicPatch);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final Boolean hasLynxLoaded() {
        boolean z;
        C894160Yvj c894160YvjLJFF;
        InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
        if (interfaceC889820YojLJIIJ != null && (c894160YvjLJFF = interfaceC889820YojLJIIJ.LJFF()) != null) {
            z = c894160YvjLJFF.h;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final void resumePlayAfterPatch() {
        Object obj;
        Object next;
        a0 a0VarLJIJJ;
        DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
        if (dynamicCardContextLJIIJJI != null) {
            Iterator<T> it = dynamicCardContextLJIIJJI.f12103m.LJI().iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof MixAutoPlayAbility) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof MixAutoPlayAbility) {
                obj = next;
            }
            MixAutoPlayAbility mixAutoPlayAbility = (MixAutoPlayAbility) obj;
            if (mixAutoPlayAbility != null && (a0VarLJIJJ = mixAutoPlayAbility.LJIJJ()) != null) {
                a0VarLJIJJ.LJI(true);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final void onSSRPatchUpdate(Map<String, Object> data) {
        LynxView lynxView;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
        if (interfaceC889820YojLJIIJ != null && (lynxView = interfaceC889820YojLJIIJ.getLynxView()) != null) {
            lynxView.updateData(data);
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.vh.IPatchSupportedViewHolder
    public final void onPatchDataMerged(int i, DynamicPatch data, Map<Object, Set<String>> dirtyFields) {
        Object objLIZJ;
        FeedStructModel model;
        DynamicCardData dynamicCardData;
        AbsSearchViewHolder absSearchViewHolder;
        FeedCardHost feedCardHost;
        CachalotContext context;
        InterfaceC898280Z5r interfaceC898280Z5r;
        DynamicCardData dynamicCardDataLIZ;
        SearchDynamicPatch searchDynamicPatchLIZIZ;
        DynamicPatch.IBulletContainerWithData bulletContainerWithData;
        BulletContainerWithDataCompat bulletContainerWithDataCompat;
        SearchDynamicPatch searchDynamicPatchLIZIZ2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dirtyFields, "dirtyFields");
        IPatchSupportedViewHolder.CC.$default$onPatchDataMerged(this, i, data, dirtyFields);
        InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
        CachalotCard<?> cachalotCardLIZJ = null;
        if (interfaceC889820YojLJIIJ != null) {
            C893960YvP c893960YvP = this.b;
            if (c893960YvP != null && (searchDynamicPatchLIZIZ2 = C889660YoT.LIZIZ(c893960YvP)) != null) {
                bulletContainerWithData = searchDynamicPatchLIZIZ2.getBulletContainerWithData();
            } else {
                bulletContainerWithData = null;
            }
            if ((bulletContainerWithData instanceof BulletContainerWithDataCompat) && (bulletContainerWithDataCompat = (BulletContainerWithDataCompat) bulletContainerWithData) != null) {
                bulletContainerWithDataCompat.LIZIZ(interfaceC889820YojLJIIJ);
            }
        }
        C893960YvP c893960YvP2 = this.b;
        if (c893960YvP2 != null && (searchDynamicPatchLIZIZ = C889660YoT.LIZIZ(c893960YvP2)) != null) {
            searchDynamicPatchLIZIZ.setBulletContainerWithData(null);
        }
        C893960YvP c893960YvP3 = this.b;
        if (c893960YvP3 != null && (dynamicCardDataLIZ = C889660YoT.LIZ(c893960YvP3)) != null) {
            dynamicCardDataLIZ.setDynamicPatch(null);
        }
        InterfaceC889820Yoj interfaceC889820YojLJIIJ2 = LJIIJ();
        if (interfaceC889820YojLJIIJ2 != null) {
            objLIZJ = interfaceC889820YojLJIIJ2.LIZJ();
        } else {
            objLIZJ = null;
        }
        if ((objLIZJ instanceof C893560Yul) && (absSearchViewHolder = (AbsSearchViewHolder) objLIZJ) != null && (feedCardHost = absSearchViewHolder.a) != null && (context = feedCardHost.getContext()) != null && (interfaceC898280Z5r = (InterfaceC898280Z5r) context.LIZLLL(InterfaceC898280Z5r.class)) != null) {
            cachalotCardLIZJ = interfaceC898280Z5r.LIZJ(i);
        }
        if ((((cachalotCardLIZJ instanceof MixCachalotDynamicCard) && cachalotCardLIZJ != null) || (cachalotCardLIZJ instanceof CachalotDynamicCardUnion)) && cachalotCardLIZJ != null && (model = cachalotCardLIZJ.getModel()) != null) {
            if ((data instanceof DynamicCardData) && (dynamicCardData = (DynamicCardData) data) != null) {
                dynamicCardData.setDynamicPatch((SearchDynamicPatch) data);
            }
            BusinessDataItem businessDataItem = model.getBusinessDataItem();
            if (businessDataItem != null) {
                businessDataItem.setData(data);
            }
            CachalotCard.bind$default(cachalotCardLIZJ, model, i, false, false, 12, null);
        }
    }
}
