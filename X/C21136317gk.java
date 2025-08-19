package X;

import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoWriter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17gk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21136317gk extends AbstractC1291790jby {

    @SerializedName("category")
    public String LIZIZ = "";

    @SerializedName("message")
    public String LIZJ = "";

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> LIZLLL = MapsKt__MapsKt.emptyMap();

    public final String LJ() {
        return this.LIZIZ;
    }

    public final Map<String, String> LJFF() {
        return this.LIZLLL;
    }

    public final String LJI() {
        return this.LIZJ;
    }

    @Override // X.AbstractC1291790jby
    public final int LIZJ() {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, this.LIZIZ) + protoAdapter.encodedSizeWithTag(2, this.LIZJ) + ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter).encodedSizeWithTag(3, this.LIZLLL);
    }

    public final void LJII(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    public final void LJIIIIZZ(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.LIZLLL = map;
    }

    public final void LJIIIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZJ = str;
    }

    @Override // X.AbstractC1291790jby
    public final void LIZ(ProtoWriter protoWriter) {
        Intrinsics.checkNotNullParameter(protoWriter, "protoWriter");
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, this.LIZIZ);
        protoAdapter.encodeWithTag(protoWriter, 2, this.LIZJ);
        ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter).encodeWithTag(protoWriter, 3, this.LIZLLL);
    }
}
