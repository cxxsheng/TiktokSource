package X;

import android.app.Dialog;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdk.chatroom.ui.RoomTimer;
import com.bytedance.android.livesdk.message.model.RoomRankMessage;
import com.bytedance.android.livesdk.message.model.RoomStatsMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;

/* renamed from: X.0rzO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1613830rzO {
    void LIZ(long j);

    InterfaceC1702406ep<ViewModel> LJIIJJI();

    InterfaceC1702406ep<IMessageManager> LJIIL();

    InterfaceC1162704Zy<Pair<Long, Object>> LJIILIIL();

    InterfaceC1702406ep<RoomTimer> LJIILJJIL();

    void LJIILL(Dialog dialog, boolean z);

    InterfaceC1702406ep<ViewModel> LJIILLIIL();

    InterfaceC1162704Zy<RoomStatsMessage> LJIIZILJ();

    InterfaceC1162204Zt<Boolean> LJIJ();

    InterfaceC1162204Zt<Boolean> LJIJI();

    InterfaceC1702406ep<Object> LJIJJ();

    InterfaceC1702406ep<? extends Object> LJIJJLI();

    boolean LJIL(DataCenter dataCenter);

    void LJJ();

    InterfaceC1162704Zy<Boolean> LJJI();

    String LJJIFFI(DataCenter dataCenter);

    InterfaceC1162704Zy<ArrayList<C06VK>> LJJII();

    InterfaceC1162704Zy<RoomRankMessage> LJJIII();

    InterfaceC1162704Zy<Boolean> LJJIIJ();

    InterfaceC1702406ep<ViewModel> LJJIIJZLJL();

    InterfaceC1162704Zy<Boolean> LJJIIZ();

    InterfaceC1162704Zy<Pair<Long, Object>> LJJIIZI();

    InterfaceC1702306eo<Long> LJJIJ();

    int LJJIJIIJI();

    InterfaceC1162704Zy<Float> LJJIJIIJIL();

    InterfaceC1702406ep<? extends Object> LJJIJIL();

    InterfaceC1162704Zy<Boolean> LJJIJL();

    boolean LJJIJLIJ(DataCenter dataCenter);

    InterfaceC1162204Zt<Boolean> LJJIL();

    InterfaceC1162704Zy<Pair<Long, Object>> LJJIZ();

    InterfaceC1162204Zt<Boolean> LLLII();

    boolean canTemplateElementLoad(String str);

    boolean canUseTemplate();

    void dataMapping(String str, String str2, Map<String, String> map);

    boolean i5();

    boolean isInVrLandscape(DataCenter dataCenter);

    boolean isMergeVSMediaRoom(IRoom iRoom);

    InterfaceC1162204Zt<Map<String, String>> k5();
}
