package cn.ever.cloud.android.services;

import cn.ever.cloud.android.entity.Album;
import cn.ever.cloud.android.entity.AlbumAssetRelation;
import cn.ever.cloud.android.entity.AlbumChange;
import cn.ever.cloud.android.entity.Asset;
import cn.ever.cloud.android.entity.LocalAsset;
import cn.ever.cloud.android.repo.AlbumRepository;
import cn.ever.cloud.android.repo.AssetRepository;
import cn.ever.cloud.android.services.task.TaskService;
import cn.ever.cloud.android.services.upload.UploadService;
import cn.ever.cloud.network.api.ApiClient;
import cn.ever.cloud.network.entity.NAsset;
import cn.ever.cloud.network.entity.NPackTag;
import cn.ever.cloud.network.entity.NTagV2;
import cn.ever.cloud.utils.IdGenerator;
import cn.ever.cloud.utils.KotlinExtKt;
import cn.ever.cloud.utils.LogHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* loaded from: classes6.dex */
public final class AlbumService {
    public static final Companion Companion = new Companion();
    public final AlbumChangeEventBus albumChangeEventBus;
    public final AlbumRepository albumRepository;
    public final ApiClient apiClient;
    public final AssetRepository assetRepository;
    public final AssetService assetService;
    public final TaskService taskService;
    public final UploadService uploadService;

    public static final class Companion {
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.AlbumService", f = "AlbumService.kt", i = {0, 0, 0, 0, 0, 0, 1, 1}, l = {234, 270}, m = "addAssets", n = {"this", "localAssets", "albumId", "predefineAlbumEdit", "begin", "addTimeMs", "toUpload", "begin"}, s = {"L$0", "L$1", "J$0", "Z$0", "J$1", "J$2", "L$0", "J$0"})
    /* renamed from: cn.ever.cloud.android.services.AlbumService$addAssets$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public long J$0;
        public long J$1;
        public long J$2;
        public Object L$0;
        public Object L$1;
        public boolean Z$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AlbumService.this.addAssets(0L, null, false, this);
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.AlbumService", f = "AlbumService.kt", i = {0, 1}, l = {NitaOptAB.OPEN_ALL, 130}, m = "createAlbum", n = {"this", "album"}, s = {"L$0", "L$0"})
    /* renamed from: cn.ever.cloud.android.services.AlbumService$createAlbum$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2426921 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2426921(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AlbumService.this.createAlbum(null, this);
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.AlbumService", f = "AlbumService.kt", i = {0, 1}, l = {144, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO}, m = "createPredefineAlbum", n = {"this", "album"}, s = {"L$0", "L$0"})
    /* renamed from: cn.ever.cloud.android.services.AlbumService$createPredefineAlbum$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2426931 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2426931(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AlbumService.this.createPredefineAlbum(0L, this);
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.AlbumService", f = "AlbumService.kt", i = {0, 0, 1}, l = {BalanceExecutionNormalLow.ID, 166}, m = "deleteAlbum", n = {"this", "albumId", "album"}, s = {"L$0", "J$0", "L$0"})
    /* renamed from: cn.ever.cloud.android.services.AlbumService$deleteAlbum$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2426941 extends ContinuationImpl {
        public long J$0;
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2426941(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AlbumService.this.deleteAlbum(0L, this);
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.AlbumService", f = "AlbumService.kt", i = {0, 0, 0, 0}, l = {65}, m = "fetchAlbums", n = {"this", "cursor", "albums", "it"}, s = {"L$0", "L$1", "L$2", "L$4"})
    /* renamed from: cn.ever.cloud.android.services.AlbumService$fetchAlbums$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2426951 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public Object L$4;
        public Object L$5;
        public int label;
        public /* synthetic */ Object result;

