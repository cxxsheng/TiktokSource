package com.bytedance.android.live.profit.dress.config;

import X.C21244717yE;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IRedEnvelopeSkin extends FlexModel<IRedEnvelopeSkin> {
    public static final C21244717yE Companion = C21244717yE.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IImageModel getBackgroud();

    IImageModel getBlessIcon();

    String getBlessWord();

    IImageModel getBorder();

    IImageModel getCardImg();

    IImageModel getCounterImg();

    IImageModel getDressCenterIcon();

    IImageModel getEnterSkin();

    IImageModel getLeftBannerBackground();

    IImageModel getLeftDiamondRedEnvelope();

    IImageModel getLeftGiftRedEnvelope();

    IImageModel getLowerCover();

    String getName();

    IImageModel getRightBannerBackground();

    IImageModel getRightDiamondRedEnvelope();

    IImageModel getRightGiftRedEnvelope();

    IImageModel getSaleTitle();

    IImageModel getShortTouchOutNoMore();

    IImageModel getShortTouchOutWithMore();

    IImageModel getShortTouchWaiting();

    Map<Long, ISurpriseGift> getSurpriseGifts();

    IImageModel getUpperCover();
}
