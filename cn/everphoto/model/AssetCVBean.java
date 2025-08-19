package cn.everphoto.model;

import cn.everphoto.core.cvinfo.cache.DbAssetCVInfo;
import cn.everphoto.core.localmedia.Asset;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class AssetCVBean {
    public final Asset asset;
    public final DbAssetCVInfo cvInfo;

    public final Asset getAsset() {
        return this.asset;
    }

    public final DbAssetCVInfo getCvInfo() {
        return this.cvInfo;
    }

    public AssetCVBean(Asset asset, DbAssetCVInfo cvInfo) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        Intrinsics.checkNotNullParameter(cvInfo, "cvInfo");
        this.asset = asset;
        this.cvInfo = cvInfo;
    }
}
