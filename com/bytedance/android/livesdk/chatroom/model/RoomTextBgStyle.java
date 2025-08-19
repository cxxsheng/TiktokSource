package com.bytedance.android.livesdk.chatroom.model;

import X.C259980A0r;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface RoomTextBgStyle extends FlexModel<RoomTextBgStyle> {
    public static final C259980A0r Companion = C259980A0r.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getAlgin();

    String getFontColor();

    String getFontFamily();

    long getFontSize();

    long getScroll();

    long getScrollSpeed();

    void setAlgin(long j);

    void setFontColor(String str);

    void setFontFamily(String str);

    void setFontSize(long j);

    void setScroll(long j);

    void setScrollSpeed(long j);
}
