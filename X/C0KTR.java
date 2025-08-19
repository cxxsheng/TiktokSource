package X;

import com.bytedance.ies.bullet.prefetchv2.INetworkExecutor;

/* renamed from: X.0KTR, reason: invalid class name */
/* loaded from: classes5.dex */
public interface C0KTR {
    void LIZ(INetworkExecutor.HttpResponse httpResponse);

    void onRequestFailed(Throwable th);

    void onRequestSucceed(INetworkExecutor.HttpResponse httpResponse);
}
