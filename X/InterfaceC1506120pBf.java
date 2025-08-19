package X;

import com.bytedance.ies.bullet.core.kit.bridge.BridgeRegistry;
import com.bytedance.ies.bullet.service.base.IReleasable;
import com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0pBf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1506120pBf extends IReleasable {
    void ML(BridgeRegistry bridgeRegistry, boolean z);

    void PI(String str, Object obj, IGenericBridgeMethod.ICallback iCallback, Function1<? super Throwable, Unit> function1);

    void Sc(Function1<? super IGenericBridgeMethod, Unit> function1);

    void Tn(Function2<? super String, ? super IGenericBridgeMethod, Unit> function2);

    void fQ(IGenericBridgeMethod iGenericBridgeMethod);

    boolean hasReleased();

    IGenericBridgeMethod ot(String str);

    Map<String, IGenericBridgeMethod> u1();
}
