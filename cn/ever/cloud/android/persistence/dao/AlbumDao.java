package cn.ever.cloud.android.persistence.dao;

import cn.ever.cloud.android.persistence.table.DbAlbum;
import java.util.List;

/* loaded from: classes6.dex */
public interface AlbumDao {
    DbAlbum getAlbum(long j);

    List<DbAlbum> getAlbums();

    List<DbAlbum> getAlbums(List<Long> list);

    int updateAlbumCover(long j, long j2);

    List<Long> upsertAlbums(List<DbAlbum> list);
}
