package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.api.FeedTabGuideApiImpl;
import com.ss.android.ugc.aweme.homepage.feedtabguide.IFeedTabGuideApi;
import com.ss.ugc.aweme.LabelData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dm4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1067410dm4 implements IFeedTabGuideApi {
    public static final C1067410dm4 LIZIZ = new C1067410dm4();
    public final /* synthetic */ IFeedTabGuideApi LIZ;

    @Override // com.ss.android.ugc.aweme.homepage.feedtabguide.IFeedTabGuideApi
    public final void LIZ(C1027790ckA data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ.LIZ(data);
    }

    @Override // com.ss.android.ugc.aweme.homepage.feedtabguide.IFeedTabGuideApi
    public final void LIZIZ(C20274414Ep templateTagProduceParam, LabelData labelData) {
        Intrinsics.checkNotNullParameter(templateTagProduceParam, "templateTagProduceParam");
        this.LIZ.LIZIZ(templateTagProduceParam, labelData);
    }

    @Override // com.ss.android.ugc.aweme.homepage.feedtabguide.IFeedTabGuideApi
    public final void LIZJ(C14EF processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        this.LIZ.LIZJ(processor);
    }

    @Override // com.ss.android.ugc.aweme.homepage.feedtabguide.IFeedTabGuideApi
    public final void LIZLLL(C14EF processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        this.LIZ.LIZLLL(processor);
    }

    @Override // com.ss.android.ugc.aweme.homepage.feedtabguide.IFeedTabGuideApi
    public final void LJ(String componentId, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.LJ(componentId, callback);
    }

    @Override // com.ss.android.ugc.aweme.homepage.feedtabguide.IFeedTabGuideApi
    public final void LJFF(String componentId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        this.LIZ.LJFF(componentId);
    }

    @Override // com.ss.android.ugc.aweme.homepage.feedtabguide.IFeedTabGuideApi
    public final C14EO LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.homepage.feedtabguide.IFeedTabGuideApi
    public final void LJII(String componentId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        this.LIZ.LJII(componentId);
    }

    @Override // com.ss.android.ugc.aweme.homepage.feedtabguide.IFeedTabGuideApi
    public final void LJIIIIZZ(String componentId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        this.LIZ.LJIIIIZZ(componentId);
    }

    public C1067410dm4() {
        IFeedTabGuideApi iFeedTabGuideApiLJIIIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedTabGuideApi.class, false);
        if (serviceFromMap != null) {
            iFeedTabGuideApiLJIIIZ = (IFeedTabGuideApi) serviceFromMap;
        } else {
            iFeedTabGuideApiLJIIIZ = FeedTabGuideApiImpl.LJIIIZ();
        }
        this.LIZ = iFeedTabGuideApiLJIIIZ;
    }
}
