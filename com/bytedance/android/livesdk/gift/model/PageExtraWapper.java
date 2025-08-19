package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C21247617yh;
import X.C21247717yi;
import X.C21248617yr;
import X.C2563509uQ;
import X.InterfaceC21248117ym;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import java.net.ProtocolException;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(PageExtraWrapperJsonAdapter.class)
/* loaded from: classes51.dex */
public final class PageExtraWapper extends FlexModelBase<IPageExtraWrapper> implements IPageExtraWrapper, C07WH {
    public static final C2563509uQ Companion = new Object() { // from class: X.09uQ
    };
    public static final InterfaceC21248117ym<PageExtraWapper> META = new C21247717yi(PageExtraWapper.class, new C21247617yh("webcast.data.PageExtra"));
    public final PageExtra decoded;
    public final JsonObject rawJson;
    public final byte[] rawPB;

    @Override // com.bytedance.android.livesdk.gift.model.IPageExtraWrapper
    public PageExtra getDecoded() {
        return this.decoded;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPageExtraWrapper
    public JsonObject getRawJson() {
        return this.rawJson;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IPageExtraWrapper
    public byte[] getRawPB() {
        return this.rawPB;
    }

    public PageExtraWapper() {
        this(null, null, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PageExtraWapper(byte[] bytes) {
        this((PageExtra) C21248617yr.LIZJ(bytes, PageExtra.class), bytes, null);
        Intrinsics.checkNotNullParameter(bytes, "bytes");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PageExtraWapper(ProtoReader reader) throws ProtocolException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        byte[] byteArray = reader.readByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "decodeBytes(...)");
        this(byteArray);
    }

    public PageExtraWapper(PageExtra pageExtra, byte[] bArr, JsonObject jsonObject) {
        super(IPageExtraWrapper.class);
        this.decoded = pageExtra;
        this.rawPB = bArr;
        this.rawJson = jsonObject;
        if (getRawPB() == null && getRawJson() == null) {
            ALogger.e("GiftExtraWrapper", "both pb and json data is null");
        }
    }
}
