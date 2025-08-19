package cn.ever.cloud.android.persistence.table;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DbToDelAsset {
    public final String assetId;
    public final String path;
    public final String uri;

    private Object[] getObjects() {
        return new Object[]{this.assetId, this.path, this.uri};
    }

    public final DbToDelAsset copy(String assetId, String str, String str2) {
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        return new DbToDelAsset(assetId, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DbToDelAsset) {
            return CheckNpe.checkEqual(((DbToDelAsset) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DbToDelAsset:%s,%s,%s", getObjects());
    }

    public final String getAssetId() {
        return this.assetId;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getUri() {
        return this.uri;
    }

    public DbToDelAsset(String assetId, String str, String str2) {
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        this.assetId = assetId;
        this.path = str;
        this.uri = str2;
    }
}
