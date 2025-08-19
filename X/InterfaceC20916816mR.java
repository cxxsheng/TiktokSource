package X;

import com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkBaseStateMachine;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.livesdk.link.model.IBattleFinishResponse;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleEndPunishMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleMessage;

/* renamed from: X.16mR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC20916816mR {
    void HN(PkBaseStateMachine.Source source, IBattleFinishResponse iBattleFinishResponse, Throwable th);

    void Mk0(ILinkMicBattleFinishMessage iLinkMicBattleFinishMessage);

    void Sj1(AbstractC20930516oe abstractC20930516oe, AbstractC20930516oe abstractC20930516oe2, boolean z);

    void Su0(C20912516lk c20912516lk, AbstractC20930516oe abstractC20930516oe, AbstractC20930516oe abstractC20930516oe2, PkBaseStateMachine.Source source, boolean z, PlayMode playMode);

    void gS(ILinkMicBattleMessage iLinkMicBattleMessage);

    void j21(C20912516lk c20912516lk, PkBaseStateMachine.Source source, AbstractC20930516oe abstractC20930516oe);

    void mp0(ILinkMicBattleEndPunishMessage iLinkMicBattleEndPunishMessage);
}
