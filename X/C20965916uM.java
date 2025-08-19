package X;

import Y.AObjectS180S0100000_43;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdk.link.model.IBattleAuxiliaryMessage;
import com.bytedance.android.livesdk.link.model.IBattlePowerContainerMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicArmiesMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleTeamTaskMessage;
import com.bytedance.android.livesdk.link.model.IMvpListInfo;
import com.bytedance.android.livesdk.link.model.ITeamTask;
import com.bytedance.android.livesdk.link.model.ITeamTaskConfig;
import com.bytedance.android.livesdk.link.model.ITeamTaskInfo;
import com.bytedance.android.livesdk.link.model.ITeamTaskReward;
import com.bytedance.android.livesdk.link.model.bridge.IBattleAuxiliaryMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.IBattlePowerContainerBridget;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleTeamTaskMessageBridge;
import com.bytedance.android.livesdk.message.model.ILinkMicArmiesMessageBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16uM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20965916uM extends ViewModel implements InterfaceC20965716uK {
    public final AObjectS180S0100000_43 A;
    public final AObjectS180S0100000_43 B;
    public final AObjectS180S0100000_43 C;
    public final InterfaceC20912116lg a;
    public final InterfaceC20905916kg b;
    public final InterfaceC1487320ohL c;
    public final InterfaceC20901816k1 d;
    public final InterfaceC1641590siA e;
    public final MutableLiveData<AnonymousClass1800> f;
    public final MutableLiveData g;
    public final MutableLiveData<String> h;
    public final MutableLiveData i;
    public final MutableLiveData<ITeamTaskInfo> j;
    public final MutableLiveData<ITeamTask> k;
    public final MutableLiveData l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Long> f4334m;
    public final MutableLiveData n;
    public long o;
    public long p;
    public final NextLiveData<ArrayList<String>> q;
    public final NextLiveData<Boolean> r;
    public final NextLiveData<String> s;

    /* renamed from: t, reason: collision with root package name */
    public final NextLiveData<Map<String, String>> f4335t;
    public final CompositeDisposable u;
    public final IRoom v;
    public ITeamTask w;
    public boolean x;
    public final C20966016uN y;
    public final AObjectS180S0100000_43 z;

    @Override // X.InterfaceC20965716uK
    public final MutableLiveData Gg1() {
        return this.i;
    }

    @Override // X.InterfaceC20965716uK
    public final NextLiveData<Map<String, String>> I00() {
        return this.f4335t;
    }

    @Override // X.InterfaceC20965716uK
    public final NextLiveData<Boolean> XQ() {
        return this.r;
    }

    @Override // X.InterfaceC20965716uK
    public final NextLiveData<ArrayList<String>> ms() {
        return this.q;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.a.n61().removeObserver(this.z);
        this.a.Ia0().removeObserver(this.A);
        this.a.getBattleStatsMeta().removeObserver(this.B);
        this.n.removeObserver(this.C);
        this.u.clear();
    }

    public static void Yk1(ITeamTaskInfo iTeamTaskInfo) {
        int role = iTeamTaskInfo.getRole();
        if (role == ITeamTask.Role.RoleAttacker.ordinal()) {
            iTeamTaskInfo.getRatio();
            iTeamTaskInfo.getRatio();
        } else {
            if (role != ITeamTask.Role.RoleDefender.ordinal()) {
                return;
            }
            iTeamTaskInfo.getRatio();
            iTeamTaskInfo.getRatio();
        }
    }

    public final void Zk1(InterfaceC1638720sdX _message) {
        ILinkMicArmiesMessage iLinkMicArmiesMessage;
        String topShowText;
        List<IMvpListInfo> listLIZ;
        IMvpListInfo iMvpListInfo;
        List<IMvpListInfo.IMvpExtra> rankList;
        String userId;
        List<IMvpListInfo.IMvpExtra> rankList2;
        IMvpListInfo.IMvpExtra iMvpExtra;
        String battlePowerContainerInfo;
        long beginSecond;
        long endSecond;
        Intrinsics.checkNotNullParameter(_message, "_message");
        String anchorId = null;
        if (_message instanceof ILinkMicBattleTeamTaskMessageBridge) {
            ILinkMicBattleTeamTaskMessage iLinkMicBattleTeamTaskMessage = (ILinkMicBattleTeamTaskMessage) ((FlexModel) _message).castTo(ILinkMicBattleTeamTaskMessage.class);
            this.h.setValue(iLinkMicBattleTeamTaskMessage.getTeamTaskJson());
            ITeamTask teamTask = iLinkMicBattleTeamTaskMessage.getTeamTask();
            if (teamTask != null) {
                this.w = teamTask;
                this.k.setValue(teamTask);
                ITeamTaskConfig teamTaskConfig = teamTask.getTeamTaskConfig();
                if (teamTaskConfig != null && teamTaskConfig.getTaskType() == ITeamTask.Type.TypeSummitInstantKill.ordinal()) {
                    this.x = true;
                }
                Map<String, ITeamTaskInfo> teamTaskInfoMap = teamTask.getTeamTaskInfoMap();
                if (teamTaskInfoMap != null) {
                    IRoom iRoom = this.v;
                    if (iRoom != null) {
                        anchorId = iRoom.getAnchorId();
                    }
                    ITeamTaskInfo iTeamTaskInfo = teamTaskInfoMap.get(String.valueOf(anchorId));
                    if (iTeamTaskInfo != null) {
                        this.j.setValue(iTeamTaskInfo);
                        this.f4334m.setValue(Long.valueOf(iTeamTaskInfo.getTeamTaskResult()));
                        ITeamTaskReward teamTaskReward = iTeamTaskInfo.getTeamTaskReward();
                        if (teamTaskReward == null || teamTaskReward.getBeginSecond() != 0) {
                            ITeamTaskReward teamTaskReward2 = iTeamTaskInfo.getTeamTaskReward();
                            if (teamTaskReward2 != null) {
                                beginSecond = teamTaskReward2.getBeginSecond();
                            } else {
                                beginSecond = 120;
                            }
                            this.o = beginSecond;
                        }
                        ITeamTaskReward teamTaskReward3 = iTeamTaskInfo.getTeamTaskReward();
                        if (teamTaskReward3 == null || teamTaskReward3.getEndSecond() != 0) {
                            ITeamTaskReward teamTaskReward4 = iTeamTaskInfo.getTeamTaskReward();
                            if (teamTaskReward4 != null) {
                                endSecond = teamTaskReward4.getEndSecond();
                            } else {
                                endSecond = 90;
                            }
                            this.p = endSecond;
                        }
                        Yk1(iTeamTaskInfo);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (_message instanceof IBattlePowerContainerBridget) {
            IBattlePowerContainerMessage iBattlePowerContainerMessage = (IBattlePowerContainerMessage) ((FlexModel) _message).castTo(IBattlePowerContainerMessage.class);
            if (iBattlePowerContainerMessage == null || (battlePowerContainerInfo = iBattlePowerContainerMessage.getBattlePowerContainerInfo()) == null) {
                return;
            }
            this.s.postValue(battlePowerContainerInfo);
            return;
        }
        if (_message instanceof ILinkMicArmiesMessageBridge) {
            AbstractC20930516oe abstractC20930516oeOv0 = this.a.Ov0();
            abstractC20930516oeOv0.getClass();
            if (!(abstractC20930516oeOv0 instanceof C20958016t5) || (iLinkMicArmiesMessage = (ILinkMicArmiesMessage) ((FlexModel) _message).castTo(ILinkMicArmiesMessage.class)) == null || (topShowText = iLinkMicArmiesMessage.getTopShowText()) == null) {
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("content_desc", topShowText);
            List<IMvpListInfo> listLIZ2 = C2528309ok.LIZ(iLinkMicArmiesMessage);
            if (listLIZ2 != null && ((ArrayList) listLIZ2).size() > 0 && (listLIZ = C2528309ok.LIZ(iLinkMicArmiesMessage)) != null && (iMvpListInfo = (IMvpListInfo) ((ArrayList) listLIZ).get(0)) != null && (rankList = iMvpListInfo.getRankList()) != null && rankList.size() > 0) {
                if (iMvpListInfo == null || (rankList2 = iMvpListInfo.getRankList()) == null || (iMvpExtra = rankList2.get(0)) == null || (userId = iMvpExtra.getUserId()) == null) {
                    userId = "";
                }
                linkedHashMap.put("first_user_id", userId);
            }
            this.f4335t.postValue(linkedHashMap);
            return;
        }
        if (!(_message instanceof IBattleAuxiliaryMessageBridge)) {
            return;
        }
        ((FlexModel) _message).castTo(IBattleAuxiliaryMessage.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C20965916uM(com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext r14, X.InterfaceC20905916kg r15, X.InterfaceC1487320ohL r16, X.InterfaceC20901816k1 r17, X.InterfaceC1641590siA r18) {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20965916uM.<init>(com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext, X.16kg, X.0ohL, X.16k1, X.0siA):void");
    }
}
