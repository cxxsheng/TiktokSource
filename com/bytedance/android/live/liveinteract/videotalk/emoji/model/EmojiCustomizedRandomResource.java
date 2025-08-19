package com.bytedance.android.live.liveinteract.videotalk.emoji.model;

import X.C0AK8;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface EmojiCustomizedRandomResource extends FlexModel<EmojiCustomizedRandomResource> {
    public static final C0AK8 Companion = C0AK8.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getRandomNum();

    int getStatus();

    int getType();

    boolean isRandomEmoji();

    void setRandomNum(long j);

    void setStatus(int i);

    void setType(int i);
}
