package com.bytedance.android.live.recharge.platform.model;

import X.C21236017wp;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface RechargeBannerInfo extends FlexModel<RechargeBannerInfo> {
    public static final C21236017wp Companion = C21236017wp.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getBannerBgImage();

    String getBannerBottomDescColor();

    String getBannerBottomDescText();

    String getBannerGuideDescIcon();

    String getBannerIconImage();

    long getBannerId();

    String getBannerTopDescColor();

    String getBannerTopDescText();

    int getBannerType();

    long getCurrentProgress();

    String getProgressBgColor();

    String getProgressIndicatorColor();

    String getSchemeUrl();

    boolean getScreenShield();

    long getTotalProgress();

    long getValidEndTime();
}
