package com.bytedance.android.livesdk.chatroom.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ILandscapeAreaCommonIm;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface IChatResult extends FlexModel<IChatResult> {

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    /* loaded from: classes51.dex */
    public interface ILandscapeAreaCommon extends FlexModel<ILandscapeAreaCommon> {
        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        List<String> getColorList();

        List<Integer> getCommentTypeTag();

        boolean getShowFontColor();

        boolean getShowHead();

        boolean getShowNickName();

        ILandscapeAreaCommonIm toCommon();
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IImageModel getBackground();

    String getContent();

    IText getDisplayText();

    String getFullScreenTextColor();

    long getId();

    IImageModel getIdentityLabel();

    ILandscapeAreaCommon getLandscapeAreaCommon();

    long getMsgId();

    IText getRtfContentV2();

    int getShowIdentity();

    IBaseUser getUser();
}