        public C2426951(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AlbumService.this.fetchAlbums(null, 0, this);
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.AlbumService", f = "AlbumService.kt", i = {0, 0, 0}, l = {108}, m = "getAlbum", n = {"this", "$this$apply", "albumId"}, s = {"L$0", "L$2", "J$0"})
    /* renamed from: cn.ever.cloud.android.services.AlbumService$getAlbum$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2426961 extends ContinuationImpl {
        public long J$0;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public int label;
        public /* synthetic */ Object result;

        public C2426961(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AlbumService.this.getAlbum(0L, this);
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.AlbumService", f = "AlbumService.kt", i = {0}, l = {81}, m = "getAssetByLink", n = {"this"}, s = {"L$0"})
    /* renamed from: cn.ever.cloud.android.services.AlbumService$getAssetByLink$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2426971 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2426971(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AlbumService.this.getAssetByLink(0L, null, this);
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.AlbumService", f = "AlbumService.kt", i = {0}, l = {210, 213}, m = "modifyAlbumCover", n = {"this"}, s = {"L$0"})
    /* renamed from: cn.ever.cloud.android.services.AlbumService$modifyAlbumCover$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2426981 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2426981(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AlbumService.this.modifyAlbumCover(0L, null, this);
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.AlbumService", f = "AlbumService.kt", i = {0, 0, 0}, l = {306, 351}, m = "removeAssets", n = {"this", "cloud", "albumId"}, s = {"L$0", "L$1", "J$0"})
    /* renamed from: cn.ever.cloud.android.services.AlbumService$removeAssets$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2427001 extends ContinuationImpl {
        public long J$0;
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public C2427001(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AlbumService.this.removeAssets(0L, null, this);
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.AlbumService", f = "AlbumService.kt", i = {}, l = {362}, m = "removeLocalAssets", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.services.AlbumService$removeLocalAssets$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2427011 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public C2427011(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AlbumService.this.removeLocalAssets(0L, this);
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.AlbumService", f = "AlbumService.kt", i = {0}, l = {185, 188}, m = "renameAlbum", n = {"this"}, s = {"L$0"})
    /* renamed from: cn.ever.cloud.android.services.AlbumService$renameAlbum$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2427021 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2427021(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AlbumService.this.renameAlbum(0L, null, this);
        }
    }

    public final void destroy() {
    }

    public final Flow<AlbumChange> getAlbumChanges() {
        return this.albumChangeEventBus.albumChanges();
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.AlbumService$parseAlbum$1", f = "AlbumService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.services.AlbumService$parseAlbum$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes45.dex */
    public static final class C2426991 extends SuspendLambda implements Function2<Long, Continuation<? super Asset>, Object> {
        public int label;

        public C2426991(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return new C2426991(completion);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Long l, Continuation<? super Asset> continuation) {
            return ((BaseContinuationImpl) create(l, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return null;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final Album parseAlbum(NPackTag nPackTag) {
        if (nPackTag != null) {
            return new Album(nPackTag.getId(), nPackTag.getDisplayName(), nPackTag.getCreatedAtUtc(), nPackTag.getModifiedTimeUtc(), nPackTag.getDeleted(), null, null, new C2426991(null));
        }
        throw new NullPointerException("tag is null");
    }

    private final List<AlbumAssetRelation> mapAlbumAssetRelations(List<NAsset> list) {
        ArrayList arrayList = new ArrayList();
        for (NAsset nAsset : list) {
            for (NTagV2 nTagV2 : nAsset.getTagsV2()) {
                arrayList.add(new AlbumAssetRelation(KotlinExtKt.getOrDefault(nTagV2.getLinkId()), nTagV2.getTagId(), 0L, nAsset.getId(), nTagV2.getAddedAtUtc(), KotlinExtKt.getOrDefault(nAsset.getTakenUtc()), (int) KotlinExtKt.getOrDefault(Long.valueOf(nAsset.getStatus()))));
            }
        }
        return arrayList;
    }

    public final /* synthetic */ Object getAlbumFirstAssetCoverLink(long j, Continuation<? super Long> continuation) {
        AlbumAssetRelation albumAssetRelation = (AlbumAssetRelation) CollectionsKt___CollectionsKt.getOrNull(this.assetRepository.getAlbumAssetRelationByAlbumId(j), 0);
        if (albumAssetRelation != null) {
            return Boxing.boxLong(albumAssetRelation.getLinkId());
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object createAlbum(java.lang.String r15, kotlin.coroutines.Continuation<? super cn.ever.cloud.android.entity.Album> r16) {
        /*
            r14 = this;
            r3 = r16
            boolean r0 = r3 instanceof cn.ever.cloud.android.services.AlbumService.C2426921
            if (r0 == 0) goto L9e
            r4 = r3
            cn.ever.cloud.android.services.AlbumService$createAlbum$1 r4 = (cn.ever.cloud.android.services.AlbumService.C2426921) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L9e
            int r2 = r2 - r1
            r4.label = r2
        L14:
            java.lang.Object r7 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 2
            r1 = 1
            r5 = 0
            if (r0 == 0) goto L33
            if (r0 == r1) goto L2b
            if (r0 != r2) goto La5
            java.lang.Object r1 = r4.L$0
            kotlin.ResultKt.throwOnFailure(r7)
        L2a:
            return r1
        L2b:
            java.lang.Object r6 = r4.L$0
            cn.ever.cloud.android.services.AlbumService r6 = (cn.ever.cloud.android.services.AlbumService) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L65
        L33:
            kotlin.ResultKt.throwOnFailure(r7)
            cn.ever.cloud.android.entity.SyncCommand r0 = cn.ever.cloud.android.entity.SyncCommand.TagCreate
            cn.ever.cloud.network.entity.NCommand r7 = new cn.ever.cloud.network.entity.NCommand
            java.lang.String r8 = r0.getCommandName()
            long r9 = r0.getCommandId()
            long r11 = java.lang.System.currentTimeMillis()
            cn.ever.cloud.network.entity.NCreateTagParam r13 = new cn.ever.cloud.network.entity.NCreateTagParam
            r13.<init>(r15, r5, r5, r5)
            r7.<init>(r8, r9, r11, r13)
            cn.ever.cloud.network.entity.NPostSyncCommandRequest r6 = new cn.ever.cloud.network.entity.NPostSyncCommandRequest
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r7)
            r6.<init>(r0)
            cn.ever.cloud.network.api.ApiClient r0 = r14.apiClient
            r4.L$0 = r14
            r4.label = r1
            java.lang.Object r7 = r0.postSyncCommand(r6, r4)
            if (r7 != r3) goto L64
            return r3
        L64:
            r6 = r14
        L65:
            cn.ever.cloud.network.entity.NGenericResponse1 r7 = (cn.ever.cloud.network.entity.NGenericResponse1) r7
            java.lang.Object r0 = r7.getData()
            cn.ever.cloud.network.entity.NPostSyncCommandResponseData r0 = (cn.ever.cloud.network.entity.NPostSyncCommandResponseData) r0
            if (r0 == 0) goto Lad
            java.util.List r0 = r0.getResults()
            if (r0 == 0) goto Lad
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r0)
            cn.ever.cloud.network.entity.NCommandResult r0 = (cn.ever.cloud.network.entity.NCommandResult) r0
            if (r0 == 0) goto Lad
            cn.ever.cloud.network.entity.NCommandResultData r0 = r0.getData()
            if (r0 == 0) goto Lad
            cn.ever.cloud.network.entity.NPackTag r0 = r0.getTag()
            if (r0 == 0) goto Lad
            cn.ever.cloud.android.entity.Album r1 = cn.ever.cloud.android.remote.NDataMapperKt.toAlbum(r0)
            if (r1 == 0) goto Lad
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
            r4.L$0 = r1
            r4.label = r2
            java.lang.Object r0 = r6.saveAlbums(r0, r4)
            if (r0 != r3) goto L2a
            return r3
        L9e:
            cn.ever.cloud.android.services.AlbumService$createAlbum$1 r4 = new cn.ever.cloud.android.services.AlbumService$createAlbum$1
            r4.<init>(r3)
            goto L14
        La5:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lad:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.services.AlbumService.createAlbum(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object createPredefineAlbum(long r22, kotlin.coroutines.Continuation<? super cn.ever.cloud.android.entity.Album> r24) {
        /*
            r21 = this;
            r3 = r24
            boolean r0 = r3 instanceof cn.ever.cloud.android.services.AlbumService.C2426931
            r6 = r21
            if (r0 == 0) goto La8
            r4 = r3
            cn.ever.cloud.android.services.AlbumService$createPredefineAlbum$1 r4 = (cn.ever.cloud.android.services.AlbumService.C2426931) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto La8
            int r2 = r2 - r1
            r4.label = r2
        L16:
            java.lang.Object r7 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 2
            r5 = 1
            if (r0 == 0) goto L34
            if (r0 == r5) goto L2c
            if (r0 != r2) goto Laf
            java.lang.Object r1 = r4.L$0
            kotlin.ResultKt.throwOnFailure(r7)
        L2b:
            return r1
        L2c:
            java.lang.Object r6 = r4.L$0
            cn.ever.cloud.android.services.AlbumService r6 = (cn.ever.cloud.android.services.AlbumService) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L6e
        L34:
            kotlin.ResultKt.throwOnFailure(r7)
            cn.ever.cloud.android.entity.SyncCommand r0 = cn.ever.cloud.android.entity.SyncCommand.PredefineTagCreate
            cn.ever.cloud.network.entity.NCommand r14 = new cn.ever.cloud.network.entity.NCommand
            java.lang.String r15 = r0.getCommandName()
            long r16 = r0.getCommandId()
            long r18 = java.lang.System.currentTimeMillis()
            cn.ever.cloud.network.entity.NCreatePredefineTagParam r7 = new cn.ever.cloud.network.entity.NCreatePredefineTagParam
            r10 = 0
            r8 = r22
            r11 = r10
            r12 = r10
            r13 = r10
            r7.<init>(r8, r10, r11, r12, r13)
            r20 = r7
            r14.<init>(r15, r16, r18, r20)
            cn.ever.cloud.network.entity.NPostSyncCommandRequest r1 = new cn.ever.cloud.network.entity.NPostSyncCommandRequest
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r14)
            r1.<init>(r0)
            cn.ever.cloud.network.api.ApiClient r0 = r6.apiClient
            r4.L$0 = r6
            r4.label = r5
            java.lang.Object r7 = r0.postSyncCommand(r1, r4)
            if (r7 != r3) goto L6d
            return r3
        L6d:
            r6 = r6
        L6e:
            cn.ever.cloud.network.entity.NGenericResponse1 r7 = (cn.ever.cloud.network.entity.NGenericResponse1) r7
            java.lang.Object r0 = r7.getData()
            cn.ever.cloud.network.entity.NPostSyncCommandResponseData r0 = (cn.ever.cloud.network.entity.NPostSyncCommandResponseData) r0
            r5 = 0
            if (r0 == 0) goto Lb7
            java.util.List r0 = r0.getResults()
            if (r0 == 0) goto Lb7
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r0)
            cn.ever.cloud.network.entity.NCommandResult r0 = (cn.ever.cloud.network.entity.NCommandResult) r0
            if (r0 == 0) goto Lb7
            cn.ever.cloud.network.entity.NCommandResultData r0 = r0.getData()
            if (r0 == 0) goto Lb7
            cn.ever.cloud.network.entity.NPackTag r0 = r0.getTag()
            if (r0 == 0) goto Lb7
            cn.ever.cloud.android.entity.Album r1 = cn.ever.cloud.android.remote.NDataMapperKt.toAlbum(r0)
            if (r1 == 0) goto Lb7
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
            r4.L$0 = r1
            r4.label = r2
            java.lang.Object r0 = r6.saveAlbums(r0, r4)
            if (r0 != r3) goto L2b
            return r3
        La8:
            cn.ever.cloud.android.services.AlbumService$createPredefineAlbum$1 r4 = new cn.ever.cloud.android.services.AlbumService$createPredefineAlbum$1
            r4.<init>(r3)
            goto L16
        Laf:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lb7:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.services.AlbumService.createPredefineAlbum(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object deleteAlbum(long r14, kotlin.coroutines.Continuation<? super java.lang.Boolean> r16) {
        /*
            r13 = this;
            r3 = r16
            boolean r0 = r3 instanceof cn.ever.cloud.android.services.AlbumService.C2426941
            if (r0 == 0) goto Lb7
            r4 = r3
            cn.ever.cloud.android.services.AlbumService$deleteAlbum$1 r4 = (cn.ever.cloud.android.services.AlbumService.C2426941) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lb7
            int r2 = r2 - r1
            r4.label = r2
        L14:
            java.lang.Object r7 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 2
            r1 = 1
            if (r0 == 0) goto L3e
            if (r0 == r1) goto L34
            if (r0 != r2) goto Lbe
            java.lang.Object r6 = r4.L$0
            cn.ever.cloud.android.entity.Album r6 = (cn.ever.cloud.android.entity.Album) r6
            kotlin.ResultKt.throwOnFailure(r7)
        L2b:
            boolean r0 = r6.isDeleted()
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r0
        L34:
            long r14 = r4.J$0
            java.lang.Object r5 = r4.L$0
            cn.ever.cloud.android.services.AlbumService r5 = (cn.ever.cloud.android.services.AlbumService) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L72
        L3e:
            kotlin.ResultKt.throwOnFailure(r7)
            cn.ever.cloud.android.entity.SyncCommand r0 = cn.ever.cloud.android.entity.SyncCommand.TagDelete
            cn.ever.cloud.network.entity.NCommand r6 = new cn.ever.cloud.network.entity.NCommand
            java.lang.String r7 = r0.getCommandName()
            long r8 = r0.getCommandId()
            long r10 = java.lang.System.currentTimeMillis()
            cn.ever.cloud.network.entity.NDeleteTagParam r12 = new cn.ever.cloud.network.entity.NDeleteTagParam
            r12.<init>(r14)
            r6.<init>(r7, r8, r10, r12)
            cn.ever.cloud.network.entity.NPostSyncCommandRequest r5 = new cn.ever.cloud.network.entity.NPostSyncCommandRequest
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r6)
            r5.<init>(r0)
            cn.ever.cloud.network.api.ApiClient r0 = r13.apiClient
            r4.L$0 = r13
            r4.J$0 = r14
            r4.label = r1
            java.lang.Object r7 = r0.postSyncCommand(r5, r4)
            if (r7 != r3) goto L71
            return r3
        L71:
            r5 = r13
        L72:
            cn.ever.cloud.network.entity.NGenericResponse1 r7 = (cn.ever.cloud.network.entity.NGenericResponse1) r7
            java.lang.Object r0 = r7.getData()
            cn.ever.cloud.network.entity.NPostSyncCommandResponseData r0 = (cn.ever.cloud.network.entity.NPostSyncCommandResponseData) r0
            r1 = 0
            if (r0 == 0) goto Lc6
            java.util.List r0 = r0.getResults()
            if (r0 == 0) goto Lc6
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r0)
            cn.ever.cloud.network.entity.NCommandResult r0 = (cn.ever.cloud.network.entity.NCommandResult) r0
            if (r0 == 0) goto Lc6
            cn.ever.cloud.network.entity.NCommandResultData r0 = r0.getData()
            if (r0 == 0) goto Lc6
            cn.ever.cloud.network.entity.NPackTag r0 = r0.getTag()
            if (r0 == 0) goto Lc6
            cn.ever.cloud.android.entity.Album r6 = cn.ever.cloud.android.remote.NDataMapperKt.toAlbum(r0)
            if (r6 == 0) goto Lc6
            cn.ever.cloud.android.repo.AssetRepository r0 = r5.assetRepository
            java.util.List r1 = r0.getAlbumAssetRelationByAlbumId(r14)
            cn.ever.cloud.android.repo.AssetRepository r0 = r5.assetRepository
            r0.deleteAlbumAssetRelations(r1)
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r6)
            r4.L$0 = r6
            r4.label = r2
            java.lang.Object r0 = r5.saveAlbums(r0, r4)
            if (r0 != r3) goto L2b
            return r3
        Lb7:
            cn.ever.cloud.android.services.AlbumService$deleteAlbum$1 r4 = new cn.ever.cloud.android.services.AlbumService$deleteAlbum$1
            r4.<init>(r3)
            goto L14
        Lbe:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lc6:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.services.AlbumService.deleteAlbum(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0042 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getAlbum(long r7, kotlin.coroutines.Continuation<? super cn.ever.cloud.android.entity.Album> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof cn.ever.cloud.android.services.AlbumService.C2426961
            if (r0 == 0) goto L73
            r5 = r9
            cn.ever.cloud.android.services.AlbumService$getAlbum$1 r5 = (cn.ever.cloud.android.services.AlbumService.C2426961) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L73
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 1
            if (r0 == 0) goto L43
            if (r0 != r2) goto L79
            long r7 = r5.J$0
            java.lang.Object r0 = r5.L$3
            cn.ever.cloud.android.entity.Album r0 = (cn.ever.cloud.android.entity.Album) r0
            java.lang.Object r4 = r5.L$2
            cn.ever.cloud.android.entity.Album r4 = (cn.ever.cloud.android.entity.Album) r4
            java.lang.Object r3 = r5.L$1
            java.lang.Object r2 = r5.L$0
            cn.ever.cloud.android.services.AlbumService r2 = (cn.ever.cloud.android.services.AlbumService) r2
            kotlin.ResultKt.throwOnFailure(r1)
        L32:
            java.lang.Long r1 = (java.lang.Long) r1
            r0.setCoverLink(r1)
        L37:
            cn.ever.cloud.android.services.AlbumService$getAlbum$$inlined$apply$lambda$1 r1 = new cn.ever.cloud.android.services.AlbumService$getAlbum$$inlined$apply$lambda$1
            r0 = 0
            r1.<init>(r4, r0, r2, r5)
            r4.setGetCoverClosure(r1)
            if (r3 == 0) goto L81
            return r3
        L43:
            kotlin.ResultKt.throwOnFailure(r1)
            cn.ever.cloud.android.repo.AlbumRepository r0 = r6.albumRepository
            cn.ever.cloud.android.entity.Album r4 = r0.getAlbum(r7)
            if (r4 == 0) goto L81
            java.lang.Long r0 = r4.getCoverLink()
            if (r0 != 0) goto L70
            long r0 = r4.getAlbumId()
            r5.L$0 = r6
            r5.L$1 = r4
            r5.L$2 = r4
            r5.L$3 = r4
            r5.J$0 = r7
            r5.label = r2
            java.lang.Object r1 = r6.getAlbumFirstAssetCoverLink(r0, r5)
            if (r1 != r3) goto L6b
            return r3
        L6b:
            r2 = r6
            r0 = r4
            r3 = r4
            r4 = r0
            goto L32
        L70:
            r2 = r6
            r3 = r4
            goto L37
        L73:
            cn.ever.cloud.android.services.AlbumService$getAlbum$1 r5 = new cn.ever.cloud.android.services.AlbumService$getAlbum$1
            r5.<init>(r9)
            goto L12
        L79:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L81:
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "album is null, albumId: "
            r1.<init>(r0)
            r1.append(r7)
            java.lang.String r0 = r1.toString()
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.services.AlbumService.getAlbum(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object removeLocalAssets(long r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
        /*
            r18 = this;
            r4 = r21
            boolean r0 = r4 instanceof cn.ever.cloud.android.services.AlbumService.C2427011
            r5 = r18
            if (r0 == 0) goto L94
            r2 = r4
            cn.ever.cloud.android.services.AlbumService$removeLocalAssets$1 r2 = (cn.ever.cloud.android.services.AlbumService.C2427011) r2
            int r3 = r2.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r3 & r1
            if (r0 == 0) goto L94
            int r3 = r3 - r1
            r2.label = r3
        L16:
            java.lang.Object r4 = r2.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r2.label
            r0 = 1
            if (r3 == 0) goto L29
            if (r3 != r0) goto L9b
            kotlin.ResultKt.throwOnFailure(r4)
        L26:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r4)
            cn.ever.cloud.android.repo.AssetRepository r6 = r5.assetRepository
            r3 = r19
            java.util.List r6 = r6.getAlbumAssetRelationByAlbumId(r3)
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.Iterator r8 = r6.iterator()
        L3d:
            boolean r6 = r8.hasNext()
            if (r6 == 0) goto L5e
            java.lang.Object r7 = r8.next()
            r6 = r7
            cn.ever.cloud.android.entity.AlbumAssetRelation r6 = (cn.ever.cloud.android.entity.AlbumAssetRelation) r6
            boolean r6 = r6.hasCloud()
            r6 = r6 ^ 1
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
            boolean r6 = r6.booleanValue()
            if (r6 == 0) goto L3d
            r9.add(r7)
            goto L3d
        L5e:
            cn.ever.cloud.android.repo.AssetRepository r6 = r5.assetRepository
            r6.deleteAlbumAssetRelations(r9)
            long r12 = java.lang.System.currentTimeMillis()
            cn.ever.cloud.android.repo.AlbumRepository r6 = r5.albumRepository
            cn.ever.cloud.android.entity.Album r6 = r6.getAlbum(r3)
            if (r6 == 0) goto L26
            long r7 = r6.albumId
            java.lang.String r9 = r6.name
            long r10 = r6.createAt
            boolean r14 = r6.isDeleted
            java.lang.Long r15 = r6.coverLink
            java.lang.String r4 = r6.coverMd5
            kotlin.jvm.functions.Function2<? super java.lang.Long, ? super kotlin.coroutines.Continuation<? super cn.ever.cloud.android.entity.Asset>, ? extends java.lang.Object> r3 = r6.getCoverClosure
            r17 = r3
            r16 = r4
            cn.ever.cloud.android.entity.Album r3 = r6.copy(r7, r9, r10, r12, r14, r15, r16, r17)
            if (r3 == 0) goto L26
            java.util.List r3 = kotlin.collections.CollectionsKt.listOf(r3)
            r2.label = r0
            java.lang.Object r0 = r5.saveAlbums(r3, r2)
            if (r0 != r1) goto L26
            return r1
        L94:
            cn.ever.cloud.android.services.AlbumService$removeLocalAssets$1 r2 = new cn.ever.cloud.android.services.AlbumService$removeLocalAssets$1
            r2.<init>(r4)
            goto L16
        L9b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.services.AlbumService.removeLocalAssets(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object saveAlbums(List<Album> list, Continuation<? super Unit> continuation) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Boxing.boxBoolean(!((Album) obj).isDeleted()).booleanValue()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (Boxing.boxBoolean(((Album) obj2).isDeleted()).booleanValue()) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(Boxing.boxLong(((Album) it.next()).getAlbumId()));
        }
        this.albumRepository.upsertAlbums(list);
        if ((!arrayList.isEmpty()) || (!arrayList3.isEmpty())) {
            LogHelper logHelper = LogHelper.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("send album change in ");
            sb.append(ThreadMethodProxy.currentThread());
            logHelper.d("AlbumService", StringBuilderCache.release(sb));
            this.albumChangeEventBus.notifyAlbums(new AlbumChange(arrayList, arrayList3));
        }
        return Unit.INSTANCE;
    }

    private final List<AlbumAssetRelation> mapToRelation(long j, List<LocalAsset> list, long j2) {
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (LocalAsset localAsset : list) {
            arrayList.add(new AlbumAssetRelation(IdGenerator.INSTANCE.gen(0), j, localAsset.getLocalId(), 0L, j2, localAsset.getTakenMs(), 0));
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
    
        if (r0 != null) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final /* synthetic */ java.lang.Object getAssetByLink(long r8, java.lang.Long r10, kotlin.coroutines.Continuation<? super cn.ever.cloud.android.entity.Asset> r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof cn.ever.cloud.android.services.AlbumService.C2426971
            if (r0 == 0) goto L56
            r6 = r11
            cn.ever.cloud.android.services.AlbumService$getAssetByLink$1 r6 = (cn.ever.cloud.android.services.AlbumService.C2426971) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L56
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r1 = r6.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L38
            if (r0 != r3) goto L5c
            java.lang.Object r3 = r6.L$0
            cn.ever.cloud.android.services.AlbumService r3 = (cn.ever.cloud.android.services.AlbumService) r3
            kotlin.ResultKt.throwOnFailure(r1)
        L27:
            java.lang.Long r1 = (java.lang.Long) r1
            if (r1 == 0) goto L37
            cn.ever.cloud.android.repo.AssetRepository r2 = r3.assetRepository
            long r0 = r1.longValue()
            cn.ever.cloud.android.entity.AlbumAssetRelation r0 = r2.getAlbumAssetRelationByLinkId(r0)
            if (r0 != 0) goto L65
        L37:
            return r4
        L38:
            kotlin.ResultKt.throwOnFailure(r1)
            if (r10 == 0) goto L37
            cn.ever.cloud.android.repo.AssetRepository r2 = r7.assetRepository
            long r0 = r10.longValue()
            cn.ever.cloud.android.entity.AlbumAssetRelation r0 = r2.getAlbumAssetRelationByLinkId(r0)
            if (r0 != 0) goto L64
            r6.L$0 = r7
            r6.label = r3
            java.lang.Object r1 = r7.getAlbumFirstAssetCoverLink(r8, r6)
            if (r1 != r5) goto L54
            return r5
        L54:
            r3 = r7
            goto L27
        L56:
            cn.ever.cloud.android.services.AlbumService$getAssetByLink$1 r6 = new cn.ever.cloud.android.services.AlbumService$getAssetByLink$1
            r6.<init>(r11)
            goto L12
        L5c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L64:
            r3 = r7
        L65:
            cn.ever.cloud.android.services.AssetService r1 = r3.assetService
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
            java.util.List r1 = r1.getAssetsByRelations(r0)
            r0 = 0
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r1, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.services.AlbumService.getAssetByLink(long, java.lang.Long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bf  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0058 -> B:12:0x003f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0073 -> B:11:0x003a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchAlbums(java.lang.String r10, int r11, kotlin.coroutines.Continuation<? super cn.ever.cloud.android.entity.PageData<cn.ever.cloud.android.entity.Album>> r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof cn.ever.cloud.android.services.AlbumService.C2426951
            if (r0 == 0) goto Lb8
            r4 = r12
            cn.ever.cloud.android.services.AlbumService$fetchAlbums$1 r4 = (cn.ever.cloud.android.services.AlbumService.C2426951) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lb8
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r3 = 1
            if (r0 == 0) goto L76
            if (r0 != r3) goto Lc6
            java.lang.Object r0 = r4.L$5
            cn.ever.cloud.android.entity.Album r0 = (cn.ever.cloud.android.entity.Album) r0
            java.lang.Object r8 = r4.L$4
            cn.ever.cloud.android.entity.Album r8 = (cn.ever.cloud.android.entity.Album) r8
            java.lang.Object r7 = r4.L$3
            java.util.Iterator r7 = (java.util.Iterator) r7
            java.lang.Object r6 = r4.L$2
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r10 = r4.L$1
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r2 = r4.L$0
            cn.ever.cloud.android.services.AlbumService r2 = (cn.ever.cloud.android.services.AlbumService) r2
            kotlin.ResultKt.throwOnFailure(r1)
        L3a:
            java.lang.Long r1 = (java.lang.Long) r1
            r0.setCoverLink(r1)
        L3f:
            cn.ever.cloud.android.services.AlbumService$fetchAlbums$$inlined$forEach$lambda$1 r1 = new cn.ever.cloud.android.services.AlbumService$fetchAlbums$$inlined$forEach$lambda$1
            r0 = 0
            r1.<init>(r8, r0, r2, r4)
            r8.setGetCoverClosure(r1)
        L48:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto Lbf
            java.lang.Object r8 = r7.next()
            cn.ever.cloud.android.entity.Album r8 = (cn.ever.cloud.android.entity.Album) r8
            java.lang.Long r0 = r8.getCoverLink()
            if (r0 != 0) goto L3f
            long r0 = r8.getAlbumId()
            r4.L$0 = r2
            r4.L$1 = r10
            r4.L$2 = r6
            r4.L$3 = r7
            r4.L$4 = r8
            r4.L$5 = r8
            r4.label = r3
            java.lang.Object r1 = r2.getAlbumFirstAssetCoverLink(r0, r4)
            if (r1 != r5) goto L73
            return r5
        L73:
            r0 = r8
            r8 = r0
            goto L3a
        L76:
            kotlin.ResultKt.throwOnFailure(r1)
            cn.ever.cloud.android.repo.AlbumRepository r0 = r9.albumRepository
            java.util.List r0 = r0.getAlbums()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r2 = r0.iterator()
        L88:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto La9
            java.lang.Object r1 = r2.next()
            r0 = r1
            cn.ever.cloud.android.entity.Album r0 = (cn.ever.cloud.android.entity.Album) r0
            boolean r0 = r0.isDeleted()
            r0 = r0 ^ 1
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L88
            r6.add(r1)
            goto L88
        La9:
            cn.ever.cloud.android.services.AlbumService$fetchAlbums$$inlined$sortedByDescending$1 r0 = new cn.ever.cloud.android.services.AlbumService$fetchAlbums$$inlined$sortedByDescending$1
            r0.<init>()
            java.util.List r6 = kotlin.collections.CollectionsKt.sortedWith(r6, r0)
            java.util.Iterator r7 = r6.iterator()
            r2 = r9
            goto L48
        Lb8:
            cn.ever.cloud.android.services.AlbumService$fetchAlbums$1 r4 = new cn.ever.cloud.android.services.AlbumService$fetchAlbums$1
            r4.<init>(r12)
            goto L12
        Lbf:
            cn.ever.cloud.android.entity.PageData r1 = new cn.ever.cloud.android.entity.PageData
            r0 = 0
            r1.<init>(r0, r10, r6)
            return r1
        Lc6:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.services.AlbumService.fetchAlbums(java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object modifyAlbumCover(long r22, java.lang.String r24, kotlin.coroutines.Continuation<? super java.lang.Boolean> r25) {
        /*
            r21 = this;
            r5 = r25
            boolean r0 = r5 instanceof cn.ever.cloud.android.services.AlbumService.C2426981
            r4 = r21
            if (r0 == 0) goto Lbc
            r3 = r5
            cn.ever.cloud.android.services.AlbumService$modifyAlbumCover$1 r3 = (cn.ever.cloud.android.services.AlbumService.C2426981) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lbc
            int r2 = r2 - r1
            r3.label = r2
        L16:
            java.lang.Object r7 = r3.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r5 = r3.label
            r1 = 2
            r0 = 1
            if (r5 == 0) goto L36
            if (r5 == r0) goto L2e
            if (r5 != r1) goto Lc3
            kotlin.ResultKt.throwOnFailure(r7)
        L29:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r0
        L2e:
            java.lang.Object r6 = r3.L$0
            cn.ever.cloud.android.services.AlbumService r6 = (cn.ever.cloud.android.services.AlbumService) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L82
        L36:
            kotlin.ResultKt.throwOnFailure(r7)
            cn.ever.cloud.android.entity.AssetIdUtil r6 = cn.ever.cloud.android.entity.AssetIdUtil.INSTANCE
            cn.ever.cloud.android.entity.AssetIdUtil$AssetIdType r5 = cn.ever.cloud.android.entity.AssetIdUtil.AssetIdType.LINK_ID
            r7 = r24
            long r5 = r6.parseAssetId(r7, r5)
            cn.ever.cloud.android.repo.AlbumRepository r7 = r4.albumRepository
            r8 = r22
            r7.updateAlbumCover(r8, r5)
            cn.ever.cloud.android.entity.SyncCommand r7 = cn.ever.cloud.android.entity.SyncCommand.TagUpdate
            cn.ever.cloud.network.entity.NCommand r14 = new cn.ever.cloud.network.entity.NCommand
            java.lang.String r15 = r7.getCommandName()
            long r16 = r7.getCommandId()
            long r18 = java.lang.System.currentTimeMillis()
            cn.ever.cloud.network.entity.NUpdateTagParam r7 = new cn.ever.cloud.network.entity.NUpdateTagParam
            r10 = 0
            java.lang.Long r12 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r5)
            r11 = r10
            r13 = r10
            r7.<init>(r8, r10, r11, r12, r13)
            r20 = r7
            r14.<init>(r15, r16, r18, r20)
            cn.ever.cloud.network.entity.NPostSyncCommandRequest r6 = new cn.ever.cloud.network.entity.NPostSyncCommandRequest
            java.util.List r5 = kotlin.collections.CollectionsKt.listOf(r14)
            r6.<init>(r5)
            cn.ever.cloud.network.api.ApiClient r5 = r4.apiClient
            r3.L$0 = r4
            r3.label = r0
            java.lang.Object r7 = r5.postSyncCommand(r6, r3)
            if (r7 != r2) goto L81
            return r2
        L81:
            r6 = r4
        L82:
            cn.ever.cloud.network.entity.NGenericResponse1 r7 = (cn.ever.cloud.network.entity.NGenericResponse1) r7
            java.lang.Object r4 = r7.getData()
            cn.ever.cloud.network.entity.NPostSyncCommandResponseData r4 = (cn.ever.cloud.network.entity.NPostSyncCommandResponseData) r4
            r5 = 0
            if (r4 == 0) goto Lcb
            java.util.List r4 = r4.getResults()
            if (r4 == 0) goto Lcb
            java.lang.Object r4 = kotlin.collections.CollectionsKt.first(r4)
            cn.ever.cloud.network.entity.NCommandResult r4 = (cn.ever.cloud.network.entity.NCommandResult) r4
            if (r4 == 0) goto Lcb
            cn.ever.cloud.network.entity.NCommandResultData r4 = r4.getData()
            if (r4 == 0) goto Lcb
            cn.ever.cloud.network.entity.NPackTag r4 = r4.getTag()
            if (r4 == 0) goto Lcb
            cn.ever.cloud.android.entity.Album r4 = cn.ever.cloud.android.remote.NDataMapperKt.toAlbum(r4)
            if (r4 == 0) goto Lcb
            java.util.List r4 = kotlin.collections.CollectionsKt.listOf(r4)
            r3.L$0 = r5
            r3.label = r1
            java.lang.Object r1 = r6.saveAlbums(r4, r3)
            if (r1 != r2) goto L29
            return r2
        Lbc:
            cn.ever.cloud.android.services.AlbumService$modifyAlbumCover$1 r3 = new cn.ever.cloud.android.services.AlbumService$modifyAlbumCover$1
            r3.<init>(r5)
            goto L16
        Lc3:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lcb:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.services.AlbumService.modifyAlbumCover(long, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object renameAlbum(long r22, java.lang.String r24, kotlin.coroutines.Continuation<? super java.lang.Boolean> r25) {
        /*
            r21 = this;
            r3 = r25
            boolean r0 = r3 instanceof cn.ever.cloud.android.services.AlbumService.C2427021
            r6 = r21
            if (r0 == 0) goto Lab
            r4 = r3
            cn.ever.cloud.android.services.AlbumService$renameAlbum$1 r4 = (cn.ever.cloud.android.services.AlbumService.C2427021) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lab
            int r2 = r2 - r1
            r4.label = r2
        L16:
            java.lang.Object r5 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 2
            r1 = 1
            if (r0 == 0) goto L36
            if (r0 == r1) goto L2e
            if (r0 != r2) goto Lb2
            kotlin.ResultKt.throwOnFailure(r5)
        L29:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r1)
            return r0
        L2e:
            java.lang.Object r6 = r4.L$0
            cn.ever.cloud.android.services.AlbumService r6 = (cn.ever.cloud.android.services.AlbumService) r6
            kotlin.ResultKt.throwOnFailure(r5)
            goto L71
        L36:
            kotlin.ResultKt.throwOnFailure(r5)
            cn.ever.cloud.android.entity.SyncCommand r0 = cn.ever.cloud.android.entity.SyncCommand.TagUpdate
            cn.ever.cloud.network.entity.NCommand r14 = new cn.ever.cloud.network.entity.NCommand
            java.lang.String r15 = r0.getCommandName()
            long r16 = r0.getCommandId()
            long r18 = java.lang.System.currentTimeMillis()
            cn.ever.cloud.network.entity.NUpdateTagParam r7 = new cn.ever.cloud.network.entity.NUpdateTagParam
            r11 = 0
            r10 = r24
            r8 = r22
            r12 = r11
            r13 = r11
            r7.<init>(r8, r10, r11, r12, r13)
            r20 = r7
            r14.<init>(r15, r16, r18, r20)
            cn.ever.cloud.network.entity.NPostSyncCommandRequest r5 = new cn.ever.cloud.network.entity.NPostSyncCommandRequest
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r14)
            r5.<init>(r0)
            cn.ever.cloud.network.api.ApiClient r0 = r6.apiClient
            r4.L$0 = r6
            r4.label = r1
            java.lang.Object r5 = r0.postSyncCommand(r5, r4)
            if (r5 != r3) goto L70
            return r3
        L70:
            r6 = r6
        L71:
            cn.ever.cloud.network.entity.NGenericResponse1 r5 = (cn.ever.cloud.network.entity.NGenericResponse1) r5
            java.lang.Object r0 = r5.getData()
            cn.ever.cloud.network.entity.NPostSyncCommandResponseData r0 = (cn.ever.cloud.network.entity.NPostSyncCommandResponseData) r0
            r5 = 0
            if (r0 == 0) goto Lba
            java.util.List r0 = r0.getResults()
            if (r0 == 0) goto Lba
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r0)
            cn.ever.cloud.network.entity.NCommandResult r0 = (cn.ever.cloud.network.entity.NCommandResult) r0
            if (r0 == 0) goto Lba
            cn.ever.cloud.network.entity.NCommandResultData r0 = r0.getData()
            if (r0 == 0) goto Lba
            cn.ever.cloud.network.entity.NPackTag r0 = r0.getTag()
            if (r0 == 0) goto Lba
            cn.ever.cloud.android.entity.Album r0 = cn.ever.cloud.android.remote.NDataMapperKt.toAlbum(r0)
            if (r0 == 0) goto Lba
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
            r4.L$0 = r5
            r4.label = r2
            java.lang.Object r0 = r6.saveAlbums(r0, r4)
            if (r0 != r3) goto L29
            return r3
        Lab:
            cn.ever.cloud.android.services.AlbumService$renameAlbum$1 r4 = new cn.ever.cloud.android.services.AlbumService$renameAlbum$1
            r4.<init>(r3)
            goto L16
        Lb2:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lba:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.services.AlbumService.renameAlbum(long, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x033e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0366  */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object removeAssets(long r21, java.util.List<java.lang.String> r23, kotlin.coroutines.Continuation<? super kotlin.Unit> r24) {
        /*
            Method dump skipped, instructions count: 903
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.services.AlbumService.removeAssets(long, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0087 A[LOOP:0: B:13:0x0081->B:15:0x0087, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x024f  */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object addAssets(long r33, java.util.List<java.lang.String> r35, boolean r36, kotlin.coroutines.Continuation<? super java.util.List<java.lang.String>> r37) {
        /*
            Method dump skipped, instructions count: 607
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.services.AlbumService.addAssets(long, java.util.List, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public AlbumService(AlbumRepository albumRepository, AssetRepository assetRepository, AssetService assetService, UploadService uploadService, TaskService taskService, ApiClient apiClient, AlbumChangeEventBus albumChangeEventBus) {
        Intrinsics.checkNotNullParameter(albumRepository, "albumRepository");
        Intrinsics.checkNotNullParameter(assetRepository, "assetRepository");
        Intrinsics.checkNotNullParameter(assetService, "assetService");
        Intrinsics.checkNotNullParameter(uploadService, "uploadService");
        Intrinsics.checkNotNullParameter(taskService, "taskService");
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        Intrinsics.checkNotNullParameter(albumChangeEventBus, "albumChangeEventBus");
        this.albumRepository = albumRepository;
        this.assetRepository = assetRepository;
        this.assetService = assetService;
        this.uploadService = uploadService;
        this.taskService = taskService;
        this.apiClient = apiClient;
        this.albumChangeEventBus = albumChangeEventBus;
        LogHelper logHelper = LogHelper.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init album service: ");
        sb.append(this);
        logHelper.d("AlbumService", StringBuilderCache.release(sb));
    }
}
