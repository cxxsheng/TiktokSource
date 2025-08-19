package X;

import com.bytedance.android.livesdk.link.model.IBattleRival;
import com.bytedance.android.livesdk.link.model.IBattleRivalTag;
import com.bytedance.android.livesdk.link.model.IRivalExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.176x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC210188176x {
    boolean isRequesting(IRoom iRoom);

    void onCancel(IRoom iRoom);

    void onInvite(IRoom iRoom, int i, IRivalExtraInfo iRivalExtraInfo, int i2, IBattleRival iBattleRival, List<IBattleRivalTag> list, int i3, int i4, String str, HashMap<String, String> map, Boolean bool);
}
