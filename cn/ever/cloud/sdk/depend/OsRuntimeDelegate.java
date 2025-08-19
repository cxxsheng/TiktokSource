package cn.ever.cloud.sdk.depend;

import cn.ever.cloud.sdk.AppSignal;
import cn.ever.cloud.sdk.NetworkSignal;
import kotlinx.coroutines.flow.Flow;

/* loaded from: classes5.dex */
public interface OsRuntimeDelegate {
    Flow<AppSignal> appEventChanges();

    Flow<NetworkSignal> networkSignalChanges();
}
