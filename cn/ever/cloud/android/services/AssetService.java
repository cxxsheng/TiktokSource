package cn.ever.cloud.android.services;

import android.net.Uri;
import android.util.Base64;
import cn.ever.cloud.android.entity.AlbumAssetRelation;
import cn.ever.cloud.android.entity.Asset;
import cn.ever.cloud.android.entity.AssetIdUtil;
import cn.ever.cloud.android.entity.LocalAsset;
import cn.ever.cloud.android.entity.Media;
import cn.ever.cloud.android.entity.PageData;
import cn.ever.cloud.android.repo.AssetRepository;
import cn.ever.cloud.network.api.ApiClient;
import cn.ever.cloud.utils.AesUtil;
import cn.ever.cloud.utils.LogHelper;
import cn.ever.cloud.utils.error.ClientError;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes6.dex */
public final class AssetService {
    public static final Companion Companion = new Companion();
    public final ApiClient apiClient;
    public final AssetRepository assetRepository;

    public static final class Companion {
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.AssetService", f = "AssetService.kt", i = {0, 0, 0}, l = {221}, m = "getVideoInfo", n = {"this", "cloudIdsMap", "destination$iv$iv"}, s = {"L$0", "L$1", "L$2"})
    /* renamed from: cn.ever.cloud.android.services.AssetService$getVideoInfo$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public Object L$4;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AssetService.this.getVideoInfo(null, this);
        }
    }

    public final List<Asset> getAssetsByRelations(List<AlbumAssetRelation> relations) {
        Intrinsics.checkNotNullParameter(relations, "relations");
        return relationToAssets(relations);
    }

    private final String formatCursor(AlbumAssetRelation albumAssetRelation) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(albumAssetRelation.getAddTime());
        sb.append('_');
        sb.append(albumAssetRelation.getTakenTime());
        sb.append('_');
        sb.append(albumAssetRelation.getLinkId());
        return StringBuilderCache.release(sb);
    }

    public final List<Asset> getAssetInfo(List<String> assetIds) {
        Intrinsics.checkNotNullParameter(assetIds, "assetIds");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(assetIds, 10));
        Iterator<T> it = assetIds.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(AssetIdUtil.INSTANCE.parseAssetId((String) it.next(), AssetIdUtil.AssetIdType.LINK_ID)));
        }
        return relationToAssets(this.assetRepository.getAlbumAssetRelationsByLinkId(arrayList));
    }

    private final List<LocalAsset> mediaToLocalAsset(List<Media> list) {
        boolean z;
        String string;
        String string2;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (Media media : list) {
            Uri parseUri = Uri.parse(media.getUriOrPath());
            Intrinsics.checkNotNullExpressionValue(parseUri, "parseUri");
            String scheme = parseUri.getScheme();
            if (scheme != null && scheme.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                string2 = parseUri.toString();
                string = null;
            } else {
                string = parseUri.toString();
                string2 = null;
            }
            arrayList.add(new LocalAsset(media.getMediaId(), string, string2, media.getTakenMs(), media.getDurationMs(), media.getMime(), media.getWidth(), media.getHeight(), media.getDeleteOnEnd()));
        }
        return arrayList;
    }

    public final List<String> importUpsertChangeMedias(List<Media> medias) {
        Intrinsics.checkNotNullParameter(medias, "medias");
        List<LocalAsset> listMediaToLocalAsset = mediaToLocalAsset(medias);
        this.assetRepository.upsertLocalAssets(listMediaToLocalAsset);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listMediaToLocalAsset, 10));
        Iterator<T> it = listMediaToLocalAsset.iterator();
        while (it.hasNext()) {
            arrayList.add(AssetIdUtil.INSTANCE.idToString(((LocalAsset) it.next()).getLocalId(), AssetIdUtil.AssetIdType.LOCAL_ID));
        }
        LogHelper logHelper = LogHelper.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("importUpsertChangeMedias return ids:");
        sb.append(arrayList);
        logHelper.d("AssetService", StringBuilderCache.release(sb));
        return arrayList;
    }

    private final Triple<Long, Long, Long> parseCursor(String str) throws NumberFormatException {
        long j;
        long j2;
        long j3;
        if (str != null && str.length() != 0) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"_"}, false, 0, 6, (Object) null);
            if (listSplit$default.size() >= 3) {
                j = Long.parseLong((String) listSplit$default.get(0));
                j3 = Long.parseLong((String) listSplit$default.get(1));
                j2 = Long.parseLong((String) listSplit$default.get(2));
            } else {
                LogHelper logHelper = LogHelper.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("split.size:");
                sb.append(listSplit$default.size());
                logHelper.e("AssetService", StringBuilderCache.release(sb));
                ClientError.Companion companion = ClientError.Companion;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cursor parse err, size:");
                sb2.append(listSplit$default);
                sb2.append(".size");
                throw companion.internal(StringBuilderCache.release(sb2));
            }
        } else {
            j = Long.MAX_VALUE;
            j2 = 0;
            j3 = Long.MAX_VALUE;
        }
        return new Triple<>(Long.valueOf(j), Long.valueOf(j3), Long.valueOf(j2));
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0153 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x015f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<cn.ever.cloud.android.entity.Asset> relationToAssets(java.util.List<cn.ever.cloud.android.entity.AlbumAssetRelation> r10) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.services.AssetService.relationToAssets(java.util.List):java.util.List");
    }

    public AssetService(AssetRepository assetRepository, ApiClient apiClient) {
        Intrinsics.checkNotNullParameter(assetRepository, "assetRepository");
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        this.assetRepository = assetRepository;
        this.apiClient = apiClient;
    }

    public final byte[] decrypt(String assetId, byte[] data) {
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        Intrinsics.checkNotNullParameter(data, "data");
        Asset asset = (Asset) CollectionsKt___CollectionsKt.firstOrNull((List) getAssetInfo(CollectionsKt__CollectionsJVMKt.listOf(assetId)));
        if (asset != null) {
            AesUtil aesUtil = AesUtil.INSTANCE;
            byte[] bArrDecode = Base64.decode(asset.getKey$sdk_impl_douyin_release(), 0);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "Base64.decode(assetInfo.key, Base64.DEFAULT)");
            return aesUtil.decrypt(data, bArrDecode);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get asset is null, assetId: ");
        sb.append(assetId);
        throw new NullPointerException(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01fb  */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.Map] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x01e9 -> B:11:0x003a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getVideoInfo(java.util.List<java.lang.String> r23, kotlin.coroutines.Continuation<? super java.util.List<cn.ever.cloud.android.entity.VideoInfo>> r24) {
        /*
            Method dump skipped, instructions count: 514
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.services.AssetService.getVideoInfo(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final PageData<Asset> fetchAssets(long j, String str, int i) throws NumberFormatException {
        LogHelper logHelper = LogHelper.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchAssets albumId:");
        sb.append(j);
        sb.append(", cursor:");
        sb.append(str);
        sb.append(", count:");
        sb.append(i);
        logHelper.d("AssetService", StringBuilderCache.release(sb));
        Triple<Long, Long, Long> cursor = parseCursor(str);
        List<AlbumAssetRelation> albumAssetRelation = this.assetRepository.getAlbumAssetRelation(j, cursor.getFirst().longValue(), cursor.getSecond().longValue(), cursor.getThird().longValue(), i);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("fetchAssets complete, albumId:");
        sb2.append(j);
        sb2.append(", cursor:");
        sb2.append(str);
        sb2.append(", count:");
        sb2.append(albumAssetRelation.size());
        logHelper.d("AssetService", StringBuilderCache.release(sb2));
        boolean z = false;
        if (albumAssetRelation.isEmpty()) {
            return new PageData<>(false, str, CollectionsKt__CollectionsKt.emptyList());
        }
        List<Asset> listRelationToAssets = relationToAssets(albumAssetRelation);
        AlbumAssetRelation albumAssetRelation2 = (AlbumAssetRelation) CollectionsKt___CollectionsKt.last((List) albumAssetRelation);
        if (listRelationToAssets.size() >= i) {
            z = true;
        }
        return new PageData<>(z, formatCursor(albumAssetRelation2), listRelationToAssets);
    }
}
