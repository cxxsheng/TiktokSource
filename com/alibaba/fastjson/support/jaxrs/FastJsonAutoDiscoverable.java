package com.alibaba.fastjson.support.jaxrs;

import javax.ws.rs.core.FeatureContext;
import org.glassfish.jersey.internal.spi.AutoDiscoverable;

/* loaded from: classes49.dex */
public class FastJsonAutoDiscoverable implements AutoDiscoverable {
    public static volatile boolean autoDiscover = true;

    public void configure(FeatureContext featureContext) {
        if (!featureContext.getConfiguration().isRegistered(FastJsonFeature.class) && autoDiscover) {
            featureContext.register(FastJsonFeature.class);
        }
    }
}
