package X;

import bolts.Task;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest;
import com.ss.android.ugc.aweme.search.vision.result.v1.model.PhotoSearchRepoV1;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hBI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1198370hBI {
    public static final Map<PhotoEnterModel, Task<ChunkDataStream<ECSearchCommodityResponse>>> LIZ = new ConcurrentHashMap();
    public static final Map<String, SearchPhotoRequest> LIZIZ = new ConcurrentHashMap();

    public static void LIZ(PhotoEnterModel photoEnterModel, PhotoSearchRepoV1 photoSearchRepo, byte[] bArr) {
        String localFilePath;
        Intrinsics.checkNotNullParameter(photoEnterModel, "photoEnterModel");
        Intrinsics.checkNotNullParameter(photoSearchRepo, "photoSearchRepo");
        SearchPhotoRequest searchPhotoRequest = new SearchPhotoRequest();
        searchPhotoRequest.LIZ = bArr;
        String searchImageUrl = photoEnterModel.getSearchImageUrl();
        if (searchImageUrl == null) {
            searchImageUrl = "";
        }
        searchPhotoRequest.LIZJ = searchImageUrl;
        searchPhotoRequest.LIZIZ = null;
        searchPhotoRequest.LIZLLL = null;
        searchPhotoRequest.LJ = null;
        searchPhotoRequest.LJI = photoEnterModel.getEnterMethod();
        searchPhotoRequest.LJFF = null;
        searchPhotoRequest.LJIIIZ = photoEnterModel.getEnterFromSecond();
        searchPhotoRequest.LJIILIIL = photoEnterModel.getClientEngineExtra();
        searchPhotoRequest.setPrefetch(true);
        Task<ChunkDataStream<ECSearchCommodityResponse>> taskLIZ = photoSearchRepo.LIZ(searchPhotoRequest, null, null);
        if (!C1020003s3.LIZIZ(photoEnterModel.getSearchImageUrl())) {
            localFilePath = photoEnterModel.getSearchImageUrl();
        } else {
            if (!C1020003s3.LIZIZ(photoEnterModel.getLocalFilePath())) {
                localFilePath = photoEnterModel.getLocalFilePath();
            }
            ((ConcurrentHashMap) LIZ).put(photoEnterModel, taskLIZ);
        }
        if (localFilePath != null) {
            ((ConcurrentHashMap) LIZIZ).put(localFilePath, searchPhotoRequest);
        }
        ((ConcurrentHashMap) LIZ).put(photoEnterModel, taskLIZ);
    }
}
