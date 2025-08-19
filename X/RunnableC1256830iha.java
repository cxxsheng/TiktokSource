package X;

import android.net.Uri;
import com.aweme.im.platform.host.basic.performance.wrapper.TriggerTypeStub;
import com.aweme.im.platform.host.basic.performance.wrapper.WorkTypeStub;
import com.aweme.im.platform.host.performance.LegoTaskProxyKt$unwrap$1;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.experiment.AccountIntegratedLoginOpt;
import com.ss.android.ugc.aweme.account.business.prefetchphone.PrefetchPhoneTask;
import com.ss.android.ugc.aweme.account.lego.AccountWriterAdapterTask;
import com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask;
import com.ss.android.ugc.aweme.account.lego.LoginHistoryStateUploadRequest;
import com.ss.android.ugc.aweme.account.reminddialog.RequestPassportFeedDialogInfoTask;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultIMDouyinOnlyFlavorService;
import com.ss.android.ugc.aweme.comment.CommentPreloadInstanceTask;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.list.SessionListPreloadTask;
import com.ss.android.ugc.aweme.im.sdk.module.digg.SingleEmojiStruct;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoRequest;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.legoImp.task.ResetInvalidStoragePermissionTask;
import com.ss.android.ugc.aweme.memory.MemoryStateTask;
import com.ss.android.ugc.aweme.requesttask.idle.CheckOuterTestGuideRequest;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0iha, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1256830iha implements Runnable {
    public static final RunnableC1256830iha a = new RunnableC1256830iha();
    public CallbackRunnable _d_p;

    /* JADX WARN: Type inference failed for: r0v34, types: [T, com.aweme.im.platform.host.performance.LegoTaskProxyKt$unwrap$1] */
    @Override // java.lang.Runnable
    public final void run() {
        FetchIntegratedLoginDataTask fetchIntegratedLoginDataTask;
        Lego.Transaction transaction = Lego.INSTANCE.transaction("MainFirstFocusedDelay");
        transaction.add((LegoTask) new MemoryStateTask());
        CommentService.LIZ.getClass();
        CommentPreloadInstanceTask commentPreloadInstanceTaskLLILZIL = CommentServiceImpl.LLLL().LLILZIL();
        Intrinsics.checkNotNull(commentPreloadInstanceTaskLLILZIL);
        transaction.add((LegoTask) commentPreloadInstanceTaskLLILZIL);
        IMProxy.get().getPerformanceService().getClass();
        LegoTaskProxyKt$unwrap$1 legoTaskProxyKt$unwrap$1 = new LegoTaskProxyKt$unwrap$1(new InterfaceC1237800iCt() { // from class: X.0vUG
            public static final AtomicBoolean LIZ = new AtomicBoolean();

            @Override // X.InterfaceC1237800iCt
            public final TriggerTypeStub triggerType() {
                return TriggerTypeStub.TASK_BOOT_FINISH;
            }

            @Override // X.InterfaceC1237800iCt
            public final WorkTypeStub type() {
                return WorkTypeStub.BOOT_FINISH;
            }

            @Override // X.InterfaceC1237800iCt
            public final int targetProcess() {
                C1748310vUI.LIZ();
                return 233832311;
            }

            @Override // X.InterfaceC1237800iCt
            public final void run() {
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                if (!platformAbility.getPerfOpt().LJIIIIZZ() && !platformAbility.getPerfOpt().LJIL()) {
                    boolean z = false;
                    if (!LIZ.compareAndSet(false, true)) {
                        return;
                    }
                    C397360FbH.LJFF().getClass();
                    List listLJ = C397360FbH.LJ("PreloadFriendsCountTask-run");
                    if (listLJ != null && !listLJ.isEmpty() && (listLJ.size() > 1 || !Intrinsics.areEqual(((IMUser) CollectionsKt___CollectionsKt.first(listLJ)).getUid(), C0FQE.LIZ()))) {
                        z = true;
                    }
                    C1748300vUH.LIZ = Boolean.valueOf(z);
                }
            }
        });
        Intrinsics.checkNotNull(legoTaskProxyKt$unwrap$1);
        transaction.add((LegoTask) legoTaskProxyKt$unwrap$1);
        transaction.add(ShareProxyService.shareService().getShareCacheRegisterTask());
        AccountProxyService.accountLegoTaskService().getClass();
        transaction.add((LegoTask) new AccountWriterAdapterTask());
        AccountProxyService.accountLegoTaskService().getClass();
        PrefetchPhoneTask prefetchPhoneTask = PrefetchPhoneTask.a;
        Intrinsics.checkNotNullExpressionValue(prefetchPhoneTask, "prefetchPhoneTask(...)");
        transaction.add((LegoTask) prefetchPhoneTask);
        AccountProxyService.accountLegoTaskService().getClass();
        transaction.add((LegoRequest) new RequestPassportFeedDialogInfoTask());
        transaction.add((LegoRequest) new CheckOuterTestGuideRequest());
        AccountProxyService.accountLegoTaskService().getClass();
        transaction.add((LegoRequest) new LoginHistoryStateUploadRequest());
        transaction.add((LegoTask) new ResetInvalidStoragePermissionTask());
        AccountProxyService.accountLegoTaskService().getClass();
        if (AccountIntegratedLoginOpt.LIZ() && (fetchIntegratedLoginDataTask = FetchIntegratedLoginDataTask.a) != null) {
            transaction.add((LegoTask) fetchIntegratedLoginDataTask);
        }
        if (C671202ct.LIZ(InterfaceC152100bM.LIZ, "preload_im")) {
            IMProxy.get().getPerformanceService().getClass();
            SessionListPreloadTask sessionListPreloadTaskLIZLLL = DefaultIMDouyinOnlyFlavorService.LJI().LIZLLL();
            Intrinsics.checkNotNull(sessionListPreloadTaskLIZLLL);
            transaction.add((LegoTask) sessionListPreloadTaskLIZLLL);
            IMProxy.get().getPerformanceService().getClass();
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = new LegoTaskProxyKt$unwrap$1(new InterfaceC1237800iCt() { // from class: X.0vUE
                    public static final AtomicBoolean LIZ = new AtomicBoolean();

                    @Override // X.InterfaceC1237800iCt
                    public final TriggerTypeStub triggerType() {
                        return TriggerTypeStub.TASK_BOOT_FINISH;
                    }

                    @Override // X.InterfaceC1237800iCt
                    public final WorkTypeStub type() {
                        return WorkTypeStub.SPARSE;
                    }

                    @Override // X.InterfaceC1237800iCt
                    public final int targetProcess() {
                        C1748310vUI.LIZ();
                        return 233832311;
                    }

                    @Override // X.InterfaceC1237800iCt
                    public final void run() {
                        if (!LIZ.compareAndSet(false, true)) {
                            return;
                        }
                        C1731720v3X.LIZ.getClass();
                        SingleEmojiStruct singleEmojiStructLIZJ = C1731720v3X.LIZJ.LIZJ();
                        List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{singleEmojiStructLIZJ.LIZ(), singleEmojiStructLIZJ.LJII()});
                        CrashlyticsWrapper.log(4, "DmHelper", "PreloadEmojiReplyTask start:" + listListOf);
                        for (String str : listListOf) {
                            if (str != null) {
                                try {
                                    if (!StringsKt__StringsKt.isBlank(str)) {
                                        ImagePipeline imagePipeline = Fresco.getImagePipeline();
                                        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
                                        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(ImageDecodeOptions.defaults());
                                        imagePipeline.prefetchToBitmapCache(imageRequestBuilderNewBuilderWithSource.build(), null);
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.dig1.pre91", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    CrashlyticsWrapper.catchException(e);
                                }
                            }
                        }
                    }
                });
            }
            LegoTask legoTask = (LegoTask) callScope.getCallResult().value;
            Intrinsics.checkNotNull(legoTask);
            transaction.add(legoTask);
        }
        transaction.commit();
    }
}
