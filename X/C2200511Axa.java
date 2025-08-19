package X;

import com.bytedance.ies.xelement.defaultimpl.player.engine.api.common.ITransformer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.1Axa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2200511Axa implements ITransformer<InterfaceC2200501AxZ, C2349611GrU> {
    @Override // com.bytedance.ies.xelement.defaultimpl.player.engine.api.common.ITransformer
    public C2349611GrU transformer(InterfaceC2200501AxZ interfaceC2200501AxZ) {
        return null;
    }

    @Override // com.bytedance.ies.xelement.defaultimpl.player.engine.api.common.ITransformer
    public void transformAsync(InterfaceC2200501AxZ interfaceC2200501AxZ, Function1<? super C2349611GrU, Unit> function1) {
        C2349611GrU c2349611GrU;
        if (interfaceC2200501AxZ == null) {
            c2349611GrU = null;
        } else {
            c2349611GrU = new C2349611GrU(interfaceC2200501AxZ.getPlayUrl(), interfaceC2200501AxZ.getLocalPath(), null, interfaceC2200501AxZ.getPlayModel(), 12);
        }
        if (function1 != null) {
            function1.invoke(c2349611GrU);
        }
    }
}
