package cn.ever.cloud.sdk;

import cn.ever.cloud.sdk.api.AlbumApi;
import cn.ever.cloud.sdk.api.AssetApi;
import cn.ever.cloud.sdk.api.DownloadApi;
import cn.ever.cloud.sdk.api.SyncApi;
import cn.ever.cloud.sdk.api.UploadApi;
import cn.ever.cloud.sdk.api.UserApi;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class EverCloudSdk {
    public static final Companion Companion = new Companion();
    public final CommonConfig commonConfig;
    public final DependConfig dependConfig;
    public final StrategyConfig strategyConfig;
    public final UserSdkProxy userSdkProxy;

    public final boolean destroy() {
        this.userSdkProxy.teardown();
        return true;
    }

    public final AlbumApi getAlbumApi() {
        return this.userSdkProxy.getAlbumApi$sdk_douyin_release();
    }

    public final AssetApi getAssetApi() {
        return this.userSdkProxy.getAssetApi$sdk_douyin_release();
    }

    public final DownloadApi getDownloadApi() {
        return this.userSdkProxy.getDownloadApi$sdk_douyin_release();
    }

    public final SyncApi getSyncApi() {
        return this.userSdkProxy.getSyncApi$sdk_douyin_release();
    }

    public final UploadApi getUploadApi() {
        return this.userSdkProxy.getUploadApi$sdk_douyin_release();
    }

    public final UserApi getUserApi() {
        return this.userSdkProxy.getUserApi$sdk_douyin_release();
    }

    public static final class Companion {
        public final EverCloudSdk create(CommonConfig commonConfig, StrategyConfig strategyConfig, DependConfig dependConfig) {
            Intrinsics.checkNotNullParameter(commonConfig, "commonConfig");
            Intrinsics.checkNotNullParameter(strategyConfig, "strategyConfig");
            Intrinsics.checkNotNullParameter(dependConfig, "dependConfig");
            return new EverCloudSdk(commonConfig, strategyConfig, dependConfig);
        }
    }

    public EverCloudSdk(CommonConfig commonConfig, StrategyConfig strategyConfig, DependConfig dependConfig) {
        this.commonConfig = commonConfig;
        this.strategyConfig = strategyConfig;
        this.dependConfig = dependConfig;
        this.userSdkProxy = new UserSdkProxy(this.commonConfig, this.strategyConfig, this.dependConfig);
    }
}
