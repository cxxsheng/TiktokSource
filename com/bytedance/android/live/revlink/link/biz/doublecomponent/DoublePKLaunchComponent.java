package com.bytedance.android.live.revlink.link.biz.doublecomponent;

import X.AnonymousClass1743;
import X.C0Q6H;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1419670mwE;
import X.C1636420sZp;
import X.C17AR;
import X.C17MR;
import X.C20467614wB;
import X.C20523015Cf;
import X.C20889616i3;
import X.C20891616iN;
import X.C20895516j0;
import X.C20900016jj;
import X.C20900316jm;
import X.C20903816kL;
import X.C20913516lu;
import X.C20914416m3;
import X.C20916416mN;
import X.C20917216mV;
import X.C20920816n5;
import X.C20921216n9;
import X.C20921316nA;
import X.C20921616nD;
import X.C20921716nE;
import X.C20922016nH;
import X.C20922116nI;
import X.C20922216nJ;
import X.C20923616nX;
import X.C20926216nx;
import X.C20928316oI;
import X.C20928616oL;
import X.C20936016pX;
import X.C21198317qk;
import X.C658270Pl8;
import X.InterfaceC20867216eR;
import X.InterfaceC20888816hv;
import X.InterfaceC20900716jq;
import X.InterfaceC20901816k1;
import X.InterfaceC20905216kZ;
import X.InterfaceC20905916kg;
import X.InterfaceC20906416kl;
import X.InterfaceC20912116lg;
import X.InterfaceC20914916m8;
import X.InterfaceC20920916n6;
import Y.AObjectS0S0720100_43;
import Y.AObjectS332S0100000_43;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.mergepk.params.LinkmicBizType;
import com.bytedance.android.live.revlink.impl.mergepk.params.ReplyType;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.launcher.PkAnchorLauncher;
import com.bytedance.android.live.revlink.impl.mergepk.pkdouble.PkDoubleAnchorDataContext;
import com.bytedance.android.live.revlink.link.biz.doublecomponent.DoublePKLaunchComponent;
import com.bytedance.android.live.revlink.link.domain.anchorimpl.AlertBizType;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleSelfData;
import com.bytedance.android.livesdk.link.model.IBattleShellConfig;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.android.livesdk.link.model.ICustomConfig;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleInviteMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicBizExtra;
import com.bytedance.android.livesdk.link.model.ILinkMicBizInviteMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicBizReplyMessage;
import com.bytedance.android.livesdk.link.model.IOpenGameConfig;
import com.bytedance.android.livesdk.link.model.IVoteSetting;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class DoublePKLaunchComponent implements InterfaceC20888816hv, InterfaceC20914916m8 {
    public final /* synthetic */ PkDoubleAnchorDataContext a;
    public final InterfaceC20900716jq b;
    public final C20895516j0 c;
    public final String d;
    public final InterfaceC20920916n6 e;
    public final CompositeDisposable f;

    @Override // X.InterfaceC20914916m8
    public void JB(C20914416m3 battleInviteParam) {
        Intrinsics.checkNotNullParameter(battleInviteParam, "battleInviteParam");
        this.a.JB(battleInviteParam);
    }

    @Override // X.InterfaceC20914916m8
    public void KS0(int i, IBattleShellConfig iBattleShellConfig, long j, AnonymousClass1743 pageSource) {
        Intrinsics.checkNotNullParameter(pageSource, "pageSource");
        this.a.KS0(i, iBattleShellConfig, j, pageSource);
    }

    public void LJIIIIZZ() {
        this.a.ql1();
    }

    public void LJIIZILJ(PkDoubleAnchorDataContext.BattleOpenSource requestSource) {
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        this.a.vl1(requestSource);
    }

    public void LJIJ(PkDoubleAnchorDataContext.BattleOpenSource requestSource) {
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        this.a.wl1(requestSource);
    }

    public void LJIJJ(boolean z, long j, AnonymousClass1743 pageSource) {
        Intrinsics.checkNotNullParameter(pageSource, "pageSource");
        this.a.xl1(z, j, pageSource);
    }

    public void LJIJJLI(ICustomConfig iCustomConfig, long j, AnonymousClass1743 pageSource) {
        Intrinsics.checkNotNullParameter(pageSource, "pageSource");
        this.a.yl1(iCustomConfig, j, pageSource);
    }

    @Override // X.InterfaceC20523115Cg
    public String LLIZ() {
        return "RevenueLinkAnchorComponent";
    }

    @Override // X.InterfaceC20914916m8
    public IBattleAttachedInfo Tf0() {
        return this.a.Tf0();
    }

    @Override // X.InterfaceC20914916m8
    public void k80(boolean z, int i, boolean z2, boolean z3) {
        this.a.k80(z, i, z2, z3);
    }

    @Override // X.InterfaceC20914916m8
    public void s21(long j, IVoteSetting iVoteSetting, boolean z, long j2, AnonymousClass1743 pageSource) {
        Intrinsics.checkNotNullParameter(pageSource, "pageSource");
        this.a.s21(j, iVoteSetting, z, j2, pageSource);
    }

    @Override // X.InterfaceC20523115Cg
    public String getComponentName() {
        return this.d;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public InterfaceC20900716jq getContext() {
        return this.b;
    }

    public String LIZLLL() {
        return C20523015Cf.LIZ(this);
    }

    @Override // X.InterfaceC20873516fS
    public InterfaceC20901816k1 getLinkInstanceService() {
        return getContext();
    }

    @Override // X.InterfaceC20523115Cg
    public void detach() {
        this.f.clear();
        InterfaceC20920916n6 interfaceC20920916n6 = this.e;
        if (interfaceC20920916n6 != null) {
            interfaceC20920916n6.LJIIIZ();
        }
    }

    @Override // X.InterfaceC20523115Cg
    public void LIZIZ() {
        MutableLiveData mutableLiveDataLJI;
        Disposable disposableLIZLLL;
        MutableLiveData mutableLiveDataLIZLLL;
        Disposable disposableLIZLLL2;
        MutableLiveData mutableLiveDataLJIIIIZZ;
        Disposable disposableLIZLLL3;
        MutableLiveData mutableLiveDataLIZ;
        Disposable disposableLIZLLL4;
        InterfaceC20920916n6 interfaceC20920916n6 = this.e;
        if (interfaceC20920916n6 != null && (mutableLiveDataLIZ = interfaceC20920916n6.LIZ()) != null && (disposableLIZLLL4 = C17AR.LIZLLL(mutableLiveDataLIZ, new DoublePKLaunchComponent$attach$1(this))) != null) {
            DisposableKt.bind(disposableLIZLLL4, this.f);
        }
        InterfaceC20920916n6 interfaceC20920916n62 = this.e;
        if (interfaceC20920916n62 != null && (mutableLiveDataLJIIIIZZ = interfaceC20920916n62.LJIIIIZZ()) != null && (disposableLIZLLL3 = C17AR.LIZLLL(mutableLiveDataLJIIIIZZ, new DoublePKLaunchComponent$attach$2(this))) != null) {
            DisposableKt.bind(disposableLIZLLL3, this.f);
        }
        InterfaceC20920916n6 interfaceC20920916n63 = this.e;
        if (interfaceC20920916n63 != null && (mutableLiveDataLIZLLL = interfaceC20920916n63.LIZLLL()) != null && (disposableLIZLLL2 = C17AR.LIZLLL(mutableLiveDataLIZLLL, new DoublePKLaunchComponent$attach$3(this))) != null) {
            DisposableKt.bind(disposableLIZLLL2, this.f);
        }
        InterfaceC20920916n6 interfaceC20920916n64 = this.e;
        if (interfaceC20920916n64 != null && (mutableLiveDataLJI = interfaceC20920916n64.LJI()) != null && (disposableLIZLLL = C17AR.LIZLLL(mutableLiveDataLJI, new DoublePKLaunchComponent$attach$4(this))) != null) {
            DisposableKt.bind(disposableLIZLLL, this.f);
        }
    }

    public String LIZJ(String receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return C20889616i3.LIZ(this, receiver);
    }

    public String LJ(String receiver) {
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        return C20889616i3.LIZIZ(this, receiver);
    }

    public final void LJIILL(C20921616nD c20921616nD) {
        if (c20921616nD != null && c20921616nD.LIZ != null) {
            C21198317qk.LIZ(R.string.__res_0x7f11a1d8, 0);
        }
    }

    public final void LJIILLIIL(C20922016nH c20922016nH) {
        if (c20922016nH != null && c20922016nH.LIZ != null) {
            ((InterfaceC20905216kZ) C658270Pl8.LIZ(InterfaceC20905216kZ.class)).hideInteractDialog();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean LIZ(com.bytedance.android.livesdk.link.model.IBattleSelfData r8) {
        /*
            r7 = this;
            X.16kb r0 = X.C20900316jm.LJJLIIIJJI(r7)
            X.16m5 r0 = r0.LJI()
            if (r0 == 0) goto L2b
            com.bytedance.android.livesdk.link.model.IBattleConfigSetting r0 = r0.c
            if (r0 == 0) goto L2b
            com.bytedance.android.livesdk.link.model.IBattleSelfSettingRate r6 = r0.getSelfSettingRate()
        L12:
            r5 = 0
            if (r8 == 0) goto L52
            int r1 = r8.getPkValueType()
            r0 = 3
            if (r1 == r0) goto L2d
            if (r6 == 0) goto L2a
            long r2 = r6.getPkValueType()
            int r1 = r8.getPkValueType()
            int r0 = (int) r2
            if (r1 != r0) goto L2a
            r5 = 1
        L2a:
            return r5
        L2b:
            r6 = 0
            goto L12
        L2d:
            long r1 = r8.getPkGiftValueLevel()
            r3 = 0
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto L40
            if (r6 == 0) goto L53
            long r1 = r6.getPkGiftRate()
        L3d:
            int r0 = (int) r1
            if (r0 > 0) goto L51
        L40:
            long r1 = r8.getPkUVLevel()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto L52
            if (r6 == 0) goto L4e
            long r3 = r6.getPkUVRate()
        L4e:
            int r0 = (int) r3
            if (r0 <= 0) goto L52
        L51:
            r5 = 1
        L52:
            return r5
        L53:
            r1 = 0
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.link.biz.doublecomponent.DoublePKLaunchComponent.LIZ(com.bytedance.android.livesdk.link.model.IBattleSelfData):boolean");
    }

    public final void LJIILJJIL(C20921716nE c20921716nE) {
        ILinkMicBattleInviteMessage iLinkMicBattleInviteMessage;
        C20916416mN c20916416mN;
        C20917216mV c20917216mV;
        boolean z;
        ICustomConfig customConfig;
        IBattleSelfData selfData;
        if (c20921716nE != null && (iLinkMicBattleInviteMessage = c20921716nE.LIZ) != null) {
            IBattleConfigSetting battleConfigSetting = iLinkMicBattleInviteMessage.getBattleConfigSetting();
            IBattleShellConfig shellConfig = null;
            if (battleConfigSetting != null && battleConfigSetting.getModType() == PkBaseDataContext.PKModType.Vote.getType()) {
                c20916416mN = new C20916416mN(iLinkMicBattleInviteMessage.getDurationTime(), battleConfigSetting.getVoteData(), 4);
            } else {
                c20916416mN = null;
            }
            IBattleConfigSetting battleConfigSetting2 = c20921716nE.LIZ.getBattleConfigSetting();
            if (battleConfigSetting2 != null && battleConfigSetting2.getSelfData() != null && (selfData = battleConfigSetting2.getSelfData()) != null && selfData.getPkValueType() > 0) {
                c20917216mV = new C20917216mV(battleConfigSetting2, 2);
            } else {
                c20917216mV = null;
            }
            IBattleConfigSetting battleConfigSetting3 = c20921716nE.LIZ.getBattleConfigSetting();
            if (battleConfigSetting3 != null && battleConfigSetting3.getModType() == PkBaseDataContext.PKModType.BreakThrough.getType()) {
                z = true;
            } else {
                z = false;
            }
            IBattleConfigSetting battleConfigSetting4 = c20921716nE.LIZ.getBattleConfigSetting();
            if (battleConfigSetting4 != null) {
                customConfig = battleConfigSetting4.getCustomConfig();
            } else {
                customConfig = null;
            }
            ILinkMicBattleInviteMessage iLinkMicBattleInviteMessage2 = c20921716nE.LIZ;
            long durationTime = iLinkMicBattleInviteMessage2.getDurationTime();
            IBattleConfigSetting battleConfigSetting5 = c20921716nE.LIZ.getBattleConfigSetting();
            if (battleConfigSetting5 != null) {
                shellConfig = battleConfigSetting5.getShellConfig();
            }
            String inviteTitle = c20921716nE.LIZ.getInviteTitle();
            if (inviteTitle == null) {
                inviteTitle = "";
            }
            LJIIIZ(iLinkMicBattleInviteMessage2, c20917216mV, c20916416mN, customConfig, durationTime, shellConfig, inviteTitle, z, null);
        }
    }

    public final void onBizReplyEvent(C20922116nI c20922116nI) {
        ILinkMicBizReplyMessage iLinkMicBizReplyMessage;
        IOpenGameConfig openGameConfig;
        String gameAppId;
        IOpenGameConfig openGameConfig2;
        String gameAppId2;
        if (c20922116nI == null || (iLinkMicBizReplyMessage = c20922116nI.LIZ) == null) {
            return;
        }
        Integer repCode = iLinkMicBizReplyMessage.getRepCode();
        int iOrdinal = ReplyType.Accept.ordinal();
        String str = "";
        if (repCode != null && repCode.intValue() == iOrdinal) {
            if (iLinkMicBizReplyMessage.getInviteType() == ILinkMicBizInviteMessage.BizInviteType.BizInviteReStart.ordinal()) {
                return;
            }
            LinkmicBizType linkmicBizType = LinkmicBizType.LinkmicBizTypeOpenGame;
            ILinkMicBizExtra linkMicBizExtra = iLinkMicBizReplyMessage.getLinkMicBizExtra();
            if (linkMicBizExtra != null && (openGameConfig2 = linkMicBizExtra.getOpenGameConfig()) != null && (gameAppId2 = openGameConfig2.getGameAppId()) != null) {
                str = gameAppId2;
            }
            C20923616nX c20923616nX = new C20923616nX(0, linkmicBizType, str, false, 57);
            InterfaceC20920916n6 interfaceC20920916n6 = this.e;
            if (interfaceC20920916n6 != null) {
                interfaceC20920916n6.LIZJ(new C20928616oL(c20923616nX, "bizStart"));
                return;
            }
            return;
        }
        if (iLinkMicBizReplyMessage.getInviteType() == ILinkMicBizInviteMessage.BizInviteType.BizInviteReStart.ordinal()) {
            LinkmicBizType linkmicBizType2 = LinkmicBizType.LinkmicBizTypeOpenGame;
            ILinkMicBizExtra linkMicBizExtra2 = iLinkMicBizReplyMessage.getLinkMicBizExtra();
            if (linkMicBizExtra2 != null && (openGameConfig = linkMicBizExtra2.getOpenGameConfig()) != null && (gameAppId = openGameConfig.getGameAppId()) != null) {
                str = gameAppId;
            }
            C20923616nX c20923616nX2 = new C20923616nX(0, linkmicBizType2, str, false, 57);
            InterfaceC20920916n6 interfaceC20920916n62 = this.e;
            if (interfaceC20920916n62 != null) {
                interfaceC20920916n62.LJIIJ(new C20928316oI(c20923616nX2, "restart_refuse"), null);
            }
        }
        C21198317qk.LIZIZ(String.valueOf(iLinkMicBizReplyMessage.getRejectPrompts()), 0);
    }

    public DoublePKLaunchComponent(InterfaceC20900716jq context, C20891616iN pkContextHolder, C20895516j0 bizDataContext) {
        PkAnchorLauncher pkAnchorLauncherZk1;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkContextHolder, "pkContextHolder");
        Intrinsics.checkNotNullParameter(bizDataContext, "bizDataContext");
        this.a = pkContextHolder.g;
        this.b = context;
        this.c = bizDataContext;
        this.d = "DoublePKLaunchComponent";
        InterfaceC20912116lg interfaceC20912116lgU1 = getContext().U1();
        if (interfaceC20912116lgU1 != null) {
            pkAnchorLauncherZk1 = interfaceC20912116lgU1.zk1();
        } else {
            pkAnchorLauncherZk1 = null;
        }
        this.e = pkAnchorLauncherZk1;
        this.f = new CompositeDisposable();
    }

    private final void LJIJI(ILinkMicBattleInviteMessage iLinkMicBattleInviteMessage, boolean z, long j) {
        String str;
        String string;
        String string2;
        String strEe0;
        IBattleConfigSetting battleConfigSetting;
        C20467614wB c20467614wB = C20467614wB.LIZ;
        c20467614wB.getClass();
        String str2 = (String) C20467614wB.LIZLLL.getValue(c20467614wB, C20467614wB.LIZIZ[1]);
        int inviteType = 0;
        if (str2.length() > 0) {
            HashMap map = new HashMap();
            String str3 = "";
            if (iLinkMicBattleInviteMessage == null || (str = iLinkMicBattleInviteMessage.get_inviteUid()) == null) {
                str = "";
            }
            map.put("invite_uid", str);
            if (iLinkMicBattleInviteMessage == null || (string = Integer.valueOf(iLinkMicBattleInviteMessage.getInviteType()).toString()) == null) {
                string = "";
            }
            map.put("invite_type", string);
            if (iLinkMicBattleInviteMessage == null || (string2 = Integer.valueOf(iLinkMicBattleInviteMessage.getMultiPkMode()).toString()) == null) {
                string2 = "";
            }
            map.put("multi_pk_mode", string2);
            String strValueOf = String.valueOf(C20900316jm.LIZLLL(this).getChannelId());
            if (strValueOf != null) {
                str3 = strValueOf;
            }
            map.put("channel_id", str3);
            map.put("room_id", String.valueOf(getContext().getRoomID()));
            map.put("battle_id", String.valueOf(C20900316jm.LJJLIIIIJ(this).LJIIJJI()));
            String str4 = ProfileManager.VERSION;
            map.put(Scene.SCENE_SERVICE, ProfileManager.VERSION);
            if (iLinkMicBattleInviteMessage != null && (battleConfigSetting = iLinkMicBattleInviteMessage.getBattleConfigSetting()) != null) {
                String json = GsonProtectorUtils.toJson(Json.getGson(), battleConfigSetting);
                Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
                map.put("battle_config_setting", json);
            }
            String str5 = "0";
            if (!z) {
                str4 = "0";
            }
            map.put("is_oncemore", str4);
            map.put("pk_time", String.valueOf(j));
            C20900016jj c20900016jjLJJLIIIJLLLLLLLZ = C20900316jm.LJJLIIIJLLLLLLLZ(this);
            InterfaceC20905916kg interfaceC20905916kgLJIJI = C20900316jm.LJIJI(this);
            if (interfaceC20905916kgLJIJI != null) {
                inviteType = interfaceC20905916kgLJIJI.getInviteType();
            }
            map.put("invitee_list", c20900016jjLJJLIIIJLLLLLLLZ.LJIILJJIL(inviteType));
            InterfaceC20905916kg interfaceC20905916kgLJIJI2 = C20900316jm.LJIJI(this);
            if (interfaceC20905916kgLJIJI2 != null && (strEe0 = interfaceC20905916kgLJIJI2.ee0()) != null) {
                str5 = strEe0;
            }
            map.put("audience_connect_cnt", str5);
            C17MR.LIZ(C1636420sZp.LIZIZ(str2, map));
            InterfaceC20906416kl interfaceC20906416klLJJJ = C20900316jm.LJJJ(this);
            if (interfaceC20906416klLJJJ != null) {
                interfaceC20906416klLJJJ.W1();
            }
        }
    }

    private final void LJIIIZ(final ILinkMicBattleInviteMessage inviteMessage, final C20917216mV c20917216mV, final C20916416mN c20916416mN, final ICustomConfig iCustomConfig, long j, final IBattleShellConfig iBattleShellConfig, String str, final boolean z, final IClientAttachedInfo iClientAttachedInfo) {
        String voteDes;
        IBattleConfigSetting iBattleConfigSetting;
        String idStr;
        IVoteSetting iVoteSetting;
        getContext().mj0().LIZLLL(AlertBizType.BattleInvite);
        C20926216nx c20926216nxLJJ = C20900316jm.LJJ(this);
        c20926216nxLJJ.getClass();
        String str2 = "";
        c20926216nxLJJ.LIZLLL = "";
        InterfaceC20900716jq context = getContext();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inviteMessage, "inviteMessage");
        C20921216n9 c20921216n9 = (C20921216n9) new AObjectS332S0100000_43(inviteMessage, 411).invoke(new C20913516lu(context));
        final String str3 = c20921216n9.LIZ;
        String str4 = c20921216n9.LIZIZ;
        final boolean z2 = c20921216n9.LIZJ;
        final long j2 = c20921216n9.LIZLLL;
        Map<String, String> mapLIZ = null;
        IBattleConfigSetting battleConfigSetting = inviteMessage.getBattleConfigSetting();
        if (battleConfigSetting != null && battleConfigSetting.getSpecifyGiftConfig() != null) {
            LJIJI(inviteMessage, z2, j2);
        } else {
            getContext().mj0().LJIIJJI(new Function1() { // from class: X.16nG
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DoublePKLaunchComponent.LJIIJJI(str3, this, z2, c20917216mV, c20916416mN, iBattleShellConfig, j2, z, inviteMessage, iClientAttachedInfo, iCustomConfig, (C20922216nJ) obj);
                }
            });
        }
        C20920816n5 c20920816n5LJJLIIIJILLIZJL = C20900316jm.LJJLIIIJILLIZJL(this);
        c20920816n5LJJLIIIJILLIZJL.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("pk_anchor_cnt", String.valueOf(2));
        linkedHashMap.put("connection_anchor_cnt", String.valueOf(2));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C20903816kL c20903816kLLJ = c20920816n5LJJLIIIJILLIZJL.LJ();
        if (c20903816kLLJ != null) {
            c20903816kLLJ.LJIIL(c20936016pX);
        }
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_oncemore_invited_page_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            if (c20916416mN == null || (iVoteSetting = c20916416mN.LIZIZ) == null || (voteDes = iVoteSetting.getVoteDes()) == null || voteDes.length() <= 0) {
                voteDes = "";
            }
            C20921316nA c20921316nALJJIL = C20900316jm.LJJIL(this);
            if (c20917216mV != null) {
                iBattleConfigSetting = c20917216mV.LIZ;
            } else {
                iBattleConfigSetting = null;
            }
            String strLIZLLL = C20900316jm.LJJLIIIIJ(this).LIZLLL();
            if (strLIZLLL != null) {
                str2 = strLIZLLL;
            }
            IRoom iRoomLIZIZ = C20900316jm.LJJLIIIIJ(this).LIZIZ();
            if (iRoomLIZIZ != null) {
                idStr = iRoomLIZIZ.getIdStr();
            } else {
                idStr = null;
            }
            String eventTrackingInfo = inviteMessage.getEventTrackingInfo();
            if (eventTrackingInfo != null) {
                mapLIZ = C0Q6H.LIZ(eventTrackingInfo);
            }
            C20921316nA.LJIILIIL(c20921316nALJJIL, 2, str4, z2, iBattleConfigSetting, voteDes, j2, str2, idStr, iClientAttachedInfo, mapLIZ, 20);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x031a A[PHI: r17
      0x031a: PHI (r17v1 com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig) = 
      (r17v0 com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig)
      (r17v5 com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig)
     binds: [B:142:0x0316, B:15:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x031f A[PHI: r14 r17
      0x031f: PHI (r14v1 com.bytedance.android.livesdk.link.model.IBattleSelfSettingRate) = 
      (r14v0 com.bytedance.android.livesdk.link.model.IBattleSelfSettingRate)
      (r14v3 com.bytedance.android.livesdk.link.model.IBattleSelfSettingRate)
     binds: [B:145:0x031b, B:18:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x031f: PHI (r17v2 com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig) = 
      (r17v1 com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig)
      (r17v4 com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig)
     binds: [B:145:0x031b, B:18:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x020c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit LJIIL(com.bytedance.android.live.revlink.link.biz.doublecomponent.DoublePKLaunchComponent r20, boolean r21, X.C20917216mV r22, X.C20916416mN r23, com.bytedance.android.livesdk.link.model.IBattleShellConfig r24, long r25, boolean r27, com.bytedance.android.livesdk.link.model.ILinkMicBattleInviteMessage r28, com.bytedance.android.livesdk.link.model.IClientAttachedInfo r29, com.bytedance.android.livesdk.link.model.ICustomConfig r30, X.C210017170i r31) {
        /*
            Method dump skipped, instructions count: 816
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.link.biz.doublecomponent.DoublePKLaunchComponent.LJIIL(com.bytedance.android.live.revlink.link.biz.doublecomponent.DoublePKLaunchComponent, boolean, X.16mV, X.16mN, com.bytedance.android.livesdk.link.model.IBattleShellConfig, long, boolean, com.bytedance.android.livesdk.link.model.ILinkMicBattleInviteMessage, com.bytedance.android.livesdk.link.model.IClientAttachedInfo, com.bytedance.android.livesdk.link.model.ICustomConfig, X.170i):kotlin.Unit");
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02eb A[PHI: r16
      0x02eb: PHI (r16v1 com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig) = 
      (r16v0 com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig)
      (r16v5 com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig)
     binds: [B:139:0x02e7, B:15:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02f0 A[PHI: r15 r16
      0x02f0: PHI (r15v1 com.bytedance.android.livesdk.link.model.IBattleSelfSettingRate) = 
      (r15v0 com.bytedance.android.livesdk.link.model.IBattleSelfSettingRate)
      (r15v3 com.bytedance.android.livesdk.link.model.IBattleSelfSettingRate)
     binds: [B:142:0x02ec, B:18:0x004c] A[DONT_GENERATE, DONT_INLINE]
      0x02f0: PHI (r16v2 com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig) = 
      (r16v1 com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig)
      (r16v4 com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig)
     binds: [B:142:0x02ec, B:18:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x021d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Unit LJIILIIL(com.bytedance.android.live.revlink.link.biz.doublecomponent.DoublePKLaunchComponent r19, boolean r20, X.C20917216mV r21, X.C20916416mN r22, com.bytedance.android.livesdk.link.model.IBattleShellConfig r23, long r24, boolean r26, com.bytedance.android.livesdk.link.model.ILinkMicBattleInviteMessage r27, com.bytedance.android.livesdk.link.model.IClientAttachedInfo r28, com.bytedance.android.livesdk.link.model.ICustomConfig r29, X.C210017170i r30) {
        /*
            Method dump skipped, instructions count: 769
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.link.biz.doublecomponent.DoublePKLaunchComponent.LJIILIIL(com.bytedance.android.live.revlink.link.biz.doublecomponent.DoublePKLaunchComponent, boolean, X.16mV, X.16mN, com.bytedance.android.livesdk.link.model.IBattleShellConfig, long, boolean, com.bytedance.android.livesdk.link.model.ILinkMicBattleInviteMessage, com.bytedance.android.livesdk.link.model.IClientAttachedInfo, com.bytedance.android.livesdk.link.model.ICustomConfig, X.170i):kotlin.Unit");
    }

    public static final Unit LJIIJJI(String str, DoublePKLaunchComponent doublePKLaunchComponent, boolean z, C20917216mV c20917216mV, C20916416mN c20916416mN, IBattleShellConfig iBattleShellConfig, long j, boolean z2, ILinkMicBattleInviteMessage iLinkMicBattleInviteMessage, IClientAttachedInfo iClientAttachedInfo, ICustomConfig iCustomConfig, C20922216nJ showLiveAlertDialog) {
        Intrinsics.checkNotNullParameter(showLiveAlertDialog, "$this$showLiveAlertDialog");
        AlertBizType alertBizType = AlertBizType.BattleInvite;
        showLiveAlertDialog.getClass();
        Intrinsics.checkNotNullParameter(alertBizType, "<set-?>");
        showLiveAlertDialog.LIZ = alertBizType;
        showLiveAlertDialog.LJI = str;
        showLiveAlertDialog.LJFF = false;
        showLiveAlertDialog.LIZIZ = C1419670mwE.LIZIZ(R.string.__res_0x7f11921e, new Object[0]);
        showLiveAlertDialog.LIZJ = new AObjectS0S0720100_43(doublePKLaunchComponent, z, c20917216mV, c20916416mN, iBattleShellConfig, j, z2, iLinkMicBattleInviteMessage, iClientAttachedInfo, iCustomConfig, 0);
        showLiveAlertDialog.LIZLLL = C1419670mwE.LIZIZ(R.string.__res_0x7f11a1b2, new Object[0]);
        showLiveAlertDialog.LJ = new AObjectS0S0720100_43(doublePKLaunchComponent, z, c20917216mV, c20916416mN, iBattleShellConfig, j, z2, iLinkMicBattleInviteMessage, iClientAttachedInfo, iCustomConfig, 1);
        return Unit.INSTANCE;
    }
}
