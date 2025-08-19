package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.platform.aio.channel.js.model.BytesContentType;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.lynx.react.bridge.JavaOnlyMap;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoWriter;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* renamed from: X.17gj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21136217gj extends AbstractC21137117gs {

    @SerializedName("data")
    public Object LIZJ;

    @SerializedName("error")
    public C21136317gk LIZLLL;

    @SerializedName("channel_id")
    public String LIZIZ = "";

    @SerializedName("content_type")
    public int LJ = BytesContentType.JSON.getType();
    public final int LJFF = 2;

    @Override // X.AbstractC21137117gs
    public final int LJFF() {
        return this.LJFF;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public final int LJII() {
        return this.LJ;
    }

    public final Object LJIIIIZZ() {
        return this.LIZJ;
    }

    public final C21136317gk LJIIIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21137117gs
    public final Object LJ() {
        Object obj = this.LIZJ;
        if (obj != null) {
            if (obj instanceof byte[]) {
                return C21136817gp.LIZ(this);
            }
            JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
            JsonElement jsonTree = GsonProtectorUtils.toJsonTree(Json.getGson(), this);
            Intrinsics.checkNotNullExpressionValue(jsonTree, "gson.toJsonTree(obj)");
            javaOnlyMap.put("write_channel", C1517030pTG.LIZ(jsonTree));
            return javaOnlyMap;
        }
        return C21136817gp.LIZ(this);
    }

    @Override // X.AbstractC1291790jby
    public final int LIZJ() {
        Integer numValueOf;
        int iIntValue;
        int iEncodedSizeWithTag;
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag2 = protoAdapter.encodedSizeWithTag(1, this.LIZIZ);
        Object obj = this.LIZJ;
        if (obj != null) {
            if (obj instanceof byte[]) {
                ByteString.Companion companion = ByteString.Companion;
                ProtoAdapter<ByteString> protoAdapter2 = ProtoAdapter.BYTES;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.ByteArray");
                iEncodedSizeWithTag = protoAdapter2.encodedSizeWithTag(2, ByteString.Companion.of$default(companion, (byte[]) obj, 0, 0, 3, null));
            } else {
                String json = GsonProtectorUtils.toJson(Json.getGson(), obj);
                Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
                iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(2, json);
            }
            numValueOf = Integer.valueOf(iEncodedSizeWithTag);
        } else {
            C21136317gk c21136317gk = this.LIZLLL;
            if (c21136317gk != null) {
                numValueOf = Integer.valueOf(c21136317gk.LIZLLL(3));
            }
            iIntValue = 0;
            return iEncodedSizeWithTag2 + iIntValue + ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(this.LJ));
        }
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 0;
        }
        return iEncodedSizeWithTag2 + iIntValue + ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(this.LJ));
    }

    public final void LJIIJJI(int i) {
        this.LJ = i;
    }

    public final void LJIIL(Object obj) {
        this.LIZJ = obj;
    }

    public final void LJIILIIL(C21136317gk c21136317gk) {
        this.LIZLLL = c21136317gk;
    }

    public final void LJIIJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    @Override // X.AbstractC1291790jby
    public final void LIZ(ProtoWriter protoWriter) {
        Intrinsics.checkNotNullParameter(protoWriter, "protoWriter");
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, this.LIZIZ);
        Object obj = this.LIZJ;
        if (obj != null) {
            if (obj instanceof byte[]) {
                ByteString.Companion companion = ByteString.Companion;
                ProtoAdapter<ByteString> protoAdapter2 = ProtoAdapter.BYTES;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.ByteArray");
                protoAdapter2.encodeWithTag(protoWriter, 2, ByteString.Companion.of$default(companion, (byte[]) obj, 0, 0, 3, null));
            } else {
                String json = GsonProtectorUtils.toJson(Json.getGson(), obj);
                Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
                protoAdapter.encodeWithTag(protoWriter, 2, json);
            }
        } else {
            C21136317gk c21136317gk = this.LIZLLL;
            if (c21136317gk != null) {
                c21136317gk.LIZIZ(protoWriter, 3);
            }
        }
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(this.LJ));
    }
}
