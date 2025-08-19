package X;

import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.sdk.xbridge.cn.auth.BDXBridgePermission;
import com.ss.android.ugc.aweme.xbridge.depend.BDXPermissionConfig$getConfig$1;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* renamed from: X.0paz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class CallableC1521820paz<V> implements Callable {
    public static final CallableC1521820paz<V> a = new CallableC1521820paz<>();

    @Override // java.util.concurrent.Callable
    public final Object call() {
        JsBridge2.LIZJ(true, new InterfaceC1520470pYo() { // from class: X.0pYm
            @Override // X.InterfaceC1520470pYo
            public final void LIZ() {
                JsBridge2.LIZIZ();
            }
        });
        BDXBridgePermission.INSTANCE.init(new BDXPermissionConfig$getConfig$1());
        return Unit.INSTANCE;
    }
}
