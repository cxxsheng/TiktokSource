package com.byted.cast.linkcommon.cybergarage.upnp;

import android.content.Context;
import android.text.TextUtils;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.PreferenceUtils;
import com.byted.cast.common.utils.DLNAOptionUtils;
import com.byted.cast.common.utils.FIFOMap;
import com.byted.cast.linkcommon.cybergarage.upnp.ssdp.SSDPPacket;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;

/* loaded from: classes41.dex */
public class SSDPPacketCache {
    public static Map<String, SSDPPacket> ssdpPackets = Collections.synchronizedMap(new FIFOMap(5));

    public static boolean isEnableCache(ContextManager.CastContext castContext) {
        return DLNAOptionUtils.isEnableCache(castContext);
    }

    public static void writeSPCache(Context context, ContextManager.CastContext castContext) throws JSONException {
        CastLogger logger = ContextManager.getLogger(castContext);
        CastMonitor monitor = ContextManager.getMonitor(castContext);
        if (!isEnableCache(castContext)) {
            logger.i("SSDPPacketCache", "disable");
            return;
        }
        if (ssdpPackets.size() < 1) {
            logger.i("SSDPPacketCache", "ssdpPackets null");
            return;
        }
        Gson gson = new Gson();
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(ssdpPackets);
        String json = GsonProtectorUtils.toJson(gson, concurrentHashMap);
        PreferenceUtils.setValue(context, "dlna_packet_cache", json);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("write ssdp packets :");
        sb.append(json);
        logger.d("SSDPPacketCache", StringBuilderCache.release(sb));
        monitor.sendSourceEvent("BDDLNA_Browse_Cache_Write", new ArrayList(concurrentHashMap.keySet()).toString());
    }

    public static void readSPCache(Context context, ContextManager.CastContext castContext) throws JSONException {
        CastLogger logger = ContextManager.getLogger(castContext);
        CastMonitor monitor = ContextManager.getMonitor(castContext);
        if (!isEnableCache(castContext)) {
            logger.i("SSDPPacketCache", "disable");
            return;
        }
        String value = PreferenceUtils.getValue(context, "dlna_packet_cache", (String) null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("read ssdp packets :");
        sb.append(value);
        logger.d("SSDPPacketCache", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(value)) {
            try {
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) new Gson().fromJson(value, new TypeToken<ConcurrentHashMap<String, SSDPPacket>>() { // from class: com.byted.cast.linkcommon.cybergarage.upnp.SSDPPacketCache.1
                }.getType());
                if (concurrentHashMap != null) {
                    ssdpPackets.putAll(concurrentHashMap);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("ssdp Packets count:");
                    sb2.append(ssdpPackets.size());
                    logger.d("SSDPPacketCache", StringBuilderCache.release(sb2));
                    monitor.sendSourceEvent("BDDLNA_Browse_Cache_Read", new ArrayList(ssdpPackets.keySet()).toString());
                }
            } catch (Exception e) {
                logger.e("SSDPPacketCache", e.toString());
            }
        }
    }
}
