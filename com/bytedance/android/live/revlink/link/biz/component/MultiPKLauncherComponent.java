package com.bytedance.android.live.revlink.link.biz.component;

import X.AbstractC20930516oe;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C17AR;
import X.C20899516je;
import X.C20900316jm;
import X.C20910116lM;
import X.C20914216m1;
import X.C20920816n5;
import X.C20922116nI;
import X.C20926816o3;
import X.C20936016pX;
import X.C20939816q9;
import X.C20948816rb;
import X.C21198317qk;
import X.C21223317um;
import X.C268240AWl;
import X.InterfaceC1162704Zy;
import X.InterfaceC20867216eR;
import X.InterfaceC20888816hv;
import X.InterfaceC20893416if;
import X.InterfaceC20900716jq;
import X.InterfaceC20901616jz;
import X.InterfaceC20901816k1;
import X.InterfaceC20908616l7;
import X.InterfaceC20912116lg;
import X.InterfaceC20913616lv;
import X.InterfaceC20920916n6;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.mergepk.params.ReplyType;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.android.livesdk.link.model.ILinkMicBizExtra;
import com.bytedance.android.livesdk.link.model.ILinkMicBizReplyMessage;
import com.bytedance.android.livesdk.link.model.IOpenGameConfig;
import com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig;
import com.bytedance.android.livesdk.link.model.IVoteSetting;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes39.dex */
public final class MultiPKLauncherComponent implements InterfaceC20888816hv {
    public final InterfaceC20900716jq a;
    public final C20899516je b;
    public final InterfaceC20913616lv c;
    public final String d;
    public final C20926816o3 e;
    public final InterfaceC20920916n6 f;
    public final CompositeDisposable g;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAnchorComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.d;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900716jq getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        InterfaceC20920916n6 interfaceC20920916n6 = this.f;
        if (interfaceC20920916n6 != null) {
            interfaceC20920916n6.LJIIIZ();
        }
        this.g.clear();
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        LiveData<AbstractC20930516oe> liveDataN61;
        Disposable disposableLJFF;
        MutableLiveData mutableLiveDataLIZIZ;
        Disposable disposableLIZLLL;
        MutableLiveData mutableLiveDataLJI;
        Disposable disposableLIZLLL2;
        MutableLiveData mutableLiveDataLIZLLL;
        Disposable disposableLIZLLL3;
        MutableLiveData mutableLiveDataLJIIIIZZ;
        Disposable disposableLIZLLL4;
        MutableLiveData mutableLiveDataLIZ;
        Disposable disposableLIZLLL5;
        this.a.LLLLIIIILLL("MultiPKLauncher", this.e);
        InterfaceC20920916n6 interfaceC20920916n6 = this.f;
        if (interfaceC20920916n6 != null && (mutableLiveDataLIZ = interfaceC20920916n6.LIZ()) != null && (disposableLIZLLL5 = C17AR.LIZLLL(mutableLiveDataLIZ, new MultiPKLauncherComponent$attach$1(this))) != null) {
            DisposableKt.bind(disposableLIZLLL5, this.g);
        }
        InterfaceC20920916n6 interfaceC20920916n62 = this.f;
        if (interfaceC20920916n62 != null && (mutableLiveDataLJIIIIZZ = interfaceC20920916n62.LJIIIIZZ()) != null && (disposableLIZLLL4 = C17AR.LIZLLL(mutableLiveDataLJIIIIZZ, new MultiPKLauncherComponent$attach$2(this))) != null) {
            DisposableKt.bind(disposableLIZLLL4, this.g);
        }
        InterfaceC20920916n6 interfaceC20920916n63 = this.f;
        if (interfaceC20920916n63 != null && (mutableLiveDataLIZLLL = interfaceC20920916n63.LIZLLL()) != null && (disposableLIZLLL3 = C17AR.LIZLLL(mutableLiveDataLIZLLL, new MultiPKLauncherComponent$attach$3(this))) != null) {
            DisposableKt.bind(disposableLIZLLL3, this.g);
        }
        InterfaceC20920916n6 interfaceC20920916n64 = this.f;
        if (interfaceC20920916n64 != null && (mutableLiveDataLJI = interfaceC20920916n64.LJI()) != null && (disposableLIZLLL2 = C17AR.LIZLLL(mutableLiveDataLJI, new MultiPKLauncherComponent$attach$4(this))) != null) {
            DisposableKt.bind(disposableLIZLLL2, this.g);
        }
        InterfaceC20920916n6 interfaceC20920916n65 = this.f;
        if (interfaceC20920916n65 != null && (mutableLiveDataLIZIZ = interfaceC20920916n65.LIZIZ()) != null && (disposableLIZLLL = C17AR.LIZLLL(mutableLiveDataLIZIZ, new MultiPKLauncherComponent$attach$5(this))) != null) {
            DisposableKt.bind(disposableLIZLLL, this.g);
        }
        InterfaceC20912116lg interfaceC20912116lgLJJL = C20900316jm.LJJL(this);
        if (interfaceC20912116lgLJJL != null && (liveDataN61 = interfaceC20912116lgLJJL.n61()) != null && (disposableLJFF = C17AR.LJFF(liveDataN61, new MultiPKLauncherComponent$attach$6(this))) != null) {
            DisposableKt.bind(disposableLJFF, this.g);
        }
    }

    public final void onBizReplyEvent(C20922116nI c20922116nI) {
        ILinkMicBizReplyMessage iLinkMicBizReplyMessage;
        String gameAppId;
        IOpenGameConfig openGameConfig;
        if (c20922116nI == null || (iLinkMicBizReplyMessage = c20922116nI.LIZ) == null) {
            return;
        }
        Integer repCode = iLinkMicBizReplyMessage.getRepCode();
        int iOrdinal = ReplyType.Accept.ordinal();
        if (repCode != null && repCode.intValue() == iOrdinal) {
            C20899516je c20899516je = this.b;
            ILinkMicBizExtra linkMicBizExtra = c20922116nI.LIZ.getLinkMicBizExtra();
            if (linkMicBizExtra != null && (openGameConfig = linkMicBizExtra.getOpenGameConfig()) != null) {
                gameAppId = openGameConfig.getGameAppId();
            } else {
                gameAppId = null;
            }
            c20899516je.l = gameAppId;
            this.c.p(new C20914216m1(null, false, null, 0, null, false, null, null, 131071));
            return;
        }
        C21198317qk.LIZIZ(iLinkMicBizReplyMessage.getRejectPrompts(), 0);
    }

    public final void LIZJ(String str) {
        Object value;
        boolean z;
        String strTD;
        Pair<List<String>, List<String>> pairII;
        MutableLiveData teamMode;
        InterfaceC20908616l7 interfaceC20908616l7LJJJJLL = C20900316jm.LJJJJLL(this);
        InterfaceC20912116lg interfaceC20912116lgLJJL = C20900316jm.LJJL(this);
        if (interfaceC20912116lgLJJL != null && (teamMode = interfaceC20912116lgLJJL.getTeamMode()) != null) {
            value = teamMode.getValue();
        } else {
            value = null;
        }
        int iGS0 = 0;
        if (value == PlayMode.TEAM_PK) {
            z = true;
        } else {
            z = false;
        }
        if (interfaceC20912116lgLJJL == null || (strTD = interfaceC20912116lgLJJL.TD()) == null) {
            strTD = "";
        }
        if (z) {
            if (interfaceC20908616l7LJJJJLL == null || (pairII = interfaceC20908616l7LJJJJLL.II()) == null) {
                pairII = TuplesKt.to(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
            }
            List<String> first = pairII.getFirst();
            List<String> second = pairII.getSecond();
            C20920816n5 c20920816n5LJJLIIIJILLIZJL = C20900316jm.LJJLIIIJILLIZJL(this);
            int size = ((CopyOnWriteArrayList) this.a.LJJLJLI().LJ).size();
            if (interfaceC20908616l7LJJJJLL != null) {
                iGS0 = interfaceC20908616l7LJJJJLL.gS0();
            }
            c20920816n5LJJLIIIJILLIZJL.LIZIZ(str, size, Integer.valueOf(first.size()), Integer.valueOf(second.size()), strTD, iGS0);
            return;
        }
        C20920816n5 c20920816n5LJJLIIIJILLIZJL2 = C20900316jm.LJJLIIIJILLIZJL(this);
        int size2 = ((CopyOnWriteArrayList) this.a.LJJLJLI().LJ).size();
        if (interfaceC20908616l7LJJJJLL != null) {
            iGS0 = interfaceC20908616l7LJJJJLL.gS0();
        }
        c20920816n5LJJLIIIJILLIZJL2.LIZIZ(str, size2, null, null, strTD, iGS0);
    }

    public MultiPKLauncherComponent(InterfaceC20900716jq context, C20899516je bizDataContext, InterfaceC20913616lv switchToPkImpl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bizDataContext, "bizDataContext");
        Intrinsics.checkNotNullParameter(switchToPkImpl, "switchToPkImpl");
        this.a = context;
        this.b = bizDataContext;
        this.c = switchToPkImpl;
        this.d = "MultiPKLauncherComponent";
        C21223317um.LIZJ(4, "xuzr_scope", "create multiPkLaunch", null);
        this.e = new C20926816o3(context.LLLIILIL(), context.c1(), context.R1(), context.s0(), context.U1(), context.Q(), context.a1());
        InterfaceC20912116lg interfaceC20912116lgU1 = context.U1();
        this.f = interfaceC20912116lgU1 != null ? interfaceC20912116lgU1.zk1() : null;
        this.g = new CompositeDisposable();
    }

    public final void LIZ(String selection, IBattleConfigSetting iBattleConfigSetting, boolean z, String inviteMode, IClientAttachedInfo iClientAttachedInfo, Map map) {
        String str;
        IBattleAttachedInfo value;
        InterfaceC1162704Zy<IBattleAttachedInfo> interfaceC1162704ZyGn;
        String voteDes;
        Intrinsics.checkNotNullParameter(selection, "selection");
        Intrinsics.checkNotNullParameter(inviteMode, "inviteMode");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC20908616l7 interfaceC20908616l7LJJJJLL = C20900316jm.LJJJJLL(this);
        if (interfaceC20908616l7LJJJJLL != null) {
            linkedHashMap.putAll(interfaceC20908616l7LJJJJLL.Mb0());
        }
        linkedHashMap.put("selection", selection);
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_oncemore", str);
        linkedHashMap.put("invite_type", "play");
        linkedHashMap.put("inviter_room_status", "pk");
        linkedHashMap.put("audience_connect_cnt", "0");
        linkedHashMap.put("inviter_connect_cnt", C20900316jm.LJJLIIIJLLLLLLLZ(this).LIZ());
        linkedHashMap.put("invite_mode", inviteMode);
        linkedHashMap.put("battle_mode", C20900316jm.LJJLIIIJLLLLLLLZ(this).LIZLLL());
        linkedHashMap.put("anchor_connection_type", "invite");
        linkedHashMap.put("invitee_list", C20900316jm.LJJLIIIJLLLLLLLZ(this).LJIILJJIL(C20900316jm.LJJIJLIJ(this).LIZIZ()));
        if (iBattleConfigSetting != null) {
            IVoteSetting voteData = iBattleConfigSetting.getVoteData();
            if (voteData != null && (voteDes = voteData.getVoteDes()) != null && (!StringsKt__StringsKt.isBlank(voteDes))) {
                linkedHashMap.put("theme", voteDes);
            }
            ISpecifyGiftConfig specifyGiftConfig = iBattleConfigSetting.getSpecifyGiftConfig();
            if (specifyGiftConfig != null) {
                C268240AWl.LIZ(specifyGiftConfig, linkedHashMap);
            }
            C20910116lM.LIZ(iBattleConfigSetting, MapsKt__MapsKt.toMutableMap(linkedHashMap));
        }
        Intrinsics.checkNotNullParameter(this, "<this>");
        linkedHashMap.put("source", this.a.LLLII().LIZ());
        linkedHashMap.put("if_strategy_invite", "0");
        linkedHashMap.put("connection_type", C20900316jm.LJJLIIIJLLLLLLLZ(this).LIZJ());
        linkedHashMap.put("connection_sub_type", C20900316jm.LJJLIIIJLLLLLLLZ(this).LIZIZ());
        linkedHashMap.put("anchor_connect_status", C20900316jm.LJJLIIIJLLLLLLLZ(this).LIZ());
        linkedHashMap.put("room_status", C20900316jm.LJJLIIIJLLLLLLLZ(this).LJIIZILJ());
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        c1148680ft9.LIZIZ(linkedHashMap);
        C20939816q9.LJ(c1148680ft9, iClientAttachedInfo);
        if (map != null) {
            c1148680ft9.LIZIZ(map);
        }
        InterfaceC20893416if interfaceC20893416ifLJJIJL = C20900316jm.LJJIJL(this);
        if (interfaceC20893416ifLJJIJL != null && (interfaceC1162704ZyGn = interfaceC20893416ifLJJIJL.Gn()) != null) {
            value = interfaceC1162704ZyGn.getValue();
        } else {
            value = null;
        }
        C20948816rb.LJI(c1148680ft9, value);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_invited", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
