package cn.ever.cloud.android.repo;

import cn.ever.cloud.android.entity.Album;
import java.util.List;

/* loaded from: classes6.dex */
public interface AlbumRepository {
    Album getAlbum(long j);

    List<Album> getAlbums();

    int updateAlbumCover(long j, long j2);

    void upsertAlbums(List<Album> list);
}
