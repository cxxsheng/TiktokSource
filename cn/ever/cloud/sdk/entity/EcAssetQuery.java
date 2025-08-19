package cn.ever.cloud.sdk.entity;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class EcAssetQuery {
    public final long albumId;
    public final EcPageParams pageParams;

    public final long getAlbumId() {
        return this.albumId;
    }

    public final EcPageParams getPageParams() {
        return this.pageParams;
    }

    public static final class Builder {
        public Long albumId;
        public final EcPageParams ecPageParams;

        public final EcAssetQuery build() {
            EcPageParams ecPageParams = this.ecPageParams;
            Long l = this.albumId;
            Intrinsics.checkNotNull(l);
            return new EcAssetQuery(ecPageParams, l.longValue());
        }

        public final Builder albumId(long j) {
            this.albumId = Long.valueOf(j);
            return this;
        }

        public Builder(EcPageParams ecPageParams) {
            Intrinsics.checkNotNullParameter(ecPageParams, "ecPageParams");
            this.ecPageParams = ecPageParams;
        }
    }

    public EcAssetQuery(EcPageParams pageParams, long j) {
        Intrinsics.checkNotNullParameter(pageParams, "pageParams");
        this.pageParams = pageParams;
        this.albumId = j;
    }
}
