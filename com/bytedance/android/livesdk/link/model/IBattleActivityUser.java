package com.bytedance.android.livesdk.link.model;

import X.C268330AWu;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IBattleActivityUser extends FlexModel<IBattleActivityUser> {
    public static final C268330AWu Companion = C268330AWu.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getActivityName();

    List<IImageModel> getBackgroundList();

    IImageModel getButtonImage();

    IText getDisplayTabText();

    List<IBattleRivalTag> getLabelList();

    String getReasonMessage();

    String getSubTabText();

    long getUserId();

    String getUserIdStr();

    boolean isValid();
}
