package X;

import com.bytedance.android.livesdk.link.model.IBattleRival;
import com.bytedance.android.livesdk.link.model.IRivalExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;

/* renamed from: X.177R, reason: invalid class name */
/* loaded from: classes39.dex */
public interface C177R {
    void onCancel(IRoom iRoom, IBattleRival iBattleRival);

    void onExpose(String str, int i);

    void onInvite(IRoom iRoom, int i, IRivalExtraInfo iRivalExtraInfo, int i2, IBattleRival iBattleRival, int i3, Boolean bool, int i4, String str);
}
