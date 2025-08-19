package com.bytedance.android.livesdk.gift.model;

import X.C264920AJr;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IMainGiftTip extends InterfaceC21248217yn<IGiftTip>, IGiftTip {
    public static final C264920AJr Companion = C264920AJr.LIZ;

    @Override // com.bytedance.android.livesdk.gift.model.IGiftTip, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.gift.model.IGiftTip, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getDeadLineTime();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    long getRemainTime();

    IText getTimeSuffixText();

    void setDeadLineTime(long j);

    void setRemainTime(long j);

    void setTimeSuffixText(IText iText);
}
