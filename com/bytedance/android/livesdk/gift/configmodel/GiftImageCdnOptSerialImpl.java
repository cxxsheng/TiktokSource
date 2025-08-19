package com.bytedance.android.livesdk.gift.configmodel;

import X.C07WH;
import X.C1642760sk3;
import X.InterfaceC1641890sie;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public class GiftImageCdnOptSerialImpl extends SerializableObjectBase<InterfaceC1641890sie> implements InterfaceC1641890sie, C07WH {
    public final int assetCdnCallbackCount;
    public final boolean assetCdnOpt;
    public final int giftImageCallbackCount;
    public final String giftImageFormat;
    public final boolean giftImageOpt;
    public final String giftImageTpl;
    public final boolean giftMessageGiftOpt;
    public final boolean imgDomainThreadOpt;

    @Override // X.InterfaceC1641890sie
    public int getAssetCdnCallbackCount() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1641890sie.LLJJL.getClass();
        return ((Integer) dataNode.get(C1642760sk3.LJ, 5)).intValue();
    }

    @Override // X.InterfaceC1641890sie
    public boolean getAssetCdnOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC1641890sie.LLJJL.getClass();
        return ((Boolean) dataNode.get(C1642760sk3.LIZLLL, bool)).booleanValue();
    }

    @Override // X.InterfaceC1641890sie
    public int getGiftImageCallbackCount() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1641890sie.LLJJL.getClass();
        return ((Integer) dataNode.get(C1642760sk3.LIZJ, 5)).intValue();
    }

    @Override // X.InterfaceC1641890sie
    public String getGiftImageFormat() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1641890sie.LLJJL.getClass();
        return (String) dataNode.get(C1642760sk3.LJI, LiveAudienceAvatarConfig.V2);
    }

    @Override // X.InterfaceC1641890sie
    public boolean getGiftImageOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC1641890sie.LLJJL.getClass();
        return ((Boolean) dataNode.get(C1642760sk3.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC1641890sie
    public String getGiftImageTpl() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC1641890sie.LLJJL.getClass();
        return (String) dataNode.get(C1642760sk3.LJII, "tplv-obj");
    }

    @Override // X.InterfaceC1641890sie
    public boolean getGiftMessageGiftOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC1641890sie.LLJJL.getClass();
        return ((Boolean) dataNode.get(C1642760sk3.LJFF, bool)).booleanValue();
    }

    @Override // X.InterfaceC1641890sie
    public boolean getImgDomainThreadOpt() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC1641890sie.LLJJL.getClass();
        return ((Boolean) dataNode.get(C1642760sk3.LJIIIIZZ, bool)).booleanValue();
    }
}
