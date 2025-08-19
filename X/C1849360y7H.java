package X;

import Y.AContinuationS681S0100000_36;
import Y.AContinuationS73S0400000_36;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.feedguide.FastShareTarget;
import com.ss.android.ugc.aweme.im.quickshare.data.IFeedGuideShareDataFetcher;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.experiment.ImDebugShareBtnSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y7H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1849360y7H implements IFeedGuideShareDataFetcher {
    public static C1849360y7H LIZ;

    @Override // com.ss.android.ugc.aweme.im.quickshare.data.IFeedGuideShareDataFetcher
    public final int LIZ() {
        return IFeedGuideShareDataFetcher.DefaultImpls.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.quickshare.data.IFeedGuideShareDataFetcher
    public final void LIZIZ(Aweme aweme, Function1<? super List<FastShareTarget>, Unit> successCallback, Function1<? super Throwable, Unit> errorCallback) {
        List<Long> listListOf;
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
        ArrayList arrayList = null;
        if (aweme != null) {
            listListOf = aweme.imSharedUidList;
        } else {
            listListOf = null;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        if ((listListOf == null || listListOf.isEmpty()) && ImDebugShareBtnSetting.LJ(12)) {
            IMLog2.LIZJ(IMModuleTag.QUICK_SHARE, "  RemoteFeedShareGuideDataFetcher : server did not publish show uid , so show share panel ");
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(ImDebugShareBtnSetting.LIZIZ().LIZLLL()));
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LJ = "RemoteFeedImShareGuideDisplayV2-tryShowByAweme";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        if (listListOf != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
            Iterator<T> it = listListOf.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((Number) it.next()).longValue()));
            }
        }
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZJ = arrayList;
        IMUserRepository.LJIILLIIL(userRequestParam, new ALambdaS920S0100000_36(taskCompletionSource, (TaskCompletionSource<List<FastShareTarget>>) 224));
        Task taskContinueWith = taskCompletionSource.getTask().continueWith(new AContinuationS681S0100000_36(copyOnWriteArrayList, 18));
        Intrinsics.checkNotNullExpressionValue(taskContinueWith, "continueWith(...)");
        TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
        IFeedGuideShareDataFetcher.DefaultImpls.LIZJ(this, new ALambdaS896S0100000_12(taskCompletionSource2, (TaskCompletionSource<String>) 410), new ALambdaS896S0100000_12(taskCompletionSource2, (TaskCompletionSource<String>) 411));
        Task taskContinueWith2 = taskCompletionSource2.getTask().continueWith(new AContinuationS681S0100000_36(copyOnWriteArrayList, 19));
        Intrinsics.checkNotNullExpressionValue(taskContinueWith2, "continueWith(...)");
        Task.whenAll(CollectionsKt__CollectionsKt.listOf((Object[]) new Task[]{taskContinueWith, taskContinueWith2})).continueWith(new AContinuationS73S0400000_36(this, copyOnWriteArrayList, successCallback, errorCallback, 1));
    }
}
