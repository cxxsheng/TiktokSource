package X;

import Y.AContinuationS676S0100000_28;
import Y.AContinuationS681S0100000_36;
import Y.AContinuationS73S0400000_36;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.feedguide.FastShareTarget;
import com.ss.android.ugc.aweme.im.quickshare.data.IFeedGuideShareDataFetcher;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.ugc.aweme.IMShortcutShareInfo;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y7G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1849350y7G implements IFeedGuideShareDataFetcher {
    public static C1849350y7G LIZ;

    @Override // com.ss.android.ugc.aweme.im.quickshare.data.IFeedGuideShareDataFetcher
    public final int LIZ() {
        return IFeedGuideShareDataFetcher.DefaultImpls.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.quickshare.data.IFeedGuideShareDataFetcher
    public final void LIZIZ(Aweme aweme, Function1<? super List<FastShareTarget>, Unit> successCallback, Function1<? super Throwable, Unit> errorCallback) {
        List<Long> list;
        final String strValueOf;
        boolean z;
        Task taskContinueWith;
        IMShortcutShareInfo iMShortcutShareInfo;
        List<Long> list2;
        IMShortcutShareInfo iMShortcutShareInfo2;
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
        if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            return;
        }
        Object objFirstOrNull = null;
        if (aweme != null && (iMShortcutShareInfo2 = aweme.imShortcutShareInfo) != null) {
            list = iMShortcutShareInfo2.recGroupIdList;
        } else {
            list = null;
        }
        if (list != null && !list.isEmpty()) {
            if (aweme != null && (iMShortcutShareInfo = aweme.imShortcutShareInfo) != null && (list2 = iMShortcutShareInfo.recGroupIdList) != null) {
                objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list2);
            }
            strValueOf = String.valueOf(objFirstOrNull);
        } else {
            strValueOf = "";
        }
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        if (strValueOf.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            taskCompletionSource.trySetResult(CollectionsKt__CollectionsKt.emptyList());
            taskContinueWith = taskCompletionSource.getTask();
            Intrinsics.checkNotNullExpressionValue(taskContinueWith, "getTask(...)");
        } else {
            C1723450uqC.LIZ().LJIIJJI(0L, new IRequestListener<Conversation>() { // from class: X.0y4F
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    taskCompletionSource.trySetResult(CollectionsKt__CollectionsKt.emptyList());
                    IMModuleTag iMModuleTag = IMModuleTag.QUICK_SHARE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("GroupFeedImShareGuideDisplay get conversation ");
                    sb.append(strValueOf);
                    sb.append(" fail");
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Conversation conversation) {
                    Conversation conversation2 = conversation;
                    if (conversation2 == null) {
                        taskCompletionSource.trySetResult(CollectionsKt__CollectionsKt.emptyList());
                        IMModuleTag iMModuleTag = IMModuleTag.QUICK_SHARE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("GroupFeedImShareGuideDisplay get conversation ");
                        sb.append(strValueOf);
                        sb.append(" null");
                        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                        return;
                    }
                    IMContact iMContactLIZIZ = C1748520vUd.LIZIZ(conversation2, "GroupFeedImShareGuideDisplay");
                    if (iMContactLIZIZ != null && !C1838840xqJ.LIZIZ.LIZJ().LJIIJ(conversation2) && !C1711230uWU.LIZLLL(conversation2.getMember())) {
                        taskCompletionSource.trySetResult(CollectionsKt__CollectionsJVMKt.listOf(new FastShareTarget(iMContactLIZIZ, null)));
                    } else {
                        taskCompletionSource.trySetResult(CollectionsKt__CollectionsKt.emptyList());
                    }
                }
            }, strValueOf);
            taskContinueWith = taskCompletionSource.getTask().continueWith(new AContinuationS676S0100000_28(copyOnWriteArrayList, 8));
            Intrinsics.checkNotNullExpressionValue(taskContinueWith, "continueWith(...)");
        }
        TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
        IFeedGuideShareDataFetcher.DefaultImpls.LIZJ(this, new ALambdaS920S0100000_36(taskCompletionSource2, (TaskCompletionSource<List<FastShareTarget>>) 223), new ALambdaS896S0100000_12(taskCompletionSource2, (TaskCompletionSource<String>) 409));
        Task taskContinueWith2 = taskCompletionSource2.getTask().continueWith(new AContinuationS681S0100000_36(copyOnWriteArrayList, 17));
        Intrinsics.checkNotNullExpressionValue(taskContinueWith2, "continueWith(...)");
        Task.whenAll(CollectionsKt__CollectionsKt.listOf((Object[]) new Task[]{taskContinueWith, taskContinueWith2})).continueWith(new AContinuationS73S0400000_36(this, copyOnWriteArrayList, successCallback, errorCallback, 0));
    }
}
