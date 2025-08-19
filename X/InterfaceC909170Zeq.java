package X;

import android.view.View;
import com.bytedance.android.live.liveinteract.api.data.sei.VideoStateSeiData;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.0Zeq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC909170Zeq {
    int LJI();

    VideoStateSeiData LJII();

    void LJIIIIZZ();

    View LJIIIZ();

    void LJIIJ();

    void LJIIJJI();

    String LJIIL();

    String LJIILIIL();

    HashMap<String, Object> getChatRoomEnterRoomExtraParam();

    Object getCurrentSeiParseResultData();

    String getCurrentSingUserIdString();

    HashMap<String, Object> getKtvEnterRoomExtraParam();

    Object getKtvSeiModelObject();

    HashMap<String, Object> getLinkSeatReuseUIProperty();

    List<ILinkPlayerInfoBridge> getOnlineList();

    int getSeiVersion();

    int getSubScene();
}
