package X;

import com.bytedance.nita.api.NitaSchdulerType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BQ3, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BQ3 extends C1BQ1 {
    public final int b;

    @Override // com.bytedance.nita.api.INitaView
    public final int[] layoutResIds() {
        return new int[]{this.b};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1BQ3(final String tabId, int i) {
        new C1BGJ(tabId) { // from class: X.1BQ1
            public final String a;

            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
            public final String viewTag() {
                return C968740bCv.LIZ(this.a);
            }

            @Override // X.C1BGJ, com.bytedance.nita.api.INitaView
            public final NitaSchdulerType schdulerType() {
                C1BQ5.LIZIZ.getClass();
                return C1BQ5.LIZJ();
            }

            {
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                this.a = tabId;
            }
        };
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.b = i;
    }
}
