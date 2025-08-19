package X;

import android.text.TextUtils;
import com.bytedance.android.live.revlink.impl.pk.feedview.machine.FeedPkMachinePresenter;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUserList;
import com.bytedance.android.livesdk.link.model.IBattleDataSetting;
import com.bytedance.android.livesdk.link.model.IBattleStatsMeta;
import com.bytedance.android.livesdk.link.model.bridge.IOpenGameInfoBridge;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17B0, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17B0 extends C17E9 {
    public final /* synthetic */ FeedPkMachinePresenter LIZ;

    @Override // X.InterfaceC21037117Dy
    public final void onFailed() {
        FeedPkMachinePresenter feedPkMachinePresenter = this.LIZ;
        feedPkMachinePresenter.getClass();
        feedPkMachinePresenter.LJIIIIZZ(new C17DG(feedPkMachinePresenter.LJ()));
        FeedPkMachinePresenter feedPkMachinePresenter2 = this.LIZ;
        feedPkMachinePresenter2.LJI = true;
        feedPkMachinePresenter2.LIZLLL();
    }

    public C17B0(FeedPkMachinePresenter feedPkMachinePresenter) {
        this.LIZ = feedPkMachinePresenter;
    }

    @Override // X.InterfaceC21037117Dy
    public final void LIZ(IBattleStatsMeta battleStats, IAnchorLinkUserList.IBizExtra iBizExtra) {
        String appId;
        IOpenGameInfoBridge openGameInfo;
        Intrinsics.checkNotNullParameter(battleStats, "battleStats");
        IBattleDataSetting battleSetting = battleStats.getBattleSetting();
        if (battleSetting == null) {
            return;
        }
        if (iBizExtra != null && (openGameInfo = iBizExtra.getOpenGameInfo()) != null) {
            appId = openGameInfo.getAppId();
        } else {
            appId = null;
        }
        if (!TextUtils.isEmpty(appId)) {
            FeedPkMachinePresenter feedPkMachinePresenter = this.LIZ;
            feedPkMachinePresenter.getClass();
            feedPkMachinePresenter.LJIIIIZZ(new C21032217Cb(feedPkMachinePresenter.LJ(), new C21030817Bn(battleStats, iBizExtra)));
        } else {
            this.LIZ.getClass();
            if (!C20892716iY.LIZ(battleSetting)) {
                FeedPkMachinePresenter feedPkMachinePresenter2 = this.LIZ;
                feedPkMachinePresenter2.getClass();
                IBattleDataSetting battleSetting2 = battleStats.getBattleSetting();
                if (battleSetting2 != null) {
                    long battleId = battleSetting2.getBattleId();
                    long startTimeMs = battleSetting2.getStartTimeMs();
                    long duration = battleSetting2.getDuration();
                    if (startTimeMs > 0 && duration > 0) {
                        AbstractC21034217Cv state = feedPkMachinePresenter2.LIZ.getState();
                        if (!(state instanceof C17D3) || startTimeMs >= ((C17D3) state).LIZJ.LIZIZ) {
                            feedPkMachinePresenter2.LJIIIIZZ(new C21033217Cl(new C21030617Bl(new C17CU(battleId, startTimeMs, (int) duration, battleSetting2, battleStats.getSkinConfig(), battleStats.getSkinType()), battleStats)));
                        }
                    }
                }
            } else {
                this.LIZ.getClass();
                if ((C20892716iY.LIZ(battleSetting) && C20892816iZ.LIZLLL(battleSetting)) || (battleSetting.getPunishStartTimeMs() == 0 ? C946800adX.LIZIZ() - battleSetting.getStartTimeMs() > (battleSetting.getDuration() + battleSetting.getPunishDuration()) * 1000 : C946800adX.LIZIZ() - battleSetting.getPunishStartTimeMs() > battleSetting.getPunishDuration() * 1000)) {
                    FeedPkMachinePresenter feedPkMachinePresenter3 = this.LIZ;
                    feedPkMachinePresenter3.getClass();
                    feedPkMachinePresenter3.LJIIIIZZ(new C21032217Cb(feedPkMachinePresenter3.LJ(), new C21030817Bn(battleStats, iBizExtra)));
                } else {
                    FeedPkMachinePresenter feedPkMachinePresenter4 = this.LIZ;
                    feedPkMachinePresenter4.getClass();
                    IBattleDataSetting battleSetting3 = battleStats.getBattleSetting();
                    if (battleSetting3 != null) {
                        feedPkMachinePresenter4.LJIIIIZZ(new C21033117Ck(new C21030517Bk(FeedPkMachinePresenter.LIZ(battleSetting3, battleStats.getSkinConfig(), battleStats.getSkinType()), battleStats)));
                    }
                }
            }
        }
        FeedPkMachinePresenter feedPkMachinePresenter5 = this.LIZ;
        feedPkMachinePresenter5.LJI = true;
        feedPkMachinePresenter5.LIZLLL();
    }
}
