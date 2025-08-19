package X;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;

/* renamed from: X.06Dg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC1613306Dg extends IService {
    boolean canShowMsgBoard(DataCenter dataCenter);

    Class<? extends Widget> getLiveElementClass();

    String getMsgBoardSchema(DataCenter dataCenter);

    Class<? extends Widget> getReplayElementClass();

    void paidStatusChanged(DataCenter dataCenter);

    boolean roomToolbarDataHasDress(IRoom iRoom);
}
