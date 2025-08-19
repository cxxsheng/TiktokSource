package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0N2P, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N2P implements InterfaceC591590N2c, C0N2V {
    public final /* synthetic */ C0N2V a;
    public final String b;
    public final String c;

    @Override // X.C0N2V
    public final int LIZ() {
        return this.a.LIZ();
    }

    @Override // X.C0N2V
    public final boolean LIZJ() {
        return this.a.LIZJ();
    }

    @Override // X.C0N2V
    public final int LIZLLL() {
        return this.a.LIZLLL();
    }

    @Override // X.C0N2V
    public final boolean LJ() {
        return this.a.LJ();
    }

    @Override // X.C0N2V
    public final int LJFF() {
        return this.a.LJFF();
    }

    @Override // X.C0N2V
    public final boolean LJI() {
        return this.a.LJI();
    }

    @Override // X.C0N2V
    public final boolean LJII() {
        return this.a.LJII();
    }

    @Override // X.C0N2V
    public final boolean LJIIIIZZ() {
        return this.a.LJIIIIZZ();
    }

    @Override // X.C0N2V
    public final boolean LJIIIZ() {
        return this.a.LJIIIZ();
    }

    @Override // X.C0N2V
    public final JSONObject getBcm() {
        return this.a.getBcm();
    }

    @Override // X.C0N2V
    public final String getBtm() {
        return this.a.getBtm();
    }

    @Override // X.C0N2V
    public final int getType() {
        return this.a.getType();
    }

    @Override // X.InterfaceC591590N2c
    public final String getData() {
        return this.c;
    }

    @Override // X.InterfaceC591590N2c
    public final String getSchema() {
        return this.b;
    }

    public C0N2P(C0N2V popupConfig, String schema, String data) {
        Intrinsics.checkNotNullParameter(popupConfig, "popupConfig");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = popupConfig;
        this.b = schema;
        this.c = data;
    }
}
