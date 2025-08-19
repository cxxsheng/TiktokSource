package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.06x1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC1815206x1 {
    boolean canShowMsgBoard(DataCenter dataCenter);

    String getMsgBoardSchema(DataCenter dataCenter);

    IImageModel getVsMsgBoardIcon(DataCenter dataCenter);

    String getVsMsgBoardLiveEpisodeId(DataCenter dataCenter);

    void paidStatusChanged(DataCenter dataCenter);

    boolean replayToolbarDataHasDress(Episode episode);
}
