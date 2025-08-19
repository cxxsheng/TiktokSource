package X;

import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoWriter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17gn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21136617gn extends AbstractC21137117gs {

    @SerializedName("interface_id")
    public String LIZIZ = "";
    public final int LIZJ = 4;

    @Override // X.AbstractC21137117gs
    public final int LJFF() {
        return this.LIZJ;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC1291790jby
    public final int LIZJ() {
        return ProtoAdapter.STRING.encodedSizeWithTag(1, this.LIZIZ);
    }

    @Override // X.AbstractC21137117gs
    public final Object LJ() {
        "deprecated register Service".toString();
        throw new IllegalStateException("deprecated register Service");
    }

    @Override // X.AbstractC1291790jby
    public final void LIZ(ProtoWriter protoWriter) {
        Intrinsics.checkNotNullParameter(protoWriter, "protoWriter");
        ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, this.LIZIZ);
    }
}
