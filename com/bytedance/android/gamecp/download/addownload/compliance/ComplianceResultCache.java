package com.bytedance.android.gamecp.download.addownload.compliance;

import X.C19557811Wz;
import X.C19581511cY;
import android.text.TextUtils;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.socialbase.downloader.utils.LruCache;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

/* loaded from: classes35.dex */
public class ComplianceResultCache extends LruCache<Long, C19557811Wz> {
    public static volatile ComplianceResultCache INSTANCE;

    public ComplianceResultCache() {
        super(16, 16);
    }

    public static ComplianceResultCache getInstance() {
        if (INSTANCE == null) {
            synchronized (ComplianceResultCache.class) {
                if (INSTANCE == null) {
                    INSTANCE = new ComplianceResultCache();
                }
            }
        }
        return INSTANCE;
    }

    @Override // com.ss.android.socialbase.downloader.utils.LruCache, java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<Long, C19557811Wz> entry) {
        return super.removeEldestEntry(entry);
    }

    public C19581511cY getAuthInfo(long j) {
        if (getComplianceResult(j) == null) {
            return null;
        }
        getComplianceResult(j).getClass();
        return null;
    }

    public C19557811Wz getComplianceResult(long j) {
        return get(Long.valueOf(j));
    }

    public static long getResultId(String str) throws NoSuchAlgorithmException {
        if (TextUtils.isEmpty(DownloadUtils.md5Hex(str))) {
            return 0L;
        }
        return r1.hashCode();
    }

    public long getCId(long j) {
        if (getComplianceResult(j) == null) {
            return 0L;
        }
        getComplianceResult(j).getClass();
        return 0L;
    }

    public C19557811Wz getComplianceResult(String str) {
        return getComplianceResult(getResultId(str));
    }

    public void removeComplianceResult(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        remove(Long.valueOf(getResultId(str)));
    }

    public void putComplianceResult(String str, C19557811Wz c19557811Wz) {
        if (c19557811Wz != null && !TextUtils.isEmpty(str)) {
            put(Long.valueOf(getResultId(str)), c19557811Wz);
        }
    }
}
