package com.bytedance.android.livesdk.link.model;

import X.C0AX0;
import X.C0AX1;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IEffectInfo extends FlexModel<IEffectInfo>, C0AX1 {
    public static final C0AX0 Companion = C0AX0.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.C0AX1
    /* synthetic */ IImageModel getBarAuraIcon();

    @Override // X.C0AX1
    /* synthetic */ IImageModel getBarIcon();

    @Override // X.C0AX1
    /* synthetic */ IImageModel getBarMinIcon();

    @Override // X.C0AX1
    /* synthetic */ String getEffectName();

    /* synthetic */ IBaseUser getEffectSender();

    @Override // X.C0AX1
    /* synthetic */ int getEffectSource();

    @Override // X.C0AX1
    /* synthetic */ int getEffectType();

    @Override // X.C0AX1
    /* synthetic */ long getEndTime();

    /* synthetic */ long getInsertTime();

    @Override // X.C0AX1
    /* synthetic */ long getStartTime();

    /* synthetic */ String getString();

    /* synthetic */ void setEffectName(String str);
}
