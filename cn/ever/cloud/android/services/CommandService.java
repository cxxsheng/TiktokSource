package cn.ever.cloud.android.services;

import cn.ever.cloud.android.repo.AssetRepository;
import cn.ever.cloud.network.api.ApiClient;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CommandService {
    public final ApiClient apiClient;
    public final AssetRepository assetRepository;

    public CommandService(AssetRepository assetRepository, ApiClient apiClient) {
        Intrinsics.checkNotNullParameter(assetRepository, "assetRepository");
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        this.assetRepository = assetRepository;
        this.apiClient = apiClient;
    }
}
