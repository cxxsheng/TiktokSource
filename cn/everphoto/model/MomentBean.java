package cn.everphoto.model;

import X.C1876520yp5;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class MomentBean {
    public final List<AssetCVBean> assetCVBeans;
    public final AssetCVBean cover;
    public final C1876520yp5 momentInfo;

    public final List<AssetCVBean> getAssetCVBeans() {
        return this.assetCVBeans;
    }

    public final AssetCVBean getCover() {
        return this.cover;
    }

    public final C1876520yp5 getMomentInfo() {
        return this.momentInfo;
    }

    public MomentBean(C1876520yp5 momentInfo, AssetCVBean cover, List<AssetCVBean> assetCVBeans) {
        Intrinsics.checkNotNullParameter(momentInfo, "momentInfo");
        Intrinsics.checkNotNullParameter(cover, "cover");
        Intrinsics.checkNotNullParameter(assetCVBeans, "assetCVBeans");
        this.momentInfo = momentInfo;
        this.cover = cover;
        this.assetCVBeans = assetCVBeans;
    }
}
