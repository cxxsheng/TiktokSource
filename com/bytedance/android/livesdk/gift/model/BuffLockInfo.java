package com.bytedance.android.livesdk.gift.model;

import X.C0AOD;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface BuffLockInfo extends FlexModel<BuffLockInfo> {
    public static final C0AOD Companion = C0AOD.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getCellText();

    boolean getLocked();

    String getSchema();

    String getToast();

    boolean getUseCustomButtonColor();

    void setCellText(String str);

    void setLocked(boolean z);

    void setSchema(String str);

    void setToast(String str);
}
