package cn.ever.cloud.sdk;

import java.util.Map;

/* loaded from: classes6.dex */
public interface EcNetworkConfig {
    EcNetworkDomain domain();

    Map<String, String> getCommonParams();

    boolean isBoe();

    EcNetworkTimeout timeout();

    String userAgent();
}
