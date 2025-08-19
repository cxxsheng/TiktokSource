package cn.ever.cloud.android.services.task.entity;

import cn.ever.cloud.android.entity.Album;
import cn.ever.cloud.android.entity.AlbumAssetRelation;
import cn.ever.cloud.android.entity.CloudAsset;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public final class CommandResultData {
    public final List<CloudAsset> asset;
    public final List<AlbumAssetRelation> relations;
    public final List<Album> tags;

    private Object[] getObjects() {
        return new Object[]{this.asset, this.tags, this.relations};
    }

    public final CommandResultData copy(List<CloudAsset> list, List<Album> list2, List<AlbumAssetRelation> list3) {
        return new CommandResultData(list, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CommandResultData) {
            return CheckNpe.checkEqual(((CommandResultData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CommandResultData:%s,%s,%s", getObjects());
    }

    public final List<CloudAsset> getAsset() {
        return this.asset;
    }

    public final List<AlbumAssetRelation> getRelations() {
        return this.relations;
    }

    public final List<Album> getTags() {
        return this.tags;
    }

    public CommandResultData(List<CloudAsset> list, List<Album> list2, List<AlbumAssetRelation> list3) {
        this.asset = list;
        this.tags = list2;
        this.relations = list3;
    }
}
