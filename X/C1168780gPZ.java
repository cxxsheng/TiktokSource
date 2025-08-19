package X;

import androidx.fragment.app.Fragment;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.internal.LinkedTreeMap;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.tasks.ThreadType;
import com.ss.android.ugc.aweme.search.tasks.When;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipelineManager;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gPZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1168780gPZ extends AbstractC1169740gR7<FeedModel> {
    public SearchEnterParam e;

    @Override // X.InterfaceCallableC1169830gRG
    public final String id() {
        return "SearchIntermediateLynxSettingsTask";
    }

    @Override // X.InterfaceCallableC1169830gRG
    public final When LIZIZ() {
        return When.SEARCH_PAGE_LAUNCH_BUTTON_CLICK;
    }

    @Override // X.InterfaceCallableC1169830gRG
    public final ThreadType thread() {
        return ThreadType.BACKGROUND;
    }

    @Override // X.AbstractC1169740gR7
    public final FeedModel LJFF() {
        FeedModel feedModelBV;
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "qqq#LynxSettingsTask");
        }
        try {
            SearchEnterParam searchEnterParam = this.e;
            if (searchEnterParam != null) {
                Fragment containerFragment = C1168060gOP.LIZIZ(searchEnterParam).getContainerFragment();
                Intrinsics.checkNotNull(containerFragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment");
                feedModelBV = ((ContainerIntermediateFragment) containerFragment).BV(this.e);
                LJI(feedModelBV);
            } else {
                feedModelBV = null;
            }
            return feedModelBV;
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "qqq#LynxSettingsTask");
            }
        }
    }

    public final void LJI(FeedModel feedModel) {
        if (feedModel == null) {
            return;
        }
        if (C1168060gOP.LIZIZ(this.e).LJFF().LIZ) {
            CopyOnWriteArrayList<BusinessDataItem> businessData = feedModel.getBusinessData();
            if (businessData != null) {
                Iterator<BusinessDataItem> it = businessData.iterator();
                while (it.hasNext()) {
                    BusinessDataItem next = it.next();
                    Object data = next.getData();
                    if ((data instanceof LinkedTreeMap) && data != null) {
                        Gson gson = RenderPipelineManager.INSTANCE.getGson();
                        next.setData(GsonProtectorUtils.fromJson(gson, GsonProtectorUtils.toJsonTree(gson, data), DynamicCardData.class));
                    }
                }
                return;
            }
            return;
        }
        CopyOnWriteArrayList<BusinessDataItem> businessData2 = feedModel.getBusinessData();
        if (businessData2 != null) {
            Iterator<BusinessDataItem> it2 = businessData2.iterator();
            while (it2.hasNext()) {
                BusinessDataItem next2 = it2.next();
                Object data2 = next2.getData();
                if ((data2 instanceof LinkedTreeMap) && data2 != null) {
                    Gson gson2 = RenderPipelineManager.INSTANCE.getGson();
                    next2.setData(GsonProtectorUtils.fromJson(gson2, GsonProtectorUtils.toJsonTree(gson2, data2), DynamicPatch.class));
                }
            }
        }
    }
}
