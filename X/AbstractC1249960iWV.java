package X;

import X.InterfaceC1242790iKw;
import com.bytedance.timon.network.hook.base.v2.AbsNetworkCallData;
import java.util.List;
import java.util.Map;

/* renamed from: X.0iWV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1249960iWV<NetworkCallDataModifier extends InterfaceC1242790iKw<?, ?>> extends AbsNetworkCallData implements InterfaceC1242780iKv<NetworkCallDataModifier> {
    public final NetworkCallDataModifier LJIIIZ;

    public abstract Map<String, List<String>> LJIIIIZZ();

    public abstract Map<String, List<String>> LJIIIZ();

    public abstract void LJIIJ(String str);

    public abstract void LJIIJJI(String str);

    @Override // X.InterfaceC1242780iKv
    public final InterfaceC1242790iKw LIZIZ() {
        return this.LJIIIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC1249960iWV(AbstractC1249970iWW abstractC1249970iWW, String str, String str2) {
        super(str, str2);
        this.LJIIIZ = abstractC1249970iWW;
        abstractC1249970iWW.LIZ = this;
    }
}
