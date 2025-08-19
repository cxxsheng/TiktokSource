package com.byted.cast.common.auth;

import com.byted.cast.common.CastLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* loaded from: classes43.dex */
public class DefaultAuthWrapper implements ICastAuth {
    public static final String TAG = "DefaultAuthWrapper";
    public static volatile DefaultAuthWrapper sInstance;

    @Override // com.byted.cast.common.auth.ICastAuth
    public void destroy() {
    }

    @Override // com.byted.cast.common.auth.ICastAuth
    public String getLicenseParam(String str) {
        return "";
    }

    @Override // com.byted.cast.common.auth.ICastAuth
    public List<String> getServiceContentList(String str) {
        return null;
    }

    @Override // com.byted.cast.common.auth.ICastAuth
    public String getServiceEdition(String str) {
        return null;
    }

    @Override // com.byted.cast.common.auth.ICastAuth
    public void init(String str) {
    }

    public static DefaultAuthWrapper getInstance() {
        if (sInstance == null) {
            synchronized (DefaultAuthWrapper.class) {
                if (sInstance == null) {
                    sInstance = new DefaultAuthWrapper();
                }
            }
        }
        return sInstance;
    }

    @Override // com.byted.cast.common.auth.ICastAuth
    public void verifyLicense(String str, IAuthListener iAuthListener) {
        CastLogger castLogger = CastLogger.getInstance();
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("verifyLicense: ");
        sb.append(iAuthListener);
        castLogger.i(str2, StringBuilderCache.release(sb));
        if (iAuthListener != null) {
            iAuthListener.onSuccess();
        }
    }
}
