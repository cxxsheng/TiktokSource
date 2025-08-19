package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.livesdk.preview.base.VHWidgetManager;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;

/* renamed from: X.0a5U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC925690a5U {
    void LIZ(Room room, Integer num);

    void LIZIZ(Fragment fragment);

    void LIZJ(Room room, Integer num);

    void LIZLLL(Long l, Integer num, DataCenter dataCenter);

    void LJ(Long l, Integer num);

    void LJFF(VHPreviewContext vHPreviewContext, Fragment fragment, C1627510sLS c1627510sLS, DataCenter dataCenter, Room room, Integer num, Context context, IRoomEventHub iRoomEventHub, IMessageManager iMessageManager);

    void LJI(Long l, Integer num);

    void LJII(Context context, DataCenter dataCenter, VHPreviewContext vHPreviewContext, Room room, VHWidgetManager vHWidgetManager, int i);

    void LJIIIIZZ();

    void LJIIIZ(Fragment fragment, Room room, Integer num, DataCenter dataCenter, C1627510sLS c1627510sLS);

    void unBind();
}
