package cn.ever.cloud.sdk.mapper;

import cn.ever.cloud.android.config.NetworkConfig;
import cn.ever.cloud.android.config.NetworkDomain;
import cn.ever.cloud.android.entity.Album;
import cn.ever.cloud.android.entity.AlbumChange;
import cn.ever.cloud.android.entity.Asset;
import cn.ever.cloud.android.entity.AssetQuery;
import cn.ever.cloud.android.entity.Media;
import cn.ever.cloud.android.entity.PageData;
import cn.ever.cloud.android.entity.PageParams;
import cn.ever.cloud.android.entity.Storage;
import cn.ever.cloud.android.entity.Task;
import cn.ever.cloud.android.entity.TaskItem;
import cn.ever.cloud.android.entity.TaskProgress;
import cn.ever.cloud.android.entity.TaskReq;
import cn.ever.cloud.android.entity.ThumbnailInfo;
import cn.ever.cloud.android.entity.UserInfo;
import cn.ever.cloud.android.entity.VideoInfo;
import cn.ever.cloud.android.entity.VideoPlayInfo;
import cn.ever.cloud.android.exception.BizException;
import cn.ever.cloud.network.auth.UserId;
import cn.ever.cloud.sdk.EcNetworkConfig;
import cn.ever.cloud.sdk.EcNetworkDomain;
import cn.ever.cloud.sdk.EcNetworkTimeout;
import cn.ever.cloud.sdk.entity.EcAlbum;
import cn.ever.cloud.sdk.entity.EcAlbumChange;
import cn.ever.cloud.sdk.entity.EcAsset;
import cn.ever.cloud.sdk.entity.EcAssetQuery;
import cn.ever.cloud.sdk.entity.EcMedia;
import cn.ever.cloud.sdk.entity.EcPageData;
import cn.ever.cloud.sdk.entity.EcPageParams;
import cn.ever.cloud.sdk.entity.EcStorage;
import cn.ever.cloud.sdk.entity.EcTask;
import cn.ever.cloud.sdk.entity.EcTaskItem;
import cn.ever.cloud.sdk.entity.EcTaskProgress;
import cn.ever.cloud.sdk.entity.EcTaskReq;
import cn.ever.cloud.sdk.entity.EcThumbnailInfo;
import cn.ever.cloud.sdk.entity.EcVideoInfo;
import cn.ever.cloud.sdk.entity.EcVideoPlayInfo;
import cn.ever.cloud.sdk.entity.EpUser;
import cn.ever.cloud.sdk.entity.EpUserInfo;
import cn.ever.cloud.sdk.exception.EcException;
import cn.ever.cloud.utils.error.ErrorCode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MapperKt {

    @DebugMetadata(c = "cn.ever.cloud.sdk.mapper.MapperKt", f = "Mapper.kt", i = {}, l = {197}, m = "checkException", n = {}, s = {})
    /* renamed from: cn.ever.cloud.sdk.mapper.MapperKt$checkException$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MapperKt.checkException(null, this);
        }
    }

    public static final NetworkConfig toNetworkConfig(final EcNetworkConfig toNetworkConfig) {
        Intrinsics.checkNotNullParameter(toNetworkConfig, "$this$toNetworkConfig");
        return new NetworkConfig() { // from class: cn.ever.cloud.sdk.mapper.MapperKt.toNetworkConfig.1
            @Override // cn.ever.cloud.android.config.NetworkConfig
            public Map<String, String> getPassportHeader() {
                return null;
            }

            @Override // cn.ever.cloud.android.config.NetworkConfig
            public Map<String, String> getCommonParams() {
                return toNetworkConfig.getCommonParams();
            }

            @Override // cn.ever.cloud.android.config.NetworkConfig
            public boolean isBoe() {
                return toNetworkConfig.isBoe();
            }

            @Override // cn.ever.cloud.android.config.NetworkConfig
            public String userAgent() {
                return toNetworkConfig.userAgent();
            }

            @Override // cn.ever.cloud.android.config.NetworkConfig
            public NetworkDomain domain() {
                EcNetworkDomain ecNetworkDomainDomain = toNetworkConfig.domain();
                if (ecNetworkDomainDomain != null) {
                    return MapperKt.toNetworkDomain(ecNetworkDomainDomain);
                }
                return null;
            }

            @Override // cn.ever.cloud.android.config.NetworkConfig
            public Triple<Long, Long, Long> timeout() {
                EcNetworkTimeout ecNetworkTimeoutTimeout = toNetworkConfig.timeout();
                if (ecNetworkTimeoutTimeout != null) {
                    return new Triple<>(Long.valueOf(ecNetworkTimeoutTimeout.getGeneralMs()), Long.valueOf(ecNetworkTimeoutTimeout.getUploadMs()), Long.valueOf(ecNetworkTimeoutTimeout.getDownloadMs()));
                }
                return null;
            }
        };
    }

    public static final AssetQuery toAssetQuery(EcAssetQuery toAssetQuery) {
        Intrinsics.checkNotNullParameter(toAssetQuery, "$this$toAssetQuery");
        return new AssetQuery(toPageParams(toAssetQuery.getPageParams()), toAssetQuery.getAlbumId());
    }

    public static final EcStorage toEcStorage(Storage toEcStorage) {
        Intrinsics.checkNotNullParameter(toEcStorage, "$this$toEcStorage");
        return new EcStorage(toEcStorage.getQuota(), toEcStorage.getUsage());
    }

    public static final EcVideoPlayInfo toEcVideoPlayInfo(VideoPlayInfo toEcVideoPlayInfo) {
        Intrinsics.checkNotNullParameter(toEcVideoPlayInfo, "$this$toEcVideoPlayInfo");
        return new EcVideoPlayInfo(toEcVideoPlayInfo.getPrimaryUrl(), toEcVideoPlayInfo.getSecondaryUrl(), toEcVideoPlayInfo.getKey());
    }

    public static final EpUser toEpUser(UserId toEpUser) {
        Intrinsics.checkNotNullParameter(toEpUser, "$this$toEpUser");
        return new EpUser(toEpUser.getThirdPartyUid(), toEpUser.getThirdPartySecUid(), toEpUser.getEpUid());
    }

    public static final NetworkDomain toNetworkDomain(EcNetworkDomain toNetworkDomain) {
        Intrinsics.checkNotNullParameter(toNetworkDomain, "$this$toNetworkDomain");
        return new NetworkDomain(toNetworkDomain.getHost(), toNetworkDomain.isHttps());
    }

    public static final <T> PageData<T> toPageData(EcPageData<T> toPageData) {
        Intrinsics.checkNotNullParameter(toPageData, "$this$toPageData");
        return new PageData<>(toPageData.getHasMore(), toPageData.getCursor(), toPageData.getData());
    }

    public static final PageParams toPageParams(EcPageParams toPageParams) {
        Intrinsics.checkNotNullParameter(toPageParams, "$this$toPageParams");
        return new PageParams(toPageParams.getCursor(), toPageParams.getCount());
    }

    public static final ThumbnailInfo toThumbnailInfo(EcThumbnailInfo toThumbnailInfo) {
        Intrinsics.checkNotNullParameter(toThumbnailInfo, "$this$toThumbnailInfo");
        return new ThumbnailInfo(toThumbnailInfo.getResolution(), toThumbnailInfo.getThumbnail());
    }

    public static final UserId toUserId(EpUser toUserId) {
        Intrinsics.checkNotNullParameter(toUserId, "$this$toUserId");
        return new UserId(toUserId.getBizUid(), toUserId.getBizSecUid(), toUserId.getEpUid());
    }

    public static final UserInfo toUserInfo(EpUserInfo toUserInfo) {
        Intrinsics.checkNotNullParameter(toUserInfo, "$this$toUserInfo");
        return new UserInfo(toUserId(toUserInfo.getUser()), toUserInfo.getToken());
    }

    public static final EcAlbum toEcAlbum(Album toEcAlbum) {
        EcAsset ecAsset;
        Intrinsics.checkNotNullParameter(toEcAlbum, "$this$toEcAlbum");
        long albumId = toEcAlbum.getAlbumId();
        String name = toEcAlbum.getName();
        long createAt = toEcAlbum.getCreateAt();
        long updateAt = toEcAlbum.getUpdateAt();
        Asset cover = toEcAlbum.getCover();
        if (cover != null) {
            ecAsset = toEcAsset(cover);
        } else {
            ecAsset = null;
        }
        return new EcAlbum(albumId, name, createAt, updateAt, ecAsset, toEcAlbum.isDeleted());
    }

    public static final EcAlbumChange toEcAlbumChange(AlbumChange toEcAlbumChange) {
        Intrinsics.checkNotNullParameter(toEcAlbumChange, "$this$toEcAlbumChange");
        List<Album> upsert = toEcAlbumChange.getUpsert();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(upsert, 10));
        Iterator<T> it = upsert.iterator();
        while (it.hasNext()) {
            arrayList.add(toEcAlbum((Album) it.next()));
        }
        return new EcAlbumChange(arrayList, toEcAlbumChange.getDeleted());
    }

    public static final EcException toEcException(Exception toEcException) {
        Intrinsics.checkNotNullParameter(toEcException, "$this$toEcException");
        if (toEcException instanceof BizException) {
            return new EcException(((BizException) toEcException).getCode(), toEcException.getMessage(), toEcException.getCause());
        }
        return new EcException(ErrorCode.CLIENT_OTHER.getCode(), toEcException.getMessage(), toEcException.getCause());
    }

    public static final EcTaskItem toEcTaskItem(TaskItem toEcTaskItem) {
        Intrinsics.checkNotNullParameter(toEcTaskItem, "$this$toEcTaskItem");
        return new EcTaskItem(toEcTaskItem.getTaskKey(), toEcTaskItem.getAssetId(), toEcTaskItem.getState(), toEcTaskItem.getErrCode(), toEcTaskItem.getErrMsg(), toEcTaskItem.getCompletePath());
    }

    public static final EcTaskProgress toEcTaskProgress(TaskProgress toEcTaskProgress) {
        Intrinsics.checkNotNullParameter(toEcTaskProgress, "$this$toEcTaskProgress");
        return new EcTaskProgress(toEcTaskProgress.getProcessList(), toEcTaskProgress.getItemFailed(), toEcTaskProgress.getItemDone(), toEcTaskProgress.getItemTotal(), toEcTaskProgress.getBytesDone(), toEcTaskProgress.getBytesTotal());
    }

    public static final EcVideoInfo toEcVideoInfo(VideoInfo toEcVideoInfo) {
        EcVideoPlayInfo ecVideoPlayInfo;
        EcVideoPlayInfo ecVideoPlayInfo2;
        Intrinsics.checkNotNullParameter(toEcVideoInfo, "$this$toEcVideoInfo");
        String assetId = toEcVideoInfo.getAssetId();
        int status = toEcVideoInfo.getStatus();
        VideoPlayInfo p360 = toEcVideoInfo.getP360();
        EcVideoPlayInfo ecVideoPlayInfo3 = null;
        if (p360 != null) {
            ecVideoPlayInfo = toEcVideoPlayInfo(p360);
        } else {
            ecVideoPlayInfo = null;
        }
        VideoPlayInfo p480 = toEcVideoInfo.getP480();
        if (p480 != null) {
            ecVideoPlayInfo2 = toEcVideoPlayInfo(p480);
        } else {
            ecVideoPlayInfo2 = null;
        }
        VideoPlayInfo p720 = toEcVideoInfo.getP720();
        if (p720 != null) {
            ecVideoPlayInfo3 = toEcVideoPlayInfo(p720);
        }
        return new EcVideoInfo(assetId, status, ecVideoPlayInfo, ecVideoPlayInfo2, ecVideoPlayInfo3);
    }

    public static final Media toMedia(EcMedia toMedia) {
        Intrinsics.checkNotNullParameter(toMedia, "$this$toMedia");
        return new Media(toMedia.getMediaId(), toMedia.getUriOrPath(), toMedia.getTakenMs(), toMedia.getDurationMs(), toMedia.getType(), toMedia.getMime(), toMedia.getWidth(), toMedia.getHeight(), toMedia.getDeleteOnEnd());
    }

    public static final TaskReq toTaskReq(EcTaskReq toTaskReq) {
        Intrinsics.checkNotNullParameter(toTaskReq, "$this$toTaskReq");
        TaskReq.Builder builder = new TaskReq.Builder();
        builder.taskKey(toTaskReq.getTaskKey());
        builder.assets(toTaskReq.getUniformIds());
        builder.useMobile(toTaskReq.getUseMobile());
        builder.downloadFolder(toTaskReq.getDownloadSavePath());
        return builder.build();
    }

    public static final EcAsset toEcAsset(Asset toEcAsset) {
        Intrinsics.checkNotNullParameter(toEcAsset, "$this$toEcAsset");
        return new EcAsset(toEcAsset.getAssetId(), toEcAsset.getMediaId(), toEcAsset.getPath(), toEcAsset.getUri(), toEcAsset.getCloudId(), toEcAsset.getWidth(), toEcAsset.getHeight(), toEcAsset.getMime(), toEcAsset.getDuration(), toEcAsset.getSize(), toEcAsset.getType(), toEcAsset.isDeleted(), toEcAsset.getPreviewUrl(), toEcAsset.getThumbnailUrl());
    }

    public static final EcTask toEcTask(Task toEcTask) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(toEcTask, "$this$toEcTask");
        String taskKey = toEcTask.getTaskKey();
        int taskType = toEcTask.getTaskType();
        int state = toEcTask.getState();
        EcTaskProgress ecTaskProgress = toEcTaskProgress(toEcTask.getProgress());
        List<TaskItem> failedList = toEcTask.getFailedList();
        if (failedList != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(failedList, 10));
            Iterator<T> it = failedList.iterator();
            while (it.hasNext()) {
                arrayList.add(toEcTaskItem((TaskItem) it.next()));
            }
        } else {
            arrayList = null;
        }
        return new EcTask(taskKey, taskType, state, ecTaskProgress, arrayList, toEcTask.getCompletePath(), toEcTask.getFailedAddTaskList());
    }

    public static final <T, R> EcPageData<R> toEcPageData(PageData<T> toEcPageData, Function1<? super T, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(toEcPageData, "$this$toEcPageData");
        Intrinsics.checkNotNullParameter(transform, "transform");
        boolean hasMore = toEcPageData.getHasMore();
        String cursor = toEcPageData.getCursor();
        List<T> data = toEcPageData.getData();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(data, 10));
        Iterator<T> it = data.iterator();
        while (it.hasNext()) {
            arrayList.add(transform.invoke(it.next()));
        }
        return new EcPageData<>(hasMore, cursor, arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object checkException(kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r5, kotlin.coroutines.Continuation<? super cn.ever.cloud.sdk.entity.Result<T>> r6) {
        /*
            boolean r0 = r6 instanceof cn.ever.cloud.sdk.mapper.MapperKt.AnonymousClass1
            if (r0 == 0) goto L24
            r4 = r6
            cn.ever.cloud.sdk.mapper.MapperKt$checkException$1 r4 = (cn.ever.cloud.sdk.mapper.MapperKt.AnonymousClass1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L24
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r0 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2a
            java.lang.Object r1 = r4.L$0
            cn.ever.cloud.sdk.entity.Result$Companion r1 = (cn.ever.cloud.sdk.entity.Result.Companion) r1
            goto L42
        L24:
            cn.ever.cloud.sdk.mapper.MapperKt$checkException$1 r4 = new cn.ever.cloud.sdk.mapper.MapperKt$checkException$1
            r4.<init>(r6)
            goto L12
        L2a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L32:
            kotlin.ResultKt.throwOnFailure(r0)
            cn.ever.cloud.sdk.entity.Result$Companion r1 = cn.ever.cloud.sdk.entity.Result.Companion     // Catch: java.lang.Exception -> L4a
            r4.L$0 = r1     // Catch: java.lang.Exception -> L4a
            r4.label = r2     // Catch: java.lang.Exception -> L4a
            java.lang.Object r0 = r5.invoke(r4)     // Catch: java.lang.Exception -> L4a
            if (r0 != r3) goto L45
            return r3
        L42:
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Exception -> L4a
        L45:
            cn.ever.cloud.sdk.entity.Result r0 = r1.success(r0)     // Catch: java.lang.Exception -> L4a
            return r0
        L4a:
            r0 = move-exception
            cn.ever.cloud.sdk.entity.Result$Companion r1 = cn.ever.cloud.sdk.entity.Result.Companion
            cn.ever.cloud.sdk.exception.EcException r0 = toEcException(r0)
            cn.ever.cloud.sdk.entity.Result r0 = r1.failure(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.sdk.mapper.MapperKt.checkException(kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
