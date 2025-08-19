package X;

import com.bytedance.platform.aio.channel.js.model.BytesContentType;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoWriter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17gi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21136117gi extends AbstractC21137117gs {

    @SerializedName("channel_id")
    public String LIZIZ = "";

    @SerializedName("interface_id")
    public String LIZJ = "";

    @SerializedName("method_id")
    public String LIZLLL = "";

    @SerializedName("content_type")
    public String LJ = "";

    @SerializedName("preferred_content_type")
    public int LJFF = BytesContentType.JSON.getType();
    public final int LJI = 1;

    @Override // X.AbstractC21137117gs
    public final int LJFF() {
        return this.LJI;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public final String LJII() {
        return this.LIZJ;
    }

    public final String LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final int LJIIIZ() {
        return this.LJFF;
    }

    @Override // X.AbstractC21137117gs
    public final Object LJ() {
        return C21136817gp.LIZ(this);
    }

    @Override // X.AbstractC1291790jby
    public final int LIZJ() {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, this.LIZIZ) + protoAdapter.encodedSizeWithTag(2, this.LIZJ) + protoAdapter.encodedSizeWithTag(3, this.LIZLLL) + protoAdapter.encodedSizeWithTag(4, this.LJ) + ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(this.LJFF));
    }

    public final void LJIILIIL(int i) {
        this.LJFF = i;
    }

    public final void LJIIJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    public final void LJIIJJI(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZJ = str;
    }

    public final void LJIIL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZLLL = str;
    }

    @Override // X.AbstractC1291790jby
    public final void LIZ(ProtoWriter protoWriter) {
        Intrinsics.checkNotNullParameter(protoWriter, "protoWriter");
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, this.LIZIZ);
        protoAdapter.encodeWithTag(protoWriter, 2, this.LIZJ);
        protoAdapter.encodeWithTag(protoWriter, 3, this.LIZLLL);
        protoAdapter.encodeWithTag(protoWriter, 4, this.LJ);
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(this.LJFF));
    }
}
