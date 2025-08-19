package cn.ever.cloud.android.config;

import java.util.Map;
import kotlin.Triple;

/* loaded from: classes6.dex */
public interface NetworkConfig {
    NetworkDomain domain();

    Map<String, String> getCommonParams();

    Map<String, String> getPassportHeader();

    boolean isBoe();

    Triple<Long, Long, Long> timeout();

    String userAgent();
}
