package X;

import com.bytedance.ies.android.loki_api.event.ILokiBus;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.191f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C215136191f {
    public static final /* synthetic */ int LIZ = 0;

    public static AbstractC215135191e LIZ(final Pair pair, final C191Z c191z, final C146D provider) {
        Intrinsics.checkNotNullParameter(pair, "pair");
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (Intrinsics.areEqual("show_loki_component", pair.getFirst())) {
            return new C215133191c(pair, c191z, provider);
        }
        return new AbstractC215135191e(pair, c191z, provider) { // from class: X.191d
            public final Pair<String, JSONObject> LIZJ;
            public final C191Z LIZLLL;
            public final C146D LJ;

            @Override // X.AbstractC215135191e
            public final void LIZ() {
                ILokiBus iLokiBusLIZ;
                C191Z c191z2 = this.LIZLLL;
                if (c191z2 != null && (iLokiBusLIZ = c191z2.LIZ()) != null) {
                    iLokiBusLIZ.LJ(this.LIZJ.getFirst(), this.LIZJ.getSecond());
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(pair, c191z, provider);
                Intrinsics.checkNotNullParameter(pair, "pair");
                Intrinsics.checkNotNullParameter(provider, "provider");
                this.LIZJ = pair;
                this.LIZLLL = c191z;
                this.LJ = provider;
            }
        };
    }
}
