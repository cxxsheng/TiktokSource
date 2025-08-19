package X;

import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0trK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1685710trK implements InterfaceC1685690trI {
    public DClientConfig a;
    public final List<InterfaceC1685720trL> b;
    public final List<InterfaceC1685720trL> c;

    @Override // X.InterfaceC1685690trI
    public final DClientConfig LJJIII() {
        return this.a;
    }

    public final ISimPlayer LLJILJILJ() {
        return this.a.LIZ();
    }

    @Override // X.InterfaceC1685690trI
    public void LJJIIZ() {
        Iterator<InterfaceC1685720trL> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().LJJIFFI();
        }
        Iterator<InterfaceC1685720trL> it2 = this.c.iterator();
        while (it2.hasNext()) {
            it2.next().LJJIFFI();
        }
        ((ArrayList) this.c).clear();
    }

    @Override // X.InterfaceC1685690trI
    public void LJJLJLI() {
        Iterator<InterfaceC1685720trL> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().LJJLIIJ();
        }
        Iterator<InterfaceC1685720trL> it2 = this.c.iterator();
        while (it2.hasNext()) {
            it2.next().LJJIFFI();
        }
        ((ArrayList) this.c).clear();
    }

    @Override // X.InterfaceC1685690trI
    public final void LJIILL(C0Y56 model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    public AbstractC1685710trK(DClientConfig clientConfig) {
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
        this.a = clientConfig;
        this.b = new ArrayList();
        this.c = new ArrayList();
    }

    @Override // X.InterfaceC1685690trI
    public void LLIIJLIL(DClientConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        Iterator<InterfaceC1685720trL> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().LJLIL(config);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLJILLL(InterfaceC1685740trN provider) {
        AbstractC1685700trJ abstractC1685700trJ;
        Intrinsics.checkNotNullParameter(provider, "provider");
        ((ArrayList) this.b).add(provider);
        if ((provider instanceof AbstractC1685700trJ) && (abstractC1685700trJ = (AbstractC1685700trJ) provider) != null) {
            List<InterfaceC1685720trL> list = this.b;
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            abstractC1685700trJ.b = list;
        }
    }

    @Override // X.InterfaceC1685690trI
    public final <Provider extends InterfaceC1685720trL> Provider LJJLIIIJILLIZJL(KClass<Provider> clazz) {
        Object next;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Iterator it = ((ArrayList) this.c).iterator();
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
