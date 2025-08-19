package com.bytedance.android.livesdk.gecko;

import android.util.Pair;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.gecko.offline.IResourceService;
import com.bytedance.android.livesdk.gecko.offline.OfflineResourceClient;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LiveResourcesDistribution {
    public static final LiveResourcesDistribution INSTANCE = new LiveResourcesDistribution();
    public final /* synthetic */ LiveResourcesDistributionImpl LIZ = new LiveResourcesDistributionImpl();

    public String getWebcastAccessKey() {
        String webcastAccessKey;
        ILiveGeckoClient iLiveGeckoClient = this.LIZ.LIZ;
        if (iLiveGeckoClient == null || (webcastAccessKey = iLiveGeckoClient.getWebcastAccessKey()) == null) {
            return "";
        }
        return webcastAccessKey;
    }

    public List<String> allLocalChannels() {
        List<String> listAllLocalChannels;
        LiveResourcesDistributionImpl liveResourcesDistributionImpl = this.LIZ;
        liveResourcesDistributionImpl.getClass();
        if (new SettingKey<Boolean>() { // from class: X.080G
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            List<Pair<String, Long>> allLocalChannels = ResLoadUtils.getAllLocalChannels(new File(LiveGeckoConfig.getGeckoSaveDir()), LiveGeckoConfig.getGeckoAccessKey());
            Intrinsics.checkNotNullExpressionValue(allLocalChannels, "getAllLocalChannels(...)");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(allLocalChannels, 10));
            Iterator<T> it = allLocalChannels.iterator();
            while (it.hasNext()) {
                arrayList.add(((Pair) it.next()).first);
            }
            return arrayList;
        }
        ILiveGeckoClient iLiveGeckoClient = liveResourcesDistributionImpl.LIZ;
        if (iLiveGeckoClient == null || (listAllLocalChannels = iLiveGeckoClient.allLocalChannels()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listAllLocalChannels;
    }

    public IResourceService getResourceClient(String str) {
        this.LIZ.getClass();
        return OfflineResourceClient.INSTANCE;
    }

    public boolean channelExists(String channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        LiveResourcesDistributionImpl liveResourcesDistributionImpl = this.LIZ;
        liveResourcesDistributionImpl.getClass();
        ILiveGeckoClient iLiveGeckoClient = liveResourcesDistributionImpl.LIZ;
        if (iLiveGeckoClient != null) {
            return iLiveGeckoClient.resourceExist(channel);
        }
        return false;
    }

    public boolean deleteChannel(String channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        LiveResourcesDistributionImpl liveResourcesDistributionImpl = this.LIZ;
        liveResourcesDistributionImpl.getClass();
        ILiveGeckoClient iLiveGeckoClient = liveResourcesDistributionImpl.LIZ;
        if (iLiveGeckoClient != null) {
            return iLiveGeckoClient.deleteChannel(channel);
        }
        return false;
    }

    public void downloadTargetChannel(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        LiveResourcesDistributionImpl liveResourcesDistributionImpl = this.LIZ;
        liveResourcesDistributionImpl.getClass();
        ILiveGeckoClient iLiveGeckoClient = liveResourcesDistributionImpl.LIZ;
        if (iLiveGeckoClient != null) {
            iLiveGeckoClient.downloadGeckoSourceByUrl(url);
        }
    }

    public boolean fileExists(String relativePath) {
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        LiveResourcesDistributionImpl liveResourcesDistributionImpl = this.LIZ;
        liveResourcesDistributionImpl.getClass();
        ILiveGeckoClient iLiveGeckoClient = liveResourcesDistributionImpl.LIZ;
        if (iLiveGeckoClient != null && iLiveGeckoClient.fileExists(relativePath)) {
            return true;
        }
        return false;
    }

    public Long getChannelVersion(String channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        LiveResourcesDistributionImpl liveResourcesDistributionImpl = this.LIZ;
        liveResourcesDistributionImpl.getClass();
        ILiveGeckoClient iLiveGeckoClient = liveResourcesDistributionImpl.LIZ;
        if (iLiveGeckoClient != null) {
            return iLiveGeckoClient.getChannelVersion(channel);
        }
        return null;
    }

    public void releaseOfflineResource(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        LiveResourcesDistributionImpl liveResourcesDistributionImpl = this.LIZ;
        liveResourcesDistributionImpl.getClass();
        ILiveGeckoClient iLiveGeckoClient = liveResourcesDistributionImpl.LIZ;
        if (iLiveGeckoClient != null) {
            iLiveGeckoClient.releaseOfflineResource(url);
        }
    }

    public InputStream getInputStream(String relativePath, String channel) {
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        Intrinsics.checkNotNullParameter(channel, "channel");
        LiveResourcesDistributionImpl liveResourcesDistributionImpl = this.LIZ;
        liveResourcesDistributionImpl.getClass();
        ILiveGeckoClient iLiveGeckoClient = liveResourcesDistributionImpl.LIZ;
        if (iLiveGeckoClient != null) {
            return iLiveGeckoClient.getInputStream(relativePath, channel);
        }
        return null;
    }

    public void init(ILiveGeckoClient client, Function1<? super String, ? extends WebResourceResponse> interceptRequestHandler) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(interceptRequestHandler, "interceptRequestHandler");
        LiveResourcesDistributionImpl liveResourcesDistributionImpl = this.LIZ;
        liveResourcesDistributionImpl.getClass();
        liveResourcesDistributionImpl.LIZ = client;
        liveResourcesDistributionImpl.LIZIZ = interceptRequestHandler;
    }

    public WebResourceResponse interceptRequest(WebView webView, String str) {
        WebResourceResponse webResourceResponseInterceptRequest;
        LiveResourcesDistributionImpl liveResourcesDistributionImpl = this.LIZ;
        liveResourcesDistributionImpl.getClass();
        if (new SettingKey<Boolean>() { // from class: X.0r0i
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            return GlobalContainerOffline.INSTANCE.interceptRequest(webView, str);
        }
        ILiveGeckoClient iLiveGeckoClient = liveResourcesDistributionImpl.LIZ;
        if (iLiveGeckoClient != null && (webResourceResponseInterceptRequest = iLiveGeckoClient.interceptRequest(webView, str)) != null) {
            return webResourceResponseInterceptRequest;
        }
        Function1<? super String, ? extends WebResourceResponse> function1 = liveResourcesDistributionImpl.LIZIZ;
        if (function1 != null) {
            return function1.invoke(str);
        }
        return null;
    }

    public InputStream getPrefetchDataForPath(String relativePath, String channel) {
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        Intrinsics.checkNotNullParameter(channel, "channel");
        LiveResourcesDistributionImpl liveResourcesDistributionImpl = this.LIZ;
        liveResourcesDistributionImpl.getClass();
        if (!LiveResourcesDistributionImpl.LIZLLL) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            List<String> list = (List) liveResourcesDistributionImpl.LIZJ.getValue();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (String str : list) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("prefetch.");
                sb.append(str);
                sb.append(".json");
                linkedHashMap.put(str, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{StringBuilderCache.release(sb), "protobuf/definitions_v2.json", "protobuf/definitions.json", "protobuf/shrink_config.json", "latch.json"}));
                arrayList.add(Unit.INSTANCE);
            }
            GeckoGlobalManager.inst().registerPrefetchConfigs(LiveGeckoConfig.getGeckoAccessKey(), linkedHashMap);
            LiveResourcesDistributionImpl.LIZLLL = true;
        }
        return ResLoadUtils.getPrefetchDataForPath(new File(LiveGeckoConfig.getGeckoSaveDir()), LiveGeckoConfig.getGeckoAccessKey(), channel, relativePath);
    }
}
