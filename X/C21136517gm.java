package X;

import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoWriter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17gm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21136517gm extends AbstractC21137117gs {

    @SerializedName("flags")
    public int LIZJ;

    @SerializedName("channel_id")
    public String LIZIZ = "";
    public final int LIZLLL = 3;

    @Override // X.AbstractC21137117gs
    public final int LJFF() {
        return this.LIZLLL;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public final int LJII() {
        return this.LIZJ;
    }

    @Override // X.AbstractC21137117gs
    public final Object LJ() {
        return C21136817gp.LIZ(this);
    }

    @Override // X.AbstractC1291790jby
    public final int LIZJ() {
        return ProtoAdapter.STRING.encodedSizeWithTag(1, this.LIZIZ) + ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(this.LIZJ));
    }

    public final void LJIIIZ(int i) {
        this.LIZJ = i;
    }

    public final void LJIIIIZZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    @Override // X.AbstractC1291790jby
    public final void LIZ(ProtoWriter protoWriter) {
        Intrinsics.checkNotNullParameter(protoWriter, "protoWriter");
        ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, this.LIZIZ);
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(this.LIZJ));
    }
}
