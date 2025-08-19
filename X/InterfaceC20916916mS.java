package X;

import com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkBaseStateMachine;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUserList;
import com.bytedance.android.livesdk.link.model.IBattleFinishResponse;
import com.bytedance.android.livesdk.link.model.IBattleStatsMeta;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleEndPunishMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleMessage;

/* renamed from: X.16mS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC20916916mS {
    void Xw(ILinkMicBattleMessage iLinkMicBattleMessage);

    void c51(IBattleStatsMeta iBattleStatsMeta);

    void cZ0(ILinkMicBattleFinishMessage iLinkMicBattleFinishMessage);

    /* renamed from: do, reason: not valid java name */
    void mo22do(ILinkMicBattleEndPunishMessage iLinkMicBattleEndPunishMessage);

    void g50(IAnchorLinkUserList.IBizExtra iBizExtra);

    void qF(PkBaseStateMachine.Source source, IBattleFinishResponse iBattleFinishResponse, Throwable th);
}
