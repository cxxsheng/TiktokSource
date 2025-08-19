package X;

import Y.ACallableS14S1300000_26;
import bolts.Task;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.tasks.ThreadType;
import com.ss.android.ugc.aweme.search.tasks.When;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0gPV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1168740gPV extends AbstractC1169740gR7<Unit> {
    public SearchEnterParam e;
    public volatile AnnieXLynxModel f;

    @Override // X.InterfaceCallableC1169830gRG
    public final String id() {
        return "SearchIntermediateLynxModelTask";
    }

    @Override // X.InterfaceCallableC1169830gRG
    public final When LIZIZ() {
        return When.SEARCH_PAGE_LAUNCH_BUTTON_CLICK;
    }

    @Override // X.InterfaceCallableC1169830gRG
    public final ThreadType thread() {
        return ThreadType.UI_THREAD;
    }

    @Override // X.AbstractC1169740gR7
    public final Unit LJFF() {
        InterfaceC1168590gPG interfaceC1168590gPGLJIIZILJ;
        FeedModel feedModelLJIL;
        CopyOnWriteArrayList<RenderInfoItem> renderInfo;
        RenderInfoItem renderInfoItem;
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        String asString;
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "qqq#lynxModelAsyncTask");
        }
        try {
            SearchEnterParam searchEnterParam = this.e;
            if (searchEnterParam != null && !C1168500gP7.LJFF(searchEnterParam)) {
                InterfaceC1168100gOT interfaceC1168100gOTLIZIZ = C1168060gOP.LIZIZ(searchEnterParam);
                C896070Yyo c896070YyoLJFF = interfaceC1168100gOTLIZIZ.LJFF();
                if (c896070YyoLJFF.LIZ && c896070YyoLJFF.LIZIZ && (interfaceC1168590gPGLJIIZILJ = interfaceC1168100gOTLIZIZ.LJIIZILJ()) != null && (feedModelLJIL = interfaceC1168100gOTLIZIZ.LJIL()) != null && (renderInfo = feedModelLJIL.getRenderInfo()) != null && (renderInfoItem = (RenderInfoItem) CollectionsKt___CollectionsKt.firstOrNull((List) renderInfo)) != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null && (jsonElement = jsonObjectLIZ.get("schema")) != null && (asString = jsonElement.getAsString()) != null) {
                    BulletService.createIBulletServicebyMonsterPlugin(false).getBulletBid();
                    Task.callInBackground(new ACallableS14S1300000_26(interfaceC1168590gPGLJIIZILJ, searchEnterParam, this, asString, 1));
                }
            }
            return Unit.INSTANCE;
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "qqq#lynxModelAsyncTask");
            }
        }
    }
}
