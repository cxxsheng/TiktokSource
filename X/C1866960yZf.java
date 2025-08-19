package X;

import com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yZf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1866960yZf implements InterfaceC1863870yUg {
    public final INoticeMobParams LIZ;
    public final /* synthetic */ INoticeMobParams LIZIZ;

    @Override // X.C15EJ
    public final Object LIZ() {
        return this.LIZ;
    }

    public C1866960yZf(INoticeMobParams iNoticeMobParams) {
        this.LIZIZ = iNoticeMobParams;
        this.LIZ = iNoticeMobParams;
    }

    public final C1866960yZf LJIILIIL(Map map) {
        INoticeMobParams iNoticeMobParamsPut = this.LIZIZ.put((Map<String, ? extends Object>) map);
        Intrinsics.checkNotNullParameter(iNoticeMobParamsPut, "<this>");
        return new C1866960yZf(iNoticeMobParamsPut);
    }
}
