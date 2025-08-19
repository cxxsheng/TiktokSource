package X;

import com.bytedance.android.scope.MetaService;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.bytedance.tools.kcp.spongepreference.runtime.SpongePreferenceManager;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17VX, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17VX implements C07VH, MetaService {
    public final InterfaceC21082017Vf a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C17VX(InterfaceC21082017Vf spongePreferenceService) {
        Intrinsics.checkNotNullParameter(spongePreferenceService, "spongePreferenceService");
        this.a = spongePreferenceService;
        SpongePreferenceManager spongePreferenceManager = SpongePreferenceManager.LIZ;
        InterfaceC21060617Mz interfaceC21060617Mz = new InterfaceC21060617Mz() { // from class: X.17VY
            @Override // X.InterfaceC21060617Mz
            public final <T> Preference<T> LIZ(String key, T t2, Type type) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(type, "type");
                return this.LIZIZ.a.S0(key, t2, type);
            }
        };
        spongePreferenceManager.getClass();
        SpongePreferenceManager.LIZIZ = interfaceC21060617Mz;
    }

    @Override // com.bytedance.android.scope.MetaService
    public final boolean isInheritable(InterfaceC1530005s7 interfaceC1530005s7, InterfaceC1530005s7 interfaceC1530005s72) {
        return MetaService.DefaultImpls.isInheritable(this, interfaceC1530005s7, interfaceC1530005s72);
    }
}
