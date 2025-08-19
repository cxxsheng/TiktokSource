package X;

import org.json.JSONObject;

/* renamed from: X.1GYF, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GYF extends AbstractC2338001GXb {
    public final /* synthetic */ JSONObject LJII;
    public final /* synthetic */ String LJIIIIZZ;
    public final /* synthetic */ C1549040qIt LJIIIZ;

    @Override // X.C1GY6
    public final InterfaceC2338381GYn getContainerInfo() {
        return this.LJIIIZ;
    }

    @Override // X.AbstractC2338001GXb, X.C1GY6
    public final /* bridge */ /* synthetic */ C1GYK getNativeInfo() {
        return getNativeInfo();
    }

    @Override // X.AbstractC2338001GXb
    /* renamed from: LIZJ */
    public final AbstractC2338291GYe getNativeInfo() {
        if (this.LJII == null) {
            return null;
        }
        final String str = this.LJIIIIZZ;
        return new AbstractC2338291GYe(str) { // from class: X.1GYM
            @Override // X.AbstractC2338291GYe
            public final void LIZIZ() {
            }

            @Override // X.C1GYV
            public final void LIZ(JSONObject jSONObject) {
                C1GVX.LIZ(jSONObject, this.LIZJ.LJII);
            }

            {
                this.LIZIZ = true;
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1GYF(C2338051GXg c2338051GXg, String str, String str2, JSONObject jSONObject, String str3, C1549040qIt c1549040qIt) {
        super(c2338051GXg, str, str2);
        this.LJII = jSONObject;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = c1549040qIt;
    }
}
