package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C21247617yh;
import X.C21247717yi;
import X.C21248617yr;
import X.C2563409uP;
import X.InterfaceC21248117ym;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import java.net.ProtocolException;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(GiftExtraWrapperJsonAdapter.class)
/* loaded from: classes51.dex */
public final class GiftExtraWrapper extends FlexModelBase<IGiftExtraWrapper> implements IGiftExtraWrapper, C07WH {
    public static final C2563409uP Companion = new Object() { // from class: X.09uP
    };
    public static final InterfaceC21248117ym<GiftExtraWrapper> META = new C21247717yi(GiftExtraWrapper.class, new C21247617yh("webcast.data.GiftExtra"));
    public final GiftExtraInfo decoded;
    public final JsonObject rawJson;
    public final byte[] rawPB;

    @Override // com.bytedance.android.livesdk.gift.model.IGiftExtraWrapper
    public GiftExtraInfo getDecoded() {
        return this.decoded;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftExtraWrapper
    public JsonObject getRawJson() {
        return this.rawJson;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftExtraWrapper
    public byte[] getRawPB() {
        return this.rawPB;
    }

    public GiftExtraWrapper() {
        this((GiftExtraInfo) ((FlexModel) C21248617yr.LIZLLL(GiftExtraInfo.class)), null, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GiftExtraWrapper(byte[] bytes) {
        this((GiftExtraInfo) C21248617yr.LIZJ(bytes, GiftExtraInfo.class), bytes, null);
        Intrinsics.checkNotNullParameter(bytes, "bytes");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GiftExtraWrapper(ProtoReader reader) throws ProtocolException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        byte[] byteArray = reader.readByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "decodeBytes(...)");
        this(byteArray);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftExtraWrapper(GiftExtraInfo decoded, byte[] bArr, JsonObject jsonObject) {
        super(IGiftExtraWrapper.class);
        Intrinsics.checkNotNullParameter(decoded, "decoded");
        this.decoded = decoded;
        this.rawPB = bArr;
        this.rawJson = jsonObject;
        if (getRawPB() == null && getRawJson() == null) {
            ALogger.e("GiftExtraWrapper", "both pb and json data is null");
        }
    }
}
