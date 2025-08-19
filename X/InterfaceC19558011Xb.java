package X;

import com.bytedance.bpea.cert.token.TokenCert;
import com.ss.android.socialbase.appdownloader.AppTaskBuilder;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadInterceptor;

/* renamed from: X.11Xb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public interface InterfaceC19558011Xb extends IAppDownloadInterceptor {
    TokenCert LIZ(C11XE c11xe, C11XF c11xf, C11UI c11ui);

    TokenCert LIZIZ();

    TokenCert LIZJ(C11XE c11xe, C11XF c11xf, C11UI c11ui);

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadInterceptor
    boolean intercept(AppTaskBuilder appTaskBuilder);
}
