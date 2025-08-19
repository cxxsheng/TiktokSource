package X;

import com.ss.android.ugc.aweme.inspire.IRecordInspireListRepo;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.aweme.inspire.model.InspirePanel;
import com.ss.android.ugc.aweme.inspire.model.MaterialDetail;
import com.ss.android.ugc.aweme.rv.ICategory;
import com.ss.android.ugc.aweme.rv.IFetcherCallback;
import com.ss.android.ugc.aweme.rv.IPanel;
import com.ss.android.ugc.aweme.rv.IRVFetcher;
import com.ss.android.ugc.aweme.rv.LoadType;
import com.ss.android.ugc.gamora.recorder.inspire.InspireRVFetcher;
import java.util.List;
import kotlin.Result;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GWT, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GWT implements IRecordInspireListRepo {
    public final IRVFetcher<InspireCategory, InspirePanel> LIZ;
    public final C0GWO LIZIZ;

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireListRepo
    public final void release() {
    }

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireListRepo
    public final boolean hasMore(ICategory category) {
        Intrinsics.checkNotNullParameter(category, "category");
        return this.LIZ.hasMore(category);
    }

    public C0GWT(InspireRVFetcher fetcher, C0GWO delegate) {
        Intrinsics.checkNotNullParameter(fetcher, "fetcher");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.LIZ = fetcher;
        this.LIZIZ = delegate;
    }

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireListRepo
    public final Object loadMore(final ICategory iCategory, Continuation<? super List<MaterialDetail>> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        IRVFetcher<InspireCategory, InspirePanel> iRVFetcher = this.LIZ;
        Intrinsics.checkNotNull(iCategory, "null cannot be cast to non-null type com.ss.android.ugc.aweme.inspire.model.InspireCategory");
        iRVFetcher.loadMore(iCategory, new IFetcherCallback<InspirePanel>() { // from class: X.0GWS
            @Override // com.ss.android.ugc.aweme.rv.IFetcherCallback
            public final void onFetchSuccess(LoadType type, IPanel iPanel) {
                InspirePanel data = (InspirePanel) iPanel;
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(data, "data");
                List<MaterialDetail> effects = data.getEffects();
                if (effects != null && !effects.isEmpty()) {
                    Continuation<List<MaterialDetail>> continuation2 = safeContinuation;
                    List<MaterialDetail> effects2 = data.getEffects();
                    Intrinsics.checkNotNull(effects2);
                    Result.m1866constructorimpl(effects2);
                    continuation2.resumeWith(effects2);
                    this.LIZIZ.LIZIZ((InspireCategory) iCategory, type, data);
                    return;
                }
                Continuation<List<MaterialDetail>> continuation3 = safeContinuation;
                List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                Result.m1866constructorimpl(listEmptyList);
                continuation3.resumeWith(listEmptyList);
            }

            @Override // com.ss.android.ugc.aweme.rv.IFetcherCallback
            public final void onFetchFailed(LoadType type, int i, String str) {
                Intrinsics.checkNotNullParameter(type, "type");
                Continuation<List<MaterialDetail>> continuation2 = safeContinuation;
                List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                Result.m1866constructorimpl(listEmptyList);
                continuation2.resumeWith(listEmptyList);
                this.LIZIZ.LIZ((InspireCategory) iCategory, type, i, str);
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // com.ss.android.ugc.aweme.inspire.IRecordInspireListRepo
    public final Object refresh(final ICategory iCategory, Continuation<? super List<MaterialDetail>> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        IRVFetcher<InspireCategory, InspirePanel> iRVFetcher = this.LIZ;
        Intrinsics.checkNotNull(iCategory, "null cannot be cast to non-null type com.ss.android.ugc.aweme.inspire.model.InspireCategory");
        iRVFetcher.LIZ(iCategory, new IFetcherCallback<InspirePanel>() { // from class: X.0GWU
            @Override // com.ss.android.ugc.aweme.rv.IFetcherCallback
            public final void onFetchSuccess(LoadType type, IPanel iPanel) {
                InspirePanel data = (InspirePanel) iPanel;
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(data, "data");
                List<MaterialDetail> effects = data.getEffects();
                if (effects != null && !effects.isEmpty()) {
                    Continuation<List<MaterialDetail>> continuation2 = safeContinuation;
                    List<MaterialDetail> effects2 = data.getEffects();
                    Intrinsics.checkNotNull(effects2);
                    Result.m1866constructorimpl(effects2);
                    continuation2.resumeWith(effects2);
                    this.LIZIZ.LIZIZ((InspireCategory) iCategory, type, data);
                    return;
                }
                Continuation<List<MaterialDetail>> continuation3 = safeContinuation;
                List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                Result.m1866constructorimpl(listEmptyList);
                continuation3.resumeWith(listEmptyList);
            }

            @Override // com.ss.android.ugc.aweme.rv.IFetcherCallback
            public final void onFetchFailed(LoadType type, int i, String str) {
                Intrinsics.checkNotNullParameter(type, "type");
                Continuation<List<MaterialDetail>> continuation2 = safeContinuation;
                List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                Result.m1866constructorimpl(listEmptyList);
                continuation2.resumeWith(listEmptyList);
                this.LIZIZ.LIZ((InspireCategory) iCategory, type, i, str);
            }
        }, false, null, null);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
