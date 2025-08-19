package X;

import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.results.XDefaultResultModel;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import io.reactivex.disposables.Disposable;

/* renamed from: X.0p6L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1502820p6L extends AbstractC1502830p6M implements StatefulMethod {
    public Disposable c;

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final String LIZIZ() {
        BulletContext bulletContext;
        String sessionId;
        XContextProviderFactory contextProviderFactory = getContextProviderFactory();
        if (contextProviderFactory == null || (bulletContext = (BulletContext) contextProviderFactory.provideInstance(BulletContext.class)) == null || (sessionId = bulletContext.getSessionId()) == null) {
            return "";
        }
        return sessionId;
    }

    public static void LIZ(InterfaceC1502810p6K interfaceC1502810p6K, int i, String str) {
        if (i == 1) {
            interfaceC1502810p6K.onSuccess(new XDefaultResultModel(), str);
        } else {
            interfaceC1502810p6K.onFailure(i, str);
        }
    }
}
