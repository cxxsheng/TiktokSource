package com.bytedance.android.livesdk.gift.model;

import X.C0AKI;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface DIYGiftToolbarInfo extends FlexModel<DIYGiftToolbarInfo> {
    public static final C0AKI Companion = C0AKI.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    DIYPageEnterButton getButton();

    List<DIYGiftCardInfo> getCards();

    long getConfigId();

    IImageModel getDefaultGiftDescribeImg();

    List<DIYGiftCardInfo> getForceIndexCards();

    String getGiftShowName();

    int getMaxLocalCardNumber();

    int getMaxTotalCardNumber();

    void setConfigId(long j);
}
