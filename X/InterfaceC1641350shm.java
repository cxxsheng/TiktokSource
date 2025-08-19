package X;

import android.content.Context;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo;
import com.bytedance.android.livesdk.gift.platform.business.GiftPluginType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.List;
import java.util.Map;

/* renamed from: X.0shm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1641350shm {
    List<InterfaceC1648860stt> LIZ();

    void LIZIZ();

    Map<GiftPluginType, InterfaceC1642450sjY> LIZJ();

    InterfaceC1640540sgT LIZLLL(DataCenter dataCenter);

    LiveDialogFragment LJFF(Context context, LocateGiftInfo locateGiftInfo, C1647940ssP c1647940ssP, DataCenter dataCenter);

    List<C1640510sgQ> LJII();

    Context getContext();
}
