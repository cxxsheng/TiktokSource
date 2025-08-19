package X;

import com.bytedance.android.livehostapi.business.IHostOCRPreloadApiProxy;
import com.ss.android.ugc.aweme.cert.preload.CertPreloadServiceImpl;

/* renamed from: X.1Bmk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2219271Bmk implements IHostOCRPreloadApiProxy {
    @Override // com.bytedance.android.livehostapi.business.IHostOCRPreloadApiProxy
    public final boolean supportTryPreload() {
        return CertPreloadServiceImpl.LJFF().LIZ();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostOCRPreloadApiProxy
    public final void mobReadSetting(String str, String str2) {
        CertPreloadServiceImpl.LJFF().mobReadSetting(str, str2);
    }
}
