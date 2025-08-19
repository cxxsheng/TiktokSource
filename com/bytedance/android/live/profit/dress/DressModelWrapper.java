package com.bytedance.android.live.profit.dress;

import X.C07WH;
import X.C21137417gv;
import X.C21247617yh;
import X.C21247717yi;
import X.C21248617yr;
import X.InterfaceC21248117ym;
import Y.AObjectS521S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import java.net.ProtocolException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(DressModelWrapperJsonAdapter.class)
/* loaded from: classes39.dex */
public final class DressModelWrapper extends FlexModelBase<IDressModelWrapper> implements IDressModelWrapper, C07WH {
    public static final C21137417gv Companion = new Object() { // from class: X.17gv
    };
    public static final InterfaceC21248117ym<DressModelWrapper> META = new C21247717yi(DressModelWrapper.class, new C21247617yh("webcast.api.dress.Dress"));
    public final IDressModel decoded;
    public final JsonObject json;
    public final Lazy jsonString$delegate;
    public final byte[] pbBytes;

    @Override // com.bytedance.android.live.profit.dress.IDressModelWrapper
    public IDressModel getDecoded() {
        return this.decoded;
    }

    @Override // com.bytedance.android.live.profit.dress.IDressModelWrapper
    public JsonObject getJson() {
        return this.json;
    }

    @Override // com.bytedance.android.live.profit.dress.IDressModelWrapper
    public byte[] getPbBytes() {
        return this.pbBytes;
    }

    public DressModelWrapper() {
        this((IDressModel) ((FlexModel) C21248617yr.LIZLLL(IDressModel.class)), null, null);
    }

    @Override // com.bytedance.android.live.profit.dress.IDressModelWrapper
    public String getJsonString() {
        return (String) this.jsonString$delegate.getValue();
    }

    public static final String jsonString_delegate$lambda$0(DressModelWrapper dressModelWrapper) {
        JsonObject json = dressModelWrapper.getJson();
        if (json != null) {
            return json.toString();
        }
        return null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DressModelWrapper(ProtoReader reader) throws ProtocolException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        byte[] byteArray = reader.readByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "decodeBytes(...)");
        this(byteArray);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DressModelWrapper(byte[] bytes) {
        this((IDressModel) C21248617yr.LIZJ(bytes, IDressModel.class), bytes, null);
        Intrinsics.checkNotNullParameter(bytes, "bytes");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DressModelWrapper(IDressModel decoded, byte[] bArr, JsonObject jsonObject) {
        super(IDressModelWrapper.class);
        Intrinsics.checkNotNullParameter(decoded, "decoded");
        this.decoded = decoded;
        this.pbBytes = bArr;
        this.json = jsonObject;
        if (getPbBytes() == null && getJson() == null) {
            throw new Error("both pb and json data is null");
        }
        this.jsonString$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new AObjectS521S0100000_43(this, 15));
    }
}
