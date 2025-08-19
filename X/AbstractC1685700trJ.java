package X;

import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0trJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1685700trJ implements InterfaceC1685720trL {
    public DClientConfig a;
    public List<InterfaceC1685720trL> b;

    @Override // X.InterfaceC1685720trL
    public void LJJIFFI() {
    }

    @Override // X.InterfaceC1685720trL
    public void LJJLIIJ() {
    }

    @Override // X.InterfaceC1685720trL
    public void LJLIL(DClientConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
    }

    public AbstractC1685700trJ(DClientConfig clientConfig) {
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
        this.a = clientConfig;
    }

    public final <Provider extends InterfaceC1685720trL> Provider LJJJJI(KClass<Provider> clazz) {
        Object next;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        List<InterfaceC1685720trL> list = this.b;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("providerInnerList");
            list = null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (clazz.isInstance(next)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC1685720trL)) {
            return null;
        }
        return (Provider) next;
    }
}
