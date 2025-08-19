package X;

import bolts.Task;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest;
import com.ss.android.ugc.aweme.search.vision.model.repo.PhotoSearchRepo;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hBH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1198360hBH {
    public static final Map<PhotoEnterModel, Task<ChunkDataStream<C1197550h9y>>> LIZ = new ConcurrentHashMap();
    public static final Map<String, SearchPhotoRequest> LIZIZ = new ConcurrentHashMap();
    public static C1183050gma LIZJ;

    public static void LIZ(PhotoEnterModel photoEnterModel, PhotoSearchRepo photoSearchRepo, byte[] bArr) {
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
        C1183050gma c1183050gma = LIZJ;
        if (c1183050gma != null) {
            photoSearchRepo.LIZJ = c1183050gma;
            LIZJ = null;
        }
        Task<ChunkDataStream<C1197550h9y>> taskLIZ = photoSearchRepo.LIZ(searchPhotoRequest, null, null);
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
