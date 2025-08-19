package cn.ever.cloud.android.api;

import cn.ever.cloud.android.entity.Album;
import cn.ever.cloud.android.entity.AlbumChange;
import cn.ever.cloud.android.entity.Media;
import cn.ever.cloud.android.entity.PageData;
import cn.ever.cloud.android.entity.PageParams;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* loaded from: classes6.dex */
public interface AlbumApi {

    public static final class DefaultImpls {
    }

    Object addAssets(long j, List<Media> list, Continuation<? super List<String>> continuation);

    Object addAssetsPredefineAlbumId(long j, List<Media> list, Continuation<? super List<String>> continuation);

    Object cancelAndRemove(long j, Continuation<? super Boolean> continuation);

    Object create(String str, Continuation<? super Album> continuation);

    Object createPredefineAlbum(long j, Continuation<? super Album> continuation);

    Object delete(long j, Continuation<? super Boolean> continuation);

    Object getAlbumInfo(long j, Continuation<? super Album> continuation);

    Object getAlbums(PageParams pageParams, Continuation<? super PageData<Album>> continuation);

    Flow<AlbumChange> getChange(Long l);

    Object modifyCover(long j, String str, Continuation<? super Boolean> continuation);

    Object removeAssets(long j, List<String> list, Continuation<? super Boolean> continuation);

    Object rename(long j, String str, Continuation<? super Boolean> continuation);
}
