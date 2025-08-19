package com.bytedance.android.gamecp.download.addownload.compliance;

import com.ss.android.socialbase.downloader.utils.LruCache;
import java.util.Map;

/* loaded from: classes35.dex */
public class OriginUrlCache extends LruCache<String, String> {
    public static volatile OriginUrlCache INSTANCE;

    public String getNewUrl(String str) {
        return null;
    }

    public String getOriginUrl(String str) {
        return null;
    }

    public OriginUrlCache() {
        super(16, 16);
    }

    public static OriginUrlCache getInstance() {
        if (INSTANCE == null) {
            synchronized (OriginUrlCache.class) {
                if (INSTANCE == null) {
                    INSTANCE = new OriginUrlCache();
                }
            }
        }
        return INSTANCE;
    }

    @Override // com.ss.android.socialbase.downloader.utils.LruCache, java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<String, String> entry) {
        return super.removeEldestEntry(entry);
    }

    public synchronized void putOriginUrl(String str, String str2) {
    }
}
