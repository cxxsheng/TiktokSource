package cn.ever.cloud.android.remote;

import cn.ever.cloud.android.entity.Album;
import cn.ever.cloud.android.entity.AlbumAssetRelation;
import cn.ever.cloud.android.entity.CloudAsset;
import cn.ever.cloud.android.entity.Storage;
import cn.ever.cloud.android.repo.AssetRepository;
import cn.ever.cloud.network.api.ApiClient;
import cn.ever.cloud.network.entity.NAsset;
import cn.ever.cloud.network.entity.NPackTag;
import cn.ever.cloud.network.entity.NTagV2;
import cn.ever.cloud.network.entity.NUserProfile;
import cn.ever.cloud.utils.KotlinExtKt;
import cn.ever.cloud.utils.LogHelper;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes6.dex */
public final class SyncRemoteRepo {
    public static final Companion Companion = new Companion();
    public final ApiClient apiClient;
    public final AssetRepository assetRepository;

    public static final class Companion {
    }

    @DebugMetadata(c = "cn.ever.cloud.android.remote.SyncRemoteRepo", f = "SyncRemoteRepo.kt", i = {0}, l = {28}, m = "getUpdates", n = {"this"}, s = {"L$0"})
    /* renamed from: cn.ever.cloud.android.remote.SyncRemoteRepo$getUpdates$1, reason: invalid class name */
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
            return SyncRemoteRepo.this.getUpdates(null, this);
        }
    }

    private final Storage mapUserProfile(NUserProfile nUserProfile) {
        if (nUserProfile != null) {
            return new Storage(nUserProfile.getId(), nUserProfile.getQuota(), nUserProfile.getUsage(), nUserProfile.getMediaNum());
        }
        return null;
    }

    private final List<CloudAsset> mapCloudAssets(List<NAsset> list) {
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(SyncRemoteRepoKt.toCloudAsset((NAsset) it.next()));
        }
        return arrayList;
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

    private final List<Album> mapAlbums(List<NPackTag> list) {
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (NPackTag nPackTag : list) {
            arrayList.add(new Album(nPackTag.getId(), nPackTag.getDisplayName(), nPackTag.getCreatedAtUtc(), nPackTag.getModifiedTimeUtc(), nPackTag.getDeleted(), nPackTag.getCoverLink(), nPackTag.getCoverMd5(), new SyncRemoteRepo$mapAlbums$1$1(null)));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.ArrayList] */
    private final Pair<List<AlbumAssetRelation>, List<AlbumAssetRelation>> mapNewAddedAndDeletedRelations(List<NAsset> list) {
        Object objValueOf;
        Object objValueOf2;
        Object objValueOf3;
        Object objValueOf4;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((NAsset) it.next()).getId()));
        }
        List<AlbumAssetRelation> albumAssetRelationsByCloudId = this.assetRepository.getAlbumAssetRelationsByCloudId(arrayList);
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(albumAssetRelationsByCloudId, 10)), 16));
        for (Object obj : albumAssetRelationsByCloudId) {
            linkedHashMap.put(Long.valueOf(((AlbumAssetRelation) obj).getLinkId()), obj);
        }
        List<AlbumAssetRelation> listMapAlbumAssetRelations = mapAlbumAssetRelations(list);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listMapAlbumAssetRelations, 10)), 16));
        for (Object obj2 : listMapAlbumAssetRelations) {
            linkedHashMap2.put(Long.valueOf(((AlbumAssetRelation) obj2).getLinkId()), obj2);
        }
        Set setMinus = SetsKt___SetsKt.minus(linkedHashMap.keySet(), (Iterable) linkedHashMap2.keySet());
        Set setMinus2 = SetsKt___SetsKt.minus(linkedHashMap2.keySet(), (Iterable) linkedHashMap.keySet());
        LogHelper logHelper = LogHelper.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("album asset relation newLinks: ");
        if (linkedHashMap2.size() <= 10) {
            objValueOf = linkedHashMap2.toString();
        } else {
            objValueOf = Integer.valueOf(linkedHashMap2.size());
        }
        sb.append(objValueOf);
        logHelper.i("SyncRemoteRepo", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("album asset relation oldLinks: ");
        if (linkedHashMap.size() <= 10) {
            objValueOf2 = linkedHashMap.toString();
        } else {
            objValueOf2 = Integer.valueOf(linkedHashMap.size());
        }
        sb2.append(objValueOf2);
        logHelper.i("SyncRemoteRepo", StringBuilderCache.release(sb2));
        Object objEmptyList = CollectionsKt__CollectionsKt.emptyList();
        Object objEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        if (!setMinus.isEmpty()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("album asset relation toRemove: ");
            if (setMinus.size() <= 10) {
                objValueOf4 = setMinus.toString();
            } else {
                objValueOf4 = Integer.valueOf(setMinus.size());
            }
            sb3.append(objValueOf4);
            sb3.append(' ');
            logHelper.i("SyncRemoteRepo", StringBuilderCache.release(sb3));
            objEmptyList2 = new ArrayList();
            for (Object obj3 : albumAssetRelationsByCloudId) {
                if (setMinus.contains(Long.valueOf(((AlbumAssetRelation) obj3).getLinkId()))) {
                    objEmptyList2.add(obj3);
                }
            }
        }
        if (!setMinus2.isEmpty()) {
            LogHelper logHelper2 = LogHelper.INSTANCE;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("album asset relation toAdd: ");
            if (setMinus2.size() <= 10) {
                objValueOf3 = setMinus2.toString();
            } else {
                objValueOf3 = Integer.valueOf(setMinus2.size());
            }
            sb4.append(objValueOf3);
            logHelper2.i("SyncRemoteRepo", StringBuilderCache.release(sb4));
            objEmptyList = new ArrayList();
            for (Object obj4 : listMapAlbumAssetRelations) {
                if (setMinus2.contains(Long.valueOf(((AlbumAssetRelation) obj4).getLinkId()))) {
                    objEmptyList.add(obj4);
                }
            }
        }
        return new Pair<>(objEmptyList, objEmptyList2);
    }

    public SyncRemoteRepo(ApiClient apiClient, AssetRepository assetRepository) {
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        Intrinsics.checkNotNullParameter(assetRepository, "assetRepository");
        this.apiClient = apiClient;
        this.assetRepository = assetRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getUpdates(java.lang.String r11, kotlin.coroutines.Continuation<? super cn.ever.cloud.android.remote.PullUpdateResult> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof cn.ever.cloud.android.remote.SyncRemoteRepo.AnonymousClass1
            if (r0 == 0) goto L9e
            r5 = r12
            cn.ever.cloud.android.remote.SyncRemoteRepo$getUpdates$1 r5 = (cn.ever.cloud.android.remote.SyncRemoteRepo.AnonymousClass1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L9e
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r1 = r5.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r3 = 1
            if (r0 == 0) goto L70
            if (r0 != r3) goto La5
            java.lang.Object r3 = r5.L$0
            cn.ever.cloud.android.remote.SyncRemoteRepo r3 = (cn.ever.cloud.android.remote.SyncRemoteRepo) r3
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            cn.ever.cloud.network.entity.NGenericResponse2 r1 = (cn.ever.cloud.network.entity.NGenericResponse2) r1
            java.lang.Object r0 = r1.getData()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            cn.ever.cloud.network.entity.NGetUpdatesResponseData r0 = (cn.ever.cloud.network.entity.NGetUpdatesResponseData) r0
            cn.ever.cloud.network.entity.NGetUserResourcesResponseData r2 = r0.getUserData()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            java.lang.Object r9 = r1.getPagination()
            cn.ever.cloud.network.entity.NPagination r9 = (cn.ever.cloud.network.entity.NPagination) r9
            java.util.List r0 = r2.getAssetList()
            java.util.List r4 = r3.mapCloudAssets(r0)
            java.util.List r0 = r2.getTagList()
            java.util.List r5 = r3.mapAlbums(r0)
            java.util.List r0 = r2.getAssetList()
            kotlin.Pair r1 = r3.mapNewAddedAndDeletedRelations(r0)
            cn.ever.cloud.network.entity.NUserProfile r0 = r2.getUserProfile()
            cn.ever.cloud.android.entity.Storage r8 = r3.mapUserProfile(r0)
            cn.ever.cloud.android.remote.PullUpdateResult r3 = new cn.ever.cloud.android.remote.PullUpdateResult
            java.lang.Object r6 = r1.getFirst()
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r7 = r1.getSecond()
            java.util.List r7 = (java.util.List) r7
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return r3
        L70:
            kotlin.ResultKt.throwOnFailure(r1)
            cn.ever.cloud.utils.LogHelper r2 = cn.ever.cloud.utils.LogHelper.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getUpdates, cursor:"
            r1.append(r0)
            r1.append(r11)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "SyncRemoteRepo"
            r2.d(r0, r1)
            cn.ever.cloud.network.entity.NGetUpdatesRequest r1 = new cn.ever.cloud.network.entity.NGetUpdatesRequest
            r1.<init>(r11)
            cn.ever.cloud.network.api.ApiClient r0 = r10.apiClient
            r5.L$0 = r10
            r5.label = r3
            java.lang.Object r1 = r0.getUpdates(r1, r5)
            if (r1 != r4) goto L9c
            return r4
        L9c:
            r3 = r10
            goto L26
        L9e:
            cn.ever.cloud.android.remote.SyncRemoteRepo$getUpdates$1 r5 = new cn.ever.cloud.android.remote.SyncRemoteRepo$getUpdates$1
            r5.<init>(r12)
            goto L12
        La5:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.remote.SyncRemoteRepo.getUpdates(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
